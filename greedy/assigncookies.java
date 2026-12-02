// // package greedy;

// import java.util.Arrays;

// // //bruteforce solution
// // class Solution {
// //     public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
// //         Arrays.sort(Student);
// //         Arrays.sort(Cookie);
 
// //         boolean[] used = new boolean[Cookie.length];

// //         int satisfiedChildren = 0;
 
// //         for (int childIndex = 0; childIndex < Student.length; childIndex++) {
// //             for (int cookieIndex = 0; cookieIndex < Cookie.length; cookieIndex++) {
// //                 if (!used[cookieIndex] && Cookie[cookieIndex] >= Student[childIndex]) {
// //                     used[cookieIndex] = true;
// //                     satisfiedChildren++;
// //                     break;
// //                 }
// //             }
// //         }
// //         return satisfiedChildren;
// //     }
// // }
// //tc: O(nlogn + mlogm + n*m) where n is the number of students and m is the number of cookies
// //sc: O(m) for the used array
// // //optimal solution

// class Solution {
//     public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
//         Arrays.sort(Student);
//         Arrays.sort(Cookie);
//         int childIndex = 0, cookieIndex = 0, satisfiedChildren = 0;
//         while (childIndex < Student.length && cookieIndex < Cookie.length) {
//             if (Cookie[cookieIndex] >= Student[childIndex]) {
//                 satisfiedChildren++;
//                 childIndex++;
//                 cookieIndex++;
//             } else {
//                 cookieIndex++;
//             }
//         }
//         return satisfiedChildren;
//     }
// }

// //tc: O(nlogn + mlogm) where n is the number of students and m is the number of cookies
//sc: O(1)
