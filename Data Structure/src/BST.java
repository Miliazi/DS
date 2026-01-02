public class BST { // RED-BLACK TREE
    private class Node {
        int data;
        Node left, right;
        Node parent;
        boolean color; // RED=true, BLACK=false
    }

    int size = 0;
    Node root;

    BST() {
        root = new Node();
    }

    private Node uncle(Node node) {
        if (node.parent == null || grandParent(node) == null) return null;
        if (node.parent.parent.left == node.parent) return node.parent.parent.right;
        return node.parent.parent.left;
    }

    private Node grandParent(Node node) {
        if (node.parent == null) return null;
        return node.parent.parent;
    }

    // ===== INSERTION =====
    public void insert(int data) {
        if (size == 0) {
            root.color = false;
            root.data = data;
            size++;
            return;
        }

        Node current = root;
        Node newNode = new Node();
        newNode.data = data;

        while (current != null) {
            if (current.data > data) {
                if (current.left == null) {
                    current.left = newNode;
                    newNode.color = true;
                    newNode.parent = current;
                    size++;
                    break;
                } else {
                    current = current.left;
                }
            } else {
                if (current.right == null) {
                    current.right = newNode;
                    newNode.color = true;
                    newNode.parent = current;
                    size++;
                    break;
                } else {
                    current = current.right;
                }
            }
        }

        // ===== FIX RED-BLACK PROPERTIES =====
        CheckTree(newNode);

        // ===== ROTATIONS FOR LINE/TRIANGLE CASES =====
        Node g = grandParent(newNode);
        if (g != null) {
            // left-left or right-right line
            if ((newNode.parent.left == newNode && g.left == newNode.parent) ||
                    (newNode.parent.right == newNode && g.right == newNode.parent)) {
                Rotate(g);
            }
            // left-right or right-left triangle
            else if ((newNode.parent.right == newNode && g.left == newNode.parent) ||
                    (newNode.parent.left == newNode && g.right == newNode.parent)) {
                Rotate(newNode.parent);
                Rotate(g);
            }
        }

        root.color = false; // root must always be black
    }

    private void CheckTree(Node node) {
        if (node.parent == null || !node.parent.color) return;

        Node u = uncle(node);
        Node g = grandParent(node);

        if (u != null && u.color) {
            node.parent.color = false;
            u.color = false;
            g.color = true;
            CheckTree(g);
        } else {
            if (g == null) return;

            if ((node.parent.right == node && g.right == node.parent) ||
                    (node.parent.left == node && g.left == node.parent)) {
                Rotate(g);
            }
        }
    }

    private void Rotate(Node node) {
        // Wrapper as in your original code
        if (node.left != null && node.left.color) RotateRight(node);
        else if (node.right != null && node.right.color) RotateLeft(node);
    }

    private void RotateLeft(Node node) {
        Node r = node.right;
        if (r == null) return;

        node.right = r.left;
        if (r.left != null) r.left.parent = node;

        r.parent = node.parent;
        if (node.parent == null) root = r;
        else if (node == node.parent.left) node.parent.left = r;
        else node.parent.right = r;

        r.left = node;
        node.parent = r;
    }

    private void RotateRight(Node node) {
        Node l = node.left;
        if (l == null) return;

        node.left = l.right;
        if (l.right != null) l.right.parent = node;

        l.parent = node.parent;
        if (node.parent == null) root = l;
        else if (node == node.parent.left) node.parent.left = l;
        else node.parent.right = l;

        l.right = node;
        node.parent = l;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.println(node.data);
        inorderRec(node.right);
    }

    // ===== DELETION =====
    public void delete(int data) {
        Node node = search(root, data);
        if (node != null) {
            deleteNode(node);
            size--;
        }
    }

    private Node search(Node node, int data) {
        while (node != null) {
            if (node.data == data) return node;
            else if (data < node.data) node = node.left;
            else node = node.right;
        }
        return null;
    }

    private void deleteNode(Node node) {
        Node y = node;
        Node x;
        boolean yOriginalColor = y.color;

        // Node with two children
        if (node.left != null && node.right != null) {
            y = minimum(node.right);
            yOriginalColor = y.color;
            node.data = y.data;
            node = y;
        }

        x = (node.left != null) ? node.left : node.right;

        if (x != null) x.parent = node.parent;

        if (node.parent == null) root = x;
        else if (node == node.parent.left) node.parent.left = x;
        else node.parent.right = x;

        if (!yOriginalColor) fixDelete(x, node.parent);
    }

    private void fixDelete(Node x, Node parent){
        Node w;

        while((x == null || !x.color) && x != root){
            if(parent != null && x == parent.left){
                w = parent.right;

                if(w != null && w.color){
                    w.color = false;
                    parent.color = true;
                    Rotate(parent);
                    w = parent.right;
                }

                if(w == null){
                    x = parent;
                    parent = x != null ? x.parent : null;
                    continue;
                }

                // Case 2: sibling black, both children black
                if( (w.left == null || !w.left.color) && (w.right == null || !w.right.color) ){
                    w.color = true;
                    x = parent;
                    parent = x != null ? x.parent : null;
                }
                else {
                    if(w.right == null || !w.right.color){
                        if(w.left != null) w.left.color = false;
                        w.color = true;
                        Rotate(w);
                        w = parent.right;
                    }

                    // Case 4: sibling black, far child red
                    w.color = parent.color;
                    parent.color = false;
                    if(w.right != null) w.right.color = false;
                    Rotate(parent);
                    x = root;
                }
            }
            else if(parent != null){
                w = parent.left;

                if(w != null && w.color){
                    w.color = false;
                    parent.color = true;
                    Rotate(parent);
                    w = parent.left;
                }

                if(w == null){
                    x = parent;
                    parent = x != null ? x.parent : null;
                    continue;
                }

                if( (w.left == null || !w.left.color) && (w.right == null || !w.right.color) ){
                    w.color = true;
                    x = parent;
                    parent = x != null ? x.parent : null;
                }
                else {
                    if(w.left == null || !w.left.color){ // Case 3 mirror
                        if(w.right != null) w.right.color = false;
                        w.color = true;
                        Rotate(w);
                        w = parent.left;
                    }

                    // Case 4 mirror
                    w.color = parent.color;
                    parent.color = false;
                    if(w.left != null) w.left.color = false;
                    Rotate(parent);
                    x = root;
                }
            }
        }

        if(x != null) x.color = false;
    }

    private Node minimum(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public boolean search(int data) {
        Node current = root;
        while (current != null) {
            if (current.data == data) return true;
            else if (data < current.data) current = current.left;
            else current = current.right;
        }
        return false;
    }
}