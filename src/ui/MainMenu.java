package ui;

import javax.swing.*;

import data.DataManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MainMenu {
	
	JFrame frame;
	DataManager dataManager = new DataManager();
	JList<String> projectList;
	
	public boolean isOkay = false;
	
    public void createAndShowGUI() {
        // Hauptframe
        frame = new JFrame("Action Builder - Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setMinimumSize(new Dimension(500, 300));
        frame.setLocationRelativeTo(null);
        frame.setUndecorated(false);

        // Hauptpanel für das Layout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 30));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(35, 35, 35));
        JLabel headerLabel = new JLabel("Project Dashboard", JLabel.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Projekte Liste
        JPanel projectPanel = new JPanel();
        projectPanel.setLayout(new BoxLayout(projectPanel, BoxLayout.Y_AXIS));
        projectPanel.setBackground(new Color(50, 50, 50));
        projectPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel projectTitleLabel = new JLabel("Projects:");
        projectTitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        projectTitleLabel.setForeground(Color.WHITE);
        projectPanel.add(projectTitleLabel);

        // Scrollbare Liste mit Projekten
        DefaultListModel<String> projectListModel = new DefaultListModel<>();
        
        String distance = " ";
        
        DataManager dataManager = new DataManager();
        String[] projectNames = dataManager.getProjectNames();
        
        for (String projectName : projectNames) {
            projectListModel.addElement(distance + projectName);
        }
        
        projectList = new JList<>(projectListModel);
        projectList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        projectList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        projectList.setForeground(Color.WHITE);
        projectList.setBackground(new Color(60, 60, 60));
        projectList.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        projectList.setCellRenderer(new CustomListCellRenderer());
        projectList.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3) {
                    int index = projectList.locationToIndex(e.getPoint());
                    
                    projectList.setSelectedIndex(index);
                    
                    JPopupMenu contextMenu = createContextMenu(projectList);
                    contextMenu.show(projectList, e.getX(), e.getY());
                }
                
                if(e.getButton() == MouseEvent.BUTTON1) {
                	
                	if (e.getClickCount() == 2) {
                        int index = projectList.locationToIndex(e.getPoint());
                        if (index != -1) {
                            String selectedItem = projectList.getModel().getElementAt(index);
            				if(selectedItem != null) {
            					new ProjectEditor(selectedItem);
            					frame.dispose();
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
        
        JScrollPane projectScrollPane = new JScrollPane(projectList);
        projectScrollPane.setPreferredSize(new Dimension(350, 200));
        projectPanel.add(projectScrollPane);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));
        
        JButton newProjectButton = new JButton("New Project");
        newProjectButton.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        newProjectButton.setFocusPainted(false);
        newProjectButton.setPreferredSize(new Dimension(200, 50));
        newProjectButton.setBackground(new Color(255, 153, 51));
        newProjectButton.setForeground(Color.WHITE);
        newProjectButton.setBorder(BorderFactory.createLineBorder(new Color(204, 102, 0), 2));
        
        newProjectButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                newProjectButton.setBackground(new Color(255, 170, 85));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                newProjectButton.setBackground(new Color(255, 153, 51));
            }
        });
        newProjectButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				showCreateNewProjectDialog(frame);
			}
        	
        });
        
        JButton openProjectButton = createModernButton("Open Project");
        openProjectButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(projectList.getSelectedValue() != null)
				new ProjectEditor(projectList.getSelectedValue());
				frame.dispose();
			}
        	
        });
        JButton settingsButton = createModernButton("Settings");
        settingsButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//TODO
			}
        	
        });
        JButton exitButton = createModernButton("Exit");
        exitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
        	
        });
        
        buttonPanel.add(newProjectButton);
        buttonPanel.add(openProjectButton);
        buttonPanel.add(settingsButton);
        buttonPanel.add(exitButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(projectPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.EAST);
        
        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JButton createModernButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(100, 160, 200), 2));
        button.setPreferredSize(new Dimension(200, 50));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(50, 110, 160));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 130, 180));
            }
        });

        return button;
    }

    private JPopupMenu createContextMenu(JList<String> projectList) {
        JPopupMenu menu = new JPopupMenu();
        
        menu.setBackground(new Color(40, 40, 40));
        
        JMenuItem openItem = new JMenuItem("Open Project");
        openItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(projectList.getSelectedValue() != null)
				new ProjectEditor(projectList.getSelectedValue());
				frame.dispose();
			}
        	
        });
        customizeMenuItem(openItem);

        JMenuItem renameItem = new JMenuItem("Rename Project");
        renameItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				showRenameProjectDialog(frame, projectList.getSelectedValue().substring(1));
			}
        	
        });
        customizeMenuItem(renameItem);

        JMenuItem deleteItem = new JMenuItem("Delete Project");
        deleteItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				showDeleteProjectDialog(frame, projectList.getSelectedValue().substring(1));
			}
        	
        });
        customizeMenuItem(deleteItem);

        menu.add(openItem);
        menu.add(renameItem);
        menu.add(deleteItem);
        
        return menu;
    }

    private void customizeMenuItem(JMenuItem item) {
        item.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        item.setForeground(Color.WHITE);
        item.setBackground(new Color(55, 55, 55));
        item.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        item.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                item.setBackground(new Color(55, 55, 55));
			}
        });
        
        item.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                item.setBackground(new Color(70, 130, 180));
            }

            public void mouseExited(MouseEvent evt) {
                item.setBackground(new Color(55, 55, 55));
            }
        });
    }
    
    public void showCreateNewProjectDialog(JFrame parentFrame) {
        JDialog dialog = createDialog(parentFrame, "Create New Project", 450, 260);

        // Main content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(20, 20));
        contentPanel.setOpaque(false);

        String exampleName = "New Project";
        
        if(dataManager.doesProjectExist(exampleName)) {
        	int counter = 1;
        	
        	while(dataManager.doesProjectExist("New Project (" + counter + ")")) {
        		counter++;
        	}
        	
        	exampleName = "New Project (" + counter + ")";
        	
        }
        
        JLabel title = createTitleLabel("Create a New Project");
        JTextField projectNameField = createTextField(exampleName);
        projectNameField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				
			}

			@Override
			public void keyPressed(KeyEvent e) {
				
			}

			@Override
			public void keyReleased(KeyEvent e) {
				
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					
					String projectName = projectNameField.getText();
					
					if(projectName.isBlank()) {
			        	JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
			            errorDialog.setSize(600, 200);
			            errorDialog.setLocationRelativeTo(parentFrame);
			            errorDialog.setResizable(false);
			            errorDialog.setLayout(new BorderLayout(20, 20));

			            // Panel für die Fehlermeldung
			            JPanel contentPanel1 = new JPanel();
			            contentPanel1.setLayout(new BorderLayout(10, 10));
			            contentPanel1.setOpaque(false);

			            // Nachricht
			            JLabel errorLabel = new JLabel("Project name cannot be empty.", JLabel.CENTER);
			            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
			            errorLabel.setForeground(Color.white);

			            // OK Button
			            JButton okButton = new JButton("OK");
			            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
			            okButton.setBackground(new Color(75, 150, 255));
			            okButton.setForeground(Color.WHITE);
			            okButton.setFocusPainted(false);
			            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
			            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

			            // ActionListener für OK Button
			            okButton.addActionListener(e1 -> errorDialog.dispose());

			            contentPanel1.add(errorLabel, BorderLayout.CENTER);
			            contentPanel1.add(okButton, BorderLayout.SOUTH);

			            // Dialog mit transparentem Hintergrund (optional)
			            JPanel glassPanel = new JPanel(new BorderLayout());
			            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
			            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

			            glassPanel.add(contentPanel1, BorderLayout.CENTER);
			            errorDialog.add(glassPanel);
			            
			            errorDialog.setVisible(true);
						return;
					}
					
					if(dataManager.doesProjectExist(projectName)) {
						JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
			            errorDialog.setSize(600, 200);
			            errorDialog.setLocationRelativeTo(parentFrame);
			            errorDialog.setResizable(false);
			            errorDialog.setLayout(new BorderLayout(20, 20));

			            // Panel für die Fehlermeldung
			            JPanel contentPanel1 = new JPanel();
			            contentPanel1.setLayout(new BorderLayout(10, 10));
			            contentPanel1.setOpaque(false);
			            
			            // Nachricht
			            JLabel errorLabel = new JLabel("Project with name '" + projectName + "' already exists.", JLabel.CENTER);
			            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
			            errorLabel.setForeground(Color.white);

			            // OK Button
			            JButton okButton = new JButton("OK");
			            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
			            okButton.setBackground(new Color(75, 150, 255));
			            okButton.setForeground(Color.WHITE);
			            okButton.setFocusPainted(false);
			            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
			            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

			            // ActionListener für OK Button
			            okButton.addActionListener(e1 -> errorDialog.dispose());

			            contentPanel1.add(errorLabel, BorderLayout.CENTER);
			            contentPanel1.add(okButton, BorderLayout.SOUTH);

			            // Dialog mit transparentem Hintergrund (optional)
			            JPanel glassPanel = new JPanel(new BorderLayout());
			            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
			            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

			            glassPanel.add(contentPanel1, BorderLayout.CENTER);
			            errorDialog.add(glassPanel);
			            
			            errorDialog.setVisible(true);
						return;
					}
					
					dataManager.createNewProject(projectName);
					updateList();
					dialog.dispose();
					isOkay = false;
			        
					new ProjectEditor(projectName);
					frame.dispose();
				}
				
			}
        	
        });
        JPanel buttonPanel = createButtonPanel(dialog, "Create", "Cancel");

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(projectNameField, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(createGlassPanel(contentPanel));
        dialog.setVisible(true);
        
        if(isOkay) {
	        String projectName = projectNameField.getText();
	        
	        if(projectName.isBlank()) {
	        	JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
	            errorDialog.setSize(600, 200);
	            errorDialog.setLocationRelativeTo(parentFrame);
	            errorDialog.setResizable(false);
	            errorDialog.setLayout(new BorderLayout(20, 20));

	            // Panel für die Fehlermeldung
	            JPanel contentPanel1 = new JPanel();
	            contentPanel1.setLayout(new BorderLayout(10, 10));
	            contentPanel1.setOpaque(false);

	            // Nachricht
	            JLabel errorLabel = new JLabel("Project name cannot be empty.", JLabel.CENTER);
	            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	            errorLabel.setForeground(Color.white);

	            // OK Button
	            JButton okButton = new JButton("OK");
	            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
	            okButton.setBackground(new Color(75, 150, 255));
	            okButton.setForeground(Color.WHITE);
	            okButton.setFocusPainted(false);
	            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
	            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

	            // ActionListener für OK Button
	            okButton.addActionListener(e1 -> errorDialog.dispose());

	            contentPanel1.add(errorLabel, BorderLayout.CENTER);
	            contentPanel1.add(okButton, BorderLayout.SOUTH);

	            // Dialog mit transparentem Hintergrund (optional)
	            JPanel glassPanel = new JPanel(new BorderLayout());
	            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
	            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

	            glassPanel.add(contentPanel1, BorderLayout.CENTER);
	            errorDialog.add(glassPanel);
	            
	            errorDialog.setVisible(true);
				return;
			}
			
			if(dataManager.doesProjectExist(projectName)) {
				JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
	            errorDialog.setSize(600, 200);
	            errorDialog.setLocationRelativeTo(parentFrame);
	            errorDialog.setResizable(false);
	            errorDialog.setLayout(new BorderLayout(20, 20));

	            // Panel für die Fehlermeldung
	            JPanel contentPanel1 = new JPanel();
	            contentPanel1.setLayout(new BorderLayout(10, 10));
	            contentPanel1.setOpaque(false);
	            
	            // Nachricht
	            JLabel errorLabel = new JLabel("Project with name '" + projectName + "' already exists.", JLabel.CENTER);
	            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	            errorLabel.setForeground(Color.white);

	            // OK Button
	            JButton okButton = new JButton("OK");
	            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
	            okButton.setBackground(new Color(75, 150, 255));
	            okButton.setForeground(Color.WHITE);
	            okButton.setFocusPainted(false);
	            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
	            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

	            // ActionListener für OK Button
	            okButton.addActionListener(e1 -> errorDialog.dispose());

	            contentPanel1.add(errorLabel, BorderLayout.CENTER);
	            contentPanel1.add(okButton, BorderLayout.SOUTH);

	            // Dialog mit transparentem Hintergrund (optional)
	            JPanel glassPanel = new JPanel(new BorderLayout());
	            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
	            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

	            glassPanel.add(contentPanel1, BorderLayout.CENTER);
	            errorDialog.add(glassPanel);
	            
	            errorDialog.setVisible(true);
				return;
			}
	        
	        dataManager.createNewProject(projectName);
	        updateList();
	        new ProjectEditor(projectName);
			frame.dispose();
        }
        isOkay = false;
    }

    public void showRenameProjectDialog(JFrame parentFrame, String currentName) {
        JDialog dialog = createDialog(parentFrame, "Rename Project", 450, 260);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(20, 20));
        contentPanel.setOpaque(false);

        JLabel title = createTitleLabel("Rename Your Project");
        JTextField projectNameField = createTextField(currentName);
        projectNameField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				
			}

			@Override
			public void keyPressed(KeyEvent e) {
				
			}

			@Override
			public void keyReleased(KeyEvent e) {
				
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					
					String newProjectName = projectNameField.getText();
			        String errorMessage = dataManager.renameProject(projectList.getSelectedValue().substring(1), newProjectName);
			        if(errorMessage.equals("")) {
			        	updateList();
				        dialog.dispose();
			        } else {
				        dialog.dispose();
			        	JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
			            errorDialog.setSize(600, 200);
			            errorDialog.setLocationRelativeTo(parentFrame);
			            errorDialog.setResizable(false);
			            errorDialog.setLayout(new BorderLayout(20, 20));

			            // Panel für die Fehlermeldung
			            JPanel contentPanel1 = new JPanel();
			            contentPanel1.setLayout(new BorderLayout(10, 10));
			            contentPanel1.setOpaque(false);

			            // Nachricht
			            JLabel errorLabel = new JLabel(errorMessage, JLabel.CENTER);
			            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
			            errorLabel.setForeground(Color.white);

			            // OK Button
			            JButton okButton = new JButton("OK");
			            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
			            okButton.setBackground(new Color(75, 150, 255));
			            okButton.setForeground(Color.WHITE);
			            okButton.setFocusPainted(false);
			            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
			            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

			            // ActionListener für OK Button
			            okButton.addActionListener(e1 -> errorDialog.dispose());

			            contentPanel1.add(errorLabel, BorderLayout.CENTER);
			            contentPanel1.add(okButton, BorderLayout.SOUTH);

			            // Dialog mit transparentem Hintergrund (optional)
			            JPanel glassPanel = new JPanel(new BorderLayout());
			            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
			            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

			            glassPanel.add(contentPanel1, BorderLayout.CENTER);
			            errorDialog.add(glassPanel);
			            
			            errorDialog.setVisible(true);
			        }

			        isOkay = false;
					
				}
				
			}
        	
        });
        JPanel buttonPanel = createButtonPanel(dialog, "Rename", "Cancel");

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(projectNameField, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(createGlassPanel(contentPanel));
        dialog.setVisible(true);
        
        if(isOkay) {
	        String newProjectName = projectNameField.getText();
	        String errorMessage = dataManager.renameProject(projectList.getSelectedValue().substring(1), newProjectName);
	        if(errorMessage.equals("")) {
	        	updateList();
	        } else {
	        	JDialog errorDialog = new JDialog(parentFrame, "Name not allowed", true);
	            errorDialog.setSize(600, 200);
	            errorDialog.setLocationRelativeTo(parentFrame);
	            errorDialog.setResizable(false);
	            errorDialog.setLayout(new BorderLayout(20, 20));

	            // Panel für die Fehlermeldung
	            JPanel contentPanel1 = new JPanel();
	            contentPanel1.setLayout(new BorderLayout(10, 10));
	            contentPanel1.setOpaque(false);

	            // Nachricht
	            JLabel errorLabel = new JLabel(errorMessage, JLabel.CENTER);
	            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	            errorLabel.setForeground(Color.white);

	            // OK Button
	            JButton okButton = new JButton("OK");
	            okButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
	            okButton.setBackground(new Color(75, 150, 255));
	            okButton.setForeground(Color.WHITE);
	            okButton.setFocusPainted(false);
	            okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
	            okButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

	            // ActionListener für OK Button
	            okButton.addActionListener(e -> errorDialog.dispose());

	            contentPanel1.add(errorLabel, BorderLayout.CENTER);
	            contentPanel1.add(okButton, BorderLayout.SOUTH);

	            // Dialog mit transparentem Hintergrund (optional)
	            JPanel glassPanel = new JPanel(new BorderLayout());
	            glassPanel.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter Hintergrund
	            glassPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

	            glassPanel.add(contentPanel1, BorderLayout.CENTER);
	            errorDialog.add(glassPanel);
	            
	            errorDialog.setVisible(true);
	        }
        }
        isOkay = false;
    }

    public void showDeleteProjectDialog(JFrame parentFrame, String projectName) {
        JDialog dialog = createDialog(parentFrame, "Delete Project", 600, 260);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(20, 20));
        contentPanel.setOpaque(false);

        JLabel title = createTitleLabel("Delete This Project?");
        JLabel confirmation = createSubLabel("Are you sure you want to delete \"" + projectName + "\"?");
        JPanel buttonPanel = createButtonPanel(dialog, "Delete", "Cancel");

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(confirmation, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(createGlassPanel(contentPanel));
        dialog.setVisible(true);
        
        if(isOkay) {
	        dataManager.deleteProject(projectName);
	        updateList();
        }
        isOkay = false;
    }

    private JDialog createDialog(JFrame parentFrame, String title, int width, int height) {
        JDialog dialog = new JDialog(parentFrame, title, true);
        dialog.setSize(width, height);
        dialog.setLayout(new BorderLayout());
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setResizable(false);

        // Hintergrundunschärfe / Dimmer-Effekt
        JPanel dimmer = new JPanel();
        dimmer.setBackground(new Color(0, 0, 0, 150)); // Halbtransparenter schwarzer Hintergrund
        dimmer.setLayout(new BorderLayout());

        // Content des Dialogs
        JPanel content = new JPanel();
        content.setLayout(new BorderLayout());
        content.setOpaque(false); // Keine feste Farbe, Hintergrund bleibt Glas-Effekt
        content.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 2)); // Außenlinie für besseren Kontrast

        dimmer.add(content, BorderLayout.CENTER);
        dialog.add(dimmer, BorderLayout.CENTER);

        return dialog;
    }

    private JPanel createGlassPanel(JPanel content) {
        JPanel glassPanel = new JPanel(new BorderLayout());
        glassPanel.setBackground(new Color(0, 0, 0, 200)); // Transparenter dunkler Hintergrund
        glassPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel innerPanel = new JPanel();
        innerPanel.setLayout(new BorderLayout());
        innerPanel.setBackground(new Color(255, 255, 255, 50)); // Frosted Glass Effekt
        innerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        innerPanel.add(content, BorderLayout.CENTER);
        glassPanel.add(innerPanel, BorderLayout.CENTER);

        return glassPanel;
    }

    private JLabel createTitleLabel(String text) {
        JLabel titleLabel = new JLabel(text, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        return titleLabel;
    }

    private JLabel createSubLabel(String text) {
        JLabel subLabel = new JLabel(text, JLabel.CENTER);
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(200, 200, 200));
        return subLabel;
    }

    private JTextField createTextField(String placeholder) {
        JTextField textField = new JTextField(placeholder);
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setForeground(Color.WHITE);
        textField.setBackground(new Color(50, 50, 50));
        textField.setCaretColor(Color.WHITE);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return textField;
    }

    private JPanel createButtonPanel(JDialog dialog, String okText, String cancelText) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panel.setOpaque(false);

        JButton okButton = createButton(okText, dialog);
        okButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				isOkay = true;
				
			}
        	
        });
        JButton cancelButton = createButton(cancelText, dialog);
        cancelButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				isOkay = false;
				
			}
        	
        });

        panel.add(okButton);
        panel.add(cancelButton);
        return panel;
    }

    private JButton createButton(String text, JDialog dialog) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(75, 150, 255));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> dialog.dispose());
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(95, 170, 255));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(75, 150, 255));
            }
        });

        return button;
    }
    
    public void updateList() {
        DefaultListModel<String> projectListModel = new DefaultListModel<>();
        
        String[] projectNames = dataManager.getProjectNames();
        
        for (String projectName : projectNames) {
            projectListModel.addElement(" " + projectName); 
        }
        
        projectList.setModel(projectListModel);
    }
}
