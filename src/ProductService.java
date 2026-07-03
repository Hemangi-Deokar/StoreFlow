import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ProductService {

    // ================= ADD PRODUCT =================

    public static void addProduct(Connection con, Scanner sc) {

        try {

            System.out.println("\n========== ADD PRODUCT ==========");

            System.out.print("Enter Product Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Quantity : ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Price : ");
            double price = Double.parseDouble(sc.nextLine());

            String sql = "INSERT INTO products (name, quantity, price) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, quantity);
            ps.setDouble(3, price);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\nProduct Added Successfully!");
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= VIEW PRODUCTS =================

    public static void viewProducts(Connection con) {

        try {

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== PRODUCT LIST ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("--------------------------------");
                System.out.println("Product ID : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Quantity   : " + rs.getInt("quantity"));
                System.out.println("Price      : Rs. " + rs.getDouble("price"));

                if (rs.getInt("quantity") < 5) {

                    System.out.println("LOW STOCK ALERT!");
                }
            }

            if (!found) {

                System.out.println("No Products Available!");
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= SELL PRODUCT =================

    public static void sellProduct(Connection con, Scanner sc) {

        try {

            System.out.println("\n========== SELL PRODUCT ==========");

            System.out.print("Enter Product Name : ");
            String productName = sc.nextLine();

            System.out.print("Enter Quantity to Sell : ");
            int sellQty = Integer.parseInt(sc.nextLine());

            // ================= CHECK PRODUCT =================

            String sql1 = "SELECT * FROM products WHERE name = ?";

            PreparedStatement ps1 = con.prepareStatement(sql1);

            ps1.setString(1, productName);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {

                System.out.println("Product Not Found!");
                return;
            }

            int currentQty = rs.getInt("quantity");
            double price = rs.getDouble("price");

            if (sellQty > currentQty) {

                System.out.println("Insufficient Stock!");
                return;
            }

            // ================= UPDATE STOCK =================

            String sql2 = "UPDATE products SET quantity = quantity - ? WHERE name = ?";

            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps2.setInt(1, sellQty);
            ps2.setString(2, productName);

            ps2.executeUpdate();

            // ================= BILL CALCULATION =================

            double totalBill = sellQty * price;

            // ================= SAVE SALE =================

            String sql3 = "INSERT INTO sales (product_name, quantity, total_bill) VALUES (?, ?, ?)";

            PreparedStatement ps3 = con.prepareStatement(sql3);

            ps3.setString(1, productName);
            ps3.setInt(2, sellQty);
            ps3.setDouble(3, totalBill);

            ps3.executeUpdate();

            System.out.println("\n========== BILL ==========");
            System.out.println("Product : " + productName);
            System.out.println("Quantity: " + sellQty);
            System.out.println("Total   : Rs. " + totalBill);
            System.out.println("==========================");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }
    // ================= VIEW SALES HISTORY =================

public static void viewSalesHistory(Connection con) {

    try {

        String sql = "SELECT * FROM sales ORDER BY sale_date DESC";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========== SALES HISTORY ==========");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("--------------------------------");
            System.out.println("Sale ID      : " + rs.getInt("sale_id"));
            System.out.println("Product Name : " + rs.getString("product_name"));
            System.out.println("Quantity     : " + rs.getInt("quantity"));
            System.out.println("Total Bill   : Rs. " + rs.getDouble("total_bill"));
            System.out.println("Sale Date    : " + rs.getTimestamp("sale_date"));
        }

        if (!found) {

            System.out.println("No Sales Found!");
        }

    } catch (Exception e) {

        System.out.println("Error : " + e.getMessage());
    }
}
}