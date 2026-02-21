import java.io.PrintWriter;
import java.util.Scanner;

/**
 *	Snake Game - The objective of the game is for the snake to “eat” as many targets as it can. When a target is eaten, the snake’s
 * tail grows by one segment and a new target location is chosen at random on the board. The longer the tail
 * grows, the less open spaces are available, and the more difficult it is for the snake to move. In the figure below,
 * the snake’s tail has become so long it is blocking a clear path to the target.
 *	
 *	@author	Mira
 *	@since	05/10/25
 */
public class SnakeGame {
	
	private Snake snake;		// the snake in the game
	private SnakeBoard board;	// the game board
	private Coordinate target;	// the target for the snake
	private int score;			// the score of the game
	private boolean isComplete;

	/**
	 *	This is the constructor for snake game, it initializes all the values like the dimensions of the board, the target
	 *location, the score, and prints the introduction, also where the game is in a while loop so called until game is complete.
	 */
	public SnakeGame() {
		board = new SnakeBoard(20,25);
		snake = new Snake((int)(Math.random()*15 + 1) , (int)(Math.random()*24 + 1));
		target = new Coordinate((int)(Math.random()*15 + 1) , (int)(Math.random()*24 + 1));
		score = 0;
		isComplete = false;
		printIntroduction();
		while (!isComplete) {
			playGame();
		}
		System.out.println("Game over! Your final score was " + score + ". Thank you for playing the Snake Game");

	}
	/**
	 *	In the playGame method, the user is prompted for directions and their desirable positions, and then help menu and its functionalities
	 * are also described here. Useres can choose directions, quit the game, ask for help, or save and restore their games.
	 */
	private void playGame() {
		board.printBoard(snake, target);
		System.out.println(getScore());
		char userInput = Prompt.getChar("Score: " + score + " (w - North, s - South, d - East, a - West, h - Help)");
		Coordinate next = null;
		int r = snake.getHead().getRow();
		int c = snake.getHead().getCol();
		boolean fl = false;
		switch (userInput) {
			case 'h':
				helpMenu();
				break;
			case 'q':
				char i = Prompt.getChar("Would you like to quit Snake Game? (Y or N)");
				if (i == 'Y'){
					System.out.println("Thank you for playing the Snake Game!");
					isComplete= true;
					return;
				}
				break;
			case 'w':
				next = new Coordinate(r-1,c);
				break;
			case 's':
				next = new Coordinate(r+1,c);
				break;
			case 'd':
				next = new Coordinate(r,c+1);
				break;
			case 'a':
				next = new Coordinate(r,c-1);
				break;
			case 'f':
				saveGame();
				fl = true;
				break;
			case 'r':
				restoreGame();
				fl = true;
				break;
		}
		System.out.println();
		if(!fl) {
			if (isGoodLoc(next)) {
				snake.add(0, next);
				if (next.equals(target)) {
					score += 1;
					target = new Coordinate((int) (Math.random() * 15 + 1), (int) (Math.random() * 24 + 1));
					while (snake.contains(target)) {
						target = new Coordinate((int) (Math.random() * 15 + 1), (int) (Math.random() * 24 + 1));
					}
				} else {
					snake.remove(snake.size() - 1);
				}
			}
		}

	}
	/**
	 *	This method (saveGame) saves all the information from the users game so when they want to come back to it they can
	 * play from where they left off.
	 */
	public void saveGame() {
		String nameOfFile = "savedGame.txt";
		ListNode<Coordinate> currentNode = snake.get(0);
		PrintWriter printwriter = FileUtils.openToWrite(nameOfFile);
		printwriter.println(score);
		int r = target.getRow();
		int c = target.getCol();
		printwriter.println(r + " " + c);
		for (ListNode<Coordinate> current = snake.get(0); current != null; current = current.getNext()){
			printwriter.println(current.getValue().getRow() + " " + current.getValue().getCol());
		}
		printwriter.close();
		System.out.println("This SnakeGame has been saved to: \"savedGame.txt\" !");

	}
	/**
	 *	This method (restoreGame) takes all the key information stored on the saved txt file and uses it to set up the game as the
	 *player left it.
	 */
	public void restoreGame() {
		String nameOfFile = "savedGame.txt";
		Scanner s = FileUtils.openToRead(nameOfFile);
		score = s.nextInt();
		target = new Coordinate(s.nextInt(), s.nextInt());
		while(snake.size() > 0){
			snake.remove(0);
		}
		while (s.hasNextInt()){
			Coordinate c = new Coordinate(s.nextInt(), s.nextInt());
			snake.add(c);
		}
		s.close();
		System.out.println("SnakeGame has been restored from \"savedGame.txt\" !");
	}
	/**
	 *	This method, isGoodLoc, checks if the location from the parameter is a viable option and is within the grid.
	 * @param c - the coordinate to be checked.
	 */
	public boolean isGoodLoc(Coordinate c){
		if (c.getRow() <= 0 || c.getRow() > 20 || c.getCol() <= 0 || c.getCol() > 25 ){
			return false;
		}
		if (!snake.contains(c)){return true; }
		return false;
	}
	/**
	 *	This is the getter method for the private field score.
	 */
	public int getScore(){
		return score;
	}

	/*	Main method	*/
	public static void main(String[] args) {
		SnakeGame sg = new SnakeGame();
	}
	
	/**	Print the game introduction	*/
	public void printIntroduction() {
		System.out.println("  _________              __            ________");
		System.out.println(" /   _____/ ____ _____  |  | __ ____  /  _____/_____    _____   ____");
		System.out.println(" \\_____  \\ /    \\\\__  \\ |  |/ // __ \\/   \\  ___\\__  \\  /     \\_/ __ \\");
		System.out.println(" /        \\   |  \\/ __ \\|    <\\  ___/\\    \\_\\  \\/ __ \\|  Y Y  \\  ___/");
		System.out.println("/_______  /___|  (____  /__|_ \\\\___  >\\______  (____  /__|_|  /\\___  >");
		System.out.println("        \\/     \\/     \\/     \\/    \\/        \\/     \\/      \\/     \\/");
		System.out.println("\nWelcome to SnakeGame!");
		System.out.println("\nA snake @****** moves around a board " +
							"eating targets \"+\".");
		System.out.println("Each time the snake eats the target it grows " +
							"another * longer.");
		System.out.println("The objective is to grow the longest it can " +
							"without moving into");
		System.out.println("itself or the wall.");
		System.out.println("\n");
	}
	
	/**	Print help menu	*/
	public void helpMenu() {
		System.out.println("\nCommands:\n" +
							"  w - move north\n" +
							"  s - move south\n" +
							"  d - move east\n" +
							"  a - move west\n" +
							"  h - help\n" +
							"  f - save game to file\n" +
							"  r - restore game from file\n" +
							"  q - quit");
		Prompt.getString("Press enter to continue");
	}
	
}