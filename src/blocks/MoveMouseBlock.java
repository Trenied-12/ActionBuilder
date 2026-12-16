package blocks;

import java.awt.Robot;
import java.util.List;
import java.util.Map;

public class MoveMouseBlock extends Block {

    public MoveMouseBlock(String id, Position position, List<String> connections, Map<String, Object> data) {
        super(id, "MoveMouseBlock", position, connections, data);
    }

    public void execute() {
        Object xObj = getData().get("x");
        Object yObj = getData().get("y");
        if (xObj instanceof Number && yObj instanceof Number) {
            int x = ((Number) xObj).intValue();
            int y = ((Number) yObj).intValue();
            try {
                Robot robot = new Robot();
                robot.mouseMove(x, y);
                System.out.println("Mouse moved to position (" + x + ", " + y + ").");
            } catch (Exception e) {
                System.err.println("Failed to move mouse to position (" + x + ", " + y + ").");
            }
        } else {
            System.err.println("Invalid x or y coordinates for MoveMouseBlock.");
        }
    }
}
