## 01. Search in Linked List

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/search-in-linked-list-1664434326/1)

### Problem Description

**Task:** Given the head of a singly linked list and an integer key, check if the key is present in the linked list or not.Example:Input: key = 3, Output: true Explanation: 3 is present in Linked List.Input: key = 4, Output: falseExplanation: 4 is not present in Linked List.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 15:11:30
- **Status:** Correct
- **Marks:** 1

```java
/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public boolean searchKey(Node head, int key) {
        // Code here
        //  Node head = new Node();
         Node curr = head;
         
         while(curr != null){
             if(curr.data == key){
                 return true;
             }
             curr = curr.next;
         }
         return false;
    }
}
```

*Generated on: 12/29/2026, 3:11:39 PM*