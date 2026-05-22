package model;

import java.io.Serializable;

public class ReturnError implements Serializable {
    private int id;
    private float actualFine;
    private String note;
    private CostumeError error;

    public ReturnError() {
        super();
    }

    public ReturnError(float actualFine, String note, CostumeError error) {
        super();
        this.actualFine = actualFine;
        this.note = note;
        this.error = error;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public float getActualFine() { return actualFine; }
    public void setActualFine(float actualFine) { this.actualFine = actualFine; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public CostumeError getError() { return error; }
    public void setError(CostumeError error) { this.error = error; }
}