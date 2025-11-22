package Jules_26498.q5;

import com.vehicle.rental.RentalDataException;

//Entity Class
class Entity {
private int id;
private String createdDate;
private String updatedDate;

public Entity(int id, String createdDate, String updatedDate) throws RentalDataException {
   if (id <= 0) throw new RentalDataException("ID must be greater than 0");
   if (createdDate == null || createdDate.isEmpty()) throw new RentalDataException("Created date cannot be empty");
   if (updatedDate == null || updatedDate.isEmpty()) throw new RentalDataException("Updated date cannot be empty");
   
   this.id = id;
   this.createdDate = createdDate;
   this.updatedDate = updatedDate;
}

public int getId() { return id; }
public String getCreatedDate() { return createdDate; }
public String getUpdatedDate() { return updatedDate; }

public void setId(int id) throws RentalDataException {
   if (id <= 0) throw new RentalDataException("ID must be greater than 0");
   this.id = id;
}

public void setUpdatedDate(String updatedDate) throws RentalDataException {
   if (updatedDate == null || updatedDate.isEmpty()) throw new RentalDataException("Updated date cannot be empty");
   this.updatedDate = updatedDate;
}

@Override
public String toString() {
   return "ID: " + id + ", Created: " + createdDate + ", Updated: " + updatedDate;
}
}