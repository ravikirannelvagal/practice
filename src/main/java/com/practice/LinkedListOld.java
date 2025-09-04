package com.practice;

import java.util.HashSet;
import java.util.Set;

public class LinkedListOld {
    Node head;
    Node tail;
    int length;

    public LinkedListOld(int value) {
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        length++;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            this.head = newNode;
            this.tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Node removeLast() {
        if (head == null) {
            return null;
        }

        Node pre = head;
        Node temp = head;

        while(temp.next != null) {
            pre = temp;
            temp = temp.next;
        }
        tail = pre;
        tail.next = null;
        length--;
        if (length == 0) {
            this.head = null;
            this.tail = null;
        }
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            this.head = newNode;
            this.tail = newNode;
        } else {
           newNode.next = head.next;
           head = newNode;
        }
        length ++;
    }

    public Node removeFirst() {
        if (head == null) {
            return null;
        }
        Node temp = head;

        head = head.next;
        temp.next = null;
        length--;
        if (length == 0) {
            this.tail = null;
        }
        return temp;
    }

    public Node get(int index) {
        if (index<0 || index >= length) {
            return null;
        }
        Node temp = head;
        for (int i = 0; i< index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public boolean set(int index, int value) {
        Node temp = get(index);
        if (temp != null) {
           temp.value = value;
           return true;
        }
        return false;
    }

    public boolean insert(int index, int value) {
        if(index<0 || index > length) {
            return false;
        }
        if(index == 0) {
            prepend(value);
            return true;
        }
        if(index == length) {
            append(value);
            return true;
        }
        Node newNode = new Node(value);
        Node pre = get(index-1);
        Node next = pre.next;
        pre.next = newNode;
        newNode.next = next;
        length++;
        return true;
    }

    public Node remove(int index) {
        if(index <0 || index >=length) {
            return null;
        }

        if(index == 0) {
            return removeFirst();
        }
        if(index == length -1) {
            return removeLast();
        }
        Node prev = get(index-1);
        Node next = prev.next;
        prev.next = next.next;
        next.next = null;
        length--;
        return next;
    }

    public void reverse() {
        Node temp = head;
        head = tail;
        tail = temp;
        Node after = temp.next;
        Node before = null;
        for(int i=0; i<length; i++) {
            after = temp.next;
            temp.next = before;
            before = temp;
            temp = after;
        }
    }

    public Node findMiddleNode() {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public boolean hasLoop() {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                return true;
            }
        }
        return false;
    }

    public Node findKthFromEnd(int k) {
        //   +===================================================+
        //   |               WRITE YOUR CODE HERE                |
        //   | Description:                                      |
        //   | - Finds the k-th node from the end of a singly    |
        //   |   linked list.                                    |
        //   | - Returns the node at that position or null if    |
        //   |   `k` is invalid or exceeds the list length.      |
        //   |                                                   |
        //   | Behavior:                                         |
        //   | - Uses two pointers, `fast` and `slow`, starting  |
        //   |   at the head of the list.                        |
        //   | - Moves `fast` forward `k` nodes ahead of `slow`. |
        //   | - Then moves both pointers together until `fast`  |
        //   |   reaches the end.                                |
        //   | - At that point, `slow` points to the k-th node   |
        //   |   from the end and is returned.                   |
        //   +===================================================+
        if(k <= 0) {
            return null;
        }
        Node slow = head;
        Node fast = head;
        for(int i=0; i<k; i++) {
            if(fast == null) {
                return null;
            }
            fast = fast.next;
        }

        while(fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }


    public void removeDuplicates() {
        Set<Integer> existingValues = new HashSet<>();
        Node pre = head;
        Node temp = head;
        while (temp != null) {
            if(existingValues.contains(temp.value)) {
                pre.next = temp.next;
                temp.next = null;
            } else {
                existingValues.add(temp.value);
                pre = temp;
                temp = temp.next;
            }
            temp = pre.next;
        }
    }

    //   +===================================================+
    //   |               WRITE YOUR CODE HERE                |
    //   | Description:                                      |
    //   | - This method converts a binary number,           |
    //   |   represented as a linked list, to a decimal int. |
    //   |                                                   |
    //   | Return type: int                                  |
    //   | - Returns the decimal equivalent of the binary    |
    //   |   number.                                         |
    //   |                                                   |
    //   | Tips:                                             |
    //   | - We use a while loop to traverse the linked list.|
    //   | - Multiply the current sum by 2 and add the value |
    //   |   at each node to get the decimal number.         |
    //   +===================================================+

    public int binaryToDecimal() {
        int value = 0;
        Node current = head;
        while(current != null) {
            value = value * 2 + current.value;
            current = current.next;
        }
        return value;
    }

    public void partitionList(int x) {
        LinkedListOld lessThanList = new LinkedListOld(0);
        LinkedListOld greaterThanList = new LinkedListOld(0);

        Node current = head;
        boolean isAnyElementLessThanX = false;
        while(current != null) {
            if(current.value < x) {
                lessThanList.append(current.value);
                isAnyElementLessThanX = true;
            } else {
                greaterThanList.append(current.value);
            }
            current = current.next;
        }

        Node lastLessThan = lessThanList.head;

        while(lastLessThan.next != null) {
            lastLessThan = lastLessThan.next;
        }

        if(!isAnyElementLessThanX) {
            head = greaterThanList.head.next;
        } else {
            Node headOfGreaterThan = greaterThanList.head.next;
            Node headOfLessThan = lessThanList.head.next;
            lastLessThan.next = headOfGreaterThan;
            head = headOfLessThan;
        }
    }


    public void partitionListWithNode(int x) {
        // Step 1: Check for an empty list.
        // If the list is empty, there is nothing
        // to partition, so we exit the method.
        if (head == null) return;

        // Step 2: Create two dummy nodes.
        // These dummy nodes act as placeholders
        // to simplify list manipulation.
        Node dummy1 = new Node(0);
        Node dummy2 = new Node(0);

        // Step 3: Initialize pointers for new lists.
        // 'prev1' and 'prev2' will track the end nodes of
        // the two lists that are being created.
        Node prev1 = dummy1;
        Node prev2 = dummy2;

        // Step 4: Start with the head of the original list.
        Node current = head;

        // Step 5: Iterate through the original list.
        while (current != null) {

            // Step 6: Compare current node value with 'x'.
            // Nodes are partitioned based on their value
            // being less than or greater than/equal to 'x'.

            // Step 6.1: If value is less than 'x',
            // add node to the first list.
            if (current.value < x) {
                prev1.next = current;  // Link node to the end of the first list.
                prev1 = current;       // Update the end pointer of the first list.
            } else {
                // Step 6.2: If value is greater or equal,
                // add node to the second list.
                prev2.next = current;  // Link node to the end of the second list.
                prev2 = current;       // Update the end pointer of the second list.
            }

            // Move to the next node in the original list.
            current = current.next;
        }

        // Step 7: Terminate the second list.
        // This prevents cycles in the list.
        prev2.next = null;

        // Step 8: Connect the two lists.
        // The first list is followed by the second list.
        prev1.next = dummy2.next;

        // Step 9: Update the head of the original list.
        // The head now points to the start of the first list.
        head = dummy1.next;
    }

    public void reverseBetween(int m, int n) {
        if(head == null) return;
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy;

        for(int i = 0; i< m; i++) {
            prev = prev.next;
        }
        Node current = prev.next;
        for(int i=0; i< n - m; i++) {
            Node toMove = current.next;
            current.next = toMove.next;
            toMove.next = prev.next;
            prev.next = toMove;
        }

        head = dummy.next;

    }

    public void reverseBetweenWithExpln(int startIndex, int endIndex) {
        // Check: If linked list is empty, nothing to reverse.
        // Exit the method.
        if (head == null) return;

        // Create a 'dummyNode' that precedes the head.
        // Simplifies handling edge cases.
        Node dummyNode = new Node(0);
        dummyNode.next = head;

        // 'previousNode' is used to navigate to the node
        // right before our sublist begins.
        Node previousNode = dummyNode;

        // Move 'previousNode' to node just before sublist.
        for (int i = 0; i < startIndex; i++) {
            previousNode = previousNode.next;
        }

        // 'currentNode' marks the first node of sublist.
        Node currentNode = previousNode.next;

        // Loop reverses the section from startIndex to endIndex.
        for (int i = 0; i < endIndex - startIndex; i++) {

            // 'nodeToMove' is the node we'll move to sublist start.
            Node nodeToMove = currentNode.next;

            // Detach 'nodeToMove' from its current position.
            currentNode.next = nodeToMove.next;

            // Attach 'nodeToMove' at the beginning of the sublist.
            nodeToMove.next = previousNode.next;

            // Move 'nodeToMove' to the start of our sublist.
            previousNode.next = nodeToMove;
        }

        // Adjust 'head' if the first node was part of sublist.
        head = dummyNode.next;
    }

    public void swapPairs() {
        if(head == null) return;
        Node dummy = new Node(0);
        dummy.next = head;
        Node previous = dummy;
        Node first = head;

        while(first != null && first.next != null) {
            Node second = first.next;
            previous.next = second;
            first.next = second.next;
            second.next = first;
            previous = first;
            first = first.next;
        }

        head = dummy.next;
    }
    //   +===================================================+
    //   |               WRITE YOUR CODE HERE                |
    //   | Description:                                      |
    //   | - Swaps every two adjacent nodes in the linked    |
    //   |   list.                                           |
    //   | - The method modifies the list in place.          |
    //   |                                                   |
    //   | Behavior:                                         |
    //   | - A dummy node is used to simplify swapping the   |
    //   |   first pair.                                     |
    //   | - In each iteration, two nodes (`first` and       |
    //   |   `second`) are swapped by adjusting pointers.    |
    //   | - The `previous` pointer helps reconnect the      |
    //   |   swapped pairs to the rest of the list.          |
    //   | - The `first` pointer then moves forward two      |
    //   |   nodes at a time.                                |
    //   | - At the end, `head` is updated to point to the   |
    //   |   new first node.                                 |
    //   +===================================================+
}
