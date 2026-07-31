package Task3;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 1000;
        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            switch(choice) {
                case 1 :
                    System.out.println("Your Balance is : " + balance);
                    break;
                case 2 :
                    System.out.println("Enter the amount to deposit : " );
                    double deposit = input.nextDouble();
                    balance += deposit;
                    break;
                case 3 :
                    System.out.println("Enter the amount to withdraw : ");
                    double withdraw = input.nextDouble();
                    if(withdraw <= balance ){
                    balance -= withdraw;
                } else {
                    System.out.println("Insufficient Balance");
                }
                    break;
                case 4 :
                    System.out.println("Thankyou for using our Task3.ATM");
                    return;
            }

        }

    }
}
