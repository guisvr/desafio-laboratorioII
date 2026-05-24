package Etapa4;

public class LinkedStack implements Stack {
    private Node topNode;
    private int size;

    public LinkedStack() {
        this.topNode = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return topNode == null;
    }

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public int numElements() {
        return size;
    }

    @Override
    public void push(Object element) {
        Node newNode = new Node(element);
        newNode.setNext(topNode);
        topNode = newNode;
        size++;
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        Object removedElement = topNode.getElement();
        topNode = topNode.getNext();
        size--;
        return removedElement;
    }

    @Override
    public Object top() {
        if (isEmpty()) {
            return null;
        }
        return topNode.getElement();
    }
}