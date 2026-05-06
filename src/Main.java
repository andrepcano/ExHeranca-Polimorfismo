import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        List<Product> products = new ArrayList<>();

        System.out.println("Enter the number of products: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter the product #" + i + ": ");
            System.out.println("Common, used or imported (c/u/i): ");
            String product = sc.next();
            if (product.equals("c")) {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                Product p1 = new Product(name, price);
                products.add(p1);
            }
            else if (product.equals("u")) {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                System.out.print("Manufacture Date (DD/MM/YYYY): ");
                LocalDate date = LocalDate.parse(sc.next(), fmt1);
                Product p2 = new UsedProduct(name, price, date);
                products.add(p2);
            }
            else if (product.equals("i")) {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                System.out.print("Customs Fee: ");
                double customsFee = sc.nextDouble();
                Product p3 = new ImportedProduct(name, price, customsFee);
                products.add(p3);
            }
        }

        System.out.println("\nPRICE TAGS:");
        for (Product p : products) {
            System.out.println(p.priceTag());
        }


        sc.close();
    }
}