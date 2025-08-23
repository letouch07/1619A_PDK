public class Stack<T> {
    private T[] arr;
    private int top;

    @SuppressWarnings("unchecked")
    public Stack(int capacity) {
        arr = (T[]) new Object[capacity];
        top = -1;
    }

    public boolean isEmpty() { return top == -1; }
    public boolean isFull() { return top == arr.length - 1; }

    public void push(T item) {
        if (isFull()) { System.out.println("⚠ Stack full."); return; }
        arr[++top] = item;
    }

    public T pop() {
        if (isEmpty()) { System.out.println("⚠ Stack empty."); return null; }
        return arr[top--];
    }

    public T peek() {
        if (isEmpty()) return null;
        return arr[top];
    }
}
