package com.ecommerce.util;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.Order;
import com.ecommerce.model.Product;

import java.util.List;

public class UIUtil {

    // ANSI Colors
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";

    public static final String BOLD = "\u001B[1m";

    // Icons
    public static final String CHECK = "✓";
    public static final String CROSS = "✗";
    public static final String WARN = "⚠";
    public static final String CART = "🛒";
    public static final String PACKAGE = "📦";
    public static final String TRUCK = "🚚";
    public static final String STAR = "★";

    public static void printHeader(String title) {
        // Prints a formatted header with the given title
        System.out.println("\n" + BLACK + BOLD + "==================================================" + RESET);
        int spaces = (50 - title.length()) / 2;
        if (spaces > 0) {
            System.out.printf(BLACK + BOLD + "%" + (spaces + title.length()) + "s%n" + RESET, title);
        } else {
            System.out.println(BLACK + BOLD + title + RESET);
        }
        System.out.println(BLACK + BOLD + "==================================================" + RESET);
    }

    public static void printSectionDivider() {
        // Prints a section divider line
        System.out.println(BLACK + "--------------------------------------------------" + RESET);
    }

    public static void header(String title) {
        // Prints a boxed menu header
        System.out.println(BLACK + "\n╔══════════════════════════════╗");
        int paddingLength = (30 - title.length()) / 2;
        String padding = padSpaces(paddingLength);
        String text = padding + title;
        System.out.println("║" + BOLD + text + padSpaces(30 - text.length()) + RESET + BLACK + "║");
        System.out.println("╠══════════════════════════════╣");
    }

    public static void option(String text) {
        // Prints a menu option line
        System.out.println(BLACK + "║  " + text + padSpaces(28 - text.length()) + "║");
    }

    public static void footer() {
        // Prints a boxed menu footer
        System.out.println("╚══════════════════════════════╝" + RESET);
    }

    public static void separator() {
        // Prints a separator line for boxed menus
        System.out.println(BLACK + "╠═══════════════════════════════╣");
    }

    public static void emptyLine() {
        // Prints an empty line inside a boxed menu
        System.out.println(BLACK + "║                                        ║");
    }

    public static boolean confirmAction(java.util.Scanner scanner, String message) {
        // Prompts the user for a yes/no confirmation inside a box
        System.out.println(BLACK + "\n╔═══════════════════════════════╗");
        String title = "CONFIRM ACTION";
        int paddingLength = (28 - title.length()) / 2;
        System.out.println("║" + BOLD + padSpaces(paddingLength) + title + padSpaces(30 - paddingLength - title.length()) + RESET + BLACK + " ║");
        System.out.println("╠═══════════════════════════════╣");
        System.out.println("║ " + YELLOW + WARN + " " + message + padSpaces(28 - 3 - message.length()) + BLACK + "  ║");
        System.out.println("║                               ║");
        System.out.println("║  [1] Yes                      ║");
        System.out.println("║  [2] No                       ║");
        System.out.println("╚═══════════════════════════════╝" + RESET);
        System.out.print("Enter choice: ");
        String input = scanner.nextLine().trim();
        return input.equals("1");
    }

    public static void pause(java.util.Scanner scanner) {
        // Pauses the console and waits for enter
        System.out.print(BLACK + "\nPress Enter to continue..." + RESET);
        scanner.nextLine();
    }

    public static void success(String message) {
        // Prints a success message
        printSuccess(message);
    }

    public static void error(String message) {
        // Prints an error message
        printError(message);
    }

    public static void warning(String message) {
        // Prints a warning message
        printWarning(message);
    }

    public static void info(String message) {
        // Prints an info message
        printAction(message);
    }


    private static String getBorder(int length) {
        // Generates a top or bottom border string of given length
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append("═");
        }
        return sb.toString();
    }

    private static void printBoxedMessage(String color, String icon, String message) {
        // Prints a message inside a formatted box with an icon
        String content = icon + " " + message;
        int length = content.length() + 2;
        String border = getBorder(length);
        System.out.println(color + "╔" + border + "╗");
        System.out.println("║ " + content + " ║");
        System.out.println("╚" + border + "╝" + RESET);
    }

    public static void printSuccess(String message) {
        // Prints a success message
        printBoxedMessage(GREEN, CHECK, message);
    }

    public static void printError(String message) {
        // Prints an error message
        printBoxedMessage(RED, CROSS, message);
    }

    public static void printWarning(String message) {
        // Prints a warning message
        printBoxedMessage(YELLOW, WARN, message);
    }
    
    public static void printAction(String message) {
        // Prints an action info message
        printBoxedMessage(BLUE, "ℹ", message);
    }

    public static void showLoading(String message) {
        // Shows a simulated loading animation with dots
        System.out.print(GREEN + message + RESET);
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(300);
                System.out.print(GREEN + "." + RESET);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
    
    private static String padSpaces(int length) {
        // Returns a string of spaces of the given length
        if (length <= 0) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) sb.append(" ");
        return sb.toString();
    }

    public static void showOrderAnimation() {
        // Shows an animated order processing sequence
        System.out.println();
        System.out.println(BLACK + "┌──────────────────────────────────────────────┐" + RESET);
        System.out.println(BLACK + "│              ORDER PROCESSING                │" + RESET);
        System.out.println(BLACK + "├──────────────────────────────────────────────┤" + RESET);
        
        String[] steps = {
            "Order Placed",
            "Payment Confirmed",
            "Order Packed",
            "Order Shipped",
            "Out for Delivery",
            "Order Delivered"
        };
        
        for (String step : steps) {
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            int padding = 46 - 3 - step.length();
            System.out.println(BLACK + "│ " + GREEN + CHECK + " " + BLACK + step + padSpaces(padding) + BLACK + "│" + RESET);
        }
        System.out.println(BLACK + "└──────────────────────────────────────────────┘" + RESET);
        System.out.println();
    }

    public static void printProductTable(List<Product> products) {
        // Prints a formatted table of products
        if (products == null || products.isEmpty()) {
            printWarning("No products available.");
            return;
        }

        System.out.println(BLACK + "--------------------------------------------------------------------------------------------" + RESET);
        System.out.printf(BLACK + BOLD + "%-5s | %-20s | %-15s | %-15s | %-10s | %-10s%n" + RESET, "ID", "Name", "Category", "Brand", "Price", "Stock");
        System.out.println(BLACK + "--------------------------------------------------------------------------------------------" + RESET);

        for (Product p : products) {
            String stockColor = p.getQuantity() > 10 ? GREEN : (p.getQuantity() > 0 ? YELLOW : RED);
            System.out.printf("%-5d | %-20s | %-15s | %-15s | $%-9.2f | " + stockColor + "%-10d" + RESET + "%n",
                    p.getProductId(), 
                    truncate(p.getProductName(), 20), 
                    truncate(p.getCategory(), 15), 
                    truncate(p.getBrand(), 15), 
                    p.getPrice(), 
                    p.getQuantity());
        }
        System.out.println(BLACK + "--------------------------------------------------------------------------------------------" + RESET);
    }

    public static void printCartTable(List<CartItem> cartItems, double totalAmount) {
        // Prints a formatted table of cart items and total amount
        if (cartItems == null || cartItems.isEmpty()) {
            printWarning("Cart is empty.");
            return;
        }

        System.out.println(BLACK + "---------------------------------------------------------------------------" + RESET);
        System.out.printf(BLACK + BOLD + "%-5s | %-20s | %-10s | %-8s | %-12s%n" + RESET, "ID", "Name", "Price", "Qty", "Total");
        System.out.println(BLACK + "---------------------------------------------------------------------------" + RESET);

        for (CartItem item : cartItems) {
            System.out.printf("%-5d | %-20s | $%-9.2f | %-8d | $%-11.2f%n",
                    item.getProductId(),
                    truncate(item.getProductName(), 20),
                    item.getPrice(),
                    item.getQuantity(),
                    item.getTotalPrice());
        }
        System.out.println(BLACK + "---------------------------------------------------------------------------" + RESET);
        System.out.printf(GREEN + BOLD + "%52s: $%.2f%n" + RESET, "Total Amount", totalAmount);
        System.out.println(BLACK + "---------------------------------------------------------------------------" + RESET);
    }

    // Tracking logic removed
    
    public static void printReceipt(Order order, String customerName, String customerAddress) {
        // Prints a detailed receipt for a given order
        System.out.println();
        System.out.println(BLACK + "╔══════════════════════════════════════════════╗" + RESET);
        System.out.println(BLACK + "║              " + "🧾" + " ORDER RECEIPT                ║" + RESET);
        System.out.println(BLACK + "╠══════════════════════════════════════════════╣" + RESET);
        
        System.out.println(BLACK + "║ " + BLACK + String.format("%-11s: %-30s", "Order ID", order.getOrderId()) + BLACK + "  ║" + RESET);
        System.out.println(BLACK + "║ " + BLACK + String.format("%-11s: %-30s", "Customer", truncate(customerName, 30)) + BLACK + "  ║" + RESET);
        
        String statusStr = (order.getOrderStatus().toString().equals("DELIVERED") ? GREEN + CHECK : YELLOW + WARN) + " " + BLACK + order.getOrderStatus();
        int statusLen = 2 + order.getOrderStatus().toString().length();
        System.out.println(BLACK + "║ " + BLACK + String.format("%-11s: ", "Status") + statusStr + padSpaces(30 - statusLen) + BLACK + "  ║" + RESET);
        
        System.out.println(BLACK + "╠══════════════════════════════════════════════╣" + RESET);
        String header = String.format("%-16s %-6s %-10s %-9s", "Product", "Qty", "Price", "Total");
        System.out.println(BLACK + "║ " + BLACK + header + padSpaces(44 - header.length()) + BLACK + " ║" + RESET);
        
        for (CartItem item : order.getCartItems()) {
            String line = String.format("%-16s %-6d ₹%-9.2f ₹%.2f", 
                    truncate(item.getProductName(), 16), item.getQuantity(), item.getPrice(), item.getTotalPrice());
            System.out.println(BLACK + "║ " + BLACK + line + padSpaces(44 - line.length()) + BLACK + " ║" + RESET);
        }
        
        System.out.println(BLACK + "╠══════════════════════════════════════════════╣" + RESET);
        String totalLine = String.format("%-30s ₹%.2f", "TOTAL", order.getTotalAmount());
        System.out.println(BLACK + "║ " + BLACK + totalLine + padSpaces(44 - totalLine.length()) + BLACK + " ║" + RESET);
        
        String payment = GREEN + CHECK + " PAID";
        System.out.println(BLACK + "║ " + BLACK + String.format("%-14s: ", "Payment") + payment + padSpaces(44 - 16 - 6) + BLACK + " ║" + RESET);
        
        String delivery = (order.getOrderStatus().toString().equals("DELIVERED") ? GREEN + CHECK : YELLOW + WARN) + " " + BLACK + order.getOrderStatus();
        System.out.println(BLACK + "║ " + BLACK + String.format("%-14s: ", "Delivery") + delivery + padSpaces(44 - 16 - statusLen) + BLACK + " ║" + RESET);
        
        System.out.println(BLACK + "╚══════════════════════════════════════════════╝" + RESET);
    }
    
    public static void printOrdersTable(List<Order> orders) {
        // Prints a formatted table of orders
        if (orders == null || orders.isEmpty()) {
            printWarning("No orders found.");
            return;
        }

        System.out.println(BLACK + "-------------------------------------------------------------------------------------" + RESET);
        System.out.printf(BLACK + BOLD + "%-12s | %-10s | %-15s | %-20s | %-15s%n" + RESET, "Order ID", "Customer ID", "Total Amount", "Date", "Status");
        System.out.println(BLACK + "-------------------------------------------------------------------------------------" + RESET);

        for (Order o : orders) {
            String date = o.getOrderDate().toString().substring(0, 19).replace("T", " ");
            String statusStr = o.getOrderStatus().toString();
            String statusColor = getStatusColor(statusStr);
            
            System.out.printf("%-12s | %-11d | $%-14.2f | %-20s | " + statusColor + "%-15s" + RESET + "%n",
                    o.getOrderId(),
                    o.getCustomerId(),
                    o.getTotalAmount(),
                    date,
                    statusStr);
        }
        System.out.println(BLACK + "-------------------------------------------------------------------------------------" + RESET);
    }

    private static String getStatusColor(String status) {
        // Gets ANSI color based on order status
        switch (status) {
            case "DELIVERED": return GREEN;
            case "CANCELLED": return RED;
            case "PLACED":
            case "CONFIRMED":
            case "SHIPPED":
            case "OUT_FOR_DELIVERY":
            default: return YELLOW;
        }
    }

    private static String truncate(String text, int length) {
        // Truncates text to a specific length and appends ellipsis
        if (text == null) return "";
        if (text.length() <= length) return text;
        return text.substring(0, length - 3) + "...";
    }
}
