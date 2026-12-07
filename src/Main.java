
import model.User;
import Service.UserService;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        User user1 = new User(101, "Sarthak", "sarthak@gmail.com");
        User user2 = new User(102, "Rahul", "rahul@gmail.com");
        User user3 = new User(103,"Amit","amit@gmail.com");

        // Add users
        userService.addUser(user1);
        userService.addUser(user2);
        userService.addUser(user3);

        // Display all users
        System.out.println("\n===== All Users =====");
        userService.displayUsers();

        // Search user
        System.out.println("\n===== Search User =====");

        User foundUser = userService.findUserById(103);

        if (foundUser != null) {
            System.out.println(foundUser);
        } else {
            System.out.println("User not found!");
        }
    }
}
