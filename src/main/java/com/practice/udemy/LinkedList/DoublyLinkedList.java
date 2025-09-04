package com.practice.udemy.LinkedList;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int length;

    public DoublyLinkedList(int value) {
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        length++;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if(head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
        length++;
    }

    public Node removeLast() {
        if(head == null) {
            return null;
        }
        Node temp = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.getPrev();
            tail.setNext(null);
            temp.setPrev(null);
        }
        length--;
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if(head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        length++;
    }

    public Node removeFirst() {
        if(head == null) {
            return null;
        }
        Node temp = head;
        if(length == 1) {
            head = null;
            tail = null;
        } else {
            head = temp.getNext();
            head.setPrev(null);
            temp.setNext(null);
        }
        length--;
        return temp;
    }

    public Node get(int index) {
        if(index < 0 || index >= length) {
            return null;
        }
        if(index <length/2) {
            Node temp = head;
            for(int i=0; i< index; i++) {
                temp = temp.getNext();
            }
            return temp;
        } else {
            Node temp = tail;
            for(int i= length-1; i> index; i--) {
                temp = temp.getPrev();
            }
            return temp;
        }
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
        if(index < 0 || index > length) {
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
        Node after = get(index);
        Node before = after.getPrev();
        before.setNext(newNode);
        after.setPrev(newNode);
        newNode.setNext(after);
        newNode.setPrev(before);
        length++;
        return true;
    }

    public Node remove(int index) {
        if(index <0 || index >= length) {
            return null;
        }
        if(index == 0) {
            return removeFirst();
        }
        if(index == length - 1) {
            return removeLast();
        }
        Node temp = get(index);
        Node before = temp.getPrev();
        Node after = temp.getNext();
        before.setNext(after);
        after.setPrev(before);
        temp.setNext(null);
        temp.setPrev(null);
        length--;
        return temp;
    }

    public boolean isPalindrome(){
        if(head == null) {
            return true;
        }

        Node tempLToR = head;
        Node tempRToL = tail;

        while(tempLToR != tempRToL) {
            if(tempLToR.getValue() != tempRToL.getValue()) {
                return false;
            }
            tempLToR = tempLToR.getNext();
            tempRToL = tempRToL.getPrev();
        }
        return true;
    }

    public void reverse() {
        Node current = head;
        Node temp = null;

        while(current != null) {
            temp = current.getPrev();
            current.setPrev(current.getNext());
            current.setNext(temp);
            current = current.getPrev();
        }
        temp = head;
        head = tail;
        tail = temp;
    }

}
