package data;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileManager {
	
    private final String UPDATE_DATA_FILE = "C:\\ProgramData\\ActionBuilder\\updateData.txt";
	
    public void checkForConfigData() {
        String mainFolderPathS = "C:\\ProgramData\\ActionBuilder";
        String programDataPathS = "C:\\ProgramData\\ActionBuilder\\ProgramData";
        String projectsPathS = "C:\\ProgramData\\ActionBuilder\\Projects";
        String updateDataFilePathS = UPDATE_DATA_FILE;

        try {
            Path folderPath = Paths.get(mainFolderPathS);
            Path configFilePath = Paths.get(programDataPathS);
            Path mazeGameFilePath = Paths.get(projectsPathS);
            Path updateDataFilePath = Paths.get(updateDataFilePathS);

            if (!Files.exists(folderPath)) {
                Files.createDirectories(folderPath);
            }

            if (!Files.exists(configFilePath)) {
                Files.createDirectories(configFilePath);
            }
            
            if (!Files.exists(mazeGameFilePath)) {
                Files.createDirectories(mazeGameFilePath);
            }

            if (!Files.exists(updateDataFilePath)) {
                Files.createFile(updateDataFilePath);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveUpdateData() {
        try {
            
            Path jarPath;
			try {

	            Path updateDataFilePath = Paths.get(UPDATE_DATA_FILE);
				
				jarPath = Paths.get(FileManager.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toAbsolutePath();
			
	            String currentDirectory = jarPath.toString();
	            
	            Files.write(updateDataFilePath, List.of(currentDirectory));
	            
			} catch (URISyntaxException e) {
				e.printStackTrace();
			}
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void readUpdateLog() {
        try {
            Path updateDataFilePath = Paths.get(UPDATE_DATA_FILE);
            
            if (Files.exists(updateDataFilePath)) {
            	
            	try {
            		  Thread.sleep(1000);
            		} catch (InterruptedException e) {
            		  Thread.currentThread().interrupt();
            		}
            	
                List<String> lines = Files.readAllLines(updateDataFilePath);
                
                for (String line : lines) {
                    Path filePath = Paths.get(line);
                    
                    if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                        System.out.println("File exists at path: " + filePath.toString());
                        
                        try {
                            Files.delete(filePath);
                            System.out.println("Datei erfolgreich gelöscht: " + filePath);
                        } catch (IOException e) {
                            System.err.println("Fehler beim Löschen der Datei " + filePath + ": " + e.getMessage());
                        }
                        
                    } else {
                        System.out.println("File does not exist at path: " + filePath.toString());
                    }
                }
                
                clearUpdateLog();
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void clearUpdateLog() {
        try {
            Path updateDataFilePath = Paths.get(UPDATE_DATA_FILE);
            
            if (Files.exists(updateDataFilePath)) {
                Files.write(updateDataFilePath, new byte[0]);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
