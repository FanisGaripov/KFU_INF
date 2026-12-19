package ru.itis.inf601.lab1_14.arraylist;

public class ArrayListImpl implements ILinkedList{
    int[] array = new int[10];
    int size = 0;

    @Override
    public int size(){
        return size;
    }

    @Override
    public int get(int position){
        if(position < 0 || position >= size){
            throw new IndexOutOfBoundsException();
        }
        return array[position];
    }

    @Override
    public void add(int value, int position){
        if (position < 0 || position > size){
            throw new IndexOutOfBoundsException();
        }
        if (size == array.length) {
            int[] newArray = new int[size * 2];
            for (int i = 0; i < size; ++i) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        for (int i = size; i > position; --i) {
            array[i] = array[i - 1];
        }
        array[position] = value;

    }

    @Override
    public void delete(int position){
        if (position < 0 || position > size-1) {
            throw new IndexOutOfBoundsException();
        }

        for (int i = position; i < size - 1; ++i) {
            array[i]=array[i + 1];
        }
        size--;
    }

    @Override
    public int pop() throws EmptyListException {
        if (size <= 0) {
            throw new EmptyListException();
        }
        int last = array[size - 1];
        size--;
        return last;

    }

    @Override
    public void add(int value){
        add(value, size);
    }
}