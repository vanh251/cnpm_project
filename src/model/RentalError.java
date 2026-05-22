package model;

import java.io.Serializable;

public class RentalError implements Serializable {
    private int id;
    private String note;
    private CostumeError error;

    public RentalError() {
        super();
    }

    public RentalError(String note, CostumeError error) {
        super();
        this.note = note;
        this.error = error;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public CostumeError getError() { return error; }
    public void setError(CostumeError error) { this.error = error; }
}