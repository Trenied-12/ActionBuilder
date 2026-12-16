package ui;

import java.awt.Color;
import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;

class CustomListCellRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(
            JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        
        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        
        if (isSelected) {
            label.setBackground(new Color(34, 45, 75));
        } else {
            label.setBackground(new Color(60, 60, 60));
        }
        
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        
        return label;
    }
}