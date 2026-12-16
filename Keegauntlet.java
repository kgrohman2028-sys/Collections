
/**
 * Write a description of class Test here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Keegauntlet
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class Test
     */
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public static void testQueue() {
        // put your code here
        try {
            MyQueue q = new MyQueue<Integer>(3);
            q.dequeue();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyQueue q = new MyQueue<Integer>(3);
            q.front();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyQueue q = new MyQueue<Integer>(3);
            q.enqueue(1);
            q.enqueue(2);
            q.enqueue(3);
            System.out.println(q);
            q.dequeue();
            q.enqueue(4);
            System.out.println(q);
            q.enqueue(9);
        } catch (Exception e) {
            System.out.println("full");
        }
        try {
            MyQueue q = new MyQueue<Integer>();
            for (int i = 0; i < 101; i++) {
                q.enqueue(i);
            }
            for (int i = 0; i < 100; i++) {
                q.dequeue();
            }
        } catch(Exception e){
            System.out.println("defualt full");
        }
        try {
            MyQueue q = new MyQueue<Integer>();
            for (int i = 0; i < 100; i++) {
                q.enqueue(i);
            }
            for (int i = 0; i < 101; i++) {
                q.dequeue();
            }
        } catch(Exception e){
            System.out.println("defualt empty");
        }
    }
    
     public static void testQueueLL() {
        // put your code here
        try {
            MyQueueLL q = new MyQueueLL<Integer>();
            q.dequeue();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyQueueLL q = new MyQueueLL<Integer>();
            q.front();
        } catch (Exception e) {
            System.out.println("empty");
        }
        MyQueueLL q = new MyQueueLL<Integer>();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println();
        q.dequeue();
        q.enqueue(4);
        System.out.println(q);
        q.enqueue(9);
        q = new MyQueueLL<Integer>();
        for (int i = 0; i < 100; i++) {
            q.enqueue(i);
        }
        for (int i = 0; i < 100; i++) {
            System.out.println(q.dequeue());
        }
    }
    
    public static void testStack() {
        // put your code here
        try {
            MyStack q = new MyStack<Integer>(3);
            q.pop();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyStack q = new MyStack<Integer>(3);
            q.top();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyStack q = new MyStack<Integer>(3);
            q.push(1);
            q.push(2);
            q.push(3);
            System.out.println(q);
            q.pop();
            q.push(4);
            System.out.println(q);
            q.push(9);
            q.push(5);
            System.out.println(q.size());
        } catch (Exception e) {
            System.out.println("full");
        }
        try {
            MyStack q = new MyStack<Integer>();
            for (int i = 0; i < 101; i++) {
                q.push(i);
            }
            for (int i = 0; i < 100; i++) {
                q.pop();
            }
        } catch(Exception e){
            System.out.println("defualt full");
        }
       try {
            MyStack q = new MyStack<Integer>();
            for (int i = 0; i < 100; i++) {
                q.push(i);
            }
            for (int i = 0; i < 101; i++) {
                q.pop();
            }
        } catch(Exception e){
            System.out.println("defualt empty");
        }
    }
    public static void testStackLL() {
        // put your code here
        try {
            MyStackLL q = new MyStackLL<Integer>();
            q.pop();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyStackLL q = new MyStackLL<Integer>();
            q.top();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
            MyStackLL q = new MyStackLL<Integer>();
            q.push(1);
            q.push(2);
            q.push(3);
            System.out.println(q);
            q.pop();
            q.push(4);
            System.out.println(q);
            System.out.println(q.size());
            q.push(9);
            q.push(5);
            System.out.println(q);
            System.out.println(q.size());
        q = new MyStackLL<Integer>();
        for (int i = 0; i < 100; i++) {
            q.push(i);
        }
        for (int i = 0; i < 100; i++) {
            System.out.println(q.pop());
        }
        System.out.println(q.size());
    }
    
    public static void testLL() {
        // put your code here
        try {
            MyLinkedList q = new MyLinkedList<Integer>();
            q.removeHead();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyLinkedList q = new MyLinkedList<Integer>();
            q.getHead();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyLinkedList q = new MyLinkedList<Integer>();
            q.addHead(2);
            q.addTail(3);
            q.addTail(4);
            q.addHead(1);
            q.addHead(0);
            System.out.println(q.removeHead() == (Integer) 0);
            System.out.println(q);
            System.out.println(q.toString().equals("1, 2, 3, 4"));
        } catch (Exception e) {
            System.out.println("full");
        }
    }
    public static void testQueueReverse(){
        MyQueueLL q = new MyQueueLL<Integer>();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println();
        q.dequeue();
        q.enqueue(4);
        q.enqueue(9);
        q.enqueue(10);
        q.enqueue(11);
        System.out.println(q);
        Applications.reverse(q);
        System.out.println(q);
    }
    public static void testLinter(){
        String code = "{}";
        System.out.println(Applications.checkSyntax(code));
        code = "({})";
        System.out.println(Applications.checkSyntax(code));
        code = "<({[]})>";
        System.out.println(Applications.checkSyntax(code));
        code = "";
        System.out.println(Applications.checkSyntax(code));
        code = "I hate{ because he is } and like e< www > oh my great g()()gly moogly";
        System.out.println(Applications.checkSyntax(code));
        System.out.println("now print false");
        code = "{{";
        System.out.println(Applications.checkSyntax(code));
        code = "}}";
        System.out.println(Applications.checkSyntax(code));
        code = "<({[>})>";
        System.out.println(Applications.checkSyntax(code));
    }
    public static void testPostfix(){
        System.out.println("print true");
        String code = "1 2 +";
        System.out.println(Applications.evalPostfix(code) == 3.0 ? true : false);
        code = "5 2 -";
        System.out.println(Applications.evalPostfix(code) == 3.0 ? true : false);
        code = "1 3 *";
        System.out.println(Applications.evalPostfix(code) == 3.0 ? true : false);
        code = "6 2 /";
        System.out.println(Applications.evalPostfix(code) == 3.0 ? true : false);
        code = "7 2 /";
        System.out.println(Applications.evalPostfix(code) == 3.5 ? true : false);
        code = "1 24 6 / -";
        System.out.println(Applications.evalPostfix(code) == -3 ? true : false);
    }
    
    public static void testRLL() {
        // put your code here
        try {
            MyRobustLinkedList<Integer> q = new MyRobustLinkedList<Integer>();
            q.removeHead();
        } catch (Exception e) {
            System.out.println("empty");
        }
        
        try {
            MyRobustLinkedList<Integer> q = new MyRobustLinkedList<Integer>();
            q.getHead();
        } catch (Exception e) {
            System.out.println("empty");
        }
            MyRobustLinkedList<Integer> q = new MyRobustLinkedList<Integer>();
            q.addHead(2);
            q.addTail(3);
            q.addTail(4);
            q.addHead(1);
            q.addHead(0);
            System.out.println(q.removeHead() == 0);
            System.out.println(q);
            System.out.println(q.toString().equals("1, 2, 3, 4"));
            q = new MyRobustLinkedList<Integer>();
            q.add(1);
            q.add(2);
            q.add(3);
            System.out.println(q.toString().equals("1, 2, 3"));
            System.out.println(q.size());
            q.remove(2);
            System.out.println(q.toString().equals("1, 2"));
            q.add(3);
            System.out.println(q.toString().equals("1, 2, 3"));
            q.remove(0);
            System.out.println(q.toString().equals("2, 3"));
            q.add(0,1);
            System.out.println(q.toString().equals("1, 2, 3"));
            q.set(1,3);
            q.set(2,4);
            q.add(1,2);
            System.out.println(q.toString());
            System.out.println(q.toString().equals("1, 2, 3, 4"));
            System.out.println( "get" + (q.getHead() ==  1));
            Integer a = 4;
            int b = 6;
            System.out.print(a == b);
            System.out.println(q.get(1) ==  2);
            System.out.println(q.get(3) ==  4);
    }
    
    public static void testRLL2() {
        MyRobustLinkedList<ShowCharacter> ll =new MyRobustLinkedList<ShowCharacter>();
        System.out.println(ll);
        ll.insertSorted(new ShowCharacter("Fred", "Flintstone", "The Flintstones", "Alan Reed"));
        ll.insertSorted(new ShowCharacter("Jim", "Flintstone", "The Flintstones", "Alan Reed"));
        System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"));
        System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"));
        ll.insertSorted(new ShowCharacter("A", "A", "The Flintstones", "Jean Vander Pyl"));
        ll.insertSorted(new ShowCharacter("A", "A", "The Flintstones", "Jean Vander Pyl"));
        System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("Z", "Z", "The Flintstones", "Jean Vander Pyl"));
        ll.insertSorted(new ShowCharacter("Z", "Z", "The Flintstones", "Jean Vander Pyl"));
        System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"));
                System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("K", "K", "The Flintstones", "Jean Vander Pyl"));
                ll.insertSorted(new ShowCharacter("K", "K", "The Flintstones", "Jean Vander Pyl"));
                System.out.println(ll);  
        System.out.println(ll);
    }
    
    public static void testRLL3() {
        MyRobustLinkedList<ShowCharacter> ll =new MyRobustLinkedList<ShowCharacter>();
        System.out.println(ll);
        ll.insertSorted(new ShowCharacter("Fred", "Flintstone", "The Flintstones", "Alan Reed"));
        ll.insertSorted(new ShowCharacter("Jim", "Flintstone", "The Flintstones", "Alan Reed"));
        System.out.println(ll);  
        ll.insertSorted(new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"));
        System.out.println(ll);  
        ShowCharacter wilma = new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"); 
        System.out.println("wj" + wilma.compareTo(new ShowCharacter("Jim", "Flintstone", "The Flintstones", "Alan Reed")));
        System.out.println("wf" + wilma.compareTo(new ShowCharacter("Fred", "Flintstone", "The Flintstones", "Alan Reed")));
        ll.insertSorted(new ShowCharacter("Wilma", "Flintstone", "The Flintstones", "Jean Vander Pyl"));
        System.out.println(ll);  
    }
    
    public static void testLL2() {
        
    }
}