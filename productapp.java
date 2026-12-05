import java.sql.*;
import java.util.Scanner;

class ProductApp {

    // CHANGE "your_password" TO YOUR ACTUAL MYSQL PASSWORD
    private static final String URL  = "jdbc:mysql://localhost:3306/shop";
    private static final String USER = "root";
    private static final String PASS = "Sardar1171@";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Connected to database.");

            boolean running = true;
            while (running) {
                printMenu();
                String choice = sc.nextLine().trim();

                switch (choice) {
                    case "1" -> displayAll(conn);
                    case "2" -> addProduct(conn, sc);
                    case "3" -> updateProduct(conn, sc);
                    case "4" -> deleteProduct(conn, sc);
                    case "0" -> running = false;
                    default  -> System.out.println("Invalid choice.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        sc.close();
        System.out.println("Bye.");
    }

    private static void printMenu() {
        System.out.println("\n===== PRODUCT MENU =====");
        System.out.println("1. Display all records");
        System.out.println("2. Add a new record");
        System.out.println("3. Update an existing record");
        System.out.println("4. Delete an existing record");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void displayAll(Connection conn) throws SQLException {
        String sql = "SELECT id, name, price, count FROM products ORDER BY id";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.printf("%-5s %-20s %10s %8s%n", "ID", "NAME", "PRICE", "COUNT");
            System.out.println("-----------------------------------------------");
            boolean any = false;
            while (rs.next()) {
                any = true;
                System.out.printf("%-5d %-20s %10.2f %8d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price").doubleValue(),
                        rs.getInt("count"));
            }
            if (!any) System.out.println("(no records)");
        }
    }

    private static void addProduct(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Count: ");
        int count = Integer.parseInt(sc.nextLine().trim());

        String sql = "INSERT INTO products (name, price, count) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, count);
            int rows = ps.executeUpdate();
            System.out.println(rows + " row(s) inserted.");
        }
    }

    private static void updateProduct(Connection conn, Scanner sc) throws SQLException {
        System.out.print("ID of product to update: ");
        int id = Integer.parseInt(sc.nextLine().trim());

        System.out.print("New name: ");
        String name = sc.nextLine().trim();
        System.out.print("New price: ");
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("New count: ");
        int count = Integer.parseInt(sc.nextLine().trim());

        String sql = "UPDATE products SET name = ?, price = ?, count = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, count);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "Product updated."
                    : "No product with id " + id + ".");
        }
    }

    private static void deleteProduct(Connection conn, Scanner sc) throws SQLException {
        System.out.print("ID of product to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());

        String sql = "DELETE FROM products WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                    ? "Product deleted."
                    : "No product with id " + id + ".");
        }
    }
}
