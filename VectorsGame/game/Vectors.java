package game;

import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class Vectors {
	char[][] brd;
	int plyScr;
	int compScr;
	int rnds;
	int plyLastRnd;
	int compLastRnd;
	String plyName;

	int highScr;
	String highName;

	Scanner input = new Scanner(System.in);
	Random rand = new Random();

	public void run() {
		loadHigh();
		iniBrd();
		dpyTop(0);
		askRnd();

		for (int i = 1; i <= rnds; i++) {
			dpyTop(i);
			dpyBrd();

			plyMov();
			compMov();
			scrBrd();
		}
		endGame();
	}

	private void iniBrd() {
		brd = new char[8][8];

		for (int r = 0; r < brd.length; r++) {
			for (int c = 0; c < brd[r].length; c++) {
				brd[r][c] = ' ';
			}
		}
	}

	private void askRnd() {
		System.out.println("What is your name");
		plyName = input.nextLine();
		System.out.print("How many rounds do you want to play? (default 20, max 32) ");
		String line = input.nextLine();

		if (line.equals("")) {
			rnds = 20;
			return;
		}
		try {
			rnds = Integer.parseInt(line);
			if (rnds > 0 && rnds < 33) {
				return;
			}
			System.out.println("Rounds entered was not between 1-32, defaulting to 20 games");
			rnds = 20;
		} catch (NumberFormatException e) {
			System.out.println("Non number was entered, defaulting to 20 games ");
			rnds = 20;
		}
	}

	private void dpyBrd() {

		System.out.print("  ");

		for (int c = 0; c < 8; c++) {
			System.out.print(c + "   ");
		}

		System.out.println();

		for (int r = 0; r < 8; r++) {

			System.out.println("---------------------------------");

			for (int c = 0; c < 8; c++) {

				if (c == 0) {
					System.out.print("| ");
				}

				System.out.print(brd[r][c] + " | ");
			}

			System.out.println(r);
		}

		System.out.println("---------------------------------");
	}

	private void plyMov() {

		while (true) {

			System.out.print("Player(X) Turn, input a row (first) and column (second), make sure to include a space");
			try {
				int row = input.nextInt();
				int col = input.nextInt();
				input.nextLine();

				if (row < 0 || row > 7 || col < 0 || col > 7) {

					System.out.println("Coordinates out of bounds.");
					continue;
				}

				if (brd[row][col] != ' ') {

					System.out.println("That space is already occupied.");
					continue;
				}

				brd[row][col] = 'X';
				break;
			} catch (Exception e) {
				System.out.println("Please enter two numbers.");
				input.nextLine();
			}
		}
	}

	private void compMov() {

		int row;
		int col;

		do {

			row = rand.nextInt(8);
			col = rand.nextInt(8);

		} while (brd[row][col] != ' ');

		brd[row][col] = 'C';
	}

	private void scrBrd() {
		plyLastRnd = 0;
		compLastRnd = 0;

		scrVert();
		scrHori();
		scrDiag();

	}

	private void scrDiag() {
		for (int c = 0; c < 8; c++) {
			scrOneDiag(0, c);
		}for (int r = 1; r < 8; r++) {
			scrOneDiag(r, 0);
		}
		
		for (int c = 0; c < 8; c++) {
	        scrOneDiag2(0, c);
	    }for (int r = 1; r < 8; r++) {
	        scrOneDiag2(r, 7);
	    }	

	}

	private void scrOneDiag(int startRow, int startCol) {

		char curr = brd[startRow][startCol];
		int leg = 1;

		int r = startRow + 1;
		int c = startCol + 1;

		while (r < 8 && c < 8) {
			if (brd[r][c] == curr && curr != ' ') {
				leg++;
			} else {
				addScr(curr, leg);

				curr = brd[r][c];
				leg = 1;
			}
			r++;
			c++;
		}
		addScr(curr, leg);
	}
	
	private void scrOneDiag2(int startRow, int startCol) {

	    char curr = brd[startRow][startCol];
	    int leg = 1;
	    int r = startRow + 1;
	    int c = startCol - 1;
	    while (r < 8 && c >= 0) {
	        if (brd[r][c] == curr && curr != ' ') {
	            leg++;
	        } else {
	            addScr(curr, leg);

	            curr = brd[r][c];
	            leg = 1;
	        }
	        r++;
	        c--;
	    }
	    addScr(curr, leg);
	}

	private void scrVert() {

		for (int c = 0; c < 8; c++) {
			char curr = brd[0][c];
			int leg = 1;
			for (int r = 1; r < 8; r++) {
				if (brd[r][c] == curr && curr != ' ') {
					leg++;
				} else {
					addScr(curr, leg);
					curr = brd[r][c];
					leg = 1;
				}
			}
			addScr(curr, leg);
		}
	}

	private void scrHori() {

		for (int r = 0; r < 8; r++) {
			char curr = brd[r][0];
			int leg = 1;
			for (int c = 1; c < 8; c++) {
				if (brd[r][c] == curr && curr != ' ') {
					leg++;
				} else {
					addScr(curr, leg);
					curr = brd[r][c];
					leg = 1;
				}
			}
			addScr(curr, leg);
		}
	}

	private void addScr(char curr, int leg) {
		int points = 0;
		if (leg == 3) {
			points = 4;
		} else if (leg == 4) {
			points = 6;
		} else if (leg >= 5) {
			points = 10;
		}

		if (curr == 'X') {
			plyScr += points;
		} else if (curr == 'C') {
			compScr += points;
		}
	}

	private void endGame() {

		int finScr = plyScr - compScr;
		dpyBrd();
		if (finScr > highScr) {
			System.out.println("New Highscore detected");
			System.out.println("Congrats, " + plyName + "!");
			saveHigh(plyName, finScr);
		}
		System.out.println("\nGame Over!");
		System.out.println("Player Score: " + plyScr);
		System.out.println("Computer Score: " + compScr);
		System.out.println("Final Score: " + finScr);
		if (finScr > 0) {
			System.out.println("You Win!");
		} else if (finScr < 0) {
			System.out.println("Computer Wins!");
		} else {
			System.out.println("It's a Tie!");
		}
	}

	private void dpyTop(int turn) {
		System.out.println("**************************************");
		System.out.printf("%-37s*%n", "- V E C T O R S");
		System.out.println("**************************************");
		System.out.printf("%-37s*%n", "- High Score: " + highName + " - " + highScr);
		System.out.println("**************************************");
		System.out.printf("%-37s*%n", "- Player Score: " + plyScr + " Last Round " + plyLastRnd);
		System.out.printf("%-37s*%n", "- Computer Score: " + compScr + " Last Round " + compLastRnd);
		System.out.println("**************************************");
		System.out.printf("%-37s*%n", "- Turn " + turn + " of " + rnds);
		System.out.println("**************************************");
	}

	private void loadHigh() {
		try {
			Scanner fileIn = new Scanner(new File("highscore.txt"));
			highName = fileIn.nextLine();
			highScr = Integer.parseInt(fileIn.nextLine());
			fileIn.close();
		} catch (Exception e) {
			highName = "none";
			highScr = 0;
		}
	}

	private void saveHigh(String name, int score) {
		try {
			PrintWriter out = new PrintWriter("highscore.txt");
			out.println(name);
			out.println(score);
			out.close();
		} catch (Exception e) {
			System.out.println("Error saving high score.");
		}
	}

}
