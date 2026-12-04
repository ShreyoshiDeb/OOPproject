
import java.util.ArrayList;
import java.io.IOException;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Student> students;

    // Constructor
    public Library() {

        try {
            books = FileManager.loadBooks();
            students = FileManager.loadStudents();
        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
            books = new ArrayList<>();
            students = new ArrayList<>();
        }
    }

    // Add a new book
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        saveAll();

        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search for a book
    public void searchBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {
                book.displayBook();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Delete a book
    public void deleteBook(int id) {

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            if (book.getBookId() == id) {

                if (!book.isAvailable()) {
                    System.out.println("Cannot delete a borrowed book!");
                    return;
                }

                books.remove(i);
                saveAll();

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Register a student
    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        saveAll();

        System.out.println("Student registered successfully!");
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Borrow a book
    public void borrowBook(int bookId, int studentId) {

        Book selectedBook = null;
        boolean studentExists = false;

        // Find the book
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                selectedBook = book;
                break;
            }
        }

        // Check whether book exists
        if (selectedBook == null) {
            System.out.println("Book not found!");
            return;
        }

        // Find the student
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                studentExists = true;
                break;
            }
        }

        if (!studentExists) {
            System.out.println("Student not found!");
            return;
        }

        // Check book availability
        if (!selectedBook.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }

        selectedBook.setAvailable(false);
        selectedBook.setStudentId(studentId);

        saveAll();

        System.out.println("Book borrowed successfully!");
    }

    // Return a book
    public void returnBook(int bookId, int studentId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    System.out.println("This book is not borrowed!");
                    return;
                }

                if (book.getStudentId() != studentId) {
                    System.out.println("This book was not borrowed by this student!");
                    return;
                }

                book.setAvailable(true);
                book.setStudentId(0);

                saveAll();

                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Save all records
    public void saveAll() {

        try {
            FileManager.saveBooks(books);
            FileManager.saveStudents(students);

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }
}

