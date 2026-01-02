import java.util.ArrayList;

public class MaxHeap {
    ArrayList<Integer> heap;
    int index = 1;     // next free position
    int root = 1;

    public MaxHeap(){
        heap = new ArrayList<>();
        heap.add(0);   // dummy element so index 1 is valid
    }

    public boolean isEmpty(){
        return index == 1;
    }

    public int size(){
        return index - 1;
    }

    private int parent(int i){
        return i / 2;
    }

    private int leftChild(int i){
        return 2 * i;
    }

    private int rightChild(int i){
        return 2 * i + 1;
    }

    public void insert(int data){
        heap.add(data);
        int i = index;
        index++;
        upHeapify(i);
    }

    public int pop(){
        if(isEmpty()) throw new RuntimeException("Heap is empty");

        int max = heap.get(1);
        int last = heap.get(index - 1);

        heap.set(1, last);
        heap.remove(index - 1);
        index--;

        downHeapify(1);
        return max;
    }

    private void upHeapify(int i){
        while(i != root){
            int p = parent(i);
            if(heap.get(p) < heap.get(i)){
                int temp = heap.get(i);
                heap.set(i, heap.get(p));
                heap.set(p, temp);
                i = p;
            }
            else return;
        }
    }

    private void downHeapify(int i){
        while(leftChild(i) < index){
            int l = leftChild(i);
            int r = rightChild(i);
            int largest = l;

            if(r < index && heap.get(r) > heap.get(l)){
                largest = r;
            }

            if(heap.get(i) < heap.get(largest)){
                int temp = heap.get(i);
                heap.set(i, heap.get(largest));
                heap.set(largest, temp);
                i = largest;
            }
            else return;
        }
    }

    public int getMax(){
        if(isEmpty()) throw new RuntimeException("Heap is empty");
        return heap.get(1);
    }

    public void display(){
        for(int i = 1; i < index; i++){
            System.out.print(heap.get(i) + " ");
        }
        System.out.println();
    }
}