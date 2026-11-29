package user_2411839;

import util.BinaryFileUtil;
import util.DataFiles;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private static User currentUser;

    protected final int id;
    private final String name, gender, userName;
    private String pw, address, email, phoneNum;
    private LocalDate dob;

    public User(int id, String name, String gender, String userName, String pw, String address, String email, String phoneNum, LocalDate dob) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.userName = userName;
        this.pw = pw;
        this.address = address;
        this.email = email;
        this.phoneNum = phoneNum;
        this.dob = dob;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getUserName() {
        return userName;
    }

    public String getPw() {
        return pw;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", userName='" + userName + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                ", dob=" + dob +
                '}';
    }

    /** Checks the id and password against the saved users. Returns null if they do not match. */
    public static User verifyLogin(int givenId, String givenPw) {
        ArrayList<User> users = BinaryFileUtil.readList(DataFiles.USERS);
        for (User u : users) {
            if (u.getId() == givenId && u.getPw().equals(givenPw)) {
                return u;
            }
        }
        return null;
    }

    /** Changes the password when the old one is correct and the new one has at least 8 characters with a letter and a digit. */
    public final boolean changePw(String oldPw, String newPw) {
        if (!pw.equals(oldPw) || !newPw.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,}$")) {
            return false;
        }
        pw = newPw;
        saveToFile();
        return true;
    }

    public void logOut() {
        currentUser = null;
    }

    /** Replaces this user's record in the users file. */
    protected void saveToFile() {
        ArrayList<User> users = BinaryFileUtil.readList(DataFiles.USERS);
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                users.set(i, this);
                BinaryFileUtil.saveList(DataFiles.USERS, users);
                return;
            }
        }
    }

    public abstract void updateProfile();
}
