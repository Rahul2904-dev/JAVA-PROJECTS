package Task5.Library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    public void addBook(Book book) {
        books.add(book);
    }
    public void displayBooks(){
        if(books.isEmpty()){
            System.out.println("No books in the library");
            return;
        }
        for (Book book : books) {
            System.out.println("ID:  " + book.getBookId());
            System.out.println("Title:  " + book.getTitle());
            System.out.println("Author:  " + book.getAuthor());
            System.out.println();
        }

    }
    public void searchBookByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (title.equals(book.getTitle())) {
                //book details get printed
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }
    public void removeBook(int bookId){
        Book bookToRemove = null;

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                bookToRemove = book;
                break;

            }
        } if(bookToRemove != null){
            books.remove(bookToRemove);
            System.out.println("Book removed successfully");
        }
        else{
            System.out.println("Book not found");
        }


            }
        }



