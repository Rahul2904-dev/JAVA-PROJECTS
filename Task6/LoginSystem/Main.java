package Task6.LoginSystem;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        Map<String, String> credentials = new HashMap<>();
        //first string is a username the other is password
        credentials.put("Admin", "admin123");
        credentials.put("Shivam", "shivam@123");
        credentials.put("Riya", "riya456");

        System.out.println("enter username: ");
        String username = input.nextLine();

        System.out.println("Enter password: ");
        String password = input.nextLine();

        if(credentials.containsKey(username)){
       String storedPassword = credentials.get(username);
       if (storedPassword.equals(password)) {
           System.out.println("Login Successfull");
       } else {
           System.out.println("Incorrect Password");
       }
        }else {
            System.out.println("username not found");
        }
        input.close();
    }

}
