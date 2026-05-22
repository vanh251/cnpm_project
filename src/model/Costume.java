package model;

import java.io.Serializable;

public class Costume implements Serializable {
    private int id;
    private String name;
    private String model;
    private String category;
    private float rentalPrice;
    private int stockQuantity;
    private int availableQuantity;

    public Costume() {
        super();
    }

    public Costume(String name, String model, String category, float rentalPrice, int stockQuantity, int availableQuantity) {
        super();
        this.name = name;
        this.model = model;
        this.category = category;
        this.rentalPrice = rentalPrice;
        this.stockQuantity = stockQuantity;
        this.availableQuantity = availableQuantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public float getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(float rentalPrice) { this.rentalPrice = rentalPrice; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    public int getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(int availableQuantity) { this.availableQuantity = availableQuantity; }
}
