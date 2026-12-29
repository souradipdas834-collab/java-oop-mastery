package day5.models;

public class AdminUser extends User{
    private String adminLevel;

    public AdminUser(String ID, String userName, String password, String apiKey, String adminLevel) {
        super(ID, userName, password, apiKey);
        this.adminLevel = adminLevel;
    }
    @Override
    public boolean deleteMockRoute(){
        return true; // Admin users ARE given delete rights
    }

    @Override
    public String toString() {
        return "AdminUser{" +
                "adminLevel='" + adminLevel + "', "+ super.toString() +"}";
    }
}
