package test.unit;

import dao.DAO;

public class DBTest {
    public static void main(String[] args) {
        System.out.println("Testing updated DAO class connection...");
        try {
            DAO dao = new DAO();
            if (DAO.con != null && !DAO.con.isClosed()) {
                System.out.println("SUCCESS: Database connection established successfully via DAO class!");
            } else {
                System.out.println("FAILURE: Connection is null or closed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
