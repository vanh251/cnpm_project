package view;

import dao.BillDAO;
import model.Bill;
import model.CostumesStat;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class CostumeDetailFrm extends JFrame implements ActionListener {
    private JTable tblBill;
    private JButton btnBack;
    private DefaultTableModel tableModel;

    public CostumeDetailFrm(CostumesStat costumeStat, java.sql.Date startDate, java.sql.Date endDate) {
        super("Bill Details");

        JPanel mainPane = new JPanel();
        mainPane.setLayout(new BoxLayout(mainPane, BoxLayout.PAGE_AXIS));
        mainPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // Title
        JLabel lblTitle = new JLabel("BILL DETAILS FOR COSTUME: " + costumeStat.getName(), JLabel.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPane.add(lblTitle);
        mainPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // Table
        String[] columnNames = {"Bill ID", "Borrower Name", "Rental Date & Time", "Payment Date & Time", "Total Amount"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblBill = new JTable(tableModel);
        tblBill.setRowHeight(30);
        tblBill.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        tblBill.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(tblBill);
        scrollPane.setPreferredSize(new Dimension(850, 400));

        JPanel tablePane = new JPanel(new BorderLayout());
        tablePane.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        tablePane.add(scrollPane, BorderLayout.CENTER);

        mainPane.add(tablePane);

        // Fetch data
        BillDAO billDAO = new BillDAO();
        ArrayList<Bill> bills = billDAO.getBillByCostume(costumeStat.getId(), startDate, endDate);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        for (Bill bill : bills) {
            String rentalDateStr = "";
            String borrowerName = "";
            if (bill.getRentaling() != null) {
                if (bill.getRentaling().getRentalDate() != null) {
                    rentalDateStr = sdf.format(bill.getRentaling().getRentalDate());
                }
                if (bill.getRentaling().getCustomer() != null) {
                    borrowerName = bill.getRentaling().getCustomer().getFullName();
                }
            }

            String paymentDateStr = "";
            if (bill.getPaymentDate() != null) {
                paymentDateStr = sdf.format(bill.getPaymentDate());
            }

            String totalFormatted = String.format("%,.0f", bill.getTotalAmount()).replace(',', '.');

            Object[] row = {
                    bill.getId(),
                    borrowerName,
                    rentalDateStr,
                    paymentDateStr,
                    totalFormatted
            };
            tableModel.addRow(row);
        }

        // Back button
        JPanel bottomPane = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnBack = new JButton("Back");
        btnBack.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnBack.setPreferredSize(new Dimension(100, 40));
        btnBack.addActionListener(this);
        bottomPane.add(btnBack);

        mainPane.add(bottomPane);
        mainPane.add(Box.createRigidArea(new Dimension(0, 20)));

        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setContentPane(mainPane);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            this.dispose();
        }
    }
}
