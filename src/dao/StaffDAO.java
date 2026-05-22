package dao;

import model.Staff;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StaffDAO extends DAO{
    public StaffDAO() {
        super();
    }

    public boolean checkLogin(Staff staff){
        boolean result = false;
        if (con == null) {
            System.err.println("Database connection is not established!");
            return false;
        }
        String sql = "SELECT name, role FROM tblStaff WHERE username = ? AND password = ?";
        try{
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setString(1, staff.getUsername());
            pre.setString(2, staff.getPassword());
            ResultSet rs = pre.executeQuery();
            if(rs.next()){
                result = true;
                staff.setName(rs.getString("name"));
                staff.setRole(rs.getString("role"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
