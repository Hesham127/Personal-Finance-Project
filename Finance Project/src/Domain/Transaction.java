package Domain;

import App.Validators;

import java.time.LocalDateTime;

public class Transaction {


    private int userId;
    private double amount;
    private Category category;   // e.g., "Food", "Rent", "Salary"
    private LocalDateTime date;
    private String description;

    public Transaction(int id, int userId, double amount,
                       String category, LocalDateTime date, String description) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.category = Category.valueOf(category);
        this.date = date;
        this.description = description;
    }

    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        if (Validators.isValidUserId(userId)) this.userId = userId;
        else throw new IllegalArgumentException("USER ID IS NOT VALID!");
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (Validators.isValidAmount(userId)) this.amount = amount;
        else throw new IllegalArgumentException("AMOUNT IS NOT VALID!");
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (Validators.isValidCategoryName(category)) this.category = Category.valueOf(category);
        else throw new IllegalArgumentException("CATEGORY IS NOT VALID!");
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {

        if (Validators.isValidDate(date)) this.date = date;
        else throw new IllegalArgumentException("DATE IS NOT VALID!");
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (Validators.isValidDescription(description)) this.description = description;
        else throw new IllegalArgumentException("DESCRIPTION IS NOT VALID!");
    }


}
