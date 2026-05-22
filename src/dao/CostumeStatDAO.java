package dao;

import model.CostumesStat;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Date;

public class CostumeStatDAO extends DAO {

    public CostumeStatDAO() {
        super();
    }

    public ArrayList<CostumesStat> getCostumeStat(Date startDate, Date endDate) {
        ArrayList<CostumesStat> listStat = new ArrayList<>();

        String sql = "SELECT c.id, c.model, c.name, c.category, c.rentalPrice, c.stockQuantity, c.availableQuantity, "
                + "SUM(rc.quantity) AS totalRents, "
                + "SUM(rc.pricePerDay * rc.quantity) AS totalRevenue "
                + "FROM tblCostume c "
                + "JOIN tblRentedCostume rc ON c.id = rc.costumeID "
                + "JOIN tblRentaling r ON rc.rentalingID = r.id "
                + "WHERE r.rentalDate >= ? AND r.rentalDate <= ? "
                + "GROUP BY c.id, c.model, c.name, c.category, c.rentalPrice, c.stockQuantity, c.availableQuantity "
                + "ORDER BY totalRents DESC, totalRevenue DESC";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDate(1, startDate);
            ps.setDate(2, endDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CostumesStat stat = new CostumesStat();

                stat.setId(rs.getInt("id"));
                stat.setModel(rs.getString("model"));
                stat.setName(rs.getString("name"));
                stat.setCategory(rs.getString("category"));
                stat.setRentalPrice(rs.getFloat("rentalPrice"));
                stat.setStockQuantity(rs.getInt("stockQuantity"));
                stat.setAvailableQuantity(rs.getInt("availableQuantity"));

                stat.setTotalNumberOfRental(rs.getInt("totalRents"));
                stat.setTotalRevenue(rs.getFloat("totalRevenue"));

                listStat.add(stat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listStat;
    }
}