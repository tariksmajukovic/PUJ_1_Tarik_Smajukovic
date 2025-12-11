Prvi projekat iz predmeta “Programiranje u Javi” 

Personal Finance Tracker 

Ovaj projekat predstavlja desktop aplikaciju za praćenje ličnih finansija, razvijenu u Javi koristeći Swing biblioteku. Aplikacija omogućava dodavanje, uređivanje, brisanje i pregled transakcija, praćenje ukupnih prihoda i rashoda, kategorizaciju i izvoz podataka u tekstualni fajl. 

 

Struktura projekta 

financeapp/ 
│ 
├── Main.java 
├── Transaction.java 
├── TransactionManager.java 
├── FinanceTrackerForm.java 
└── MongoDBConnection.java (nije korišten u GUI dijelu) 

 

Setup projekta 

Otvoriti IntelliJ IDEA. 

Kreirati novi Java Project. 

Kopirati fajlove u folder src/financeapp/. 

Pokrenuti projekat preko Main.java. 

Aplikacija se pokreće u desktop prozoru. 

 

 

 

 

 

 

Opis funkcionalnosti 

Aplikacija omogućava sljedeće funkcionalnosti: 

Dodavanje transakcija 

Tip transakcije (Prihod ili Rashod) 

Iznos 

Opis 

Kategorija (Hrana, Računi, Zabava, Prevoz, Ostalo itd.) 

Brisanje transakcija 

Selektovati transakciju u tabeli i kliknuti dugme "Obriši". 

Postoji mogućnost brisanja svih podataka iz tabele,ili brisanje odabrane kolone u tabeli.Tako imamo dva dugmeta “Obriši sve podatke” i “Obriši pojedinačno podatke” 

Ažuriranje transakcija 

Selektovati transakciju u tabeli, izmijeniti podatke i kliknuti "Ažuriraj". 

Brisanje svih transakcija 

Klikom na "Obriši sve podatke" brišu se svi podaci iz TransactionManager-a. 

Finansijski pregled 

Aplikacija automatski prikazuje: 

Ukupan iznos prihoda 

Ukupan iznos rashoda 

Trenutni saldo 

Rashode po kategorijama 

Izvoz podataka 

Izvoz svih podataka u tekstualni fajl financial_report.txt. 

To se radi pritiskom na dugme “Export” 

 

Korištenje aplikacije 

Pokrenuti Main.java. 

Unijeti iznos i opis transakcije. 

Odabrati tip i kategoriju. 

Kliknuti dugme "Dodaj". 

Za uređivanje transakcije potrebno je selektovati je iz tabele, izmijeniti podatke i koristiti dugme "Ažuriraj". 

Za brisanje transakcije koristiti dugme "Obriši". 

Za brisanje svih podataka koristiti dugme "Clear". 

Za izvoz svih podataka koristiti dugme "Export". 

Prije svega naravno potrebno je povezati sa bazom podataka u aplikaciji MongoDB. 

 

Opis klasa 

Main.java 

Pokreće aplikaciju i učitava glavni GUI panel. Postavlja osnovne postavke JFrame prozora. 

 

Transaction.java 

Predstavlja model jedne finansijske transakcije. Sadrži sljedeće podatke: 

Tip (Prihod ili Rashod) 

Iznos 

Opis 

Kategorija 

Klasa sadrži osnovne konstruktore i getter metode. 

 

TransactionManager.java 

Klasa koja upravlja listom transakcija. Omogućava: 

Dodavanje transakcija 

Ažuriranje 

Brisanje pojedinačne transakcije 

Brisanje svih transakcija 

Izračun ukupnih prihoda i rashoda 

Izračun rashoda po kategorijama 

Podaci se čuvaju u memoriji putem ArrayList strukture. 

 

FinanceTrackerForm.java 

Glavna grafička forma aplikacije. Sadrži elemente interfejsa: 

Tabelu za prikaz transakcija 

Polja za unos iznosa i opisa 

Padajuće liste za tip i kategoriju 

Dugmad za dodavanje, uređivanje, brisanje, brisanje svih i izvoz podataka 

Važne metode: 

loadDataIntoTable() – učitava podatke u tabelu 

updateSummary() – računa prihode, rashode i saldo 

updateCategoryExpenseLabels() – prikazuje rashode po kategorijama 

exportDataToTXT() – kreira tekstualni izvještaj 

 

Izvoz podataka 

Klikom na dugme "Export" kreira se fajl: 

financial_report.txt 

Fajl sadrži: 

Listu svih transakcija sa poljima Tip, Iznos, Opis i Kategorija 

Ukupne prihode 

Ukupne rashode 

Saldo 

Rashode po kategorijama 

 

Zaključak 

Ovaj projekat predstavlja funkcionalnu aplikaciju za praćenje finansija razvijenu u Javi koristeći Swing. Ovaj dokument daje potpun pregled strukture projekta, funkcionalnosti, načina korištenja i opisa svih ključnih klasa koje čine aplikaciju. 
