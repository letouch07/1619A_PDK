public class OrderItem {
    private Book book;
    private int quantity;

    public OrderItem(Book book, int quantity) {
        this.book = book;
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return book.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return book.getTitle() + " x" + quantity + " ($" + getSubtotal() + ")";
    }
}
