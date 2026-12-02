package Day_01;

import java.util.ArrayList;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_1_Day_01 {
	EasyPrint ep = new EasyPrint();

	long count(ArrayList<Integer> indexes){
		long res = 1;
		for (int index : indexes) {
			res *= index;
			ep.p(index);
		}
		return res;
	}

	void saveIndex(int x, ArrayList<Integer> indexes){
		indexes.add(x);
	}

	public Object getSolution(String filepath) {

		ArrayList<String> ids;

		ArrayList<Integer> indexes = new ArrayList<>();
		
		ReadFile rf = new ReadFile();
		ids = new ArrayList<String>();
		ids = rf.getInput(filepath);

		
		int indexArray[] = new int[9999];

		for (int y = 0; y < ids.size(); y++) {
			String line = ids.get(y);
			indexArray[Integer.parseInt(line)]+=1;
			

        }

		
		for(int results = 0; results<3;results++){
			int max = 0;
			int indexMax = 0;
			for (int i = 0; i < indexArray.length; i++) {
				if (indexArray[i]>max){
					indexMax = i;
					max = indexArray[i];
				}
			}
			saveIndex(indexMax, indexes);
			indexArray[indexMax] = -1;
		}
		

        return count(indexes);
    }

	
	
}
