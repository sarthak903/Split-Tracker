package Service;
import model.Expence;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.ArrayList;

public class ExpenceService {
    private ArrayList<Expence> expences = new ArrayList<>();
    public void addExpence(Expence expence){
        if(expence.getAmount()<=0){
            System.out.println("Invalid Expence Amount!");
            return;
        }
        for (Expence existingExpence : expences) {

            if (existingExpence.getExpenceId() == expence.getExpenceId()) {
                System.out.println("Duplicate Expense ID!");
                return;
            }
        }
        expences.add(expence);
        System.out.println("Expense added Successfully!");


    }

    public void displayExpences() {
        for (Expence expence : expences) {
            System.out.println("Expense ID: " + expence.getExpenceId());
            System.out.println("Description: " + expence.getDescription());
            System.out.println("Amount: " + expence.getAmount());
            System.out.println("Paid By: " + expence.getPaidBy().getName());
        }
    }

    public double calculateTotalExpences() {
        double total = 0;

        for (Expence expence : expences) {
            total = total + expence.getAmount();
        }

        return total;
    }
    public Expence findExpenseByID(int ExpenseID) {
        for (Expence existingExpense : expences) {
            if (existingExpense.getExpenceId() == ExpenseID) {
                return existingExpense;
            }
        }
return null;
    }
    public boolean updateExpense(int expenseID , double newAmount) {
        Expence expence = findExpenseByID(expenseID);
        if (expence == null) {
            System.out.println("Expense Not found");
            return false;
        }
        if (newAmount <= 0) {
            System.out.println("Invalid Expense amount");
            return false;
        }
        expence.setAmount(newAmount);
        System.out.println("Expense Updated Successfully");
        return true;
    }
public boolean deleteExpense(int expenseID){
       Expence expence = findExpenseByID(expenseID);
       if(expence == null){
           System.out.println("Expense not Found");
           return false;
       }
       expences.remove(expence);
    System.out.println("Expense Deleted Successfully");

    return true;
}









}
