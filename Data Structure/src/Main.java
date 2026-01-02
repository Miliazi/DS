class Main {
    public static void main(String[] args) {
//        Stack stack = new Stack();
//        stack.push(10);
//        stack.push(20);
//        stack.push(30);
//        stack.push(40);
//        stack.push(50);
//        System.out.println(stack.size());
//        System.out.println(stack.pop());
//        System.out.println(stack.isEmpty());
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.top());
//        Trie trie = new Trie();
//        trie.insert("Hello");
//        trie.insert("World");
//        trie.insert("Hell");
//        System.out.println(trie.search("Hello"));
//        System.out.println(trie.search("World"));
//        System.out.println(trie.search("Hell"));
//        trie.deleteWithMemo("hell");
//        System.out.println(trie.search("Hell"));
//        System.out.println(trie.search("Hello"));
//        MaxHeap heap = new MaxHeap();
//        heap.insert(10);
//        heap.insert(4);
//        heap.insert(15);
//        heap.insert(20);
//        heap.insert(7);
//        heap.insert(30);
//        heap.insert(25);
//
//        System.out.println("Heap contents:");
//        heap.display();   // should be a valid max heap
//
//        System.out.println("Max element: " + heap.getMax()); // should be 30
//
//        System.out.println("\nPopping elements:");
//        while (!heap.isEmpty()) {
//            System.out.print(heap.pop() + " ");
//        }
//        System.out.println();
//
//        // Test empty case
//        System.out.println("Heap empty? " + heap.isEmpty());
        BST tree = new BST();

        // ===== INSERT VALUES =====
        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(12);
        tree.insert(18);
        tree.insert(3);
        tree.insert(7);

        System.out.println("In-order after insertion:");
        tree.inorder();  // Should print: 3 5 7 10 12 15 18

        // ===== DELETE SOME VALUES =====
        tree.delete(10); // deleting root
        tree.delete(5);  // deleting a black node with one child
        tree.delete(15); // deleting a black node with two children

        System.out.println("\nIn-order after deletion:");
        tree.inorder();  // Should print remaining values in sorted order
        System.out.println(tree.search(7));
        System.out.println(tree.search(15));
    }

}
