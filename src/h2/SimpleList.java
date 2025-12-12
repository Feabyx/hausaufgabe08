package h2;

public class SimpleList {
	Node head;

	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);
	}

	public Node getFirst() {
		return head.next;
	}

	public Node getLast() {
		if (head.next == null) {
			return null;
		}
		Node current = head.next;
		while (current.next != null) {
			current = current.next;
		}
		return current;
	}

	public void append(int newValue) {
		Node newNode = new Node(newValue);
		Node pre = head;
		while (pre.next != null) {
			pre = pre.next;
		}
		pre.next = newNode;
	}

	public Node findFirst(int value) {
		Node current = head.next;
		while (current != null) {
			if (current.value == value) {
				return current;
			}
			current = current.next;
		}
		return null;
	}

	public boolean insertAfter(int preValue, int newValue) {
		Node pre = findFirst(preValue);
		if (pre == null) {
			return false;
		}
		Node newNode = new Node(newValue);
		newNode.next = pre.next;
		pre.next = newNode;
		return true;
	}

	public boolean delete(int value) {
		Node pre = head;
		while (pre.next != null) {
			Node nodeToDelete = pre.next;
			if (nodeToDelete.value == value) {
				pre.next = nodeToDelete.next;
				return true;
			}
			pre = pre.next;
		}
		return false;
	}
}
