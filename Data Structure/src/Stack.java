public class Stack {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    Node Last;
    private int size;


    void push(int data){
        if (Last == null){
            Last = new Node(data);
        }
        else{
            Node newNode = new Node(data);
            newNode.next = Last;
            Last = newNode;
        }
        size++;
    }


    int pop(){
        if (Last == null){
            throw new RuntimeException("Stack is empty");
        }
        int data = Last.data;
        Last = Last.next;
        size--;
        return data;
    }


    boolean isEmpty(){
        return Last == null;
    }


    int size(){
        return size;
    }


    int top(){
        if (Last == null){
            throw new RuntimeException("Stack is empty");
        }
        return Last.data;
    }


    void clear(){
        Last = null;
        size = 0;
    }
}