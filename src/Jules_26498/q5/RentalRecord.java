package Jules_26498.q5;

import com.vehicle.rental.Invoice;
import com.vehicle.rental.RentalDataException;

//RentalRecord Class (Final)
final class RentalRecord extends Invoice {
public RentalRecord(int id, String createdDate, String updatedDate, String companyName,
                  String address, String phoneNumber, String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  String rentalDate, String returnDate, int rentalDays,
                  double penaltyCharge, String paymentMode, String transactionId) throws RentalDataException {
   super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName,
         locationCode, vehicleType, registrationNumber, dailyRate, customerName,
         licenseNumber, contactNumber, rentalDate, returnDate, rentalDays,
         penaltyCharge, paymentMode, transactionId);
}

public double calculateTotalCharge() {
   return getRentalCharge() + getPenaltyCharge();
}

public void displayRentalDetails() {
   System.out.println("\n=== VEHICLE RENTAL SYSTEM - RENTAL DETAILS ===");
   System.out.println("Company: " + getCompanyName());
   System.out.println("Branch: " + getBranchName() + " (" + getLocationCode() + ")");
   System.out.println("Vehicle: " + getVehicleType() + " (" + getRegistrationNumber() + ")");
   System.out.println("Daily Rate: $" + getDailyRate());
   System.out.println("Customer: " + getCustomerName());
   System.out.println("License: " + getLicenseNumber());
   System.out.println("Contact: " + getContactNumber());
   System.out.println("Rental Period: " + getRentalDate() + " to " + getReturnDate());
   System.out.println("Rental Days: " + getRentalDays());
   
   System.out.println("\n--- Charges Breakdown ---");
   System.out.println("Rental Charge: $" + getRentalCharge());
   System.out.println("Penalty Charge: $" + getPenaltyCharge());
   System.out.println("Total Charge: $" + calculateTotalCharge());
   
   System.out.println("\n--- Payment Information ---");
   System.out.println("Payment Mode: " + getPaymentMode());
   System.out.println("Transaction ID: " + getTransactionId());
   System.out.println("=============================================");
}
}