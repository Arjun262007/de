import java.io.*;
import java.util.*;

class Product {
    int productId;
    String productName;
    String category;
    int openingStock;
    int unitsSold;
    int unitsReturned;
    int supplierLeadTime;
    double unitCost;
    double sellingPrice;

    Product(int productId, String productName, String category,
            int openingStock, int unitsSold, int unitsReturned,
            int supplierLeadTime, double unitCost, double sellingPrice) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.openingStock = openingStock;
        this.unitsSold = unitsSold;
        this.unitsReturned = unitsReturned;
        this.supplierLeadTime = supplierLeadTime;
        this.unitCost = unitCost;
        this.sellingPrice = sellingPrice;
    }

    int currentStock() {
        return openingStock - unitsSold + unitsReturned;
    }

    double profit() {
        return (sellingPrice - unitCost) * unitsSold;
    }

    double inventoryTurnover() {
        return (double) unitsSold / openingStock;
    }

    boolean reorderNeeded() {
        return currentStock() < 20 || supplierLeadTime > 7;
    }

    double predictedDemand() {
        return (unitsSold + (unitsSold - 5) + (unitsSold + 3)) / 3.0;
    }
}

public class RetailInventory {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 100, 70, 5, 6, 45000, 60000));
        products.add(new Product(102, "Mouse", "Electronics", 200, 180, 8, 4, 300, 600));
        products.add(new Product(103, "Chair", "Furniture", 80, 65, 2, 9, 1800, 3000));
        products.add(new Product(104, "Table", "Furniture", 50, 20, 1, 8, 3500, 5500));
        products.add(new Product(105, "Notebook", "Stationery", 300, 220, 10, 3, 20, 40));

        System.out.println("========== SMART RETAIL INVENTORY ==========\n");

        Product highestProfit = products.get(0);

        HashMap<String, Double> categoryProfit = new HashMap<>();

        for (Product p : products) {

            System.out.println("---------------------------------------");
            System.out.println("Product ID      : " + p.productId);
            System.out.println("Product Name    : " + p.productName);
            System.out.println("Category        : " + p.category);
            System.out.println("Current Stock   : " + p.currentStock());
            System.out.println("Profit          : " + p.profit());
            System.out.printf("Turnover Ratio  : %.2f\n", p.inventoryTurnover());
            System.out.println("Next Month Demand : " + (int)p.predictedDemand());

            if (p.reorderNeeded())
                System.out.println("Reorder Required : YES");
            else
                System.out.println("Reorder Required : NO");

            if (p.profit() > highestProfit.profit())
                highestProfit = p;

            categoryProfit.put(
                    p.category,
                    categoryProfit.getOrDefault(p.category, 0.0) + p.profit()
            );
        }

        System.out.println("\nHighest Profit Product");
        System.out.println(highestProfit.productName + " -> " + highestProfit.profit());

        System.out.println("\nCategory Wise Profit");

        for (String key : categoryProfit.keySet()) {
            System.out.println(key + " : " + categoryProfit.get(key));
        }

        Collections.sort(products, new Comparator<Product>() {
            public int compare(Product a, Product b) {
                return Double.compare(b.profit(), a.profit());
            }
        });

        System.out.println("\nProducts Sorted by Profit");

        for (Product p : products) {
            System.out.println(p.productName + " -> " + p.profit());
        }

        try {

            FileWriter fw = new FileWriter("inventory_report.csv");

            fw.write("ID,Name,Category,Profit\n");

            for (Product p : products) {
                fw.write(p.productId + "," +
                        p.productName + "," +
                        p.category + "," +
                        p.profit() + "\n");
            }

            fw.close();

            System.out.println("\nCSV File Created Successfully.");

        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("\nTop Five Profitable Products");

        try {

            BufferedReader br = new BufferedReader(new FileReader("inventory_report.csv"));

            String line;

            br.readLine();

            int count = 0;

            while ((line = br.readLine()) != null && count < 5) {
                System.out.println(line);
                count++;
            }

            br.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("\nProgram Executed Successfully.");
    }
}
