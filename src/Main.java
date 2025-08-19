import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue<Order> orderQueue = new Queue<>(50);
        Stack<String> actions = new Stack<>(100);
        List<Order> ordersList = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Online Bookstore Menu ===");
            System.out.println("1. Place Order");
            System.out.println("2. View Orders");
            System.out.println("3. Process Orders");
            System.out.println("4. Undo Last Action");
            System.out.println("5. Search Order by ID");
            System.out.println("6. Sort Data");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: // Place Order
                    System.out.print("\nEnter Order ID: ");
                    int orderId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("How many books in this order? ");
                    int bookCount = sc.nextInt();
                    sc.nextLine();

                    String[] books = new String[bookCount];
                    for (int j = 0; j < bookCount; j++) {
                        System.out.print("Enter Book " + (j + 1) + ": ");
                        books[j] = sc.nextLine();
                        actions.push(customerName + " added '" + books[j] + "'");
                    }

                    Order newOrder = new Order(orderId, customerName, books);
                    orderQueue.enqueue(newOrder);
                    ordersList.add(newOrder);

                    System.out.println("✅ Order placed successfully!");
                    break;

                case 2: // View Orders
                    if (ordersList.isEmpty()) {
                        System.out.println("⚠ No orders available.");
                    } else {
                        System.out.println("\n=== Current Orders ===");
                        for (Order o : ordersList) {
                            System.out.println(o);
                        }
                    }
                    break;

                case 3: // Process Orders
                    if (orderQueue.isEmpty()) {
                        System.out.println("⚠ No orders to process.");
                    } else {
                        System.out.println("\n--- Process Menu ---");
                        System.out.println("1. Process one order");
                        System.out.println("2. Process all orders");
                        int processChoice = sc.nextInt();
                        sc.nextLine();

                        if (processChoice == 1) {
                            Order current = orderQueue.dequeue();
                            current.sortBooks();
                            System.out.println("Processed: " + current);
                            ordersList.remove(current);
                        } else if (processChoice == 2) {
                            while (!orderQueue.isEmpty()) {
                                Order current = orderQueue.dequeue();
                                current.sortBooks();
                                System.out.println("Processed: " + current);
                                ordersList.remove(current);
                            }
                        } else {
                            System.out.println("Invalid choice.");
                        }
                    }
                    break;

                case 4: // Undo one action
                    if (actions.isEmpty()) {
                        System.out.println("⚠ No actions to undo.");
                    } else {
                        System.out.println("Undo: " + actions.pop());
                    }
                    break;

                case 5: // Search Order by ID
                    if (ordersList.isEmpty()) {
                        System.out.println("⚠ No orders available for searching.");
                    } else {
                        int[] orderIds = new int[ordersList.size()];
                        for (int i = 0; i < ordersList.size(); i++) {
                            orderIds[i] = ordersList.get(i).getOrderId();
                        }
                        Arrays.sort(orderIds);

                        System.out.print("Enter Order ID to search: ");
                        int searchId = sc.nextInt();

                        int foundLinear = LinearSearch.search(orderIds, searchId);
                        if (foundLinear != -1) {
                            System.out.println("Linear Search: Order ID " + searchId + " found.");
                        } else {
                            System.out.println("Linear Search: Order ID " + searchId + " not found.");
                        }

                        int foundBinary = BinarySearch.search(orderIds, searchId);
                        if (foundBinary != -1) {
                            System.out.println("Binary Search: Order ID " + searchId + " found.");
                        } else {
                            System.out.println("Binary Search: Order ID " + searchId + " not found.");
                        }
                    }
                    break;

                case 6: // Sort Data
                    System.out.println("\n--- Sorting Menu ---");
                    System.out.println("1. Sort Book IDs (Insertion Sort & Quick Sort)");
                    System.out.println("2. Sort Customer Names (Alphabetical)");
                    System.out.println("3. Sort Orders by ID (Ascending)");
                    int sortChoice = sc.nextInt();
                    sc.nextLine();

                    if (sortChoice == 1) {
                        int[] bookIds = {501, 105, 320, 210, 410};
                        System.out.println("Unsorted Book IDs: " + Arrays.toString(bookIds));
                        InsertionSort.sort(bookIds);
                        System.out.println("After Insertion Sort: " + Arrays.toString(bookIds));
                        int[] bookIds2 = {501, 105, 320, 210, 410};
                        QuickSort.sort(bookIds2, 0, bookIds2.length - 1);
                        System.out.println("After Quick Sort: " + Arrays.toString(bookIds2));

                    } else if (sortChoice == 2) {
                        if (ordersList.isEmpty()) {
                            System.out.println("⚠ No customers to sort.");
                        } else {
                            String[] customers = new String[ordersList.size()];
                            for (int i = 0; i < ordersList.size(); i++) {
                                customers[i] = ordersList.get(i).getCustomerName();
                            }
                            Arrays.sort(customers);
                            System.out.println("Sorted Customer Names: " + Arrays.toString(customers));
                        }

                    } else if (sortChoice == 3) {
                        if (ordersList.isEmpty()) {
                            System.out.println("⚠ No orders to sort.");
                        } else {
                            ordersList.sort(Comparator.comparingInt(Order::getOrderId));
                            System.out.println("Orders sorted by ID:");
                            for (Order o : ordersList) {
                                System.out.println(o);
                            }
                        }

                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case 7: // Exit
                    running = false;
                    System.out.println("👋 Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        sc.close();
    }
}
