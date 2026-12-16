package blocks;

import java.util.List;
import java.util.Map;

public class DelayBlock extends Block {

    public DelayBlock(String id, Position position, List<String> connections, Map<String, Object> data) {
        super(id, "DelayBlock", position, connections, data);
    }

	public void execute() {
        Object delayTimeObj = getData().get("delayTime");
        if (delayTimeObj instanceof Number) {
            long delayTime = ((Number) delayTimeObj).longValue();
            try {
                Thread.sleep(delayTime);
                System.out.println("Delay for " + delayTime + "ms completed.");
            } catch (InterruptedException e) {
                System.err.println("Delay interrupted!");
            }
        } else {
            System.err.println("Invalid delayTime for DelayBlock.");
        }
    }
}
