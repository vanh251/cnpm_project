package model;

import java.io.Serializable;

public class Staff implements Serializable {
    private int id;
    private String name;
    private String role;
    private String username;
    private String password;

    public Staff() {
        super();
    }

    public Staff(String name, String role, String username, String password) {
        super();
        this.name = name;
        this.role = role;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}