package ru.mirea.pr14;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Objects;
import java.util.RandomAccess;

public class MyArrayList<E> extends AbstractList<E> implements RandomAccess {
    private Object[] elements = new Object[4];
    private int size;

    @Override
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E get(int index) {
        Objects.checkIndex(index, size);
        return (E) elements[index];
    }

    @Override
    public E set(int index, E value) {
        E previous = get(index);
        elements[index] = value;
        return previous;
    }

    @Override
    public void add(int index, E value) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException(index);
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = value;
        size++;
        modCount++;
    }

    @Override
    public E remove(int index) {
        E previous = get(index);
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;
        modCount++;
        return previous;
    }
}
