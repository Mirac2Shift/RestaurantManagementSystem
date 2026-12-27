package CodeGenerator;

public class RezervationTime {
    public static final int SESSINO_DURATION=75;
    private String customerName;
    private String tableId;
    private String date;
    private int startMinute;
    private double totalAmount;
    private String checkInCode;
    private String checkOutCode;
    private boolean checkedIn;
    private boolean checkedOut;
    private int passedTime;

    public RezervationTime(String customerName, String tableId, String date, int startMinute, double totalAmount){
        this.customerName = customerName;
        this.tableId = tableId;
        this.date = date;
        this.startMinute = startMinute;
        this.totalAmount = totalAmount;
        this.checkInCode = CodeMaker.CheckInCode();
        this.checkOutCode = CodeMaker.CheckOutCode();
        this.checkedIn = false;
        this.checkedOut = false;
        this.passedTime = 0;
    }

    public void chechIn(){
        this.checkedIn = true;
        this.passedTime = 0;
    }
    public void checkOut(){
        this.checkedOut = true;
    }
    public void advancedTime(int minutes){
        if(checkedIn && !checkedOut)
            this.passedTime += minutes;
    }
    public boolean isTimeExpired(){
        return this.passedTime >= SESSINO_DURATION;  
    }
    public int getRemainingMinute(){
        int remaining = SESSINO_DURATION - this.passedTime;
        return Math.max(0, remaining); 
    }
    public String getCustomerName() { return customerName; }
    public String getTableId() { return tableId; }
    public String getDate() { return date; }
    public int getStartMinute() { return startMinute; }
    public double getTotalAmount() { return totalAmount; }
    public String getCheckInCode() { return checkInCode; }
    public String getCheckOutCode() { return checkOutCode; }
    public boolean isCheckedIn() { return checkedIn; }
    public boolean isCheckedOut() { return checkedOut; }
    public int getElapsedMinutes() { return passedTime; }
}

