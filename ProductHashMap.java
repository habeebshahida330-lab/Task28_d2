
import java.sql.*;
import java.util.*;

class Product {

    int id;
    String name;
    String category;
    double price;
    int quantity;

    Product(int id, String name, String category,
            double price, int quantity) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println(id + " " + name + " " +
                           category + " " + price + " " + quantity);
    }
}

public class ProductHashMap {

    static HashMap<Integer, Product> products = new HashMap<>();

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/product_db",
            "root",
            "admin@123"
        );
    }

    // Load products into HashMap
    static void loadProducts() throws SQLException {

        products.clear();

        String sql = "SELECT * FROM products";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );

                products.put(p.id, p);
            }
        }
    }

    // Display all products
    static void displayProducts() {

        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            entry.getValue().display();
        }
    }

    // Search using product ID
    static void searchProduct(int id) {

        Product p = products.get(id);

        if (p != null) {
            p.display();
        } else {
            System.out.println("Product not found!");
        }
    }

    // Find low stock products
    static void lowStock() {

        System.out.println("Low Stock Products:");

        for (Product p : products.values()) {
            if (p.quantity < 10) {
                p.display();
            }
        }
    }

    // Update quantity in database and HashMap
    static void updateQuantity(int id, int quantity)
            throws SQLException {

        String sql = "UPDATE products SET quantity = ? WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Quantity updated!");

                // Refresh HashMap from database
                loadProducts();
            } else {
                System.out.println("Product not found!");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            loadProducts();

            System.out.println("All Products:");
            displayProducts();

            System.out.print("\nEnter product ID to search: ");
            int id = sc.nextInt();

            searchProduct(id);

            lowStock();

            System.out.print("\nEnter product ID to update: ");
            int updateId = sc.nextInt();

            System.out.print("Enter new quantity: ");
            int quantity = sc.nextInt();

            updateQuantity(updateId, quantity);

            System.out.println("\nUpdated Product List:");
            displayProducts();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
