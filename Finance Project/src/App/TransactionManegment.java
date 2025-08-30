package App;

import Domain.Transaction;
import data.TransactionRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;

public class TransactionManegment {


    private Map<Integer, ArrayList<Transaction>> transactionsByUsers;
    private int nextId;
    private TransactionRepository repo;

    public TransactionManegment(TransactionRepository repo) {
        this.nextId = 1000;
        this.repo = repo;
        transactionsByUsers = repo.loadAllTransaction();
    }

    public Map<Integer, ArrayList<Transaction>> getTransactionsByUsers() {
        return transactionsByUsers;
    }

    public void addTransaction(int userId,
                               double amount,
                               String category,
                               String description) {

        Transaction t = new Transaction(
                nextId++,
                userId,
                amount,
                category,
                LocalDateTime.now(),
                description
        );
        transactionsByUsers
                .computeIfAbsent(userId, k -> new ArrayList<>())  // create list if not exists
                .add(t);
        repo.saveTransaction(t);


    }

    public ArrayList<Transaction> listTransactionsForUser(int id) {
        var list = transactionsByUsers.get(id);
        if (list == null) {
            return new ArrayList<>(); // return empty if user not exists
        }
        return new ArrayList<>(list); // return a copy so internal data is safe
    }

    public double totalTransactionsForUser(int id) {
        var list = transactionsByUsers.get(id);
        if (list == null) return 0.0;
        double total = 0.0;
        for (var t : list) total += t.getAmount();
        return total;
    }


}
