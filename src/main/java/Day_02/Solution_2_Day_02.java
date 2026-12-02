package Day_02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_2_Day_02 {
	EasyPrint ep = new EasyPrint();

	class Robot{
		char currentPosition;
		int currentPositionValue;
		int distanceCounter = 0; 
		HashMap<Character, Integer> colors = new HashMap<>();

		Robot(char currentPosition){
			//red (r) -> orange (o) -> yellow (y) -> green (g) -> blue (b)-> and violet (v)
			// Add keys and values (color, value)
			//roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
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
				count(colors.size());
			}else{
				if(currentPositionValue<nextPositionValue){
					count((nextPositionValue-currentPositionValue));
				}else{
					count((nextPositionValue-currentPositionValue)+(colors.size()));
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

	int getbestMove(ArrayList<Character> waypoint, Robot r){
	
		if(waypoint.contains(r.currentPosition)){
			return waypoint.indexOf(r.currentPosition);
		}else{
			
			int maxDistance = 0;
			int index=0;
			int resultDistanace = 0;
			for (int i = 0; i < waypoint.size(); i++) {
				char instruction = waypoint.get(i);
				int nextPositionValue = r.colors.get(instruction);

				//výpočet distance z místa kde jsem
				if(r.currentPositionValue<nextPositionValue){
					resultDistanace = (nextPositionValue-r.currentPositionValue);
				}else{
					resultDistanace = (nextPositionValue-r.currentPositionValue)+(r.colors.size());
				}

				//porovnání zda je nová distance lepší než co jsem už našel
				if(maxDistance<resultDistanace){
					maxDistance = resultDistanace;
					index= i;
				}

			}
			return index;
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
			charWaypoint = line.toCharArray();
			
        }
		
		Robot r = new Robot('r');

		for (int i = 0; i < charWaypoint.length; i++) {
			waypoint.add(charWaypoint[i]);
		}
		
		while(waypoint.size()!=0){
			int nextMove = getbestMove(waypoint, r);
			r.move(waypoint.get(nextMove));
			waypoint.remove(nextMove);
		}

		

        return r.getDistanceCounter();
    }

	
	
}
