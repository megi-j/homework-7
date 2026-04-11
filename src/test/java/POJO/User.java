package POJO;

public class User {
    private String userName;
    private String password;

    //კოსნტრუქტორი
    public User(String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    //გეთერები და სეთერები
    public String getUserName(){
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    //toString მეთოდი ობიექტის აღწერილობისთვის

    @Override
    public String toString(){
        return "User{" +
                "userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
