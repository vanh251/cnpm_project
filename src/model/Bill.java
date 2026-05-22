package model;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;

public class Bill implements Serializable {
    private int id;
    private Date paymentDate;
    private String paymentType;
    private float totalCollateral;
    private float totalFine;
    private float subTotal;
    private float totalAmount;
    private String note;
    private Rentaling rentaling;
    private Staff staff;
    private ArrayList<ReturnCostume> returnCostumes;
    private ArrayList<ReturnCollateral> returnCollaterals;

    public Bill() {
        super();
        this.returnCostumes = new ArrayList<>();
        this.returnCollaterals = new ArrayList<>();
    }

    public Bill(Date paymentDate, String paymentType, float totalCollateral, float totalFine, float subTotal, float totalAmount, String note, Rentaling rentaling, Staff staff, ArrayList<ReturnCostume> returnCostumes, ArrayList<ReturnCollateral> returnCollaterals) {
        super();
        this.paymentDate = paymentDate;
        this.paymentType = paymentType;
        this.totalCollateral = totalCollateral;
        this.totalFine = totalFine;
        this.subTotal = subTotal;
        this.totalAmount = totalAmount;
        this.note = note;
        this.rentaling = rentaling;
        this.staff = staff;
        this.returnCostumes = returnCostumes != null ? returnCostumes : new ArrayList<>();
        this.returnCollaterals = returnCollaterals != null ? returnCollaterals : new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    public float getTotalCollateral() { return totalCollateral; }
    public void setTotalCollateral(float totalCollateral) { this.totalCollateral = totalCollateral; }
    public float getTotalFine() { return totalFine; }
    public void setTotalFine(float totalFine) { this.totalFine = totalFine; }
    public float getSubTotal() { return subTotal; }
    public void setSubTotal(float subTotal) { this.subTotal = subTotal; }
    public float getTotalAmount() { return totalAmount; }
    public void setTotalAmount(float totalAmount) { this.totalAmount = totalAmount; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public Rentaling getRentaling() { return rentaling; }
    public void setRentaling(Rentaling rentaling) { this.rentaling = rentaling; }
    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }
    public ArrayList<ReturnCostume> getReturnCostumes() { return returnCostumes; }
    public void setReturnCostumes(ArrayList<ReturnCostume> returnCostumes) { this.returnCostumes = returnCostumes; }
    public ArrayList<ReturnCollateral> getReturnCollaterals() { return returnCollaterals; }
    public void setReturnCollaterals(ArrayList<ReturnCollateral> returnCollaterals) { this.returnCollaterals = returnCollaterals; }
}