public class Queue<T> {
    private T[] arr;
    private int front, rear, size, capacity;

    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        this.capacity = capacity;
        this.arr = (T[]) new Object[capacity];
        this.front = 0;
        this.size = 0;
        this.rear = capacity - 1;
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == capacity; }

    public void enqueue(T item) {
        if (isFull()) { System.out.println("⚠ Queue full."); return; }
        rear = (rear + 1) % capacity;
        arr[rear] = item;
        size++;
    }

    public T dequeue() {
        if (isEmpty()) { System.out.println("⚠ Queue empty."); return null; }
        T item = arr[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    public void display() {
        if (isEmpty()) { System.out.println("⚠ Queue empty."); return; }
        for (int i = 0; i < size; i++) {
            System.out.println(arr[(front + i) % capacity]);
        }
    }
}
