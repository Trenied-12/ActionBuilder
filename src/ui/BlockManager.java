package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class BlockManager {

    private JPanel contentArea;
    private List<JPanel> blocks;

    public BlockManager(JPanel contentArea) {
        this.contentArea = contentArea;
        this.blocks = new ArrayList<>();
    }
    
    public void addBlock(JPanel block) {
        blocks.add(block);
        block.addMouseMotionListener(blockDraggedListener);
        contentArea.add(block);
        contentArea.repaint();
    }
    
    public void removeBlock(JPanel block) {
        blocks.remove(block);
        contentArea.remove(block);
        contentArea.repaint();
    }
    
    private MouseMotionListener blockDraggedListener = new MouseMotionListener() {
        @Override
        public void mouseDragged(MouseEvent e) {
            JPanel block = (JPanel) e.getSource();
            Point p = contentArea.getMousePosition();
            if (p != null) {
                block.setLocation(p.x - block.getWidth() / 2, p.y - block.getHeight() / 2);
            }
        }

        @Override
        public void mouseMoved(MouseEvent e) {
        	
        }
    };
}

