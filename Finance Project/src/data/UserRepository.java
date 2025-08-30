package data;

import Domain.User;

import java.util.ArrayList;

public interface UserRepository {
    void saveUser(User user) ;
    ArrayList<User> loadAllUsers() ;
}
