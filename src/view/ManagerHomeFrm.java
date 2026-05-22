package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.Staff;

public class ManagerHomeFrm extends JFrame implements ActionListener {
    private JButton btnCostume, btnCustomer, btnReport;
    private Staff staff;

    public ManagerHomeFrm(Staff staff) {
        super("Manager Home");
        this.staff = staff;

        JPanel listPane = new JPanel();
        listPane.setLayout(new BoxLayout(listPane, BoxLayout.PAGE_AXIS));
        listPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // Header Panel containing Title and User Info
        JPanel headerPane = new JPanel(new BorderLayout());
        headerPane.setOpaque(false);

        // Center: Title "MANAGER HOME"
        JLabel lblHome = new JLabel("MANAGER HOME", JLabel.CENTER);
        lblHome.setFont(new Font(lblHome.getFont().getName(), Font.BOLD, 28));
        headerPane.add(lblHome, BorderLayout.CENTER);

        // East: User info "User: <name>" in italics
        JLabel lblUser = new JLabel("User: " + staff.getName());
        lblUser.setFont(new Font(lblUser.getFont().getName(), Font.ITALIC, 16));
        JPanel eastPane = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 5));
        eastPane.setOpaque(false);
        eastPane.add(lblUser);
        headerPane.add(eastPane, BorderLayout.EAST);

        // West: Spacer to balance the title in the center
        JPanel westPane = new JPanel();
        westPane.setOpaque(false);
        westPane.setPreferredSize(new Dimension(200, 10));
        headerPane.add(westPane, BorderLayout.WEST);

        listPane.add(headerPane);
        listPane.add(Box.createRigidArea(new Dimension(0, 40)));

        // Button dimensions and font
        Dimension btnSize = new Dimension(500, 65);
        Font btnFont = new Font("SansSerif", Font.BOLD, 20);

        // 1. Manage costume button
        btnCostume = new JButton("Manage costume");
        btnCostume.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCostume.setFont(btnFont);
        btnCostume.setMaximumSize(btnSize);
        btnCostume.setPreferredSize(btnSize);
        btnCostume.addActionListener(this);
        listPane.add(btnCostume);
        listPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // 2. Manage customer button
        btnCustomer = new JButton("Manage customer");
        btnCustomer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCustomer.setFont(btnFont);
        btnCustomer.setMaximumSize(btnSize);
        btnCustomer.setPreferredSize(btnSize);
        btnCustomer.addActionListener(this);
        listPane.add(btnCustomer);
        listPane.add(Box.createRigidArea(new Dimension(0, 20)));

        // 3. View report button
        btnReport = new JButton("View report");
        btnReport.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnReport.setFont(btnFont);
        btnReport.setMaximumSize(btnSize);
        btnReport.setPreferredSize(btnSize);
        btnReport.addActionListener(this);
        listPane.add(btnReport);
        listPane.add(Box.createRigidArea(new Dimension(0, 30)));

        this.setSize(800, 550);
        this.setLocationRelativeTo(null); // center on screen
        this.add(listPane, BorderLayout.CENTER);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCostume) {
            JOptionPane.showMessageDialog(this, "This function is under construction!");
        } else if (e.getSource() == btnCustomer) {
            JOptionPane.showMessageDialog(this, "This function is under construction!");
        } else if (e.getSource() == btnReport) {
            SelectStatFrm selectStatFrm = new SelectStatFrm();
            selectStatFrm.setVisible(true);
            this.dispose();
        }
    }
}
