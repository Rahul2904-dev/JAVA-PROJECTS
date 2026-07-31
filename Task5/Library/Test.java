package Task5.Library;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("BOOK INDEX");
            System.out.println("1. ADD BOOK");
            System.out.println("2. DISPLAY BOOK");
            System.out.println("3. SEARCH BOOK");
            System.out.println("4. REMOVE BOOK");
            System.out.println("5. EXIT");

            System.out.println("Enter your choice");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter the bookId");
                    int id  = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter the book title");
                    String title = input.nextLine();

                    System.out.println("Enter your book author");
                    String author = input.nextLine();
                    Book book = new Book( id , title, author);
                    library.addBook(book);

                    System.out.println("Book added successfully");

                    break;
                case 2:
                    library.displayBooks();


                    break;
                case 3:
                    input.nextLine();
                    System.out.println("Enter the title of the book to search");
                    String searchTitle = input.nextLine();

                    library.searchBookByTitle(searchTitle);
                    break;
                case 4:
                    System.out.println("Enter the bookId to remove: ");
                    int removeId = input.nextInt();

                    library.removeBook(removeId);
                    break;
                case 5:
                    System.out.println("Exiting....");
                    break;

                default:
                    System.out.println("Invalid choice");

            }
        } while(choice != 5);


    }
}
