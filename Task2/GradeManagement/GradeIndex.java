package Task2.GradeManagement;

import java.util.Scanner;

public class GradeIndex {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Student student1 = new Student();
        System.out.print("Enter Student Name: ");
        student1.name = input.nextLine();
        System.out.println("Enter marks of Math");
        student1.marks[0] = input.nextInt();
        System.out.println("Enter marks of Science");
        student1.marks[1] = input.nextInt();
        System.out.println("Enter marks of English");
        student1.marks[2] = input.nextInt();
        double average = ( student1.marks[0] + student1.marks[1] + student1.marks[2] ) / 3.0;
        System.out.println("Student Name: " + student1.name);

        System.out.println("Average marks: " + average);

        if( average >= 90) {
            System.out.println("Grade : A");
        } else if (average >= 75) {
            System.out.println("Grade : B");
        } else if (average >= 50) {
            System.out.println("Grade : C");
        } else {
            System.out.println("Grade : Fail");
        }
    }
}
