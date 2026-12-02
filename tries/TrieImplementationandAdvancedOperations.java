// public class TrieImplementationandAdvancedOperations {
    
// }

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    int prefixCount = 0; // how many words pass through this node
    int wordCount = 0;   // how many words end at this node
}

class Trie {
    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    private int getIndex(char ch) {
        return ch - 'a';
    }

    public void insert(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = getIndex(ch);
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
            current.prefixCount++;
        }
        current.wordCount++;
    }

    public int countWordsEqualTo(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = getIndex(ch);
            if (current.children[index] == null) return 0;
            current = current.children[index];
        }
        return current.wordCount;
    }

    public int countWordsStartingWith(String prefix) {
        TrieNode current = root;
        for (char ch : prefix.toCharArray()) {
            int index = getIndex(ch);
            if (current.children[index] == null) return 0;
            current = current.children[index];
        }
        return current.prefixCount;
    }

    public void erase(String word) {
        if (countWordsEqualTo(word) == 0) return; // word not present
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = getIndex(ch);
            current = current.children[index];
            current.prefixCount--;
        }
        current.wordCount--;
    }
}

//tc: O(L) for insert, countWordsEqualTo, countWordsStartingWith, and erase operations, where L is the length of the word or prefix.
//sc: O(N * L) for the Trie data structure, where N is the number of words inserted and L is the average length of the words.