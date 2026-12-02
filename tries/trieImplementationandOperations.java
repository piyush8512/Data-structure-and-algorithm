// // // public class trieImplementationandOperations {
    
// // // }


// // class TrieNode {
// //     TrieNode[] children;
// //     boolean isEnd;

// //     TrieNode() {
// //         children = new TrieNode[26];
// //         isEnd = false;
// //     }
// // }

// // class Solution {
// //     private TrieNode root;

// //     public Solution() {
// //         root = new TrieNode();
// //     }

// //     private int getIndex(char ch) {
// //         return ch - 'a';
// //     }

// //     public void insert(String word) {
// //         TrieNode current = root;
// //         for (char ch : word.toCharArray()) {
// //             int index = getIndex(ch);
// //             if (current.children[index] == null) {
// //                 current.children[index] = new TrieNode();
// //             }
// //             current = current.children[index];
// //         }
// //         current.isEnd = true;
// //     }

// //     public boolean search(String word) {
// //         TrieNode current = root;
// //         for (char ch : word.toCharArray()) {
// //             int index = getIndex(ch);
// //             if (current.children[index] == null) {
// //                 return false;
// //             }
// //             current = current.children[index];
// //         }
// //         return current.isEnd;
// //     }

// //     public boolean startsWith(String prefix) {
// //         TrieNode current = root;
// //         for (char ch : prefix.toCharArray()) {
// //             int index = getIndex(ch);
// //             if (current.children[index] == null) return false;
// //             current = current.children[index];
// //         }
// //         return true;
// //     }
// // }

// // public class Main {
// //     public static void main(String[] args) {
// //         Solution trie = new Solution();

// //         trie.insert("apple");
// //         System.out.println(trie.search("apple"));
// //         System.out.println(trie.search("app"));
// //         System.out.println(trie.startsWith("app"));
// //         trie.insert("app");
// //         System.out.println(trie.search("app"));
// //     }
// // }

// // // Output:
// // // true
// // // false
// // // true
// // // true



// // //tc - O(n) where n is the length of the word or prefix.
// // //sc - O(n) where n is the length of the word or prefix.



// class TrieNode {
//     TrieNode[] children;
//     boolean isEnd;

//     TrieNode() {
//         children = new TrieNode[26];
//         isEnd = false;
//     }
// }

// class Trie {

//     private TrieNode root;

//     public Trie() {
//         root = new TrieNode();
//     }
    

//     public int getIndex(char ch) {
//         return ch - 'a';
//     }

//     void insert(String word) {
//     TrieNode current = root;
//         for (char ch : word.toCharArray()) {
//             int index = getIndex(ch);
//             if (current.children[index] == null) {
//                 current.children[index] = new TrieNode();
//             }
//             current = current.children[index];
//         }
//         current.isEnd = true;
        
//     }

//     boolean search(String word) {
//     TrieNode current = root;
//         for (char ch : word.toCharArray()) {
//             int index = getIndex(ch);
//             if (current.children[index] == null) return false;
//             current = current.children[index];
//         }
//         return current.isEnd;
//     }

//     boolean startsWith(String prefix) {
//         TrieNode current = root;
//         for (char ch : prefix.toCharArray()) {
//             int index = getIndex(ch);
//             if (current.children[index] == null) return false;
//             current = current.children[index];
//         }
//         return true;
        
//     }
// }


// public class trieImplementationandOperations {
//     public static void main(String[] args) {
//         Trie trie = new Trie();

//         trie.insert("apple");
//         System.out.println(trie.search("apple"));   // true
//         System.out.println(trie.search("app"));     // false
//         System.out.println(trie.startsWith("app")); // true
//         trie.insert("app");
//         System.out.println(trie.search("app"));     // true
//     }
// }

// /**
//  * Your Trie object will be instantiated and called as such:
//  * Trie obj = new Trie();
//  * obj.insert(word);
//  * boolean param_2 = obj.search(word);
//  * boolean param_3 = obj.startsWith(prefix);
//  */