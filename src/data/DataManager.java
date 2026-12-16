package data;

import com.google.gson.Gson;
import java.io.*;
import java.util.ArrayList;

public class DataManager {

    String mainFolderPath = "C:\\ProgramData\\ActionBuilder";
    String programDataPath = "C:\\ProgramData\\ActionBuilder\\ProgramData";
    String projectsPath = "C:\\ProgramData\\ActionBuilder\\Projects";

    private Gson gson;

    public DataManager() {
        gson = new Gson(); // Initialisiere Gson
    }
    
    public String[] getProjectNames() {
        ArrayList<String> projectNames = new ArrayList<>();
        File projectsFolder = new File(projectsPath);

        if (projectsFolder.exists() && projectsFolder.isDirectory()) {
            File[] files = projectsFolder.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.getName().endsWith(".json")) {
                        projectNames.add(file.getName().replace(".json", ""));
                    }
                }
            }
        }

        return projectNames.toArray(new String[0]);
    }
    
    public boolean createNewProject(String name) {
        File projectFile = new File(projectsPath + File.separator + name + ".json");

        if (projectFile.exists()) {
            return false; // Projekt existiert bereits
        }

        try {
            // Erstellen einer leeren JSON-Datei für das Projekt
            projectFile.createNewFile();
            Project newProject = new Project(name); // Erstellen eines neuen Projekts

            // Speichern des Projekts in der Datei
            try (FileWriter writer = new FileWriter(projectFile)) {
                gson.toJson(newProject, writer); // Speichern als JSON
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }
    
    public String renameProject(String oldName, String newName) {
        File oldProjectFile = new File(projectsPath + File.separator + oldName + ".json");
        File newProjectFile = new File(projectsPath + File.separator + newName + ".json");

        if (newName.isBlank()) {
            return "Project name cannot be empty."; // Name darf nicht leer sein
        }

        if (!oldProjectFile.exists()) {
            return "Project with name '" + oldName + "' does not exist."; // Projekt existiert nicht
        }

        // Überprüfen, ob das neue Projekt bereits existiert
        if (newProjectFile.exists()) {
            return "Project with name '" + newName + "' already exists."; // Zielname existiert bereits
        }
        
        if (oldProjectFile.renameTo(newProjectFile)) {
            return ""; // Umbenennung erfolgreich
        } else {
            return "Failed to rename the project. Please try again."; // Umbenennung fehlgeschlagen
        }
    }
    
    
    public void deleteProject(String name) {
        File projectFile = new File(projectsPath + File.separator + name + ".json");

        if (projectFile.exists()) {
            if (projectFile.delete()) {
                System.out.println("Projekt '" + name + "' wurde erfolgreich gelöscht.");
            } else {
                System.out.println("Fehler beim Löschen des Projekts '" + name + "'.");
            }
        }
    }
    
    
    public boolean doesProjectExist(String name) {
        File projectFile = new File(projectsPath + File.separator + name + ".json");
        return projectFile.exists();
    }
    
    
    public Project loadProject(String name) {
        File projectFile = new File(projectsPath + File.separator + name + ".json");

        if (projectFile.exists()) {
            try (FileReader reader = new FileReader(projectFile)) {
                return gson.fromJson(reader, Project.class);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            return null;
        }
    }
}