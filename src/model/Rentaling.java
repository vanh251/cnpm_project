package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Rentaling implements Serializable {
    private int id;
    private Date rentalDate;
    private String note;
    private float subTotal;
    private Customer customer;
    private Staff staff;
    private ArrayList<RentedCostume> costumes;
    private ArrayList<RentalCollateral> rentalCollaterals;

    public Rentaling() {
        super();
        this.costumes = new ArrayList<>();
        this.rentalCollaterals = new ArrayList<>();
    }

    public Rentaling(Date rentalDate, String note, float subTotal, Customer customer, Staff staff, ArrayList<RentedCostume> costumes, ArrayList<RentalCollateral> rentalCollaterals) {
        super();
        this.rentalDate = rentalDate;
        this.note = note;
        this.subTotal = subTotal;
        this.customer = customer;
        this.staff = staff;
        this.costumes = costumes != null ? costumes : new ArrayList<>();
        this.rentalCollaterals = rentalCollaterals != null ? rentalCollaterals : new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public float getSubTotal() { return subTotal; }
    public void setSubTotal(float subTotal) { this.subTotal = subTotal; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }
    public ArrayList<RentedCostume> getCostumes() { return costumes; }
    public void setCostumes(ArrayList<RentedCostume> costumes) { this.costumes = costumes; }
    public ArrayList<RentalCollateral> getRentalCollaterals() { return rentalCollaterals; }
    public void setRentalCollaterals(ArrayList<RentalCollateral> rentalCollaterals) { this.rentalCollaterals = rentalCollaterals; }
}
