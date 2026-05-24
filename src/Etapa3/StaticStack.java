package Etapa3;

public class StaticStack implements Stack {
    private Object[] elements;
    private int top;

    public StaticStack(int capacity) {
        this.elements = new Object[capacity];
        this.top = -1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public boolean isFull() {
        return top == elements.length - 1;
    }

    @Override
    public int numElements() {
        return top + 1;
    }

    @Override
    public void push(Object element) {
        if (!isFull()) {
            top++;
            elements[top] = element;
        }
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        Object element = elements[top];
        elements[top] = null;
        top--;
        return element;
    }

    @Override
    public Object top() {
        if (isEmpty()) {
            return null;
        }
        return elements[top];
    }
}