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
        System.out.printf("  %-9s | %-16s | %-5s | %s%n","ID","CUSTOMER NAME","TIME","POSITION");
        System.out.println(" -----------+------------------+-------+---------");

        //start from the top
        Node current=top;
        //with boolean understand if it is top
        boolean isTop=true;
        //traverse every element
        while(current!=null){
            CancellationRecord record=current.data;
            //find the position of record
            String position;
            //if there is only one record
            if(isTop && current.next==null){
                position="TOP/BASE";
            }
            //if the record is last one
            else if(isTop){
                position="TOP";
            }
            //if the record is first
            else if(current.next==null){
                position="BASE";
            }
            //if the record int the middle
            else{
                position="MIDDLE";
            }
            System.out.printf("  %-9d | %-16s | %-5s | %s%n",record.getTicketId(),record.getCustomerName(),record.getFormattedCancellationTime(),position);
            current=current.next;
            //after the first loop top is false
            isTop=false;
        }
    }
}

