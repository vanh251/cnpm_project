package model;

import java.io.Serializable;

public class Collateral implements Serializable {
    private int id;
    private String type;
    private String status;
    private float value;

    public Collateral() {
        super();
    }

    public Collateral(String type, String status, float value) {
        super();
        this.type = type;
        this.status = status;
        this.value = value;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public float getValue() { return value; }
    public void setValue(float value) { this.value = value; }
}