public class CancellationStack {
     private class Node{
        CancellationRecord data;
        Node next;
        Node(CancellationRecord data){
            this.data=data;
            this.next=null;
        }
    }
    private Node top;
     public CancellationStack(){
         top=null;
     }
     //Add a cancellation record to the top of the stack
     public void push(CancellationRecord record){
         //create a newNode
         Node newNode=new Node(record);
         //connect newNode to the top
         newNode.next=top;
         //update the top
         top=newNode;
     }
     //Remove and return the top record
     public CancellationRecord pop(){
         //check whether the stack is empty
         if(isEmpty()){
             return null;
         }
         //otherwise store the top value
         CancellationRecord removedRecord=top.data;
         //move top to the next node
         top=top.next;
         //return the stored value
         return removedRecord;
     }
     public CancellationRecord peek(){
         //control if the stack is empty
         if(isEmpty()){
             return null;
         }
         //otherwise return the data of the top
         return top.data;
     }
     //check whether the stack is empty
     public boolean isEmpty(){
         return top==null;
     }
}
