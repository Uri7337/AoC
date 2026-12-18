package Day_03;

import java.util.ArrayList;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_1_Day_03 {
	EasyPrint ep = new EasyPrint();

	class Tree{
		double id;
		int x;
		int y;

		Tree(int x, int y, double id){
			this.x = x;
			this.y = y;
			this.id = id;
		}

		void print(){
			ep.p("id:"+ this.id +" x:"+this.x+" y:"+this.y);
		}

	}

	Tree getTree(ArrayList<Tree> trees, int x, int y){
		for (Tree tree : trees) {
			if(tree.x == x && tree.y == y){
				return tree;
			}
		}
		return null;
	}

	public Object getSolution(String filepath) {

		ArrayList<String> line;

		ReadFile rf = new ReadFile();
		line = new ArrayList<String>();
		line = rf.getInput(filepath);

		ArrayList<Tree> trees = new ArrayList<>(); 
		ArrayList<char[]> lines = new ArrayList<>();

		double id =0;
		for (int y = 0; y < line.size(); y++) {
			//ep.p(line.get(y));
			char[] lineParts = line.get(y).toCharArray();
			for (int x = 0; x < lineParts.length; x++) {
				if(lineParts[x] == '#'){
					Tree t = new Tree(x, y, ++id);
					trees.add(t);
				}
				
			}
			lines.add(lineParts);
		}

		int squares = 0;
		for (int y = 0; y < lines.size(); y++) {
			char[] lineParts = lines.get(y);
			for (int x = 0; x < lineParts.length-1; x++) {
				if(lineParts[x]=='#'){
					Tree one = getTree(trees, x, y);
					//hledani druheho #
					for (int i = x+1; i < lineParts.length; i++) {
						if(lineParts[i]=='#'){
							Tree two = getTree(trees, i, y);
							//one.print();
							//two.print();
							int squareVal = (two.x-one.x)+one.y;
							if(!(squareVal>lines.size())){
								if(getTree(trees, one.x, squareVal)!=null && getTree(trees, two.x, squareVal)!=null){
									Tree three = getTree(trees, one.x, squareVal);
									Tree four = getTree(trees, two.x, squareVal); 
									if(three!= null && four!= null){
										if(one.id!=three.id && two.id!=four.id){
											//ep.p("squares");
											squares++;

										}
									}
									
									
								}
							}
							
						}
					}
					//ep.p("----------");
				}
				
			}
		}
		

		

        return squares;
    }

	
	
}
