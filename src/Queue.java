public class Queue<T> {
    private int maxSize;
    private T[] queueArray;
    private int front;
    private int rear;
    private int nItems;

    @SuppressWarnings("unchecked")
    public Queue(int size) {
        maxSize = size;
        queueArray = (T[]) new Object[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void enqueue(T value) {
        if (isFull()) {
            System.out.println("Queue Overflow");
        } else {
            if (rear == maxSize - 1) rear = -1;
            queueArray[++rear] = value;
            nItems++;
        }
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return null;
        }
        T temp = queueArray[front++];
        if (front == maxSize) front = 0;
        nItems--;
        return temp;
    }

    public boolean isEmpty() {
        return (nItems == 0);
    }

    public boolean isFull() {
        return (nItems == maxSize);
    }
}
