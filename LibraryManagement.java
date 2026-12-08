
import java.sql.*;
import java.util.*;

class Book {

    int id;
    String name;
    String author;
    String category;
    boolean available;

    Book(int id, String name, String author,
         String category, boolean available) {

        this.id = id;
        this.name = name;
        this.author = author;
        this.category = category;
        this.available = available;
    }

    void display() {
        System.out.println(id + " " + name + " " +
                           author + " " + category + " " +
                           available);
    }
}

public class LibraryManagement {

    static ArrayList<Book> bookList = new ArrayList<>();

    static HashSet<String> authors = new HashSet<>();

    static HashMap<Integer, Book> bookMap = new HashMap<>();

    // Database connection
    static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_db",
            "root",
            "admin@123"
        );
    }

    // Retrieve all books and update Collections
    static void loadBooks() throws SQLException {

        bookList.clear();
        authors.clear();
        bookMap.clear();

        String sql = "SELECT * FROM books";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Book b = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getBoolean("available")
                );

                bookList.add(b);
                authors.add(b.author);
                bookMap.put(b.id, b);
            }
        }
    }

    // Display all books
    static void displayBooks() {

        for (Book b : bookList) {
            b.display();
        }
    }

    // Display unique authors
    static void displayAuthors() {

        System.out.println("Unique Authors:");

        for (String author : authors) {
            System.out.println(author);
        }
    }

    // Search book using HashMap
    static void searchBook(int id) {

        Book b = bookMap.get(id);

        if (b != null) {
            b.display();
        } else {
            System.out.println("Book not found!");
        }
    }

    // Insert new book
    static void insertBook(String name, String author,
                           String category) throws SQLException {

        String sql = "INSERT INTO books(book_name, author, category, available) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setBoolean(4, true);

            ps.executeUpdate();

            System.out.println("Book inserted successfully!");
        }

        loadBooks();
    }

    // Update book availability
    static void updateAvailability(int id, boolean available)
            throws SQLException {

        String sql = "UPDATE books SET available = ? WHERE book_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Availability updated!");
                loadBooks();
            } else {
                System.out.println("Book not found!");
            }
        }
    }

    // Delete book
    static void deleteBook(int id) throws SQLException {

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book deleted!");
                loadBooks();
            } else {
                System.out.println("Book not found!");
            }
        }
    }

    // Display books by author
    static void searchByAuthor(String author) {

        boolean found = false;

        for (Book b : bookList) {

            if (b.author.equalsIgnoreCase(author)) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this author!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            loadBooks();

            System.out.println("All Books:");
            displayBooks();

            displayAuthors();

            System.out.print("\nEnter book ID to search: ");
            int id = sc.nextInt();

            searchBook(id);

            sc.nextLine();

            System.out.print("\nEnter author name to search: ");
            String author = sc.nextLine();

            searchByAuthor(author);

            // Insert a new book
            System.out.print("\nEnter new book name: ");
            String name = sc.nextLine();

            System.out.print("Enter author name: ");
            String newAuthor = sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            insertBook(name, newAuthor, category);

            // Update availability
            System.out.print("\nEnter book ID to update: ");
            int updateId = sc.nextInt();

            System.out.print("Enter availability (true/false): ");
            boolean available = sc.nextBoolean();

            updateAvailability(updateId, available);

            // Delete book
            System.out.print("\nEnter book ID to delete: ");
            int deleteId = sc.nextInt();

            deleteBook(deleteId);

            // Display refreshed collections
            System.out.println("\nFinal Book List:");
            displayBooks();

            System.out.println("\nFinal Author List:");
            displayAuthors();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
