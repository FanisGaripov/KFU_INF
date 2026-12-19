package ru.itis.inf601.lab1_14;

public class Node {
    private IEntry pair;
    private Node next;
    public Node(IEntry pair) {
        this.pair = pair;
    }

    public IEntry getPair() {
        return pair;
    }

    public void setPair(IEntry pair) {
        this.pair = pair;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
