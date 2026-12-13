public class TicketList {
    //
    public class TicketNode{
        Ticket data;
        TicketNode next;

        public TicketNode(Ticket data){
            this.data=data;
            this.next=null;
        }
    }

    //instance variable
    private TicketNode head;

    //constructor:head should be initialized to null
    public TicketList(){
        this.head=null;
    }

    //add a new ticket reservation to the list
    public void addTicket(Ticket t){
        TicketNode newTicket=new TicketNode(t);
        if(isEmpty()){
            head=newTicket;
        }else{
            TicketNode temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newTicket;
        }
    }
    //remove a ticket reserved to the list
    public Ticket removeTicket(int id){
        //if the list is empty
        if(isEmpty()){
            return null;
        }
        //Otherwise, traverse the list
        //start from head
        TicketNode current=head;
        //create a new node for previous
        TicketNode prev=null;
        while(current!=null && current.data.getTicketId()!=id){
            //keep the previous
            prev=current;
            current=current.next;
        }
        //if id is not in the list
        if(current==null) {
            return null;
        }
        Ticket removedTicket=current.data;
        if(prev==null){
            //if the  node is head
            head=current.next;
        }else{
            //link the previous node and after the current
            prev.next=current.next;
        }
        //return the removed ticket
        return removedTicket;
    }

    //search for a reserved ticket
    //and return ticket's information
    public Ticket findTicket(int id){
        //if list is empty
        if(head==null){
            return null;
        }
        //otherwise traverse the list from head
        TicketNode current=head;
        while(current!=null){
            //check if its id equal
            if(current.data.getTicketId()==id){
                return  current.data;
            }
            //if not found move next
            current=current.next;
        }
        //if id is not in the list
        //id is not found
        return null;
    }
    public int size(){
        int count=0;
        TicketNode curr=head;
        while(curr!=null){
            count++;
            curr=curr.next;
        }
        return count;
    }
    //print all tickets currently in the list
    public void printList(){
        //check if is empty
        if(isEmpty()){
            System.out.println("There is no tickets in the list");
            return;
        }
        //traverse through the list
        //start from head
        TicketNode temp=head;
        while(temp!=null){
            System.out.println(temp.data.getTicketId());
            //move to the next ticket
            temp=temp.next;
        }
    }
    public boolean isEmpty(){
        return head==null;
    }
    public void printTicketsSortedByShowTime(){
        int count=size();
        if(count==0){
            System.out.println("There is no tickets in the list");
            return;
        }
        Ticket[] arr=new Ticket[count];
        TicketNode temp=head;
        int index=0;
        while(temp!=null){
            arr[index]=temp.data;
            temp=temp.next;
        }
        mergeSortArray(arr,0,arr.length-1);
        System.out.println("Tickets sorted by show time:");
        for(Ticket ticket:arr){
            System.out.println("Ticket Id:"+ticket.getTicketId()+"| Show Time: "+ticket.getShowTime());
        }
    }
    private void mergeSortArray(Ticket[] arr,int left,int right){
        if(left>=right){
            return;
        }
        int mid=(left+right)/2;
        mergeSortArray(arr,left,mid);
        mergeSortArray(arr,mid+1,right);
        mergeArray(arr,left,mid,right);
    }
    public void mergeArray(Ticket[] arr,int left,int mid,int right){
        int leftSize=mid-left+1;
        int rightSize=right-mid;
        Ticket[] tempArrayLeft=new Ticket[leftSize];
        Ticket[] tempArrayRight=new Ticket[rightSize];
        for(int i=0;i<leftSize;i++){
            tempArrayLeft[i]=arr[left+i];
        }
        for(int j=0;j<rightSize;j++){
            tempArrayRight[j]=arr[mid+j+1];
        }
        //index variables for both arrays and the original array
        int i=0;
        int j=0;
        int k=left;
        while(i<leftSize && j<rightSize){
            if(tempArrayLeft[i].getShowTime() <= tempArrayRight[j].getShowTime()){
                arr[k++]=tempArrayLeft[i++];
            }else{
                arr[k++]=tempArrayRight[j++];
            }
        }
        //copy any remaning elements
        while(i<leftSize){
            arr[k++]=tempArrayLeft[i++];
        }
        while(j<rightSize){
            arr[k++]=tempArrayRight[j++];
        }
    }

}
