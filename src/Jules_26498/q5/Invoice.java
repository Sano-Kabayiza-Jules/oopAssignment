package Jules_26498.q5;

import com.vehicle.rental.Payment;
import com.vehicle.rental.RentalDataException;

//Invoice Class
class Invoice extends Payment {
private double totalCharge;

public Invoice(int id, String createdDate, String updatedDate, String companyName,
             String address, String phoneNumber, String branchName, String locationCode,
             String vehicleType, String registrationNumber, double dailyRate,
             String customerName, String licenseNumber, String contactNumber,
             String rentalDate, String returnDate, int rentalDays,
             double penaltyCharge, String paymentMode, String transactionId) throws RentalDataException {
   super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName,
         locationCode, vehicleType, registrationNumber, dailyRate, customerName,
         licenseNumber, contactNumber, rentalDate, returnDate, rentalDays,
         penaltyCharge, paymentMode, transactionId);
   
   this.totalCharge = getRentalCharge() + getPenaltyCharge();
}

public double getTotalCharge() { return totalCharge; }

@Override
public String toString() {
   return super.toString() + ", Total Charge: $" + totalCharge;
}
}