public class SeatQueue {
    private class SeatRequestNode{
        SeatRequest data;
        SeatRequestNode next;
        SeatRequestNode(SeatRequest data){
            this.data=data;
            this.next=null;
        }
    }
    private SeatRequestNode front;
    private SeatRequestNode rear;
    private int size;
    public SeatQueue(){
        this.front=null;
        this.rear=null;
        this.size=0;
    }
    public void enqueue(SeatRequest request){
        SeatRequestNode newNode=new SeatRequestNode(request);
        if(isEmpty()){
            front=rear=newNode;
        }else{
            rear.next=newNode;
            rear=newNode;

        }
        size++;
    }
    public SeatRequest dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty!");
            return null;
        }
        SeatRequest removedSeat=front.data;
        front=front.next;
        if(front==null){
            rear=null;
        }
        size--;
        return removedSeat;
    }
    public int size(){
        return size;
    }

    //print queue method
    public void printQueue(){
        //check if it is empty
        if(isEmpty()){
            System.out.println("Waiting queue is empty!");
            return;
        }
        System.out.printf("  %-5s | %-18s | %-23s | %-12s | %s%n","ID","CUSTOMER NAME","MOVIE","REQUEST TIME","ORDER");
        System.out.println("  ------+--------------------+-------------------------+--------------+-------");

        SeatRequestNode temp=front;
        //for ordering requests
        int index=1;
        while(temp!=null){
            SeatRequest request=temp.data;
            //find the position of elements in the queue
            String order;
            if(temp==front&&temp.next==null){
                order="FRONT/REAR";
            }
            else if(temp==front){
                order="FRONT";
            }
            else if(temp==rear){
                order="REAR";
            }
            else{
                order="->"+index;
            }
            System.out.printf("  %-5d | %-18s | %-23s | %-12s | %s%n",request.getCustomerId(),request.getCustomerName(),request.getMovieName(),request.getFormattedRequestTime(),order);
            temp=temp.next;
            //increase index
            index++;
        }
        System.out.println();
    }
    public boolean isEmpty(){
        return front==null && rear==null;
    }
}
