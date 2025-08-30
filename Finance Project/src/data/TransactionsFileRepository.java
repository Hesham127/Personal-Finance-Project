package data;

import Domain.Transaction;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TransactionsFileRepository implements TransactionRepository {
    public String filePath = "D:\\My first Project-20250827T090232Z-1-001\\My first Project\\Finance Project\\src\\data\\Transactions.txt";

    @Override
    public void saveTransaction(Transaction tx) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(tx.getId() + "," +
                    tx.getUserId() + "," +
                    tx.getAmount() + "," +
                    tx.getCategory().name() + "," +
                    tx.getDate().toString() + "," +
                    tx.getDescription() + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Map<Integer, ArrayList<Transaction>> loadAllTransaction() {
        Map<Integer, ArrayList<Transaction>> map = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");

                int id = Integer.parseInt(p[0]);
                int userId = Integer.parseInt(p[1]);
                double amount = Double.parseDouble(p[2]);
                String category = p[3];
                LocalDateTime createdAt = LocalDateTime.parse(p[4]);
                String description = p[5];

                Transaction tx = new Transaction(id, userId, amount, category, createdAt, description);

                // add to map (create list if missing)
                map.computeIfAbsent(userId, k -> new ArrayList<>()).add(tx);
            }
        } catch (FileNotFoundException e) {
            // first run: no file yet → return empty map
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return map;
    }
}


