/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

/**
 *
 * @author audia
 */
public class NewList {
    
    private int[] values;
    private int size;
    public NewList() {
        values = new int[10]; // начальный размер массива
        size = 0;
    }

    public NewList(int... values) {
        this.values = values.clone();
        size = values.length;
    }
    public NewList(NewList list) {
        values = list.values.clone();
        size = list.size;
    }
    public void add(int value) {
        if (size == values.length) {
            int[] newValues = new int[values.length * 2]; // увеличиваем размер массива вдвое
            System.arraycopy(values, 0, newValues, 0, size);
            values = newValues;
        }
        values[size] = value;
        size++;
    }
    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (size == values.length) {
            int[] newValues = new int[values.length * 2];
            System.arraycopy(values, 0, newValues, 0, index);
            System.arraycopy(values, index, newValues, index + 1, size - index);
            values = newValues;
        } else {
            System.arraycopy(values, index, values, index + 1, size - index);
        }
        values[index] = value;
        size++;
    }
    public void addAll(NewList list) {
        addAll(size, list);
    }
    public void addAll(int index, NewList list) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        int newSize = size + list.size;
        if (newSize > values.length) {
            int[] newValues = new int[Math.max(values.length * 2, newSize)];
            System.arraycopy(values, 0, newValues, 0, index);
            System.arraycopy(list.values, 0, newValues, index, list.size);
            System.arraycopy(values, index, newValues, index + list.size, size - index);
            values = newValues;
        } else {
            System.arraycopy(values, index, values, index + list.size, size - index);
            System.arraycopy(list.values, 0, values, index, list.size);
        }
        size = newSize;
    }
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        System.arraycopy(values, index + 1, values, index, size - index - 1);
        size--;
    }
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        return values[index];
    }
    public void set(int index, int value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        values[index] = value;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public int[] toArray() {
        int[] array = new int[size];
        System.arraycopy(values, 0, array, 0, size);
        return array;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            sb.append(values[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

