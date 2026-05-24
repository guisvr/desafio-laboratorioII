package Etapa4;

public interface Queue {
    boolean isEmpty();
    boolean isFull();
    int numElements();
    void enqueue(Object element);
    Object dequeue();
    Object first();
    Object front();
    Object back();
}