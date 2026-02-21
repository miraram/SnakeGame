/**
 *	SnakeBoard is the gameboard for snake game it is initialized to a specific size and is printed every time the play makes a move.
 *It can also be saved and restored.
 *
 *	@author	Mira Ram
 *	@since	05/10/25
 */
public class SnakeBoard {
	
	/*	fields	*/
	private char[][] board;			// The 2D array to hold the board

	/**
	 *	This is the constructor for gameBoard, it sets up the boarder of the game board and initializes the 2d char array.
	 */
	public SnakeBoard(int height, int width) {
		
		board = new char[height+2][width+2];
		
		for (int r = 0; r < board.length; r++){
			for (int c = 0; c < board[0].length; c++){
				if (r == 0 || r == (board.length - 1)){
					board[r][c] = '-';
				}
				else if (c == 0 || c == (board[0].length - 1)) {
					board[r][c] = '|';
				}
				else {
					board[r][c] = ' ';
				}
			}
		}
		
		//reset all 4 corners
		board[0][0] = '+';
		board[0][board[0].length-1] = '+';
		board[board.length-1][0] = '+';
		board[board.length-1][board[0].length-1] = '+';


	}
	
	
	/**
	 *	Print the board to the screen, also prints the snake and the target on the game board.
	 * @param snake - the game element that is moved by the play, that covers multiple coordinates
	 * @param target - the game element that the snake must land on to get larger
	 */
	public void printBoard(Snake snake, Coordinate target) {
//		board[target.getRow()][target.getCol()] = '+';
		ListNode<Coordinate> s = snake.get(0);
		Coordinate c = s.getValue();
		//board[c.getRow()][c.getCol()] = '@';
		for (int i = 0; i < board.length; i++){
			for (int j = 0; j < board[0].length; j++){

				System.out.print("  ");
				if (target.getRow() == i && target.getCol() == j) {
					System.out.print("+");
				} else if (snake.getHead().getRow() == i && snake.getHead().getCol() == j) {
					System.out.print("@");
				} else if (snake.contains(new Coordinate(i, j))) {
					System.out.print("*");
				} else {
					System.out.print(board[i][j]);
				}
			}
			System.out.println("");
		}
		//System.out.print();

	}
	
	/* Helper methods go here	*/
	
	/*	Accessor methods	*/

	
	/********************************************************/
	/********************* For Testing **********************/
	/********************************************************/
	
	public static void main(String[] args) {
		// Create the board
		int height = 20, width = 25;
		SnakeBoard sb = new SnakeBoard(height, width);
		// Place the snake
		Snake snake = new Snake(3,3);
		// Place the target
		Coordinate target = new Coordinate(1, 7);
		// Print the board
		sb.printBoard(snake, target);
	}
}
