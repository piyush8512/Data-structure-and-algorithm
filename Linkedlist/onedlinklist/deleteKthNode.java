// // package Linkedlist.onedlinklist;

// // public class deleteKthNode {
    
// // }

// class Solution {
//     public ListNode deleteKthNode(ListNode head, int k) {
//         // Empty list or invalid k
//         if (head == null || k <= 0) {
//             return head;
//         }

//         // Delete the head
//         if (k == 1) {
//             return head.next;
//         }

//         // Move to the (k-1)th node
//         ListNode previous = head;
//         for (int i = 1; i < k - 1 && previous != null; i++) {
//             previous = previous.next;
//         }

//         // Skip the kth node, if it exists
//         if (previous != null && previous.next != null) {
//             previous.next = previous.next.next;
//         }
//         return head;
//     }
// }

//tc: O(n) where n is the length of the linked list
//sc: O(1) since we are using constant space