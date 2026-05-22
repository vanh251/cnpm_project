package model;

import java.io.Serializable;
import java.util.Date;

public class ReturnCollateral implements Serializable {
    private int id;
    private float returnedAmount;
    private float remainingAmount;
    private String note;
    private String status;
    private Date returnDate;
    private RentalCollateral rentalCollateral;

    public ReturnCollateral() {
        super();
    }

    public ReturnCollateral(float returnedAmount, float remainingAmount, String note, String status, Date returnDate, RentalCollateral rentalCollateral) {
        super();
        this.returnedAmount = returnedAmount;
        this.remainingAmount = remainingAmount;
        this.note = note;
        this.status = status;
        this.returnDate = returnDate;
        this.rentalCollateral = rentalCollateral;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public float getReturnedAmount() { return returnedAmount; }
    public void setReturnedAmount(float returnedAmount) { this.returnedAmount = returnedAmount; }
    public float getRemainingAmount() { return remainingAmount; }
    public void setRemainingAmount(float remainingAmount) { this.remainingAmount = remainingAmount; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public RentalCollateral getRentalCollateral() { return rentalCollateral; }
    public void setRentalCollateral(RentalCollateral rentalCollateral) { this.rentalCollateral = rentalCollateral; }
}