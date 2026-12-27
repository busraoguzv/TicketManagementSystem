public class SeatQueue {
    //Node class for queue
    private class SeatRequestNode{
        SeatRequest data;
        SeatRequestNode next;
        //constructor for Node
        SeatRequestNode(SeatRequest data){
            this.data=data;
            this.next=null;
        }
    }
    private SeatRequestNode front;
    private SeatRequestNode rear;
    private int size;

    //constuctor for queue
    public SeatQueue(){
        //initialize front, size and rear
        this.front=null;
        this.rear=null;
        this.size=0;
    }
    //add end (rear) a new Node
    public void enqueue(SeatRequest request){
        //create new Node
        SeatRequestNode newNode=new SeatRequestNode(request);
        //check is empty
        if(isEmpty()){
            //set rear and front to new Node
            front=rear=newNode;
        }else{
            //otherwise connect rear and node
            rear.next=newNode;
            //update rear
            rear=newNode;
        }
        //increase size
        size++;
    }
    //
    public SeatRequest dequeue(){
        //check if it is empty
        if(isEmpty()){
            System.out.println("Queue is empty!");
            return null;
        }
        //store removed seat info
        SeatRequest removedSeat=front.data;
        //move front to the next
        front=front.next;
        //check if front becomes null
        if(front==null){
            //set rear to null
            rear=null;
        }
        //decrease the size
        size--;
        //return the removed
        return removedSeat;
    }

    //for finding size of queue
    public int size(){
        return size;
    }

    //print queue
    public void printQueue(){
        //check if it is empty
        if(isEmpty()){
            System.out.println("Waiting queue is empty!");
            return;
        }
        System.out.printf("  %-5s | %-18s | %-23s | %-12s | %s%n","ID","CUSTOMER NAME","MOVIE","REQUEST TIME","ORDER");
        System.out.println("  ------+--------------------+-------------------------+--------------+-------");
        //start from front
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
