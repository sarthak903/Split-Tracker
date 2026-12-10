package Service;
import model.Expence;
import java.util.ArrayList;

public class ExpenceService {
    private ArrayList<Expence> expences = new ArrayList<>();
    public void addExpence(Expence expence){
        if(expence.getAmount()<=0){
            System.out.println("Invalid Expence Amount!");
            return;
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



}
