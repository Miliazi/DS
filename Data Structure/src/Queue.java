public class Queue {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node first;
    Node last;
    private int size;

    void enqueue(int data) {
        if (first == null){
            first = new Node(data);
            last = first;
        }
        else {
            Node temp = new Node(data);
            last.next = temp;
            last = temp;
        }
        size++;
    }

    int dequeue() {
        if (first == null){
            throw new RuntimeException("Stack is empty");
        }
        int data = first.data;
        first = first.next;
        size--;
        return data;
    }

    int front() {
        if (first == null){
            throw new RuntimeException("Stack is empty");
        }
        return first.data;
    }

    boolean isEmpty() {
        return size == 0;
    }

    int size() {
        return size;
    }

    void clear() {
        first = null;
        last = null;
        size = 0;
    }
}
