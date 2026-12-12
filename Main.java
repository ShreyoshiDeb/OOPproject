import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Main {

    static Library library = new Library();
    static JTextArea output;

    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame();

        frame.setSize(700, 650);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Library Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel title = new JLabel(
            "LIBRARY MANAGEMENT SYSTEM", JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(title, BorderLayout.NORTH);

        // Button Panel
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        String[] names = {
            "Add Book", "Display All Books",
            "Search Book", "Delete Book",
            "Register Student", "Display All Students",
            "Borrow Book", "Return Book",
            "Save Records", "Exit"
        };

        for (String name : names) {

            JButton button = new JButton(name);
            panel.add(button);

            button.addActionListener(e -> {

                switch (name) {

                    case "Add Book":
                        addBook();
                        break;

                    case "Display All Books":
                        runAction(() -> library.displayBooks());
                        break;

                    case "Search Book":
                        searchBook();
                        break;

                    case "Delete Book":
                        deleteBook();
                        break;

                    case "Register Student":
                        addStudent();
                        break;

                    case "Display All Students":
                        runAction(() -> library.displayStudents());
                        break;

                    case "Borrow Book":
                        borrowBook();
                        break;

                    case "Return Book":
                        returnBook();
                        break;

                    case "Save Records":
                        library.saveAll();
                        output.setText("Records saved successfully!");
                        break;

                    case "Exit":
                        library.saveAll();
                        frame.dispose();
                        break;
                }
            });
        }

        frame.add(panel, BorderLayout.CENTER);

        // Output Area
        output = new JTextArea(12, 50);
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(
            BorderFactory.createTitledBorder("System Output")
        );

        frame.add(scroll, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Display Library method output in GUI
    static void runAction(Runnable action) {

        ByteArrayOutputStream result = new ByteArrayOutputStream();
        PrintStream old = System.out;

        try {
            System.setOut(new PrintStream(result));
            action.run();
        } finally {
            System.setOut(old);
        }

        output.setText(result.toString());
    }

    // Add Book
    static void addBook() {
        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Book ID:")
            );

            String title = JOptionPane.showInputDialog("Enter Book Title:");
            String author = JOptionPane.showInputDialog("Enter Author Name:");

            if (title == null || author == null) return;

            runAction(() ->
                library.addBook(new Book(id, title, author))
            );

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }

    // Search Book
    static void searchBook() {
        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Book ID:")
            );

            runAction(() -> library.searchBook(id));

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }

    // Delete Book
    static void deleteBook() {
        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Book ID:")
            );

            runAction(() -> library.deleteBook(id));

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }

    // Register Student
    static void addStudent() {
        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Student ID:")
            );

            String name = JOptionPane.showInputDialog("Enter Student Name:");
            String phone = JOptionPane.showInputDialog("Enter Phone Number:");

            if (name == null || phone == null) return;

            runAction(() ->
                library.addStudent(new Student(id, name, phone))
            );

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }

    // Borrow Book
    static void borrowBook() {
        try {
            int bookId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Book ID:")
            );

            int studentId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Student ID:")
            );

            runAction(() ->
                library.borrowBook(bookId, studentId)
            );

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }

    // Return Book
    static void returnBook() {
        try {
            int bookId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Book ID:")
            );

            int studentId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Student ID:")
            );

            runAction(() ->
                library.returnBook(bookId, studentId)
            );

        } catch (Exception e) {
            output.setText("Invalid input!");
        }
    }
}
