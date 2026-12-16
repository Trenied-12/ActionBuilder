package data;

import blocks.Block;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private String projectName;
    private List<Block> blocks; // Liste von Blöcken im Projekt

    // Standard-Konstruktor für Gson
    public Project() {}

    // Konstruktor
    public Project(String projectName) {
        this.projectName = projectName;
        this.blocks = new ArrayList<>(); // Initialisierte Liste
    }
    
    // Methoden, um Blöcke hinzuzufügen, zu entfernen oder zu bearbeiten
    public void addBlock(Block block) {
        blocks.add(block);
    }

    public void removeBlock(String blockId) {
        blocks.removeIf(block -> block.getId().equals(blockId));
    }

    public Block getBlockById(String blockId) {
        return blocks.stream().filter(block -> block.getId().equals(blockId)).findFirst().orElse(null);
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public List<Block> getBlocks() {
        return blocks;
    }

    public void setBlocks(List<Block> blocks) {
        this.blocks = blocks;
    }
}
