package ru.itis.inf601.lab1_13.linkedlist;

public class EmptyListException extends RuntimeException {
    public EmptyListException() { super(); }
    public EmptyListException(String s) { super(s); }
}
