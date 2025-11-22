package Jules_26498.q5;

//Main Class
import java.util.Scanner;

public class VehicleRentalSystem {
public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   
   try {
       System.out.println("=== VEHICLE RENTAL SYSTEM ===");
       
       // Input data
       System.out.print("Enter Company Name: ");
       String companyName = scanner.nextLine();
       
       System.out.print("Enter Company Address: ");
       String address = scanner.nextLine();
       
       System.out.print("Enter Company Phone (10 digits): ");
       String phoneNumber = scanner.nextLine();
       
       System.out.print("Enter Branch Name: ");
       String branchName = scanner.nextLine();
       
       System.out.print("Enter Location Code: ");
       String locationCode = scanner.nextLine();
       
       System.out.print("Enter Vehicle Type: ");
       String vehicleType = scanner.nextLine();
       
       System.out.print("Enter Registration Number: ");
       String registrationNumber = scanner.nextLine();
       
       System.out.print("Enter Daily Rate: $");
       double dailyRate = scanner.nextDouble();
       scanner.nextLine();
       
       System.out.print("Enter Customer Name: ");
       String customerName = scanner.nextLine();
       
       System.out.print("Enter License Number: ");
       String licenseNumber = scanner.nextLine();
       
       System.out.print("Enter Contact Number: ");
       String contactNumber = scanner.nextLine();
       
       System.out.print("Enter Rental Date (YYYY-MM-DD): ");
       String rentalDate = scanner.nextLine();
       
       System.out.print("Enter Return Date (YYYY-MM-DD): ");
       String returnDate = scanner.nextLine();
       
       System.out.print("Enter Rental Days: ");
       int rentalDays = scanner.nextInt();
       scanner.nextLine();
       
       System.out.print("Enter Penalty Charge: $");
       double penaltyCharge = scanner.nextDouble();
       scanner.nextLine();
       
       System.out.print("Enter Payment Mode: ");
       String paymentMode = scanner.nextLine();
       
       System.out.print("Enter Transaction ID: ");
       String transactionId = scanner.nextLine();
       
       // Create RentalRecord object
       RentalRecord rental = new RentalRecord(
           1, "2024-01-01", "2024-01-15", companyName, address, phoneNumber,
           branchName, locationCode, vehicleType, registrationNumber, dailyRate,
           customerName, licenseNumber, contactNumber, rentalDate, returnDate,
           rentalDays, penaltyCharge, paymentMode, transactionId
       );
       
       // Display rental details
       rental.displayRentalDetails();
       
   } catch (RentalDataException e) {
       System.out.println("Error: " + e.getMessage());
   } catch (Exception e) {
       System.out.println("Unexpected error: " + e.getMessage());
   } finally {
       scanner.close();
   }
}
}