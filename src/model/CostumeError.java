package model;

import java.io.Serializable;

public class CostumeError implements Serializable {
    private int id;
    private String name;
    private float defaultFine;

    public CostumeError() {
        super();
    }

    public CostumeError(int id, String name, float defaultFine) {
        super();
        this.id = id;
        this.name = name;
        this.defaultFine = defaultFine;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getDefaultFine() { return defaultFine; }
    public void setDefaultFine(float defaultFine) { this.defaultFine = defaultFine; }
}
