
public class CancellationStack {
    private class Node {
        CancellationRecord data;//stored cancellation record
        Node next;//reference to the next node
        //Node class for elements in stack
        Node(CancellationRecord data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node top;//top element of the stack
    private int size;//size of stack
    //initializes an empty stack
    public CancellationStack() {
        this.top=null;
        this.size=0;
    }
    //control the stack empty or not
    public boolean isEmpty() {
        return top==null;
    }
    //return the size of stack
    public int size() {
        return size;
    }
    //Add a cancellation record to the top of the stack
    public void push(CancellationRecord record){
        //create a new Node
        Node newNode=new Node(record);
        //connect newNode to the top
        newNode.next=top;
        //update the top
        top=newNode;
        //increase the size value
        size++;
    }
    //Remove and return the top record
    public CancellationRecord pop(){
        //check whether the stack is empty
        if(isEmpty()){
            return null;
        }
        //otherwise store the top value
        CancellationRecord removed=top.data;
        //move top to the next node
        top=top.next;
        //decrease the size
        size--;
        //return the stored value
        return removed;
    }
    //view the most recent cancellation without removing it
    public CancellationRecord peek(){
        //control if the stack is empty
        if(isEmpty()){
            return null;
        }
        //otherwise return the data of the top
        return top.data;
    }
    //print every elements in stack
    public void printStack(){
        //check the stack is empty or not
        if(isEmpty()){
            System.out.println("Cancellation stack is empty.");
            return;
        }
        //start from the top
        Node current=top;
        //traverse every element
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}

