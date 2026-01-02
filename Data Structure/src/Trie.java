public class Trie{

    private class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean isWord = false;
    }


    TrieNode root;
    public Trie(){
        root = new TrieNode();
    }

    public void insert(String word){
        word = word.toLowerCase();
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(node.child[c - 'a'] == null){
                node.child[c - 'a'] = new TrieNode();
            }
            node = node.child[c - 'a'];
        }
        node.isWord = true;
    }
    public boolean search(String word){
        word = word.toLowerCase();
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(node.child[c - 'a'] == null) return false;
            node = node.child[c - 'a'];
        }
        return node.isWord;
    }

    public void delete(String word){
        word = word.toLowerCase();
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(node.child[c - 'a'] == null) return;
            node = node.child[c - 'a'];
        }
        node.isWord = false;
    }

    public void deleteWithMemo(String word) {
        word = word.toLowerCase();
        deleteHelper(root, word, 0);
    }

    private boolean deleteHelper(TrieNode node, String word, int index) {
        if (index == word.length()) {
            if (!node.isWord) return false;  // word not present
            node.isWord = false;
            for (TrieNode child : node.child) {
                if (child != null) return false;
            }
            return true;
        }

        char c = word.charAt(index);
        int idx = c - 'a';
        if (node.child[idx] == null) return false;

        boolean shouldDeleteChild = deleteHelper(node.child[idx], word, index + 1);

        if (shouldDeleteChild) {
            node.child[idx] = null;
            if (!node.isWord) {
                for (TrieNode child : node.child) {
                    if (child != null) return false;
                }
                return true;
            }
        }

        return false;
    }
}