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

    //give the length of list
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
        System.out.printf(" %-4s | %-16s | %-28s | %-4s | %-5s%n","ID","CUSTOMER NAME","MOVIE","SEAT","TIME");
        System.out.println("------+------------------+------------------------------+------+-------");

        //traverse through the list
        //start from head
        TicketNode temp=head;
        while(temp!=null){
            Ticket ticket=temp.data;
            System.out.printf(" %-3d | %-16s | %-28s | %-4s | %-5s%n",ticket.getTicketId(),ticket.getCustomerName(),ticket.getMovieName(),ticket.getSeatNumber(),ticket.getShowTime());
            //move to the next ticket
            temp=temp.next;
        }
    }
    //check if list is empty
    public boolean isEmpty(){
        return head==null;
    }

    //keep the list as an array
    public Ticket[] toArray(){
        //create new array for list
        Ticket[] array=new Ticket[size()];
        //start from head
        TicketNode temp=head;
        //start index 0
        int i=0;
        //traverse Ticketlist
        while(temp!=null){
            //copy each ticket into array
            array[i++]=temp.data;
            //move next node
            temp=temp.next;
        }
        //return new array
        return array;
    }

    //print sorted ticketList applying a merge sort on array
    public void printTicketsSortedByShowTime(){
        //find the array size from linked list
        Ticket[] tickets=toArray();
        if(size()==0){
            System.out.println("There is no tickets in the list");
            return;
        }
        //sort array using mergeSortArray method
        mergeSortArray(tickets,0,tickets.length-1);
        //print sorted array
        System.out.printf(" %-3s | %-16s | %-23s | %-4s | %s%n","ID","CUSTOMER NAME","MOVIE","SEAT","TIME");
        System.out.println(" ----+------------------+-------------------------+------+------");
        for(Ticket ticket:tickets){
            System.out.printf(" %-3s | %-16s | %-23s | %-4s | %s%n",ticket.getTicketId(),ticket.getCustomerName(),ticket.getMovieName(),ticket.getSeatNumber(),ticket.getShowTime());
        }
    }

    //divides an array into two parts left and right
    private void mergeSortArray(Ticket[] arr,int left,int right){
        //base case:if array has 1 element or invalid
        if(left>=right){
            return;
        }
        //find the mid to split array for equal parts
        int mid=(left+right)/2;
        //recursively sort left part
        mergeSortArray(arr,left,mid);
        //recursively sort right part
        mergeSortArray(arr,mid+1,right);
        //merge left and right parts
        mergeArray(arr,left,mid,right);
    }

    //merges two parts into single array
    public void mergeArray(Ticket[] arr,int left,int mid,int right){
        int leftSize=mid-left+1;
        int rightSize=right-mid;
        //create temporary arrays for left and right arrays
        Ticket[] tempArrayLeft=new Ticket[leftSize];
        Ticket[] tempArrayRight=new Ticket[rightSize];
        //copy values into temporary arrays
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
            //comparing strings with compareTo
            if(tempArrayLeft[i].getShowTime().compareTo(tempArrayRight[j].getShowTime())<=0 ){
                //if left ticket earlier or equal
                arr[k++]=tempArrayLeft[i++];//assign kth index and increase k
            }else{
                //otherwise pick the right ticket
                arr[k++]=tempArrayRight[j++];
            }
        }
        //copy any remaining elements
        while(i<leftSize){
            arr[k++]=tempArrayLeft[i++];
        }
        while(j<rightSize){
            arr[k++]=tempArrayRight[j++];
        }
    }

    //convert string to long
    public long parseShowTimeToLong(String showTime) {
        if (showTime == null) {
            return Long.MAX_VALUE;
        }
        //Splitting the string using array
        //before and after the ":"
        String[] parts = showTime.trim().split(":");
        long hour = 0;
        for (int i = 0; i < parts[0].length(); i++) {
            //turning ASCII char into its numeric value by subtracting '0'
            //moving the digit with *10
            hour = hour * 10 + (parts[0].charAt(i) - '0');
        }
        long minute = 0;
        for (int i = 0; i < parts[1].length(); i++) {
            //turning ASCII char into its numeric value by subtracting '0'
            minute = minute * 10 + (parts[1].charAt(i) - '0');
        }
        //merge them into a single value
        return hour * 60 + minute;

    }

    //creativity methods
    //check if it is already added sessions or not
    private boolean currentSessions(String[] sessions, int size, String target){
        if(target==null){
            return false;
        }
        //check every movie in movies
        for(int i=0;i<size;i++){
            //if it is valid return true
            if(target.equals(sessions[i])){
                return true;
            }
        }
        return false;
    }
    // Film ve saati tek anahtarda birleştirir (ör. "Dune @ 14:30")
    private String buildSessionKey(Ticket ticket) {
        if (ticket == null || ticket.getMovieName() == null) {
            return null;
        }
        //check if time is null or not
        String time;
        if(ticket.getShowTime()!=null){
            time=ticket.getShowTime().trim();
        }else{
            time="N/A";
        }
        return ticket.getMovieName() + " @ " + time;
    }

    //find the showTime only and return
    private String extractShowTime(String sessionKey){
        if(sessionKey==null){
            return null;
        }
        //find the first index of " @ "
        int idx=sessionKey.lastIndexOf(" @ ");
        if(idx>=0){
            return sessionKey.substring(idx+3).trim();
        }else{
            return null;
        }
    }
    //sort sessions by show time with bubble sort
    public void sortSessionsByTime(String[] sessions,int count){
        for(int i=0;i<count-1;i++){
            //last i th elements already sorted so move others
            for(int j=0;j<count-1-i;j++){
                //take the show times
                long t1=parseShowTimeToLong(extractShowTime(sessions[j]));
                long t2=parseShowTimeToLong(extractShowTime(sessions[j+1]));
                if(t1>t2||(t1==t2&& sessions[j].compareTo(sessions[j+1])>0)){
                    //if t1 bigger than t2 or equal swap
                    String temp=sessions[j];
                    sessions[j]=sessions[j+1];
                    sessions[j+1]=temp;
                }
            }
        }
    }
    //find unique movies on the linked list and create seating map each of them
    public void mappingSeatsBySession(char maxRow, int maxColm,ConsoleView view){
        if(isEmpty()){//if there is no active tickets
            System.out.println("There is no active tickets in the list");
            return;
        }
        //if letter is lowercase change all to uppercase
        char normalMaxRow=Character.toUpperCase(maxRow);
        //check letter is valid or not and column
        if(normalMaxRow<'A'|| normalMaxRow>'Z'||maxColm<=0){
            System.out.println("Invalid row number.");
            return;
        }
        //store movie name using array
        String[] sessions=new String[size()];
        int sessionCount=0;

        TicketNode curr=head;
        while(curr!=null){
            String key=buildSessionKey(curr.data);
            //if it is not in the sessions
            if(key!=null && !currentSessions(sessions,sessionCount,key)){
                //add and increase
                sessions[sessionCount++]=key;
            }
            //move the next
            curr=curr.next;
        }
        //sort by the session time
        sortSessionsByTime(sessions,sessionCount);

        //print seats maps for every session
        for(int i=0; i<sessionCount;i++){
            mappingSeatsForSession(sessions[i],normalMaxRow,maxColm,view);
            System.out.println();
        }
    }


    //returning available seats for waiting customer
    public String findFirstAvailableSeat(String movieName,String showTime,char maxRow,int maxColm){
        char normalMaxRow=Character.toUpperCase(maxRow);
        if(movieName==null||showTime==null||normalMaxRow<'A'|| normalMaxRow>'Z'||maxColm<=0){
            return null;
        }
        //creating session map using empty seats
        int rows=(normalMaxRow-'A')+1;
        boolean[][] occupied=new boolean[rows][maxColm];
        //seans that we find change the format using @
        String target=movieName.trim()+" @ "+showTime.trim();

        //traverse active tickets and find occupied seats
        TicketNode curr=head;
        while(curr!=null){
            String key=buildSessionKey(curr.data);
            //session time equals the key
            if(target.equals(key)){
                //get seat number
                String seat=curr.data.getSeatNumber();
                //seat number must include number and letter
                if(seat!=null && seat.length() >=2){
                    //find row number
                    int rowIdx=Character.toUpperCase(seat.charAt(0))-'A';
                    int colm=0;
                    //find the every number in seat number
                    for(int i=0;i<seat.length();i++){
                        char ch=seat.charAt(i);
                        //if it is number or not
                        if(ch>='0' && ch<='9'){
                            //convert char to int
                            colm=colm*10+(ch-'0');
                        }
                    }
                    //for index
                    int colIdx=colm-1;

                    //boundary check
                    if(rowIdx>=0 && rowIdx<rows && colIdx>=0 && colIdx<maxColm){
                        //mark it (occupied)
                        occupied[rowIdx][colIdx]=true;
                    }
                }
            }
            //move next
            curr=curr.next;
        }
        //then traverse session to finding available seat
        for(int r=0;r<rows;r++){
            for(int c=0;c<maxColm;c++){
                if(!occupied[r][c]){
                    //return the available seat number
                    return ""+(char)('A'+r)+(c+1);
                }
            }
        }
        //if session is full
        return null;
    }
    //only for one session
    public void mappingSeatsForSession(String sessionKey,char maxRow, int maxColm,ConsoleView view){
        char normalMaxRow=Character.toUpperCase(maxRow);
        if(normalMaxRow<'A'|| normalMaxRow>'Z'||maxColm<=0){
            System.out.println("Invalid row number");
            return;
        }
        //for the coloring
        ConsoleView safeView;
        if(view!=null){
            safeView=view;
        }else{
            safeView=new ConsoleView(false);
        }
        //find row length
        int rows=(normalMaxRow-'A')+1;
        //create matrices
        boolean[][] occupied=new boolean[rows][maxColm];
        //keep booked ticket number
        int booked=0;
        //traverse list
        TicketNode curr=head;
        while(curr!=null){
            String key=buildSessionKey(curr.data);
            //find movie session in sessions
            if(sessionKey!=null && sessionKey.equals(key)){
                String seat=curr.data.getSeatNumber();
                if(seat!=null && seat.length()>=2){
                    int rowIndex=Character.toUpperCase(seat.charAt(0))-'A';

                    int column=0;
                    //convert char to int for column
                    for(int i=1;i<seat.length();i++){
                        char ch=seat.charAt(i);
                        if(ch>='0'&& ch<='9'){
                            column=column*10+(ch-'0');
                        }
                    }
                    //-1 for index
                    int colIndex=column-1;
                    //check boundary
                    if(rowIndex<0 || rowIndex>=rows||colIndex<0||colIndex>=maxColm){
                        System.out.println("WARNING! Seat "+seat+" for ticket "+curr.data.getTicketId()+" ("+sessionKey+") is invalid.");
                    }else if(!occupied[rowIndex][colIndex]){
                        occupied[rowIndex][colIndex]=true;
                        //if it is selled increase booked
                        booked++;
                    }
                }
            }
            //move next
            curr=curr.next;
        }
        //for finding %occupancy
        //find total seats number
        int totalSeats=rows*maxColm;
        double occupancy=(booked*100.0)/totalSeats;
        int aisleAfter=maxColm/2;
        //find movie name and time from sessionKey
        String movieName=sessionKey;
        String showTime="N/A";
        int separatorIdx;
        if(sessionKey!=null){
            separatorIdx=sessionKey.lastIndexOf(" @ ");
        }else{
            separatorIdx=-1;
        }
        if(separatorIdx>=0){
            movieName=sessionKey.substring(0,separatorIdx).trim();
            showTime=sessionKey.substring(separatorIdx+3).trim();
        }
        //for header create box
        int boxWidth=54;
        String rawHeader="MOVIE: "+movieName+" | SHOW TIME: "+showTime;
        if(rawHeader.length()>boxWidth-4){
            // if it is not fit in put  ...
            rawHeader=rawHeader.substring(0,boxWidth-7)+"...";
        }

        String border="+"+safeView.repeat("-",boxWidth)+"+";
        String headerLine=String.format("| %-"+(boxWidth-2)+"s |",rawHeader);

        //colorizing
        System.out.println(safeView.colorize(border,ConsoleView.PINK));
        System.out.println(safeView.colorize(headerLine,ConsoleView.BRIGHT_PINK));
        System.out.println(safeView.colorize(border,ConsoleView.PINK));

        System.out.print("    ");
        //printing column
        for(int c=1;c<=maxColm;c++){
            //after every 4 column put "|" hall
            if( c==aisleAfter+1 && maxColm>=4){
                System.out.print("| ");
            }
            //for even
            if(c<10){
                System.out.print(" "+c+"  ");
            }else{
                //for odd
                System.out.print(c+"  ");
            }
        }
        System.out.println();
        //print rows
        for(int r=0;r<rows;r++){
            System.out.printf("%c   ", (char) ('A' + r));
            for(int c=0;c<maxColm;c++){
                if(c==aisleAfter&& maxColm>=4){
                    System.out.print("| ");
                }
                String cell;
                //if occupied put * in it
                if(occupied[r][c]){
                    cell=safeView.colorize("(*)",ConsoleView.BRIGHT_YELLOW);
                }else{
                    cell=safeView.colorize("( )",ConsoleView.DIM);
                }
                System.out.print(cell+ " ");
            }
            System.out.println();
        }
        System.out.println(safeView.colorize(safeView.repeat("-",boxWidth+2),ConsoleView.DIM));
        //for %occupancy
        System.out.printf("Occupancy: %d/%d (%.1f%%) %s%n",booked,totalSeats,occupancy,safeView.occupancyBar(booked,totalSeats,20));
    }
}
