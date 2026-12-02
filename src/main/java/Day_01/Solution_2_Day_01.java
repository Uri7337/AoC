package Day_01;

import java.util.ArrayList;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_2_Day_01 {
	EasyPrint ep = new EasyPrint();
	
	ArrayList<String> ids;


	public Object getSolution(String filepath) {
		
		ReadFile rf = new ReadFile();
		ids = new ArrayList<String>();
		ids = rf.getInput(filepath);

		int answer = 0;

		for (int y = 0; y < ids.size(); y++) {
			String line = ids.get(y);
			ep.p(line);
			

        }


        return answer;
    }
	
}
