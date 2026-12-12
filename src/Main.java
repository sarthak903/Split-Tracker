
import execption.DublicateUserExecption;
import model.User;
import Service.UserService;
import model.Expence;
import Service.ExpenceService;

import java.util.zip.DataFormatException;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        User user1 = new User(101, "Sarthak", "sarthak@gmail.com");
        User user2 = new User(101, "Rahul", "rahul@gmail.com");
        User user3 = new User(103,"Amit","amit@gmail.com");
        User user4 = new User(104,"Rohit","rohit@gmail.com");

        // Add users
        try {
            userService.addUser(user1);
        }catch (DublicateUserExecption e){
            System.out.println("Registration Faild " + e.getMessage());
        }
        try {
            userService.addUser(user2);
        }catch (DublicateUserExecption e){
            System.out.println("Registration Faild " + e.getMessage());
        }
        try {
            userService.addUser(user3);
        }catch (DublicateUserExecption e){
            System.out.println("Registration Failed " + e.getMessage());
        }
        try{
            userService.addUser(user4);
        }catch (DublicateUserExecption e){
            System.out.println("Registration Failed " + e.getMessage());
        }
        // Display all users
        System.out.println("\n===== All Users =====");
        userService.displayUsers();

        // Search user
        System.out.println("\n===== Search User =====");

        User foundUser = userService.findUserById(101);

        if (foundUser != null) {
            System.out.println(foundUser);
        } else {
            System.out.println("User not found!");
        }
        ExpenceService expenceService = new ExpenceService();

      //  expenceService.addExpence(new Expence(00,"snack",4,user1));
        expenceService.addExpence(new Expence(500,"Dinner",1,user3));
        expenceService.addExpence(new Expence(300,"Movie",2,user4));
        expenceService.addExpence(new Expence(500,"Dinner",1,user3));


        System.out.println("/n======Search Expense=======");
        Expence foundExpence = expenceService.findExpenseByID(99);


        System.out.println("=========Update Expense==========");
        expenceService.updateExpense(1,600);
        expenceService.updateExpense(2,500);

        System.out.println("==========Delete Expense=========== ");
        expenceService.deleteExpense(1);

        if (foundExpence != null) {
            System.out.println("Description: " + foundExpence.getDescription());
            System.out.println("Amount: " + foundExpence.getAmount());
        } else {
            System.out.println("Expense not found!");
        }

        System.out.println("======All Expenses======");
        expenceService.displayExpences();

        System.out.println("Total Expenses :Rs " +expenceService.calculateTotalExpences());
    }
}
