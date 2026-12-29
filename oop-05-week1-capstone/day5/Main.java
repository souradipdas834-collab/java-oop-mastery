package day5;

import day5.models.User;
import day5.models.AdminUser;
import day5.services.AuthServices;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<User> users = new ArrayList<>();
        users.add(new User("01","Souradip Das","1234@6789","User_normal"));
        users.add(new User("02","King ","1234","User_normal"));
        users.add(new AdminUser("03","Riju","17_11_2007","User_normal","SUPER_ADMIN"));
        System.out.println(User.getCounter());
        AuthServices auth = new AuthServices();
        for(int i=0 ; i < users.size() ; i++){
            auth.checkDeleteAccess(users.get(i));
        }
        System.out.println(auth.login(users,"Souradip Das","1234@6789"));
        System.out.println(auth.login(users,"Ruby Das","1234@6789"));

    }
}
