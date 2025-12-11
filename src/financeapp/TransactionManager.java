package financeapp;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TransactionManager {
    private final MongoCollection<Document> collection;

    public TransactionManager(){
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("transactions");
    }

    public void addTransaction(Transaction t){
        collection.insertOne(t.toDocument());
    }

    public ArrayList<Transaction> getAllTransactions(){
        ArrayList<Transaction> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while(cursor.hasNext()){
            Document d = cursor.next();

            list.add(new Transaction(
                    d.getString("type"),
                    d.getDouble("amount"),
                    d.getString("description"),
                    d.getString("category") // Dodano učitavanje kategorije
            ));
        }
        return list;
    }

    public double getTotalIncome(){
        double total = 0;
        for(Transaction t : getAllTransactions()){
            if(t.getType().equals("Prihod")){
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getTotalExpense(){
        double total = 0;
        for(Transaction t : getAllTransactions()){
            if(t.getType().equals("Rashod")){
                total += t.getAmount();
            }
        }
        return total;
    }

    public Map<String, Double> getTotalExpenseByCategory(){
        Map<String, Double> categoryExpenses = new HashMap<>();

        categoryExpenses.put("Hrana", 0.0);
        categoryExpenses.put("Racuni", 0.0);
        categoryExpenses.put("Zabava", 0.0);
        categoryExpenses.put("Prevoz", 0.0);
        categoryExpenses.put("Ostalo", 0.0);

        for(Transaction t : getAllTransactions()){
            if(t.getType().equals("Rashod")){
                String category = t.getCategory();
                if(categoryExpenses.containsKey(category)){
                    categoryExpenses.put(category, categoryExpenses.get(category) + t.getAmount());
                }
            }
        }
        return categoryExpenses;
    }

    public void clearAllTransactions(){
        collection.deleteMany(new Document());
    }

    public void deleteTransaction(int index){
        ArrayList<Document> docs = collection.find().into(new ArrayList<>());
        if(index >= 0 && index < docs.size()){
            Document toDelete = docs.get(index);
            collection.deleteOne(toDelete);
        }
    }

    public void updateTransaction(Transaction t, int index){
        ArrayList<Document> docs = collection.find().into(new ArrayList<>());
        if(index >= 0 && index < docs.size()){
            Document oldDoc = docs.get(index);
            collection.replaceOne(oldDoc, t.toDocument());
        }
    }
}
