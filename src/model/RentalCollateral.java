package model;

import java.io.Serializable;

public class RentalCollateral implements Serializable {
    private int id;
    private float amount;
    private String note;
    private int quantity;
    private String status;
    private Collateral collateral;

    public RentalCollateral() {
        super();
    }

    public RentalCollateral(float amount, String note, int quantity, String status, Collateral collateral) {
        super();
        this.amount = amount;
        this.note = note;
        this.quantity = quantity;
        this.status = status;
        this.collateral = collateral;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Collateral getCollateral() { return collateral; }
    public void setCollateral(Collateral collateral) { this.collateral = collateral; }
}