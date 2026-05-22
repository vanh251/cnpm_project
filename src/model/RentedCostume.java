package model;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;

public class RentedCostume implements Serializable {
    private int id;
    private float pricePerDay;
    private int quantity;
    private Date rentalDate;
    private float amount;
    private String note;
    private ArrayList<RentalError> rentalErrors;
    private Costume costume;

    public RentedCostume() {
        super();
        this.rentalErrors = new ArrayList<>();
    }

    public RentedCostume(float pricePerDay, int quantity, Date rentalDate, float amount, String note, ArrayList<RentalError> rentalErrors, Costume costume) {
        super();
        this.pricePerDay = pricePerDay;
        this.quantity = quantity;
        this.rentalDate = rentalDate;
        this.amount = amount;
        this.note = note;
        this.rentalErrors = rentalErrors != null ? rentalErrors : new ArrayList<>();
        this.costume = costume;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public float getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(float pricePerDay) { this.pricePerDay = pricePerDay; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public ArrayList<RentalError> getRentalErrors() { return rentalErrors; }
    public void setRentalErrors(ArrayList<RentalError> rentalErrors) { this.rentalErrors = rentalErrors; }
    public Costume getCostume() { return costume; }
    public void setCostume(Costume costume) { this.costume = costume; }
}