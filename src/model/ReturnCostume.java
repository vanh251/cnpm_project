package model;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;

public class ReturnCostume implements Serializable {
    private int id;
    private int quantity;
    private Date returnDate;
    private String note;
    private ArrayList<ReturnError> returnErrors;
    private RentedCostume rentedCostume;

    public ReturnCostume() {
        super();
        this.returnErrors = new ArrayList<>();
    }

    public ReturnCostume(int quantity, Date returnDate, String note, ArrayList<ReturnError> returnErrors, RentedCostume rentedCostume) {
        super();
        this.quantity = quantity;
        this.returnDate = returnDate;
        this.note = note;
        this.returnErrors = returnErrors != null ? returnErrors : new ArrayList<>();
        this.rentedCostume = rentedCostume;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public ArrayList<ReturnError> getReturnErrors() { return returnErrors; }
    public void setReturnErrors(ArrayList<ReturnError> returnErrors) { this.returnErrors = returnErrors; }
    public RentedCostume getRentedCostume() { return rentedCostume; }
    public void setRentedCostume(RentedCostume rentedCostume) { this.rentedCostume = rentedCostume; }
}