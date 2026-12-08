package Service;
import execption.DublicateUserExecption;
import model.User;
import java.util.ArrayList;


public class UserService {
    private ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) throws DublicateUserExecption{


        // Check whether user ID already exists
        for (User existingUser : users) {


            if (existingUser.getUserid() == user.getUserid()) {
                throw new DublicateUserExecption("User already exists !");
            }
            if (existingUser.getEmail().equalsIgnoreCase(user.getEmail())) {
               throw new DublicateUserExecption(" Email already registered!");

            }
        }

        users.add(user);
        System.out.println("User added successfully!");
    }


    // Display all users
    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }

        for (User user : users) {
            System.out.println(user);
        }
    }

    // Search user by ID
    public User findUserById(int userId) {

        for (User user : users) {

            if (user.getUserid() == userId) {
                return user;
            }
        }

        return null;
    }
}


