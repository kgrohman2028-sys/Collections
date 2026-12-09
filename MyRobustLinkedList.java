import java.util.NoSuchElementException;

/**
 * Write a description of class LinkedList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MyRobustLinkedList<E extends Comparable<E>> extends MyLinkedList {

    /**
     * Constructor for objects of class LinkedList.
     */
    public MyRobustLinkedList() {
        // initialise instance variables
        super();
    }
    
    /**
     * Adds element at end of list.
     *
     * @param element element to be added.
     */
    public void add(E element) {
        addTail(element);
    }
    
    /**
     * Inserts element at specified index.
     *
     * @param index index to add into.
     * @param element element to be added.
     */
    public void add(int index, E element) {
        if (index < 0 || index > super.size()) {
            throw new IndexOutOfBoundsException();
        } else {
            if(index == 0) {
                addHead(element);
            } else {
                Node node = super.head;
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
        if (index < 0 || index >= super.length) {
            throw new IndexOutOfBoundsException();
        } else {
            Node node = super.head;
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
        if (index < 0 || index >= super.size()) {
            throw new IndexOutOfBoundsException();
        } else {
            if(index == 0) { 
                removeHead();
                addHead(element);
            } else {
                Node node =super.head;
                for (int i = 0; i < index-1; i++) {
                    node = node.getNext();
                }
                Node setNode = new Node(element, node.getNext().getNext());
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
        if (index < 0 || index > super.size()) {
            System.out.println(index);
            throw new IndexOutOfBoundsException();
        } else {
            if(index == 0) {
                super.head.getNext().setPrev(null);
                 return (E) super.removeHead();
            } else {
                Node node = super.head;
                for (int i = 0; i < index-1; i++) {
                    node = node.getNext();
                }
                Node remNode = node.getNext();
                E tempEle = (E) remNode.getElement();
                node.setNext(remNode.getNext());
                if(node.getNext() != null){
                    node.getNext().setPrev(node);
                }
                super.length--;
                if(index == super.length){
                     super.tail = node;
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
                if(element.compareTo(get(i-1)) >= 0 && element.compareTo(get(i+1)) <= 0){
                    add(i, element);
                    return;
                }
            }
            add(element);
        }
    }
}
