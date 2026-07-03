import java.sql.Connection;
import java.sql.Statement;

public class CreateTables {

    public static void createTables(Connection con) {

        try {

            Statement stmt = con.createStatement();

            // ================= PRODUCTS TABLE =================

            String productsTable = "CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT UNIQUE, " +
                    "quantity INTEGER, " +
                    "price REAL" +
                    ")";

            // ================= SALES TABLE =================

            String salesTable = "CREATE TABLE IF NOT EXISTS sales (" +
                    "sale_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "product_name TEXT, " +
                    "quantity INTEGER, " +
                    "total_bill REAL, " +
                    "sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";

            stmt.execute(productsTable);
            stmt.execute(salesTable);

            // ================= DEFAULT PRODUCTS =================

            stmt.execute(
                    "INSERT OR IGNORE INTO products (id, name, quantity, price) VALUES " +

                            "(1, 'Rice', 50, 60)," +
                            "(2, 'Sugar', 40, 45)," +
                            "(3, 'Milk', 25, 30)," +
                            "(4, 'Soap', 15, 25)," +
                            "(5, 'Oil', 20, 140)," +
                            "(6, 'Tea Powder', 18, 120)," +
                            "(7, 'Biscuits', 35, 20)," +
                            "(8, 'Shampoo', 12, 110)," +
                            "(9, 'Toothpaste', 10, 95)," +
                            "(10, 'Salt', 45, 25)"
            );

            System.out.println("Tables Ready Successfully!");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }
}