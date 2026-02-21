/**
 *	A SinglyLinkedList of Coordinate objects representing
 *	a snake on a two-dimensional grid.
 *
 *	@author	
 *	@since	
 */
public class Snake extends SinglyLinkedList<Coordinate> {
		
	/**	Constructor for making a Snake that is 5 grids high facing north.
	 *	Places the snake head at Coordinate location and the tail below.
	 *	Precondition: To place the Snake, the board must have at
	 *				least location.getRow() + 4 more rows.
	 */
	public Snake(Coordinate location) {
		for (int i = 0; i < 5; i++) {
			super.add(new Coordinate(location.getRow() + i, location.getCol()));
		}
	}
	/**
	 *	This constructor converts the parameters and creates a coordinate used to call the parameter above.
	 * @param x - the row index
	 * @param y - the column index
	 */
	public Snake(int x, int y){
		this(new Coordinate(x,y));
	}
	
}