package ui;

import javax.swing.*;

import block_UI.DelayBlockUI;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ProjectEditor {
	
    String[] blockNames = {"Delay", "Move Mouse", "Click Key"};

    JFrame editorFrame;
    JPanel mainPanel;
    JPanel blockBar;
    JPanel contentArea;
    BlockManager blockManager;
    JScrollPane blockBarScrollPane;
    
    JPanel deleteBlockPanel;
    
    int blockBarWidth = 250;
    
    String projectName;
    
    @SuppressWarnings("serial")
	public ProjectEditor(String projectName) {
    	
    	this.projectName = projectName;
    	
        editorFrame = new JFrame("Project Editor - " + projectName);
        editorFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        editorFrame.setSize(800, 600);
        editorFrame.setLocationRelativeTo(null);
        editorFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        editorFrame.setMinimumSize(new Dimension(blockBarWidth + 16, 170));
        editorFrame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                mainPanel.setBounds(0, 0, editorFrame.getWidth() - 16, editorFrame.getHeight() - 39);
                blockBar.setBounds(mainPanel.getWidth() - blockBarWidth, 0, blockBarWidth, mainPanel.getHeight());
                contentArea.setBounds(0, 0, mainPanel.getWidth() - blockBarWidth, mainPanel.getHeight());
                deleteBlockPanel.setBounds(contentArea.getWidth() - 115, contentArea.getHeight() - 115, 100, 100);
                blockBarScrollPane.setBounds(10, 70, blockBarWidth - 20, blockBar.getHeight() - 80);
                blockBarScrollPane.revalidate();
                blockBarScrollPane.repaint();
            }
        });
        
        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        
        contentArea = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawLines((Graphics2D) g);
            }
        };
        contentArea.setBackground(Color.DARK_GRAY);
        contentArea.setLayout(null);
        blockManager = new BlockManager(contentArea);
        addBlocksToContentArea();
        
        blockBar = new JPanel();
        blockBar.setBorder(BorderFactory.createRaisedBevelBorder());
        blockBar.setBackground(Color.LIGHT_GRAY);
        blockBar.setLayout(null);
        addBlocksToBlockBar();
        
        deleteBlockPanel = deletePanel();
        deleteBlockPanel.setBounds(contentArea.getWidth() - 125, contentArea.getHeight() - 125, 100, 100);
        contentArea.add(deleteBlockPanel);
		
        mainPanel.add(contentArea);
        mainPanel.add(blockBar);
        
        editorFrame.add(mainPanel);
        editorFrame.setVisible(true);
    }

    private void addBlocksToBlockBar() {

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String blockName : blockNames) {
            listModel.addElement(blockName);
        }
        
        JList<String> blockList = new JList<>(listModel);
        blockList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        blockList.setForeground(Color.WHITE);
        blockList.setBackground(new Color(50, 50, 50));
        blockList.setSelectionBackground(new Color(70, 130, 180)); // Blau bei Auswahl
        blockList.setSelectionForeground(Color.WHITE);
        blockList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        blockList.setFixedCellHeight(30);
        blockList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        blockList.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getButton() == MouseEvent.BUTTON1) {
                	
                	if (e.getClickCount() == 2) {
                        int index = blockList.locationToIndex(e.getPoint());
                        if (index != -1) {
                            String selectedItem = blockList.getModel().getElementAt(index);
            				if(selectedItem != null) {
            					addBlockToContentArea(selectedItem);
            				}
                        }
                    }
                	
                }
				
			}

			@Override
			public void mousePressed(MouseEvent e) {
				
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				
			}

			@Override
			public void mouseExited(MouseEvent e) {
				
			}
        	
        });
        blockList.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				
				
			}

			@Override
			public void keyPressed(KeyEvent e) {
				
				
			}

			@Override
			public void keyReleased(KeyEvent e) {
				
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					
					String selectedItem = blockList.getSelectedValue();
    				if(selectedItem != null) {
    					addBlockToContentArea(selectedItem);
    				}
					
				}
				
			}
        	
        	
        	
        });
        
        blockBarScrollPane = new JScrollPane(blockList);
        blockBarScrollPane.setBorder(BorderFactory.createLoweredBevelBorder());
        blockBarScrollPane.setBounds(10, 70, blockBarWidth - 20, mainPanel.getHeight() - 20);
        blockBarScrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 1));
        
        JLabel headerLabel = new JLabel("Action Blocks", SwingConstants.CENTER);
        headerLabel.setBorder(BorderFactory.createLoweredBevelBorder());
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setOpaque(true);
        headerLabel.setBackground(new Color(30, 30, 30)); // Dunkler Hintergrund
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Padding
        headerLabel.setBounds(10, 10, blockBarWidth - 20, 50); // Über ScrollPane platzieren
        
        // Zur blockBar hinzufügen
        blockBar.add(headerLabel);
        blockBar.add(blockBarScrollPane);

        // Aktualisiere Layout
        blockBar.revalidate();
        blockBar.repaint();
    }
    
	@SuppressWarnings("unused")
	private void addBlockToContentArea(String blockName) {
        JPanel blockPanel = null;
        Point position = new Point(50, 50); // Standard-Position (kann angepasst werden)
        
        System.out.println(editorFrame.getSize());
        
        for (int i = 0; i < blockNames.length; i++) {
        	
        	if(blockName.equals(blockNames[i])) {
        		
        		System.out.println("Adding " + blockNames[i]);
        		
        	}
        }
        
        // Erstelle den Block basierend auf dem Namen
        switch (blockName) {
            case "Delay Block":
            	
                break;
            case "Another Block":
            	
                break;
            case "Example Block":
            	
            	
                break;
            default:
        }
        
        if (blockPanel != null) {
            contentArea.add(blockPanel);
            contentArea.repaint();
        }
    }
    
    private void addBlocksToContentArea() {
    	
    	//Get All Blocks, their properties and position from the .json
    	
    	DelayBlockUI delayBlockUI = new DelayBlockUI(1000, new Point(50, 50));
    	contentArea.add(delayBlockUI);
    	contentArea.repaint();
    }
    
	public void drawLines(Graphics2D g2d) {
    	
    	g2d.setColor(Color.white);
    	
    	
    	
    }
    
    @SuppressWarnings("serial")
	public JPanel deletePanel() {
        JPanel deletePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(getBackground());
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        deletePanel.setBorder(BorderFactory.createRaisedBevelBorder());
        deletePanel.setOpaque(false);

        deletePanel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                deletePanel.setBackground(new Color(255, 0, 0, 128));
                deletePanel.repaint();
                System.out.println("Mouse in");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                deletePanel.setBackground(new Color(255, 0, 0, 0));
                deletePanel.repaint();
                System.out.println("Mouse out");
            }
        });

        deletePanel.setBackground(new Color(255, 0, 0, 0));

        java.net.URL imageUrl = getClass().getResource("/rsc/DeleteImage.png");
        if (imageUrl != null) {
            ImageIcon deleteIcon = new ImageIcon(imageUrl);
            JLabel imageLabel = new JLabel(deleteIcon);
            imageLabel.setBounds(0, 0, 100, 100);
            deletePanel.add(imageLabel);
        }

        return deletePanel;
    }
    
}
