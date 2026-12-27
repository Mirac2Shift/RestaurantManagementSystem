package CodeGenerator;
import TableRezervation.Reservation;
import java.util.ArrayList;
import java.util.Scanner;

public class TimeManager {
    private ArrayList<RezervationTime> record;
    public TimeManager(){
        this.record = new ArrayList<>();
    }
    public RezervationTime createReervation(String customerName, String tableId, String date, int startMinute, double totalAmount, ArrayList<Reservation> tableReservationList){
        Reservation tableRes = new Reservation(tableId, date, startMinute, true);
        tableReservationList.add(tableRes);

        RezervationTime timeRecord = new RezervationTime(customerName, tableId, date, startMinute, totalAmount);
        record.add(timeRecord);

        System.out.println("Reservation created. Check-in: " + timeRecord.getCheckInCode() + ", Check-out: " + timeRecord.getCheckOutCode());
        return timeRecord;
    }
    public boolean chechIn(String code){
        for(RezervationTime res : record){
            if(res.getCheckInCode().equalsIgnoreCase(code.trim()) && !res.isCheckedIn()){
                res.chechIn();
                return true;
            }
        }
        return false;
    }
    public boolean checkOut(String code){
        for(RezervationTime res : record){
            if(res.getCheckOutCode().equalsIgnoreCase(code.trim()) && res.isCheckedIn() && !res.isCheckedOut()){
                res.checkOut();
                return true;
            }
        }
        return false;
    }
    public RezervationTime advanceTime(String tableId, int minutes){
        for (RezervationTime res : record) {
            if (res.getTableId().equalsIgnoreCase(tableId.trim()) && res.isCheckedIn() && !res.isCheckedOut()) {
                res.advancedTime(minutes);
                return res;
            }
        }
        return null;
    }
     public boolean checkIn(String code) {
        for (RezervationTime res : record) {
            if (res.getCheckInCode().equalsIgnoreCase(code.trim()) && !res.isCheckedIn()) {
                res.chechIn();
                return true;
            }
        }
        return false;
    }
    public void openMenu(Scanner scanner) {
        while (true) {
            System.out.println("1-Check-in  2-Advance Time  3-Check-out  0-Back");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                continue;
            }

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                System.out.print("Code: ");
                System.out.println(checkIn(scanner.nextLine()) ? "Checked in." : "Failed.");
            } else if (choice == 2) {
                System.out.print("Table ID: ");
                String tableId = scanner.nextLine();
                System.out.print("Minutes: ");
                try {
                    int minutes = Integer.parseInt(scanner.nextLine().trim());
                    RezervationTime res = advanceTime(tableId, minutes);
                    if (res != null) {
                        System.out.println("Elapsed: " + res.getElapsedMinutes() + ", Remaining: " + res.getRemainingMinute() + ", Expired: " + res.isTimeExpired());
                    } else {
                        System.out.println("Active reservation not found.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 3) {
                System.out.print("Code: ");
                System.out.println(checkOut(scanner.nextLine()) ? "Checked out." : "Failed.");
            }
        }
    }
}
