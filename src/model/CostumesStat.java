package model;

import java.io.Serializable;

public class CostumesStat extends Costume implements Serializable {
    private int totalNumberOfRental;
    private float totalRevenue;

    public CostumesStat() {
        super();
    }

    public CostumesStat(String name, String model, String category, float rentalPrice, int stockQuantity, int availableQuantity, int totalNumberOfRental, float totalRevenue) {
        super(name, model, category, rentalPrice, stockQuantity, availableQuantity);
        this.totalNumberOfRental = totalNumberOfRental;
        this.totalRevenue = totalRevenue;
    }

    public int getTotalNumberOfRental() { return totalNumberOfRental; }
    public void setTotalNumberOfRental(int totalNumberOfRental) { this.totalNumberOfRental = totalNumberOfRental; }
    public float getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(float totalRevenue) { this.totalRevenue = totalRevenue; }
}