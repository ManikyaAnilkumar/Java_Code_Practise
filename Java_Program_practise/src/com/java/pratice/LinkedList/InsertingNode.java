package com.java.pratice.LinkedList;

import java.util.LinkedList;



	class Node {
	    int data;
	    Node next;

	    Node(int data) {
	        this.data = data;
	        this.next = null;
	    }
	}
	public class InsertingNode {
	    Node head;

	    // Insert at Beginning
	    void insertAtBeginning(int value) {
	        Node newNode = new Node(value);
	        newNode.next = head;
	        head = newNode;
	    }

	    // Insert at End
	    void insertAtEnd(int value) {
	        Node newNode = new Node(value);

	        if (head == null) {
	            head = newNode;
	            return;
	        }

	        Node current = head;
	        while (current.next != null) {
	            current = current.next;
	        }

	        current.next = newNode;
	    }

	    // Display the list
	    void display() {
	        Node temp = head;
	        while (temp != null) {
	            System.out.print(temp.data + " -> ");
	            temp = temp.next;
	        }
	        System.out.println("null");
	    }

	    public static void main(String[] args) {
	    	InsertingNode list = new InsertingNode();

	        list.insertAtBeginning(10);  // List: 10
	        list.insertAtBeginning(5);   // List: 5 -> 10
	        list.insertAtEnd(20);        // List: 5 -> 10 -> 20
	        list.insertAtEnd(25);        // List: 5 -> 10 -> 20 -> 25

	        list.display(); // Output: 5 -> 10 -> 20 -> 25 -> null
	    }
	

        
		
	}


