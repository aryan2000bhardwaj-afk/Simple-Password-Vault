package Add_Password;
import java.util.Scanner;
import Data.UserChecker;
import Data.UsersStorage;
import Encyption.EncyptDecypt;


public class AddPasswordClass {
    UsersStorage usersStorage = new UsersStorage();
    EncyptDecypt encyptDecypt = new EncyptDecypt();
    UserChecker userChecker = new UserChecker();

    Scanner sc = new Scanner(System.in);
    int numberOfPasswords = 0;


    public void addPasswordMethod() throws Exception {
        System.out.print("Enter New User = ");
        String userName = sc.nextLine();
        System.out.print("Enter New Password = ");
        String newPassword = sc.nextLine();
        String encryptedPassword = encyptDecypt.encryptPassword(newPassword);

        if (!newPassword.matches(".*[^a-zA-Z0-9].*")) {
            System.out.println("Entered Password is weak\n Please Enter New Password\nUsing [A-Z] and [0-9] and also [Symbol]");
            return;
        }else if(userChecker.userExists(userName)){
            System.out.println("----------------------------");
            System.out.println("|| User Already Exists ..... ||");
            System.out.println("----------------------------");
            return;
        }
         else {
                usersStorage.addUser(userName,encryptedPassword);
                usersStorage.addPass(userName,encryptedPassword);
                System.out.println("SuccessFully Password Stored !!");
                return;
        }
    }
}
