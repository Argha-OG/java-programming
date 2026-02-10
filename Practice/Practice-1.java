/**
 * Practice 1: Book Shop Summary
 * This program calculates book totals and displays a formatted summary.
 */
public class BookShop {

    public static void main(String[] args) {
        // --- 1. Variables Definition ---
        int totalWidth = 73;
        // Book 1
        String book1Name = "Programming Fundamentals";
        double book1Price = 78.60;
        int book1Stock = 2;
        double book1Total = book1Price * book1Stock;

        // Book 2
        String book2Name = "Operating System";
        double book2Price = 65.00;
        int book2Stock = 1;
        double book2Total = book2Price * book2Stock;

        // Book 3
        String book3Name = "System Analysis";
        double book3Price = 101.50;
        int book3Stock = 8;
        double book3Total = book3Price * book3Stock;

        // Grand Total Calculation
        double grandTotal = book1Total + book2Total + book3Total;

        // --- 2. Display Output ---
        System.out.println("*************************************************************************");
        System.out.println(centerString(totalWidth, "My Book Shop"));
        System.out.println("*************************************************************************");
        System.out.println("Summary");
        System.out.println("****************");

        // Table Header
        // Using \t for tabs to align columns
        System.out.println("Book Name\t\tPrice\t\tStock\t\tTotal Price");
        
        // Book 1 Row
        // %.2f is used to show exactly 2 decimal places for the price
        System.out.printf("%-30s\t%.2f\t\t%d\t\tRM%.2f\n", book1Name, book1Price, book1Stock, book1Total);
        
        // Book 2 Row
        System.out.printf("%-30s\t%.2f\t\t%d\t\tRM%.2f\n", book2Name, book2Price, book2Stock, book2Total);
        
        // Book 3 Row
        System.out.printf("%-30s\t%.2f\t\t%d\t\tRM%.2f\n", book3Name, book3Price, book3Stock, book3Total);

        // Final Grand Total
        System.out.printf("Total cost for all books in stock: RM%.2f\n", grandTotal);
        System.out.println("*************************************************************************");
    }
    public static String centerString(int width, String text) {
        int padding = (width - text.length()) / 2;
        if (padding <= 0) return text;
        
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            builder.append(" ");
        }
        builder.append(text);
        return builder.toString();
    }
}