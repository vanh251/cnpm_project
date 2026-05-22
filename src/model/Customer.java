package model;

import java.io.Serializable;

public class Customer implements Serializable {
    private int id;
    private String address;
    private String fullName;
    private String tel;
    private String email;
    private String idCard;

    public Customer() {
        super();
    }

    public Customer(String address, String fullName, String tel, String email, String idCard) {
        super();
        this.address = address;
        this.fullName = fullName;
        this.tel = tel;
        this.email = email;
        this.idCard = idCard;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
}