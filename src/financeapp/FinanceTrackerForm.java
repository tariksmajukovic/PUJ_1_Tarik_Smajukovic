package financeapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

public class FinanceTrackerForm {

    private JPanel mainPanel;
    private JButton addButton;
    private JTextField amountField;
    private JTextField descriptionField;
    private JComboBox<String> typeCombo;
    private JTable transactionTable;
    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;
    private JButton clearButton;
    private JButton updateButton;
    private JButton deleteButton; // Dugme za brisanje
    private JComboBox<String> categoryCombo; // Dodato za kategorije
    private JButton exportButton; // Dodato dugme za izvoz
    private JLabel expenseFoodCategory;
    private JLabel expenseBillsCategory;
    private JLabel expenseFunCategory;
    private JLabel expenseTravelCategory;
    private JLabel expenseOtherCategory;

    private TransactionManager manager;

    public FinanceTrackerForm() {
        manager = new TransactionManager();

        DefaultTableModel model = new DefaultTableModel(new Object[]{"Tip", "Iznos", "Opis", "Kategorija"}, 0);
        transactionTable.setModel(model);

        typeCombo.addItem("Prihod");
        typeCombo.addItem("Rashod");

        categoryCombo.addItem("Plata");
        categoryCombo.addItem("Hrana");
        categoryCombo.addItem("Racuni");
        categoryCombo.addItem("Zabava");
        categoryCombo.addItem("Prevoz");
        categoryCombo.addItem("Ostalo");

        loadDataIntoTable();
        updateSummary();
        updateCategoryExpenseLabels();

        addButton.addActionListener(e -> {
            try {
                String type = (String) typeCombo.getSelectedItem();
                double amount = Double.parseDouble(amountField.getText());
                String description = descriptionField.getText();
                String category = (String) categoryCombo.getSelectedItem();

                if (description.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Description cannot be empty!");
                    return;
                }

                Transaction t = new Transaction(type, amount, description, category);
                manager.addTransaction(t);

                loadDataIntoTable();
                updateSummary();
                updateCategoryExpenseLabels();

                amountField.setText("");
                descriptionField.setText("");
                categoryCombo.setSelectedIndex(0);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Amount must be a number");
            }
        });

        clearButton.addActionListener(e -> {
            manager.clearAllTransactions();
            loadDataIntoTable();
            updateSummary();
            updateCategoryExpenseLabels();
        });

        updateButton.addActionListener(e -> {
            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Odaberite transakciju iz tabele!");
                return;
            }

            String amountText = amountField.getText().trim();
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Iznos ne smije biti prazan!");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Iznos mora biti broj!");
                return;
            }

            String description = descriptionField.getText().trim();
            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Opis ne smije biti prazan!");
                return;
            }

            String type = (String) typeCombo.getSelectedItem();
            String category = (String) categoryCombo.getSelectedItem();

            Transaction updated = new Transaction(type, amount, description, category);

            manager.updateTransaction(updated, selectedRow);

            loadDataIntoTable();
            updateSummary();
            updateCategoryExpenseLabels();

            amountField.setText("");
            descriptionField.setText("");
            categoryCombo.setSelectedIndex(0);

            JOptionPane.showMessageDialog(null, "Transakcija ažurirana!");
        });

        transactionTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow != -1) {
                Transaction t = manager.getAllTransactions().get(selectedRow);
                amountField.setText(String.valueOf(t.getAmount()));
                descriptionField.setText(t.getDescription());
                typeCombo.setSelectedItem(t.getType());
                categoryCombo.setSelectedItem(t.getCategory());
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Odaberite transakciju za brisanje!");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(null,
                    "Jeste li sigurni da želite izbrisati ovu transakciju?",
                    "Potvrda brisanja",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                manager.deleteTransaction(selectedRow);
                loadDataIntoTable();
                updateSummary();
                updateCategoryExpenseLabels();
                JOptionPane.showMessageDialog(null, "Transakcija izbrisana!");
            }
        });
        exportButton.addActionListener(e -> {
            try {
                exportDataToTXT(); // Pozivamo novu metodu za izvoz u TXT
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Došlo je do greške pri izvozu podataka.");
                ex.printStackTrace();
            }
        });
    }

    private void exportDataToTXT() throws IOException {
        File file = new File("financial_report.txt");
        try (FileWriter writer = new FileWriter(file)) {

            writer.write("Tip | Iznos | Opis | Kategorija\n");

            for (Transaction t : manager.getAllTransactions()) {
                writer.write(t.getType() + " | "
                        + t.getAmount() + " | "
                        + t.getDescription() + " | "
                        + t.getCategory() + "\n");
            }

            writer.write("\nUkupni prihodi: " + manager.getTotalIncome() + "\n");
            writer.write("Ukupni rashodi: " + manager.getTotalExpense() + "\n");
            writer.write("Saldo: " + (manager.getTotalIncome() - manager.getTotalExpense()) + "\n");

            Map<String, Double> categoryExpenses = manager.getTotalExpenseByCategory();
            writer.write("\nUkupni iznos po kategorijama:\n");
            for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
            }

            JOptionPane.showMessageDialog(null, "Izveštaj je uspešno eksportovan u 'financial_report.txt'.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Došlo je do greške pri izvozu podataka.");
            throw e;
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    private void loadDataIntoTable() {
        DefaultTableModel model = (DefaultTableModel) transactionTable.getModel();
        model.setRowCount(0);

        ArrayList<Transaction> transactions = manager.getAllTransactions();
        for (Transaction t : transactions) {
            model.addRow(new Object[]{t.getType(), t.getAmount(), t.getDescription(), t.getCategory()});
        }

        transactionTable.revalidate();
        transactionTable.repaint();
    }

    private void updateSummary() {
        incomeLabel.setText("Prihodi: " + manager.getTotalIncome());
        expenseLabel.setText("Rashodi: " + manager.getTotalExpense());
        balanceLabel.setText("Saldo: " + (manager.getTotalIncome() - manager.getTotalExpense()));
    }

    private void updateCategoryExpenseLabels() {
        Map<String, Double> categoryExpenses = manager.getTotalExpenseByCategory();

        expenseFoodCategory.setText("Hrana: " + categoryExpenses.get("Hrana"));
        expenseBillsCategory.setText("Racuni: " + categoryExpenses.get("Racuni"));
        expenseFunCategory.setText("Zabava: " + categoryExpenses.get("Zabava"));
        expenseTravelCategory.setText("Prevoz: " + categoryExpenses.get("Prevoz"));
        expenseOtherCategory.setText("Ostalo: " + categoryExpenses.get("Ostalo"));
    }

}
