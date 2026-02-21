/**
 *	A coordinate on a grid. Integer XY values.
 *
 *	@author Mr Greenstein
 */
public class Coordinate implements Comparable<Coordinate>
{
	private int row, col;

	/**
	 *	This constructor assigns the x and y values of the coordinate to row and col - private fields.
	 */
	public Coordinate(int myX, int myY)
	{
		row = myX;
		col = myY;
	}
	
	/* Accessor methods */
	public int getRow() { return row; }
	public int getCol() { return col; }

	/**
	 *	This method checks if two coordinates are equivalent
	 * @param other - the coordinate to compare to
	 */
	@Override
	public boolean equals(Object other)
	{
		return compareTo((Coordinate)other) == 0;
	}
	
	/**
	 *	Coordinate is greater when:
	 *	1. x is greater or
	 *	2. x is equal and y is greater
	 *	3. otherwise Coordinates are equal
	 *	@return		negative if less than, 0 if equal, positive if greater than
	 */
	@Override
	public int compareTo(Coordinate other) {
		if (! (other instanceof Coordinate))
			throw new IllegalArgumentException("compareTo not Coordinate object");
		if (row > ((Coordinate)other).row || row < ((Coordinate)other).row)
			return row - ((Coordinate)other).row;
		if (col > ((Coordinate)other).col || col < ((Coordinate)other).col)
			return col - ((Coordinate)other).col;
		return 0;
	}

	/**
	 *	This method converts the coordinate to a string - basically prints the row and col index of the coordinate
	 */
	public String toString()
	{	return "[ " + row + ", " + col + "]";  }
	
}
