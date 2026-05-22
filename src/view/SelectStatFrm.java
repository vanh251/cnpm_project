package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectStatFrm extends JFrame implements ActionListener {
    private JComboBox<String> cbxObject, cbxType;
    private JButton btnNext;

    public SelectStatFrm() {
        super("Select Statistic Type");

        JPanel listPane = new JPanel();
        listPane.setLayout(new BoxLayout(listPane, BoxLayout.PAGE_AXIS));
        listPane.add(Box.createRigidArea(new Dimension(0, 30)));

        // Title
        JLabel lblHome = new JLabel("SELECT TYPE AND OBJECT FOR STATISTIC", JLabel.CENTER);
        lblHome.setFont(new Font(lblHome.getFont().getName(), Font.BOLD, 24));
        lblHome.setAlignmentX(Component.CENTER_ALIGNMENT);
        listPane.add(lblHome);
        listPane.add(Box.createRigidArea(new Dimension(0, 50)));

        // Combo-boxes font and dimensions
        Font labelFont = new Font("SansSerif", Font.PLAIN, 18);
        Font cbxFont = new Font("SansSerif", Font.PLAIN, 16);
        Dimension labelSize = new Dimension(220, 35);
        Dimension cbxSize = new Dimension(150, 35);

        // Row 1: Choose statistic object
        JPanel pnObject = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        pnObject.setOpaque(false);
        JLabel lblObject = new JLabel("Choose statistic object:");
        lblObject.setFont(labelFont);
        lblObject.setPreferredSize(labelSize);
        pnObject.add(lblObject);

        cbxObject = new JComboBox<>(new String[]{"Costume"});
        cbxObject.setFont(cbxFont);
        cbxObject.setPreferredSize(cbxSize);
        pnObject.add(cbxObject);
        listPane.add(pnObject);
        listPane.add(Box.createRigidArea(new Dimension(0, 15)));

        // Row 2: Choose statistic type
        JPanel pnType = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        pnType.setOpaque(false);
        JLabel lblType = new JLabel("Choose statistic type:");
        lblType.setFont(labelFont);
        lblType.setPreferredSize(labelSize);
        pnType.add(lblType);

        cbxType = new JComboBox<>(new String[]{"Revenue"});
        cbxType.setFont(cbxFont);
        cbxType.setPreferredSize(cbxSize);
        pnType.add(cbxType);
        listPane.add(pnType);
        listPane.add(Box.createRigidArea(new Dimension(0, 40)));

        // Bottom panel containing "Next" button on the right
        JPanel pnBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 20));
        pnBottom.setOpaque(false);
        btnNext = new JButton("Next");
        btnNext.setFont(new Font("SansSerif", Font.BOLD, 18));
        btnNext.setPreferredSize(new Dimension(100, 40));
        btnNext.addActionListener(this);
        pnBottom.add(btnNext);

        this.setSize(800, 400);
        this.setLocationRelativeTo(null); // center on screen
        this.setLayout(new BorderLayout());
        this.add(listPane, BorderLayout.CENTER);
        this.add(pnBottom, BorderLayout.SOUTH);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNext) {
            String selectedObject = (String) cbxObject.getSelectedItem();
            String selectedType = (String) cbxType.getSelectedItem();
            
            if ("Costume".equals(selectedObject) && "Revenue".equals(selectedType)) {
                CostumeStatFrm costumeStatFrm = new CostumeStatFrm();
                costumeStatFrm.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "This function is under construction!");
            }
        }
    }
}
