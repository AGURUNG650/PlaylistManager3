import java.util.function.Predicate;

public class MyDoubleLinkedList<E> {
    private class Node {
        E element;
        Node prev;
        Node next;

        Node(E element) {
            this.element = element;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public MyDoubleLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void add(E element) {
        Node newNode = new Node(element);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public boolean remove(E element) {
        Node current = head;
        while (current != null) {
            if (current.element.equals(element)) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Renamed to avoid conflict
    public void removeElementsIf(Predicate<E> condition) {
        Node current = head;
        while (current != null) {
            Node next = current.next;
            if (condition.test(current.element)) {
                remove(current.element);
            }
            current = next;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current.element;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.element);
            current = current.next;
        }
    }
}
