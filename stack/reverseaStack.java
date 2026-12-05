// // // public class reverseaStack {
    
// // // }

// // import java.util.Stack;

// // class Solution {
// //     public void reverseStack(Stack<Integer> st) {
// //         if (st.isEmpty()) return;
// //         int top = st.pop();
// //         reverseStack(st);       
// //         insertAtBottom(st, top);    
// //     }

// //     private void insertAtBottom(Stack<Integer> st, int value) {
// //         if (st.isEmpty()) {
// //             st.push(value);
// //             return;
// //         }

// //         int top = st.pop();
// //         insertAtBottom(st, value);
// //         st.push(top);           
// //     }
// // }
// //tc O(n^2) sc O(n)



// reverseStack([1, 2, 3])   // top = 3
//     |
//     | pop 3
//     v
// reverseStack([1, 2])      // top = 2
//     |
//     | pop 2
//     v
// reverseStack([1])         // top = 1
//     |
//     | pop 1
//     v
// reverseStack([])
//     |
//     | return (base case)
//     |
//     v
// insertAtBottom([], 1)
//     |
//     | push 1
//     v
//     [1]
//     |
//     v
// insertAtBottom([1], 2)
//     |
//     | pop 1
//     | insert 2 into empty stack
//     | push 1 back
//     v
//     [2, 1]
//     |
//     v
// insertAtBottom([2, 1], 3)
//     |
//     | pop 1
//     | pop 2
//     | insert 3 into empty stack
//     | push 2 back
//     | push 1 back
//     v
//     [3, 2, 1]
