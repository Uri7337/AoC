package Day_02;

import java.util.ArrayList;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_1_Day_02 {
	EasyPrint ep = new EasyPrint();

	public Object getSolution(String filepath) {

		ArrayList<String> waypoints;

		ArrayList<Character> waypoint = new ArrayList<>();
		
		ReadFile rf = new ReadFile();
		waypoints = new ArrayList<String>();
		waypoints = rf.getInput(filepath);

		for (int y = 0; y < waypoints.size(); y++) {
			String line = waypoints.get(y);
			
			

        }

		
		
		

        return -1;
    }

	
	
}
