import java.util.NoSuchElementException;

/**
 *	SinglyLinkedList - (description)
 *
 *	@author	
 *	@since	
 */
public class SinglyLinkedList<E extends Comparable<E>>
{
	/* Fields */
	private ListNode<E> head, tail;		// head and tail pointers to list
	
	/* No-args Constructors */
	public SinglyLinkedList() {}
	
	/** Copy constructor */
	public SinglyLinkedList(SinglyLinkedList<E> oldList) {
		head = oldList.head;
		tail = oldList.tail;
	}
	/** this is a getter method for the head node */
	public E getHead() {

		return head.getValue();
	}
	/** this is a getter method for the tail node */
	public E getTail() {
		return tail.getValue();
	}
	
	/**	Clears the list of elements */
	public void clear() {
		head = null; 
	}
	
	/**	Add the object to the end of the list
	 *	@param obj		the object to add
	 *	@return			true if successful; false otherwise
	 */
	public boolean add(E obj) {
		if (obj == null){
			return false;
		}
		else {
			ListNode<E> newNode = new ListNode<E>(obj);
			if (head == null){
				head = newNode;
				tail = newNode;
				return true;
			}
			else {
				tail.setNext(newNode);
				tail = newNode;
				return true;
			}
		}

	}
	
	/**	Add the object at the specified index
	 *	@param index		the index to add the object
	 *	@param obj			the object to add
	 *	@return				true if successful; false otherwise
	 *	@throws NoSuchElementException if index does not exist
	 */
	public boolean add(int index, E obj) {
		if (index == size()){
			add(obj);
			return true;
		}
		else if (index == 0){
			ListNode<E> newNode = new ListNode<E>(obj, head);
			newNode.setNext(head);
			head = newNode;
			return true;
		}
		else if (index > size() || index < 0){
			throw new NoSuchElementException();
//			return false;
		}
		else {
			ListNode<E> nodeBeforeIndex = head;
			for (int i = 0; i < index - 1; i++) {
				nodeBeforeIndex = nodeBeforeIndex.getNext();
			}
			ListNode<E> nodeHolder = nodeBeforeIndex.getNext();
			nodeBeforeIndex.setNext(new ListNode<E>(obj, nodeHolder));
			return true;
		}
	}
	
	/**	@return the number of elements in this list */
	public int size() {
		int counter = 0;
		ListNode<E> node = head;
		while (node != null){
			counter++;
			node = node.getNext();
		}
		return counter;
	}
	
	/**	Return the ListNode at the specified index
	 *	@param index		the index of the ListNode
	 *	@return				the ListNode at the specified index
	 *	@throws NoSuchElementException if index does not exist
	 */
	public ListNode<E> get(int index) {
		ListNode<E> resultNode = head;
		if (index < 0 || index >= size()){
			throw new NoSuchElementException();
		}
		else {
			for (int i = 0; i < index; i++){
				resultNode = resultNode.getNext();
			}
			return resultNode; 
		}

	}
	
	/**	Replace the object at the specified index
	 *	@param index		the index of the object
	 *	@param obj			the object that will replace the original
	 *	@return				the object that was replaced
	 *	@throws NoSuchElementException if index does not exist
	 */
	public E set(int index, E obj) {
		if (index < 0 || index >= size()){
			throw new NoSuchElementException();
		}
		else {
			ListNode<E> resultNode = head;
			for (int i = 0; i < index; i++){
				resultNode = resultNode.getNext();
			}
			ListNode<E> node = new ListNode<E>(resultNode.getValue());
			resultNode.setValue(obj);
			return node.getValue();
		}

	}
	
	/**	Remove the element at the specified index
	 *	@param index		the index of the element
	 *	@return				the object in the element that was removed
	 *	@throws NoSuchElementException if index does not exist
	 */
	public E remove(int index) {
		if (size() == 0 || (index < 0 || index >= size())){
			throw new NoSuchElementException();
		}
		else {
			if (index == 0){
				ListNode<E> holder = head;
				head = head.getNext();
				return holder.getValue();
			}
			ListNode<E> currentNode;
			ListNode<E> beforeNode = head;
			
			for (int i = 0; i < index-1; i++){
				beforeNode = beforeNode.getNext();
			}
			currentNode = beforeNode.getNext();
			beforeNode.setNext(currentNode.getNext());
			return currentNode.getValue();
		}

	}
	
	/**	@return	true if list is empty; false otherwise */
	public boolean isEmpty() {
		if (size() == 0){
			return true; 
		} 
		return false; 
	}
	
	/**	Tests whether the list contains the given object
	 *	@param object		the object to test
	 *	@return				true if the object is in the list; false otherwise
	 */
	public boolean contains(E object) {
		ListNode<E> currentNode = head;
		while (currentNode != null){
			if (currentNode.getValue().equals(object)){
				return true;
			}
			currentNode = currentNode.getNext();
		}
		return false;
	}
	
	/**	Return the first index matching the element
	 *	@param element		the element to match
	 *	@return				if found, the index of the element; otherwise returns -1
	 */
	public int indexOf(E element) {
		ListNode<E> currentNode = head;
		for (int i = 0; i < size(); i++){
			if (currentNode.getValue().equals(element)){
				return i;
			}
			currentNode = currentNode.getNext();
		}
		return -1;
	}
	
	/**	Prints the list of elements */
	public void printList()
	{
		ListNode<E> ptr = head;
		while (ptr != null)
		{
			System.out.print(ptr.getValue() + "; ");
			ptr = ptr.getNext();
		}
	}
	

}
