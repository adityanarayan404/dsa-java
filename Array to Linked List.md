## 01. Array to Linked List

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/introduction-to-linked-list/1)

### Problem Description

**Task:** You are given an array arr[] of integers. You have to construct a singly linked list from the elements of the arr[] and return the head of the linked list.Examples:Input: arr[] = [1, 2, 3, 4, 5]

#### Examples

##### Example 1

- **Output:**
```text
10 - > 11 - > 12 - > 13 - > 14
```
- **Explanation:** Linked list for the given array will be,

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(n)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 14:35:01
- **Status:** Correct
- **Marks:** 2

```java
/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node (int d) {
       data = d;
       next = null;
    }
};
*/
class Solution {
    public Node arrayToList(int arr[]) {
        // code here
        Node head  = new Node(arr[0]);
        Node curr = head;
        
        for(int i=1;i<arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        return head;
        
    }
}
```

*Generated on: 12/29/2026, 2:46:13 PM*