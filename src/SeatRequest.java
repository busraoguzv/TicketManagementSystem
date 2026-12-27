public class SeatRequest {
    //instance variables
    private int customerId;
    private String movieName;
    private long requestTime;
    private String customerName;

    //a parametrized constructor
    //that accepts customerId,movieName and requestTime as parameters
    public SeatRequest(int customerId,String movieName,long requestTime,String customerName) {
        this.customerId=customerId;
        this.movieName=movieName;
        this.requestTime=requestTime;
        this.customerName=customerName;   }

    //getter methods
    public int getCustomerId(){
        return customerId;
    }
    public String getMovieName(){
        return movieName;
    }
    public long getRequestTime(){return requestTime;}
    public String getCustomerName(){return customerName;}

    //convert long to string
    public String getFormattedRequestTime(){
        long hour = requestTime/100;
        long min = requestTime%100;
        return String.format("%02d:%02d",hour,min);
    }
    //setter methods
    public void setCustomerId(int customerId){
        this.customerId=customerId;
    }
    public void setMovieName(String movieName){
        this.movieName=movieName;
    }
    public void setRequestTime(long requestTime){
        this.requestTime=requestTime;
    }
    public void setCustomerName(String customerName){this.customerName=customerName;}

    //toString method for printing the customer's request
    public String toString(){
        return String.format(" %-5d | %-16s | %-23s | %s",customerId,customerName,movieName,getFormattedRequestTime());

    }
}
