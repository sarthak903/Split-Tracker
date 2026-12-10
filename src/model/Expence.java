package model;

public class Expence {
    private int  expenceId;
    private String description;
    private double amount;
    private User paidBy;

    public Expence(double amount, String description, int expenceId, User paidBy) {
        this.amount = amount;
        this.description = description;
        this.expenceId = expenceId;
        this.paidBy = paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getExpenceId() {
        return expenceId;
    }

    public void setExpenceId(int expenceId) {
        this.expenceId = expenceId;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }
}
