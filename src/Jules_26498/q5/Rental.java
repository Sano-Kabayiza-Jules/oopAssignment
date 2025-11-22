package Jules_26498.q5;

import com.vehicle.rental.Customer;
import com.vehicle.rental.RentalDataException;

//Rental Class
class Rental extends Customer {
private String rentalDate;
private String returnDate;
private int rentalDays;

public Rental(int id, String createdDate, String updatedDate, String companyName,
            String address, String phoneNumber, String branchName, String locationCode,
            String vehicleType, String registrationNumber, double dailyRate,
            String customerName, String licenseNumber, String contactNumber,
            String rentalDate, String returnDate, int rentalDays) throws RentalDataException {
   super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName,
         locationCode, vehicleType, registrationNumber, dailyRate, customerName,
         licenseNumber, contactNumber);
   
   if (rentalDays <= 0) throw new RentalDataException("Rental days must be greater than 0");
   
   this.rentalDate = rentalDate;
   this.returnDate = returnDate;
   this.rentalDays = rentalDays;
}

public String getRentalDate() { return rentalDate; }
public String getReturnDate() { return returnDate; }
public int getRentalDays() { return rentalDays; }

@Override
public String toString() {
   return super.toString() + ", Rental Date: " + rentalDate + ", Return Date: " + returnDate + 
          ", Rental Days: " + rentalDays;
}
}