## 01. Linked List End Insertion

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/linked-list-insertion-1587115620/1)

### Problem Description

**Task:** Given head of a Singly Linked List and a value x, insert that value x at the end of the LinkedList and return the head of the modified Linked List.Examples :Input: x = 6, Output: 1 - > 2 - > 3 - > 4 - > 5 - > 6

#### Examples

##### Example 1

- **Explanation:** We can see that 6 is inserted at the end of the linkedlist.

##### Example 2

- **Input:**
```text
x = 1, Output: 4 - > 5 - > 1Explanation: We can see that 1 is inserted at the end of the linked list.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 18:13:42
- **Status:** Correct
- **Marks:** 0

```java
/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
// class Solution {
//     public Node insertAtEnd(Node head, int x) {
//         // code here
//         Node newNode = new Node(x);
        
//         if(head == null){
//             return newNode;
//         }
//         Node curr = head;
        
//         while(curr.next != null){
//             curr = curr.next;
//         }
//         curr.next = newNode;
        
//         return head;
//     }
// }

class Solution{
    public Node insertAtEnd(Node head, int x){
        if(head == null){
            return new Node(x);
        }
        head.next = insertAtEnd(head.next, x);
        return head;
        
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-29 18:08:53
- **Status:** Correct
- **Marks:** 1

```java
/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        Node newNode = new Node(x);
        
        if(head == null){
            return newNode;
        }
        Node curr = head;
        
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;
        
        return head;
    }
}
```

*Generated on: 12/29/2026, 6:13:57 PM*