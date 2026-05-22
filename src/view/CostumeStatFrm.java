package view;

import dao.CostumeStatDAO;
import model.CostumesStat;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class CostumeStatFrm extends JFrame implements ActionListener {
    private JTextField txtStartDate, txtEndDate;
    private JButton btnView;
    private JTable tblStat;
    private DefaultTableModel tableModel;
    
    private java.sql.Date currentStartDate;
    private java.sql.Date currentEndDate;
    private ArrayList<CostumesStat> currentListStat;

    public CostumeStatFrm() {
        super("Costume Statistics");

        JPanel mainPane = new JPanel();
        mainPane.setLayout(new BoxLayout(mainPane, BoxLayout.PAGE_AXIS));
        mainPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // Title
        JLabel lblTitle = new JLabel("COSTUME STATISTICS", JLabel.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPane.add(lblTitle);
        mainPane.add(Box.createRigidArea(new Dimension(0, 30)));

        // Filter Panel
        JPanel filterPane = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        filterPane.add(new JLabel("Start Date (dd/mm/yyyy):"));
        txtStartDate = new JTextField(10);
        filterPane.add(txtStartDate);

        filterPane.add(new JLabel("End Date (dd/mm/yyyy):"));
        txtEndDate = new JTextField(10);
        filterPane.add(txtEndDate);

        btnView = new JButton("View");
        btnView.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnView.addActionListener(this);
        filterPane.add(btnView);

        mainPane.add(filterPane);
        mainPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // Table
        String[] columnNames = {"No.", "Costume ID", "Costume Name", "Style", "Category", "Total Rents", "Total Revenue"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblStat = new JTable(tableModel);
        tblStat.setRowHeight(30);
        tblStat.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        tblStat.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        tblStat.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = tblStat.getSelectedRow();
                if (row != -1 && currentListStat != null && currentStartDate != null && currentEndDate != null) {
                    CostumesStat selectedStat = currentListStat.get(row);
                    CostumeDetailFrm detailFrm = new CostumeDetailFrm(selectedStat, currentStartDate, currentEndDate);
                    detailFrm.setVisible(true);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tblStat);
        scrollPane.setPreferredSize(new Dimension(850, 400));
        
        JPanel tablePane = new JPanel(new BorderLayout());
        tablePane.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        tablePane.add(scrollPane, BorderLayout.CENTER);
        
        mainPane.add(tablePane);

        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setContentPane(mainPane);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnView) {
            String startStr = txtStartDate.getText().trim();
            String endStr = txtEndDate.getText().trim();

            if (startStr.isEmpty() || endStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both start date and end date.");
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            try {
                java.util.Date parsedStart = sdf.parse(startStr);
                java.util.Date parsedEnd = sdf.parse(endStr);
                
                java.sql.Date sqlStartDate = new java.sql.Date(parsedStart.getTime());
                java.sql.Date sqlEndDate = new java.sql.Date(parsedEnd.getTime());

                CostumeStatDAO statDAO = new CostumeStatDAO();
                currentStartDate = sqlStartDate;
                currentEndDate = sqlEndDate;
                currentListStat = statDAO.getCostumeStat(sqlStartDate, sqlEndDate);

                // Clear current table data
                tableModel.setRowCount(0);

                int index = 1;
                for (CostumesStat stat : currentListStat) {
                    String revenueFormatted = String.format("%,.0f", stat.getTotalRevenue()).replace(',', '.');
                    Object[] row = {
                            index++,
                            stat.getModel(),
                            stat.getName(),
                            "", // Style missing in model
                            stat.getCategory(),
                            stat.getTotalNumberOfRental(),
                            revenueFormatted
                    };
                    tableModel.addRow(row);
                }

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Please use dd/mm/yyyy.");
            }
        }
    }
}
