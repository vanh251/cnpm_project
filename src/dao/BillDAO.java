package dao;

import model.Bill;
import model.Customer;
import model.Rentaling;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.ArrayList;

public class BillDAO extends DAO {

    public BillDAO() {
        super();
    }

    public ArrayList<Bill> getBillByCostume(int costumeId, Date startDate, Date endDate) {
        ArrayList<Bill> listBill = new ArrayList<>();

        // Bill -> ReturnCostume -> RentedCostume -> Rentaling -> Customer
        String sql = "SELECT b.id AS billId, c.fullName, r.rentalDate, b.paymentDate, b.totalAmount "
                + "FROM tblBill b "
                + "JOIN tblReturnCostume rtc ON b.id = rtc.billID "
                + "JOIN tblRentedCostume rc ON rtc.rentedCostumeID = rc.id "
                + "JOIN tblRentaling r ON rc.rentalingID = r.id "
                + "JOIN tblCustomer c ON r.customerID = c.id "
                + "WHERE rc.costumeID = ? AND r.rentalDate >= ? AND r.rentalDate <= ? "
                + "ORDER BY r.rentalDate DESC";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, costumeId);
            ps.setDate(2, startDate);
            ps.setDate(3, endDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Bill bill = new Bill();
                bill.setId(rs.getInt("billId"));
                
                java.sql.Timestamp paymentTs = rs.getTimestamp("paymentDate");
                if (paymentTs != null) {
                    bill.setPaymentDate(new java.util.Date(paymentTs.getTime()));
                }
                bill.setTotalAmount(rs.getFloat("totalAmount"));

                Customer customer = new Customer();
                customer.setFullName(rs.getString("fullName"));

                Rentaling rentaling = new Rentaling();
                java.sql.Timestamp rentalTs = rs.getTimestamp("rentalDate");
                if (rentalTs != null) {
                    rentaling.setRentalDate(new java.util.Date(rentalTs.getTime()));
                }
                rentaling.setCustomer(customer);
                
                bill.setRentaling(rentaling);

                listBill.add(bill);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listBill;
    }
}