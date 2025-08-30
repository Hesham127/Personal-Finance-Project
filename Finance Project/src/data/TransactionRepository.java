package data;

import Domain.Transaction;

import java.util.ArrayList;
import java.util.Map;

public interface TransactionRepository {
    void saveTransaction(Transaction transaction) ;
    Map<Integer, ArrayList<Transaction>> loadAllTransaction() ;
}
