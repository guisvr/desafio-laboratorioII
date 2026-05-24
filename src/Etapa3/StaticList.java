package Etapa3;

public class StaticList {
    private Object[] elements;
    private int size;

    public StaticList(int capacity) {
        this.elements = new Object[capacity];
        this.size = 0;
    }

    public void insert(Object element, int index) {
        if (index < 0 || index > size || size == elements.length) {
            return;
        }
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }

    public int contaElementos(Object element) {
        return contaElementosRecursivo(element, 0);
    }

    private int contaElementosRecursivo(Object element, int index) {
        if (index >= size) {
            return 0;
        }

        int contagemAtual = 0;
        if (elements[index] != null && elements[index].equals(element)) {
            contagemAtual = 1;
        }

        return contagemAtual + contaElementosRecursivo(element, index + 1);
    }
}