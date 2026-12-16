package data;

import javax.swing.*;

import logic.Main;
import ui.MainMenu;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UpdateManager {

    public static String latestVersion;
    public static String fileSize;
    public static String downloadLink;
    public static String updateInfo;
    
    public static String defaultDownloadLink = "https://github.com/Trenied-12/ActionBuilder/raw/refs/heads/main/ActionBuilder-<version>.jar";
    String fileUrl = "https://raw.githubusercontent.com/Trenied-12/ActionBuilder/main/versions";

    public void doUpdates() {
        try {
            String content = fetchFirstLine(fileUrl);
            
            String[] updateData = parseUpdateData(content);
            
            if (updateData != null) {
                latestVersion = updateData[0];
                fileSize = updateData[1];
                downloadLink = updateData[2];
                updateInfo = updateData[3];
                
                if (!latestVersion.equals(Main.version)) {
                    showUpdateDialog();
                } else {
                    FileManager fileManager = new FileManager();
                    fileManager.checkForConfigData();

                    MainMenu mainMenu = new MainMenu();
        			mainMenu.createAndShowGUI();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteDirectory(File dir) throws IOException {
        File[] contents = dir.listFiles();
        if (contents != null) {
            for (File file : contents) {
                if (file.isDirectory()) {
                    deleteDirectory(file);
                } else {
                    if (!file.delete()) {
                        throw new IOException("Fehler beim Löschen der Datei " + file);
                    }
                }
            }
        }
        if (!dir.delete()) {
            throw new IOException("Fehler beim Löschen des Verzeichnisses " + dir);
        }
    }

    public static String fetchFirstLine(String fileUrl) throws Exception {
        URL url = new URL(fileUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        
        connection.setRequestMethod("GET");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String firstLine = reader.readLine();
            return firstLine != null ? firstLine : "";
        }
    }

    private String[] parseUpdateData(String content) {
    	
    	System.out.println(content);
    	
    	String[] split = content.split(";");
    	
    	String latestVersion = split[0];
    	String fileSize = split[1];
    	String downloadLink = defaultDownloadLink.replace("<version>", latestVersion);
    	String updateInfo = split[2];
    	
    	return new String[]{latestVersion, fileSize, downloadLink, updateInfo};
    }

    private void showUpdateDialog() {
        JFrame frame = new JFrame("Update Available");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel headerLabel = new JLabel("A New Update is Available!", JLabel.CENTER);
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(headerLabel);

        // Information Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel infoLabel = new JLabel("<html><body style='text-align: left;'>"
                + "<b>Latest Version:</b> " + latestVersion + "<br>"
                + "<b>File Size:</b> " + fileSize + "<br><br>"
                + "</body></html>");
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 13));

        // Create JTextArea for update information
        JTextArea detailsText = new JTextArea(updateInfo);
        detailsText.setWrapStyleWord(true);
        detailsText.setLineWrap(true);
        detailsText.setEditable(false);
        detailsText.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add JTextArea to JScrollPane to allow scrolling
        JScrollPane scrollPane = new JScrollPane(detailsText);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);  // Only show scrollbar when needed
        scrollPane.setPreferredSize(new Dimension(400, 150));  // Optional: Set preferred size of the scroll pane

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton updateButton = new JButton("Update Now");
        updateButton.setBackground(new Color(34, 139, 34));
        updateButton.setForeground(Color.WHITE);
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                downloadUpdate();
            }
        });

        JButton playButton = new JButton("Continue Without Update");
        playButton.setBackground(new Color(255, 165, 0));
        playButton.setForeground(Color.WHITE);
        playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();

                FileManager fileManager = new FileManager();
                fileManager.checkForConfigData();

                MainMenu mainMenu = new MainMenu();
    			mainMenu.createAndShowGUI();
            }
        });

        JButton infoButton = new JButton("More Info");
        infoButton.setBackground(new Color(100, 149, 237));
        infoButton.setForeground(Color.WHITE);
        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Desktop.getDesktop().browse(new URL("https://github.com/Trenied-12/ActionBuilder").toURI());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        buttonPanel.add(updateButton);
        buttonPanel.add(playButton);
        buttonPanel.add(infoButton);

        // Assemble Frame
        frame.add(headerPanel, BorderLayout.NORTH);
        infoPanel.add(infoLabel);
        infoPanel.add(scrollPane);  // Add the scrollPane with the JTextArea
        frame.add(infoPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // Center the frame
        frame.setVisible(true);
    }

    void showDownloadProgress() {
        JFrame progressFrame = new JFrame("Downloading Update");
        progressFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        progressFrame.setSize(350, 150);
        progressFrame.setLayout(new BorderLayout());

        JPanel progressPanel = new JPanel();
        progressPanel.setLayout(new BorderLayout());
        progressPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel progressLabel = new JLabel("Downloading update, please wait...");
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setIndeterminate(true);

        progressPanel.add(progressLabel, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);

        progressFrame.add(progressPanel, BorderLayout.CENTER);

        progressFrame.setLocationRelativeTo(null);
        progressFrame.setVisible(true);

        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                downloadFile(downloadLink, "ActionBuilder-" + latestVersion + ".jar");
                return null;
            }

            @Override
            protected void done() {
                progressBar.setIndeterminate(false);
                progressBar.setValue(100);
                progressLabel.setText("Download Complete! Launching updated version...");
                autoStart();

                Timer timer = new Timer(1750, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        progressFrame.dispose();
                    }
                });
                timer.setRepeats(false);
                timer.start();
            }
        };

        worker.execute();
    }

    public void downloadUpdate() {
        showDownloadProgress();
    }

    public void autoStart() {
        FileManager fileManager = new FileManager();
        fileManager.saveUpdateData();

        String currentDirectory = System.getProperty("user.dir");
        String jarFileName = "ActionBuilder-" + latestVersion + ".jar";
        String jarFilePath = Paths.get(currentDirectory, jarFileName).toString();

        try {
            String javaPath = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

            ProcessBuilder processBuilder = new ProcessBuilder(javaPath, "-jar", jarFilePath);
            processBuilder.start();

            System.exit(0);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void downloadFile(String fileURL, String fileName) throws IOException {
        URL url = new URL(fileURL);
        Path outputPath = Paths.get(fileName);

        try (InputStream in = url.openStream();
             OutputStream out = Files.newOutputStream(outputPath)) {

            byte[] buffer = new byte[8192];
            int length;
            while ((length = in.read(buffer)) != -1) {
                out.write(buffer, 0, length);
            }
        }
    }

    public boolean hasConnection() {
        try {
            InetAddress address = InetAddress.getByName("www.google.com");
            return address.isReachable(5000);
        } catch (UnknownHostException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
