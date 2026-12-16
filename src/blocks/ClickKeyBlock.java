package blocks;

import java.awt.Robot;
import java.util.List;
import java.util.Map;

public class ClickKeyBlock extends Block {

    public ClickKeyBlock(String id, Position position, List<String> connections, Map<String, Object> data) {
        super(id, "ClickKeyBlock", position, connections, data);
    }
    
    public void execute() {
        Object keyCodeObj = getData().get("keyCode");
        if (keyCodeObj instanceof Number) {
            int keyCode = ((Number) keyCodeObj).intValue();
            try {
                Robot robot = new Robot();
                robot.keyPress(keyCode);
                robot.keyRelease(keyCode);
                System.out.println("Key " + keyCode + " clicked.");
            } catch (Exception e) {
                System.err.println("Failed to click key: " + keyCode);
            }
        } else {
            System.err.println("Invalid keyCode for ClickKeyBlock.");
        }
    }
}
