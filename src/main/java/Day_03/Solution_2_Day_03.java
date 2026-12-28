package Day_03;

import java.util.ArrayList;
import java.util.Arrays;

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
			if(isSquare) setIds();
		}

		private void setIds() {
			ids[0] = one.id;
			ids[1] = two.id;
			ids[2] = three.id;
			ids[3] = four.id;
		}

		public long[] getIds() {
			setIds();
			return this.ids;
		}

		boolean findSquare(ArrayList<Tree> trees) {
			int threeXcoord;
			int threeYcoord;

			int fourXcoord;
			int fourYcoord;

			if (one.x < two.x) {
				/*
					 1
					.#...
					....# 2
					.....
				  3	#....
					...#. 4
				
				*/
				
				threeXcoord = one.x - (two.y - one.y);							
				threeYcoord = one.y + (two.x - one.x);

				fourXcoord = two.x - (two.y - one.y);
				fourYcoord = two.y + (two.x - one.x);
			} else {
				threeXcoord = one.x + (two.y + one.y);
				threeYcoord = one.y + (one.x - two.x);

				fourXcoord = two.x + (two.y - one.y);
				fourYcoord = two.y + (one.x - two.x);
			}

			for (Tree t : trees) {

				if (t.x == threeXcoord && t.y == threeYcoord && t.id != one.id) {
					this.three = t;
				}

				if (t.x == fourXcoord && t.y == fourYcoord && t.id != two.id) {
					this.four = t;
				}
			}

			return three != null && four != null;
		}

		void printSquare(){
			for (int i = 0; i < ids.length; i++) {
				ep.np(ids[i]+" ");
			}
			ep.p("");
		}

	}

	int countSquares(ArrayList<Square> squares) {
		int x = 0;
		for (Square square : squares) {
			if (square.isSquare) {
				x++;

			}
		}
		return x;
	}

	void removeDupliciteSquares(ArrayList<Square> squares){
		for (int i = 0; i < squares.size()-1; i++) {
			
			for (int j = i+1; j < squares.size(); j++) {
				Square s1 = squares.get(i);
				Square s2 = squares.get(j);
				long[] s1ids = s1.getIds();
				long[] s2ids = s2.getIds();
				Arrays.sort(s1ids);
				Arrays.sort(s2ids);
				if(Arrays.equals(s1ids, s2ids)) squares.remove(j);	
			}
		}
	}

	void debugg(ArrayList<Square> squares){
		for (int i = 0; i < squares.size(); i++) {
			squares.get(i).printSquare();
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
			for (int j = i + 1; j < trees.size() - 1; j++) {
				Tree two = trees.get(j);
				Square s = new Square(one, two, trees);
				if (s.isSquare)
					squares.add(s);
			}
		}
		
		removeDupliciteSquares(squares);

		debugg(squares);

		return countSquares(squares);
	}

}


/*
			#.###
			.##.#
			##.##
			.#.#.
			.##.#

			#..#..#
			.......
			.......
			#..#..#
			.......
			.......
			#..#..#

*/