package model;

public class User {
    private int userid;
    private String name;
    private String email;

    public User( int userid ,String name,String email ) {
        this.userid = userid;
        this.name = name;
        this.email=email;
    }
//getter
    public int getUserid() {
        return userid;
    }

    public String getName() {
        return name;

    }

    public String getEmail() {
        return email;
    }
    // setter

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    // use to string

    @Override
    public String toString() {
        return "User ID: " + userid +
                ", Name: " + name +
                ", Email: " + email;
    }
}
