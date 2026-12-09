package studenttutoring;

public class User {
    private String userID, name, email, phoneNo;

    public User(String userID, String name, String email, String phoneNo) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
    }

    public String getUserID() { return userID; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getPhoneNo(){ return phoneNo; }

    public boolean login()  { return true; }
    public void logout()    { }
    public void updateProfile() { }
}