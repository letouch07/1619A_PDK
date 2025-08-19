import java.util.Arrays;

public class Order {
    private int orderId;
    private String customerName;
    private String[] books;

    public Order(int orderId, String customerName, String[] books) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.books = books;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String[] getBooks() {
        return books;
    }

    public void sortBooks() {
        // Example: use Insertion Sort to sort books alphabetically
        for (int i = 1; i < books.length; i++) {
            String key = books[i];
            int j = i - 1;
            while (j >= 0 && books[j].compareTo(key) > 0) {
                books[j + 1] = books[j];
                j--;
            }
            books[j + 1] = key;
        }
    }

    @Override
    public String toString() {
        return "Order#" + orderId + " - " + customerName + " " + Arrays.toString(books);
    }
}
