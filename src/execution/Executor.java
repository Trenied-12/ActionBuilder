package execution;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Map;

import blocks.Block;
import blocks.ClickKeyBlock;
import blocks.DelayBlock;
import blocks.MoveMouseBlock;
import blocks.Position;

public class Executor {
	
	public void runProject(String projectName) {
		
		//TODO blöcke aus der .json abfragen, und dementsprechend ausführen
		//Example: 
		
		Map<String, Object> delayData = Map.of("delayTime", 2000); // 2 Sekunden
        Block delayBlock = new DelayBlock("1", new Position(100, 100), new ArrayList<>(), delayData);

        // Block 2: ClickKeyBlock
        Map<String, Object> clickKeyData = Map.of("keyCode", KeyEvent.VK_A); // Taste 'A'
        Block clickKeyBlock = new ClickKeyBlock("2", new Position(200, 200), new ArrayList<>(), clickKeyData);

        // Block 3: MoveMouseBlock
        Map<String, Object> moveMouseData = Map.of("x", 500, "y", 300); // Position (500, 300)
        Block moveMouseBlock = new MoveMouseBlock("3", new Position(300, 300), new ArrayList<>(), moveMouseData);

        // Blöcke ausführen
        delayBlock.execute();
        clickKeyBlock.execute();
        moveMouseBlock.execute();
		
	}

}
