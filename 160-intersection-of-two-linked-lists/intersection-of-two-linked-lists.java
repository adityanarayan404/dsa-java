/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
// public class Solution {
//     public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
//          int lengthA = 0;
//          int lengthB = 0;

//          ListNode a = headA;
//          ListNode b = headB;

//          while(a != null){
//             lengthA++;
//             a = a.next;
//          }
//          while(b != null){
//             lengthB++;
//             b = b.next;
//          }

//          a= headA;
//          b= headB;

//          while(lengthA > lengthB){
//             a = a.next;
//             lengthA--;

//          }
//          while(lengthB > lengthA){
//             b = b.next;
//             lengthB--;
//          }

//          while(a != b){
//             a = a.next;
//             b = b.next;
//          }
//         return a;        

//     }
// }


public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB){
        ListNode a = headA;
        ListNode b = headB;

        while(a != b){
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        } 
        return a;
    }
}