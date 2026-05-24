package Etapa3;

public interface Stack {
    boolean isEmpty();
    boolean isFull();
    int numElements();
    void push(Object element);
    Object pop();
    Object top();
}