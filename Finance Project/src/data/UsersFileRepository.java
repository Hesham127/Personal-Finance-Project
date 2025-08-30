package data;

import Domain.User;

import java.io.*;
import java.util.ArrayList;

public class UsersFileRepository implements UserRepository {
    public String filePath = "D:\\My first Project-20250827T090232Z-1-001\\My first Project\\Finance Project\\src\\data\\Users.txt";

    @Override
    public void saveUser(User user) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(user.getId() + "," +
                    user.getUserName() + "," +
                    user.getEmail() + "," +
                    user.getPassword() + "," +
                    user.getPhoneNumber() + "\n");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<User> loadAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String userName = parts[1];
                String email = parts[2];
                String password = parts[3];
                String phone = parts[4];

                User u = new User(id, userName, email, password, phone);
                users.add(u);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return users;
    }
}


