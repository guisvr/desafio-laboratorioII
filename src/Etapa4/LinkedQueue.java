package Etapa4;

public class LinkedQueue implements Queue {
    private Node head;
    private Node tail;
    private int size;

    public LinkedQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public boolean isFull() {
        return false; // Dinâmica
    }

    @Override
    public int numElements() {
        return size;
    }

    @Override
    public void enqueue(Object element) {
        Node newNode = new Node(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            return null;
        }
        Object removedElement = head.getElement();
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        size--;
        return removedElement;
    }

    @Override
    public Object first() {
        if (isEmpty()) return null;
        return head.getElement();
    }

    @Override
    public Object front() {
        if (isEmpty()) return null;
        return head.getElement();
    }

    @Override
    public Object back() {
        if (isEmpty()) return null;
        return tail.getElement();
    }
}