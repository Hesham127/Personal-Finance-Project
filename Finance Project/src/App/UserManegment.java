package App;

import Domain.User;
import data.UserRepository;

import java.util.ArrayList;

public class UserManegment {
    private ArrayList<User> users;
    UserRepository repo;
    private static int nextUserId;


    public UserManegment(UserRepository repo) {
        this.repo = repo;
        users = repo.loadAllUsers();
        nextUserId = users.toArray().length;

    }


    public ArrayList<User> getUsers() {
        return users;
    }

    public static int userCount() {
        return nextUserId;
    }


    public int createUser(String userName, String email, String password, String phoneNumber) {
        if (isUserNameTaken(userName)) {
            throw new IllegalArgumentException("This name is already taken!");
        } else if (isEmailTaken(email)) {
            throw new IllegalArgumentException("This Email is already taken!");
        } else if (isPhoneTaken(phoneNumber))
            throw new IllegalArgumentException("This phone number is already taken!");
        User newUser = new User(nextUserId++, userName, email, password, phoneNumber);
        users.add(newUser);
        repo.saveUser(newUser);
        return nextUserId - 1;
    }

    public int login(String userName, String password) {
        boolean userNameIsFound = false;
        boolean passwordIsFound = false;
        int userId = -1;
        for (User user : users) {
            if (user.getUserName().equals(userName)) {
                userNameIsFound = true;
                if (user.getPassword().equals(password)) {
                    passwordIsFound = true;
                    userId = user.getId();
                } else break;
            }
        }
        if (userNameIsFound && passwordIsFound) return userId;
        else if (userNameIsFound && !passwordIsFound) throw new IllegalArgumentException("Password does not match!");
        else throw new IllegalArgumentException("Username not found!");


    }

    public boolean isUserNameTaken(String userName) {
        for (User user : users) {
            if (user.getUserName().equals(userName)) {
                return true;
            }
        }
        return false;
    }

    // Check if an email is already registered
    public boolean isEmailTaken(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    // Check if a phone number is already registered
    public boolean isPhoneTaken(String phoneNumber) {
        for (User user : users) {
            if (user.getPhoneNumber().equals(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

}
