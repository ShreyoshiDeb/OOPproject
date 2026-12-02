public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean available;
    private int studentId;

    // Constructor for a new book
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
        this.studentId = 0;
    }

    // Constructor for loading saved book records
    public Book(int bookId, String title, String author,
                boolean available, int studentId) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = available;
        this.studentId = studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (available) {
            System.out.println("Status: Available");
        } 
        else {
            System.out.println("Status: Borrowed");
            System.out.println("Borrowed by Student ID: " + studentId);
        }

        System.out.println("---------------------------");
    }
}


