package Domain;

import App.Validators;

public class User {
    private int id;
    private String userName;
    private String email;
    private String password;
    private String phoneNumber;

    /*
     * @throws IllegalArgumentException if any argument is invalid
     */
    public User(int id, String userName, String email,String password, String phoneNumber)  {
            setId(id);
            setName(userName);
            setPassword(password);
            setEmail(email);
            setPhoneNumber(phoneNumber);

    }



    public void setPhoneNumber(String phoneNumber) throws IllegalArgumentException  {
            if (!Validators.isValidPhoneNumber(phoneNumber)){
                throw new IllegalArgumentException("Invalid phone Number");
            }
            this.phoneNumber = phoneNumber;
        }


    public void setName(String userName) throws IllegalArgumentException {
        if (!Validators.isValidName(userName)){
            throw new IllegalArgumentException("Invalid name") ;
        }
        this.userName = userName;
    }

    public void setEmail(String email) throws IllegalArgumentException {
        if (!Validators.isValidEmail(email)){
            throw new IllegalArgumentException("Invalid email") ;
        }
            this.email = email;

    }

    public void setPassword(String password) throws IllegalArgumentException {
        if (!Validators.isValidPassword(password)){
            throw new IllegalArgumentException("Invalid Password") ;
        }
        this.password = password;

    }
    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setId(int id) {
        this.id = id;
    }
}
