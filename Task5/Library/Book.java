package Task5.Library;

public class Book {
    private String title;
    private String author;
    private int bookId;


    public Book( int bookId, String title, String author) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getBookId() {
        return bookId;
    }
}
