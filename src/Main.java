import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Book> catalog = new ArrayList<>();
        Queue<Order> orderQueue = new Queue<>(50);
        Stack<String> actions = new Stack<>(100);
        Stack<String> redo = new Stack<>(100);
        List<Order> processedOrders = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Online Bookstore ===");
            System.out.println("1. Add Book to Catalog");
            System.out.println("2. View Catalog");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders in Queue");
            System.out.println("5. Process Orders");
            System.out.println("6. Undo / Redo");
            System.out.println("7. Search & Sort");
            System.out.println("8. Statistics");
            System.out.println("9. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: // Add Book
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Currency (e.g., VND, USD): ");
                    String currency = sc.nextLine();
                    Book b = new Book(title, author, price, stock, currency);
                    catalog.add(b);
                    actions.push("Added book " + b.getTitle());
                    System.out.println("✅ Book added: " + b);
                    break;

                case 2: // View catalog
                    if (catalog.isEmpty()) System.out.println("⚠ No books.");
                    else catalog.forEach(System.out::println);
                    break;

                case 3: // Place order
                    if (catalog.isEmpty()) { System.out.println("⚠ No books to order."); break; }
                    System.out.print("Customer Name: ");
                    String cname = sc.nextLine();
                    Order order = new Order(cname);

                    while (true) {
                        System.out.print("Enter Book ID (0 to finish): ");
                        int bid = sc.nextInt();
                        if (bid == 0) break;
                        Optional<Book> found = catalog.stream().filter(x -> x.getBookId() == bid).findFirst();
                        if (found.isPresent()) {
                            System.out.print("Quantity: ");
                            int qty = sc.nextInt();
                            if (qty <= found.get().getStock()) {
                                order.addItem(found.get(), qty);
                                actions.push(cname + " ordered " + found.get().getTitle() + " x" + qty);
                            } else {
                                System.out.println("⚠ Not enough stock!");
                            }
                        } else {
                            System.out.println("⚠ Book not found.");
                        }
                    }
                    sc.nextLine();
                    orderQueue.enqueue(order);
                    System.out.println("✅ Order placed: " + order.getOrderId());
                    break;

                case 4: // View orders
                    if (orderQueue.isEmpty()) System.out.println("⚠ Queue empty.");
                    else orderQueue.display();
                    break;

                case 5: // Process
                    if (orderQueue.isEmpty()) System.out.println("⚠ No orders.");
                    else {
                        Order current = orderQueue.dequeue();
                        System.out.println("Processed: " + current);
                        FileManager.saveOrder(current.toString());
                        processedOrders.add(current);
                    }
                    break;

                case 6: // Undo / Redo
                    if (!actions.isEmpty()) {
                        String undone = actions.pop();
                        redo.push(undone);
                        System.out.println("Undo: " + undone);
                    } else if (!redo.isEmpty()) {
                        String redone = redo.pop();
                        actions.push(redone);
                        System.out.println("Redo: " + redone);
                    } else {
                        System.out.println("⚠ Nothing to undo/redo.");
                    }
                    break;

                case 7: // Search & Sort demo
                    if (catalog.isEmpty()) { System.out.println("⚠ Catalog empty."); break; }
                    catalog.sort(Comparator.comparing(Book::getTitle));
                    System.out.println("Sorted by Title:");
                    catalog.forEach(System.out::println);
                    break;

                case 8: // Statistics
                    double revenue = processedOrders.stream().mapToDouble(Order::getTotalPrice).sum();
                    System.out.println("Total revenue: " + revenue);
                    break;

                case 9:
                    running = false;
                    break;
            }
        }
        sc.close();
    }
}
