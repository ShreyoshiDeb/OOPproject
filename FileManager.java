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

    // Save borrower records
    public static void saveBorrowers(
            ArrayList<Borrower> borrowers) throws IOException {

        new File("data").mkdirs();

        PrintWriter writer =
            new PrintWriter(new FileWriter("data/borrowers.txt"));

        for (Borrower b : borrowers) {
            writer.println(
                b.getBorrowerId() + "|" +
                b.getName() + "|" +
                b.getBookId()
            );
        }

        writer.close();
    }

    // Load borrower records
    public static ArrayList<Borrower> loadBorrowers()
            throws IOException {

        ArrayList<Borrower> borrowers = new ArrayList<>();
        File file = new File("data/borrowers.txt");

        if (!file.exists()) {
            return borrowers;
        }

        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split("\\|");

            Borrower b = new Borrower(
                Integer.parseInt(data[0]),
                data[1],
                Integer.parseInt(data[2])
            );

            borrowers.add(b);
        }

        reader.close();
        return borrowers;
    }

	public static ArrayList<Student> loadStudents() {
		// TODO Auto-generated method stub
		return null;
	}
}
