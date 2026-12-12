import java.io.*;
import java.util.ArrayList;

public class FileManager {

    // Save book records
    public static void saveBooks(ArrayList<Book> books)
            throws IOException {

        new File("data").mkdirs();

        PrintWriter writer =
            new PrintWriter(new FileWriter("data/books.txt"));

        for (Book book : books) {
            writer.println(
                book.getBookId() + "|" +
                book.getTitle() + "|" +
                book.getAuthor() + "|" +
                book.isAvailable() + "|" +
                book.getStudentId()
            );
        }

        writer.close();
    }

    // Load book records
    public static ArrayList<Book> loadBooks()
            throws IOException {

        ArrayList<Book> books = new ArrayList<>();
        File file = new File("data/books.txt");

        if (!file.exists()) {
            return books;
        }

        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split("\\|");

            Book book = new Book(
                Integer.parseInt(data[0]),
                data[1],
                data[2],
                Boolean.parseBoolean(data[3]),
                Integer.parseInt(data[4])
            );

            books.add(book);
        }

        reader.close();
        return books;
    }

        // Save student records
    public static void saveStudents(ArrayList<Student> students)
            throws IOException {

        new File("data").mkdirs();

        try (PrintWriter writer =
                 new PrintWriter(new FileWriter("data/students.txt"))) {
            for (Student s : students) {
                writer.println(s.getStudentId() + "|" +
                               s.getName() + "|" +
                               s.getPhoneNumber());
            }
        }
    }

    // Load student records
    public static ArrayList<Student> loadStudents() throws IOException {

        ArrayList<Student> students = new ArrayList<>();
        File file = new File("data/students.txt");

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);
                students.add(new Student(
                    Integer.parseInt(data[0]), data[1], data[2]));
            }
        }
        return students;
    }
}
