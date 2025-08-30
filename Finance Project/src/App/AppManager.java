package App;

import Domain.User;
import Domain.Transaction;
import Domain.Category;


import java.util.List;

public class AppManager {
    private final UserManegment userManegment;
    private final TransactionManegment transactionManegment;

    public AppManager(UserManegment userManegment, TransactionManegment transactionManegment) {
        this.userManegment = userManegment;
        this.transactionManegment = transactionManegment;
    }

    // ---------- User operations ----------
    public int createUser(String name, String email, String password, String phone) {
        return userManegment.createUser(name, email, password, phone);
    }

    public List<User> listUsers() {
        return userManegment.getUsers();
    }

    public int login(String username, String password) {
        return userManegment.login(username, password);
    }

    // ---------- Transaction operations ----------
    public void addTransaction(int userId, double amount, String category, String description) {
        transactionManegment.addTransaction(userId, amount, category, description);
    }

    public List<Transaction> listTransactionsForUser(int userId) {
        return transactionManegment.listTransactionsForUser(userId);
    }

    public double totalForUser(int userId) {
        return transactionManegment.totalTransactionsForUser(userId);
    }


}

