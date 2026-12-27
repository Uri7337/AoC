package Day_03;

import java.util.ArrayList;

import shared.EasyPrint;
import shared.ReadFile;

public class Solution_2_Day_03 {
	EasyPrint ep = new EasyPrint();

	class Tree {
		long id;
		int x;
		int y;

		Tree(int x, int y, long id) {
			this.x = x;
			this.y = y;
			this.id = id;
		}

		void print() {
			ep.p("id:" + this.id + " x:" + this.x + " y:" + this.y);
		}

	}

	Tree getTree(ArrayList<Tree> trees, int x, int y) {
		for (Tree tree : trees) {
			if (tree.x == x && tree.y == y) {
				return tree;
			}
		}
		return null;
	}

	class Square {
		Tree one;
		Tree two;
		Tree three;
		Tree four;
		long[] ids = new long[4];
		boolean isSquare = false;

        public Square(Tree one, Tree two, ArrayList<Tree> trees) {
			this.one = one;
			this.two = two;
			isSquare = this.findSquare(trees);
        }

        private void setIds() {
            ids[0] = one.id;
			ids[1] = two.id;
			ids[2] = three.id;
			ids[3] = four.id;
        }
		
        public long[] getIds() {
			setIds();
            return ids;
        }

		boolean findSquare(ArrayList<Tree> trees){
			if(one.x < two.x){
				//right direction
				//going right
				int s = two.x-one.x;
				
				
			}else{
				//left direction
				//going left

			}
			return false;
		}
		
	}

	public Object getSolution(String filepath) {

		ArrayList<String> line;

		ReadFile rf = new ReadFile();
		line = new ArrayList<String>();
		line = rf.getInput(filepath);

		ArrayList<Tree> trees = new ArrayList<>();
		ArrayList<Square> squares = new ArrayList<>();

		long id = 0;
		for (int y = 0; y < line.size(); y++) {
			// ep.p(line.get(y));
			char[] lineParts = line.get(y).toCharArray();
			for (int x = 0; x < lineParts.length; x++) {
				if (lineParts[x] == '#') {
					Tree t = new Tree(x, y, ++id);
					trees.add(t);
				}

			}
			
		}

		
		//
		for (int i = 0; i < trees.size(); i++) {
			Tree one = trees.get(i);
			for (int j = i+1; j < trees.size()-1; j++) {
				Tree two = trees.get(j);
				Square s = new Square(one,two,trees);	
			}
		}



		return squares;
	}

}
