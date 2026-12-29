package day5.models;

public class User {
    private String ID;
    private String userName;
    private String password;
    private String apiKey;
    private static int counter = 0;

    public static int getCounter() {
        return counter;
    }
    public User(String ID, String userName, String password, String apiKey){
        this.ID = ID;
        this.userName = userName;
        if(password.length() < 8) System.out.println("Password length must be at least 8 characters long");
        else this.password = password;
        this.apiKey = apiKey;
        counter++; // it counts number of users
    }

    public String getUserName() {
        return userName;
    }

    public boolean checkPassword(String inputPassword){

        if(inputPassword == null || this.password == null) return false;
        return inputPassword.equals(this.password);
    }
    public boolean deleteMockRoute(){
        return false; // Standard users cannot be given delete rights
    }
    @Override
    public String toString() {
        return "User{" +
                "ID='" + ID + '\'' +
                ", userName='" + userName + '\'' +
                ", apiKey='" + apiKey + '\'' +
                '}';
    }
}
