// // public class traversalinLinkedList {
    
// // }

// /*
// Definition of singly linked list:
// class ListNode{
//     public int data;
//     public ListNode next;
//     ListNode() { data = 0; next = null; }
//     ListNode(int x) { data = x; next = null; }
//     ListNode(int x, ListNode next) { data = x; this.next = next; }
// }
// */

// class Solution {
//     public List<Integer> LLTraversal(ListNode head) {
//         List<Integer> result = new ArrayList<>();
//         ListNode temp = head;

//         while (temp != null) {
//             result.add(temp.data); 
//             temp = temp.next;        
//         }

//         return result;
//     }
// }


// public class traversalinLinkedList {
//     public static void main(String[] args) {
//         ListNode head = new ListNode(10);
//         head.next = new ListNode(20);
//         head.next.next = new ListNode(30);
//         Solution obj = new Solution();
//         List<Integer> result = obj.LLTraversal(head);
//         System.out.println(result);
//     }
// }

//tc: O(n) where n is the number of nodes in the linked list
//sc: O(n) where n is the number of nodes in the linked list. This
