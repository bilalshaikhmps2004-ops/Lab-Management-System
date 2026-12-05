package LabManagmentSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LabGUI extends JFrame {
    LabManager manager = new LabManager();
    JLabel stockLbl = new JLabel();
    DefaultTableModel model = new DefaultTableModel(new String[]{"Desk", "CPU", "Monitor", "Keyboard", "Mouse"}, 0);
    JTextField idBox = new JTextField(5);
    JComboBox<String> partBox = new JComboBox<>(new String[]{"CPU", "Monitor", "Keyboard", "Mouse"});

    public LabGUI() {
        setTitle("Lab Management System");
        setSize(750, 450);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Top: Stock Label
        add(stockLbl, BorderLayout.NORTH);

        // Center: Table (View All)
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);

        // Bottom: Controls
        JPanel p = new JPanel();
        p.add(new JLabel("Desk ID:")); p.add(idBox);
        p.add(partBox);

        JButton btnAdd = new JButton("Add Stock");
        JButton btnDmg = new JButton("Damaged");
        JButton btnUpg = new JButton("Upgrade");
        JButton btnSrc = new JButton("Search");
        JButton btnDel = new JButton("Delete/Reset");

        p.add(btnAdd); p.add(btnDmg); p.add(btnUpg); p.add(btnSrc); p.add(btnDel);
        add(p, BorderLayout.SOUTH);

        // Button Clicks with Exception Handling
        btnAdd.addActionListener(e -> {
            try {
                int qty = Integer.parseInt(JOptionPane.showInputDialog("Bhai sahab Kitna stock add karna hai?"));
                manager.addStock(partBox.getSelectedItem().toString(), qty);
                updateScreen();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Aby saly Sahi number likh!"); }
        });

        btnDmg.addActionListener(e -> {
            Desk d = manager.search(idBox.getText());
            if (d != null) {
                d.setDamaged(partBox.getSelectedItem().toString()); manager.saveFile(); updateScreen();
            }
            else JOptionPane.showMessageDialog(this, "Desk ID (e.g. L1, R2) likhein!");
        });

        btnUpg.addActionListener(e -> {
            try {
                manager.upgradePart(idBox.getText(), partBox.getSelectedItem().toString());
                updateScreen();
                JOptionPane.showMessageDialog(this, "Upgrade ho gaya aur stock se 1 minus ho gaya!");
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnSrc.addActionListener(e -> {
            Desk d = manager.search(idBox.getText());
            JOptionPane.showMessageDialog(this, d != null ? d.getStatus() : "Desk to likh phela");
        });

        btnDel.addActionListener(e -> {
            try {
                manager.deleteDeskRecord(idBox.getText());
                updateScreen();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        updateScreen();
    }

    void updateScreen() {
        stockLbl.setText("  FUND STOCK   CPUs: " + manager.cpu + "    Monitors: " + manager.monitor +
                "   Keyboards: " + manager.keyboard + "    Mouse: " + manager.mouse);
        model.setRowCount(0);
        for (Desk d : manager.list) {
            model.addRow(new Object[]{d.getId(), d.getCpu(), d.getMonitor(), d.getKeyboard(), d.getMouse()});
        }
    }
}
