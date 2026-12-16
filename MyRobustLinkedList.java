import java.util.NoSuchElementException;

/**
 * Write a description of class LinkedList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MyRobustLinkedList<E extends Comparable<E>> {
    
    protected int length;
    protected Node<E> head;
    protected Node<E> tail;

    /**
     * Constructor for objects of class LinkedList.
     */
    public MyRobustLinkedList() {
        // initialise instance variables
         length = 0;
        tail = null;
        head = null;
    }
    
    /**
     * Adds element at end of list.
     *
     * @param element element to be added.
     */
    public void add(E element) {
        Node tails = tail;
        addTail(element);
        tail.setPrev(tails);
    }
    
    /**
     * Inserts element at specified index.
     *
     * @param index index to add into.
     * @param element element to be added.
     */
    public void add(int index, E element) {
        if (index < 0 || index > size()) {
            throw new IndexOutOfBoundsException();
        } else {
            if (index == 0) {
                addHead(element);
            } else {
                Node node = head;
                for (int i = 0; i < index-1; i++) {
                    node = node.getNext();
                }
                length++;
                node.setNext(new Node(element, node.getNext(), node));
            }
        }
    }
    
    /**
     * Returns element at specified index.
     *
     * @param index index to pull from.
     * 
     * @return the element at the selected index.
     */
    public E get(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException();
        } else {
            Node node = head;
            for (int i = 0; i < index; i++) {
                    node = node.getNext();
            }
            return (E) node.getElement();
        }
    }
    
    /**
     * Replaces existing element at specified index.
     *
     * @param index index to replace at.
     * @param element element to put into the list.
     */
    public void set(int index, E element) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException();
        } else {
            if (index == 0) { 
                removeHead();
                addHead(element);
            } else {
                Node node = head;
                for (int i = 0; i < index-1; i++) {
                    node = node.getNext();
                }
                Node setNode = new Node(element, node.getNext().getNext(), node);
                node.getNext().setNext(null);
                node.setNext(setNode);
                node.getNext().setPrev(node);
            }  
        }
    }
    
    /**
     * Removes and returns element at specified index.
     *
     * @param index index to remove from.
     * @return the element removed at the selected index.
     */
    public E remove(int index) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException();
        } else {
            if(index == 0) {
                if (head.getNext() != null) {
                    head.getNext().setPrev(null);
                }
                 return (E) removeHead();
            } else {
                Node node = head;
                for (int i = 0; i < index-1; i++) {
                    node = node.getNext();
                }
                Node remNode = node.getNext();
                E tempEle = (E) remNode.getElement();
                node.setNext(remNode.getNext());
                if(node.getNext() != null){
                    node.getNext().setPrev(node);
                }
                length--;
                if (index == length) {
                     tail = node;
                }
                remNode.setNext(null);
                remNode.setPrev(null);
                return tempEle;
            }
        }    
    } 
    
    /**
     * Returns the index of the first occurrence of the specified element in this list
     *
     * @param element thing you're searching for.
     * @return index of the first found element.
     */
    public int indexOf(E element){
        for (int i = 0; i < size(); i++) {
            E curr = get(i);
            if (curr != null && curr.equals(element)) {
                return i;
            } else if (element == null && curr == null) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Returns the index of the last occurrence of the specified element in this list
     *
     * @param element thing you're searching for.
     * @return index of the last found element.
     */
    public int lastIndexOf(E element){
        for (int i = size() -1; i >= 0; i--) {
            E curr = get(i);
            if (curr != null && curr.equals(element)) {
                return i;
            } else if (element == null && curr == null) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Removes first occurrence of matching element.
     *
     * @param element thing you're removing.
     * @return {@code true} if something was removed; {@code false} otherwise.
     */
    public boolean remove(E element){
        int index = indexOf(element);
        if (index != -1) {
            E elem = remove(index);
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Inserts element in sorted order.
     *
     * @param element element to be added.
     * @precondition the list is sorted.
     */
    public void insertSorted(E element) {
        if (size() != 0 && element.compareTo(get(0)) < 0) {
            add(0, element);
        } else {
            for (int i = 1; i < size()-1; i++) {
                if(element.compareTo(get(i-1)) >= 0 && element.compareTo(get(i)) <= 0){
                    add(i, element);
                    return;
                }
            }
            add(element);
        }
    }

    /**
     * Adds element at beginning of list.
     *
     * @param element element to be added.
     * @return the sum of x and y
     */
    public void addHead(E element) {
        if (isEmpty()) {
            Node node = new Node<E>(element, null, null);
            tail = node;
            head = node;
        } else {
            Node node = new Node<E>(element, head, null);
            head.setPrev(node);
            head = node;
        }
        length++;
    }
    
    /**
     * Adds element at end of list.
     *
     * @param element element to be added.
     * @return the sum of x and y
     */
    public void addTail(E element) {
        if (isEmpty()) {
            Node node = new Node<E>(element, null, null);
            tail = node;
            head = node;
        } else {
            Node node = new Node<E>(element, null, tail);
            tail.setNext(node);
            tail = node;
        }
        length++;
    }
    
    /**
     * Removes and returns element at beginning of list.
     *
     * @return the removed elelmet.
     */
    public E removeHead(){
        if (isEmpty()) {
            throw new NoSuchElementException();
        } else if (length == 1) {
            E tempEle = (E) head.getElement();
            head.setElement(null);
            Node tempNext = head.getNext();
            head.setNext(null);
            head = null;
            tail = null;
            length--;
            return tempEle;
        } else {
            E tempEle = (E) head.getElement();
            head.setElement(null);
            Node tempNext = head.getNext();
            head.setNext(null);
            head = tempNext;
            length--;
            return tempEle;
        }
    }
    
    /**
     * Returns element at beginning of list.
     *
     * @return element at beginning of list.
     */
    public E getHead(){
        if (isEmpty()) {
            throw new NoSuchElementException();
        } else {
            return head.getElement();
        }
    }
    
    /**
     * Indicates whether the list contains any elements.
     * 
     * @return {@code true} if the list is empty; {@code false} otherwise.
     */
    public boolean isEmpty(){
        return length == 0;
    }
    
    /**
     * Returns the number of elelmets in the list.
     * 
     * @return the number of elelmets in the list.
     */
    public int size(){
        return length;
    }
    
    /**
     * Returns the contents of the list in csv format from head to tail.
     * 
     * @return the contents of the list in csv format from head to tail.
     */
    public String toString() {
        String temp = "";
        if (tail == null && head == null ) {
            return temp;
        } else {
            Node node = head;
            while (node.getNext() != null) {
                temp += node.getElement() + ", ";
                node = node.getNext();
            }
            temp += node.getElement();
        }
        return temp;
    }
    
    private class Node<E>{
        private E element;
        private Node<E> next;
        private Node<E> prev;
        
        private Node(E aelement, Node node, Node pre) {        // initialise instance variables
            element = (E) aelement;
            next = node;
            prev = pre;
        }

        private Node getNext() {
            // put your code here
            return next;
        }
        
        private Node getPrev() {
            // put your code here
            return prev;
        }
    
        private E getElement() {
            // put your code here
            return element;
        }
    
        private void setElement(E aelement) {
            element = aelement;
        }
    
        public void setNext(Node node) {
            next = node;
        }
        public void setPrev(Node node) {
            prev = node;
        }
    }
}
