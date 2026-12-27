public class CancellationRecord {
    //instance variables
    private int ticketId;
    private String customerName;
    private long cancellationTime;

    //a parametrized constructor
    public CancellationRecord(int ticketId,String customerName,long cancellationTime) {
        this.ticketId=ticketId;
        this.customerName=customerName;
        this.cancellationTime=cancellationTime;
    }
    //getter methods
    public int getTicketId() {
        return ticketId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public long getCancellationTime() {
        return cancellationTime;
    }

    //convert long to HH:mm format
    public String getFormattedCancellationTime(){
        long hour=cancellationTime/100;
        long min=cancellationTime%100;
        return  String.format("%02d:%02d",hour,min);
    }
    //setter method
    public void setTicketId(int ticketId){
        this.ticketId=ticketId;
    }
    public void setCustomerName(String customerName){
        this.customerName=customerName;
    }
    public void setCancellationTime(long cancellationTime){
        this.cancellationTime=cancellationTime;
    }
    @Override
    //to string method for printing the cancellation record
    public String toString() {
        return String.format(" %-9d | %-16s | %s",ticketId,customerName,getFormattedCancellationTime());
    }
}
