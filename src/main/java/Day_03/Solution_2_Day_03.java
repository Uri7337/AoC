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

	public Object getSolution(String filepath) {

		ArrayList<String> line;

		ReadFile rf = new ReadFile();
		line = new ArrayList<String>();
		line = rf.getInput(filepath);

		ArrayList<Tree> trees = new ArrayList<>();
		ArrayList<char[]> lines = new ArrayList<>();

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
			lines.add(lineParts);
		}

		int squares = 0;
		//Tree one = getTree(trees, 2, 0);
		for (int i = 0; i < trees.size(); i++) {
			
		}



		return squares;
	}

}
