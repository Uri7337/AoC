package Day_02;

import java.util.ArrayList;
import java.util.HashMap;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_1_Day_02 {
	EasyPrint ep = new EasyPrint();

	class Robot{
		char currentPosition;
		int currentPositionValue;
		int distanceCounter = 0; 
		HashMap<Character, Integer> colors = new HashMap<>();

		Robot(char currentPosition){
			//red (r) -> orange (o) -> yellow (y) -> green (g) -> blue (b)-> and violet (v)
			// Add keys and values (color, value)
			colors.put('r', 1); //red
			colors.put('o', 2); //orange
			colors.put('y', 3); //yellow
			colors.put('g', 4); //green
			colors.put('b', 5); //blue
			colors.put('v', 6); //violet

			this.currentPosition=currentPosition;
			this.currentPositionValue=colors.get(currentPosition);

		}

		void move(char nextPosition){
			int nextPositionValue = colors.get(nextPosition);
			
			if(currentPositionValue == nextPositionValue){
				count(colors.size()+1);
			}else{
				if(currentPositionValue<nextPositionValue){
					count((nextPositionValue-currentPositionValue));
				}else{
					count((currentPositionValue-nextPositionValue)+(colors.size()+1));
				}
				this.updatePositon(nextPosition);
			}
		}

		void updatePositon(char nextPosition){
			this.currentPosition = nextPosition;
			this.currentPositionValue=colors.get(this.currentPosition);
		}

		void count(int steps){
			this.distanceCounter+=steps; 
		}

		public int getDistanceCounter() {
			return this.distanceCounter;
		}

	}

	public Object getSolution(String filepath) {

		ArrayList<String> waypoints;

		ArrayList<Character> waypoint = new ArrayList<>();
		
		ReadFile rf = new ReadFile();
		waypoints = new ArrayList<String>();
		waypoints = rf.getInput(filepath);

		char[] charWaypoint = {};
		for (int y = 0; y < waypoints.size(); y++) {
			String line = waypoints.get(y);
			ep.p(line);
			charWaypoint = line.toCharArray();
        }
		
		Robot r = new Robot(charWaypoint[0]);

		for (int i = 1; i < charWaypoint.length; i++) {
			r.move(charWaypoint[i]);
		}
		
		

        return r.getDistanceCounter();
    }

	
	
}
