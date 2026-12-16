package blocks;

import java.util.List;
import java.util.Map;

public abstract class Block {
    private String id; // Eindeutige ID des Blocks
    private String type; // Typ des Blocks
    private Position position; // Position des Blocks
    private List<String> connections; // Verbindungen zu anderen Blöcken
    private Map<String, Object> data; // Zusätzliche Daten

    // Konstruktor
    public Block(String id, String type, Position position, List<String> connections, Map<String, Object> data) {
        this.id = id;
        this.type = type;
        this.position = position;
        this.connections = connections;
        this.data = data;
    }

    // Getter und Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public List<String> getConnections() {
        return connections;
    }

    public void setConnections(List<String> connections) {
        this.connections = connections;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    // Abstrakte Methode: Jeder Block definiert, was er tut
    public abstract void execute();
}
