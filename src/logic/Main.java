package logic;

import data.FileManager;
import data.UpdateManager;
import execution.Executor;
import ui.MainMenu;

public class Main {
	
	public static String version = "1.0";
	public static String versionsWebsiteURL = "https://github.com/Trenied-12/ActionBuilder/blob/main/versions";
	
	public static boolean developingGame = false;
	
	public static void main(String[] args) {
		
		FileManager fileManager = new FileManager();
		fileManager.readUpdateLog();
		
		fileManager.checkForConfigData();
		
		UpdateManager updateManager = new UpdateManager();
		
		if(updateManager.hasConnection() && !developingGame) {
			
			updateManager.doUpdates();
			
		} else {
			
			MainMenu mainMenu = new MainMenu();
			mainMenu.createAndShowGUI();
			
		}
		
	}

}
