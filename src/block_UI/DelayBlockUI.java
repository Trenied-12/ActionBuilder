package block_UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class DelayBlockUI extends JPanel {

    private int delay;

    public DelayBlockUI(int initialDelay, Point p) {
        this.delay = initialDelay;
        
        setBounds(p.x, p.y, 250, 100);
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.orange);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Delay (ms)", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        JTextField delayInputField = new JTextField(String.valueOf(initialDelay));
        delayInputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        delayInputField.setHorizontalAlignment(JTextField.CENTER);
        delayInputField.setBackground(Color.WHITE);
        delayInputField.setForeground(Color.BLACK);
        delayInputField.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        delayInputField.setPreferredSize(new Dimension(180, 30));
        delayInputField.setCaretColor(Color.BLACK);
        
        delayInputField.addKeyListener(new KeyListener() {
        	@Override
        	public void keyTyped(KeyEvent e) {
        		
        	}
        	
        	@Override
        	public void keyPressed(KeyEvent e) {
        		
        	}

        	@Override
        	public void keyReleased(KeyEvent e) {
        		try {
        			delay = Integer.parseInt(delayInputField.getText());
        			} catch (NumberFormatException ex) {
        				delayInputField.setText("0");
        			}
        		}
        	});
        
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setOpaque(false);
        inputPanel.add(titleLabel, BorderLayout.NORTH);
        inputPanel.add(delayInputField, BorderLayout.CENTER);
        
        add(inputPanel, BorderLayout.CENTER);
    }
    
    public int getDelay() {
        return delay;
    }
}
