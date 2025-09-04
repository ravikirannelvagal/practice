package com.practice.udemy.LinkedList;

import java.util.HashSet;
import java.util.Set;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value){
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
            tail.setNext(newNode);
            tail = newNode;
        }
        length++;
    }

    public Node removeLast() {
        if(head == null) {
            return null;
        }
        Node pre = head;
        Node temp = head;
        while(temp.getNext() != null) {
            pre = temp;
            temp = temp.getNext();
        }
        tail = pre;
        tail.setNext(null);
        length--;
        if(length == 0) {
            this.head = null;
            this.tail = null;
        }
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if(head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        length++;
    }

    public Node removeFirst(){
        if(head == null) {
            return null;
        }
        Node temp = head;
        head = head.getNext();
        temp.setNext(null);
        length--;
        if(length == 0) {
            this.head =  null;
            this.tail = null;
        }
        return temp;
    }

    public Node get(int index) {
        if(index < 0 || index >= length) {
            return null;
        }
        Node temp = head;

        for(int i=0; i < index; i++) {
            temp = temp.getNext();
        }
        return temp;
    }

    public boolean set(int index, int value) {
        Node temp = get(index);
        if(temp == null) {
            return false;
        }

        temp.setValue(value);
        return true;
    }

    public boolean insert(int index, int value) {
        if (index < 0 || index > length) {
            return false;
        }
        if (index == 0) {
           prepend(value);
           return true;
        }
        if(index == length) {
            append(value);
            return true;
        }
        Node newNode = new Node(value);
        Node temp = get(index - 1);
        newNode.setNext(temp);
        temp.setNext(newNode);
        length++;
        return true;
    }

    public Node remove(int index) {
        if (index < 0 || index >= length){
           return null;
        }

        if(index == 0) {
            return removeFirst();
        }

        if(index == length-1) {
            return removeLast();
        }

        Node prev = get(index - 1);
        Node temp = prev.getNext();
        prev.setNext(temp.getNext());
        temp.setNext(null);
        length--;
        return temp;
    }

    public void reverse() {
        Node temp = head;
        head = tail;
        tail = temp;

        Node after = temp.getNext();
        Node before = null;

        for(int i=0; i< length; i++) {
            after = temp.getNext();
            temp.setNext(before);
            before = temp;
            temp = after;
        }
    }


    /**
     * FindMiddleNode using slow pointer and fast pointer
     */

    public Node findMiddleNode() {
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    /**
     * Validate if LinkedList has a loop
     */

    public boolean hasLoop() {
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();

            if(slow == fast) {
                return true;
            }
        }
        return false;
    }

    /**
     * Find kth Node from end
     */

    public Node findKthElementFromEnd(int k) {
        if (k <= 0) {
            return null;
        }

        Node slow = head;
        Node fast = head;
        for(int i=0; i<k; i++) {
            if(fast == null) {
                return null;
            }
            fast = fast.getNext();
        }

        while(fast != null){
            slow = slow.getNext();
            fast = fast.getNext();
        }
        return slow;
    }


    /**
     * Remove duplicates in LL
     */

    public void removeDuplicates() {
        Set<Integer> existingValues = new HashSet<>();
        Node previous = null;
        Node current = head;
        while(current != null){
            if (existingValues.contains(current.getValue())) {
                previous.setNext(current.getNext());
                current.setNext(null);
            } else {
               existingValues.add(current.getValue());
               previous = current;
            }
            current = current.getNext();
        }
    }

    /**
     * Binary to decimal using Linked List
     * double previous value and add current
     */

    public int binaryToDecimal() {
        int value = 0;
        Node current = head;
        while(current != null) {
            value = value * 2 + current.getValue();
            current = current.getNext();
        }
        return value;
    }

    /**
     * Partition List to partition a list into 2 based on a value 'x'.
     * List 1 is values less than 'x'
     * List 2 is values greater than 'x'
     */
    public void partitionList(int x) {
       Node dummy1 = new Node(0);
       Node dummy2 = new Node(0);
       Node previous1 = dummy1;
       Node previous2 = dummy2;
       Node current = head;
       while(current != null) {
           if(current.getValue() < x) {
               previous1.setNext(current);
               previous1 = current;
           } else {
               previous2.setNext(current);
               previous2 = current;
           }
           current = current.getNext();
       }

       previous2.setNext(null);
       previous1.setNext(dummy2.getNext());
       head = dummy1.getNext();
    }

    /**
     * Reverse between 2 indices
     */

    public void reverseBetween(int m, int n) {
        if(head == null) {
            return;
        }
        Node dummy = new Node(0);
        dummy.setNext(head);
        Node prev = dummy;
        for(int i=0; i< m; i++) {
            prev = prev.getNext();
        }
        Node current = prev.getNext();

        for(int i=0; i< n-m; i++) {
            Node nodeToMove = current.getNext();
            current.setNext(nodeToMove.getNext());
            nodeToMove.setNext(prev.getNext());
            prev.setNext(nodeToMove);
        }

        head = dummy.getNext();
    }

    /**
     * Swap nodes in pairs
     */

    public void swapPairs() {
        if(head == null) {
            return;
        }
        Node dummy = new Node(0);
        dummy.setNext(head);
        Node previous = dummy;
        Node first = head;

        while(first != null && first.getNext() != null) {
            Node second = first.getNext();
            previous.setNext(second);
            first.setNext(second.getNext());
            second.setNext(first);
            previous = first;
            first = first.getNext();
        }
        head = dummy.getNext();
    }

    public Node sum2Lists(LinkedList l1, LinkedList l2) {
        Node n1 = l1.head;
        Node n2 = l2.head;
        int carry = 0;
        Node result = new Node(0);
        while(n1 != null || n2 != null) {
            int res = carry;
            if(n1 != null) {
                res = res + n1.getValue();
                n1 = n1.getNext();
            }
            if(n2 != null) {
                res = res + n2.getValue();
                n2 = n2.getNext();
            }
            int val = res%10;
            carry = res/10;
            Node newNode = new Node(val);
            result.setNext(newNode);
        }
        return result.getNext();
    }
}
