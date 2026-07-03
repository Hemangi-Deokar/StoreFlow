import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return;
        }

        CreateTables.createTables(con);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== STOREFLOW ==========");
           System.out.println("1. Add Product");
System.out.println("2. View Products");
System.out.println("3. Sell Product");
System.out.println("4. View Sales History");
System.out.println("5. Exit");

            System.out.print("Enter choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    ProductService.addProduct(con, sc);
                    break;

                case 2:
                    ProductService.viewProducts(con);
                    break;

                case 3:
                    ProductService.sellProduct(con, sc);
                    break;

                case 4:
    ProductService.viewSalesHistory(con);
    break;

case 5:
    System.out.println("Thank You for Using StoreFlow!");
    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}