package day5.services;

import day5.models.User;

import java.util.List;

public class AuthServices {

    // return User Object
    public User login(List<User> users, String username, String password){
        for(int i=0 ; i < users.size() ; i++){
            if(username.equals(users.get(i).getUserName()) && users.get(i).checkPassword(password)){
                return users.get(i);
            }
        }
        return null;
    }
    public void checkDeleteAccess(User user){
        if(user.deleteMockRoute()){
            System.out.println("Access Granted: " + user.getUserName()+ " can delete System-wide Mock Route");
        }
        else{
            System.out.println("Access Denied: " + user.getUserName()+ " can only delete their own Mock Routes");

        }
    }
}
