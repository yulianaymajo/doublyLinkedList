// [4]<->[10]<->[3]<->[14]/

class Node {
	int data;
	Node next;
	Node prev;

	public Node(int data) {
		this.data = data;
		this.next = null;
		this.prev = null;
	}
}

class DoublyLinkedList {
	private Node head;
	private Node tail;

	public DoublyLinkedList() {
		this.head = null;
		this.tail = null;
	}

	// 1. Insert at the beginning

	public void insertAtBeginning(int data) {

		Node newNode = new Node(data);

		if(head == null) {
			head = tail = newNode;

		} else {
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}

	}

	// 2. Add at a specific position

	public void addAtPosition(int data, int position) {

		if (position < 0 ) {
			System.out.println("Invalid position");
			return;
		}


		if (position == 0) {
			insertAtBeginning(data);
			return;
		}


		Node current = head;
		int counter = 0;

		while(current != null && counter < position) {
			current = current.next;
			counter ++;
		}


		if (current == null) {

			// Insert at the end

			Node newNode = new Node(data);
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;

		} else {

			Node newNode = new Node(data); // node to insert
			Node previous = current.prev;

			newNode.next = current;
			newNode.prev = previous;


			previous.next = newNode;
			current.prev = newNode;
		}

	}

	// Search for a value


	public Node search(int data) {
		Node current = head;
		while(current != null) {
			if(current.data == data) {
				return current
			}

			current = current.next;
		}

		return null;
	}




	// Display List

	public void display() {
		Node current = head;
		while (current != null) {
			System.out.print(current.data + " <-> ");
			current = current.next;
		}
		System.out.println("null");
	}

}


public class Main {

	public static void main(String[] args) {
		DoublyLinkedList list = new DoublyLinkedList();

		list.insertAtBeginning(4);
		list.insertAtBeginning(10);
		list.insertAtBeginning(3);
		list.insertAtBeginning(14);

		list.display();


		list.addAtPosition(5,1);

		System.out.println("");


		list.display();




	}
}