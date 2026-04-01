package cp213;

/**
 * A single linked list structure of {@code T} objects. Extends the
 * {@code SingleLink} class.
 *
 * @author Mwilu Siakachoma, 169107092, siak7092@mylaurier.ca
 * @version 2025-11-03
 * @param <T> the {@code SingleNode} data type
 */
public class SingleList<T extends Comparable<T>> extends SingleLink<T> {

    /**
     * Searches for the first occurrence of {@code key} in this SingleList. Private
     * helper methods - used only by other ADT methods.
     *
     * @param key the object to look for
     * @return a pointer to the node previous to the node containing {@code key}
     */
    private SingleNode<T> linearSearch(final T key) {

	// your code here

	SingleNode<T> prev = null;
	SingleNode<T> curr = this.front;

	while (curr != null && curr.getDatum().compareTo(key) != 0) {
	    prev = curr;
	    curr = curr.getNext();
	}

	return prev;
    }

    /**
     * Appends data to the end of {@code this}
     *
     * @param datum the object to append
     */
    public void append(final T datum) {

	// your code here
	SingleNode<T> node = new SingleNode<>(datum, null);

	if (this.front == null) {
	    this.front = node;
	} else {
	    this.rear.setNext(node);
	}

	this.rear = node;
	this.length++;

    }

    /**
     * Removes duplicates from {@code this}. The list contains one and only one of
     * each object formerly present in {@code this}. The first occurrence of each
     * object is preserved.
     */
    public void clean() {

	// your code here
	SingleNode<T> node = this.front;

	while (node != null) {
	    SingleNode<T> node2 = node;

	    while (node2.getNext() != null) {
		if (node2.getNext().getDatum().compareTo(node.getDatum()) == 0) {
		    node2.setNext(node2.getNext().getNext());
		    this.length--;

		    if (node2.getNext() == null) {
			this.rear = node2;
		    }
		} else {
		    node2 = node2.getNext();
		}
	    }

	    node = node.getNext();
	}

    }

    /**
     * Combines the contents of {@code left} and {@code right} into {@code this}.
     * Moves nodes only - does not refer to data in any way, or call the high-level
     * methods {@code insert} or {@code remove}. {@code left} and {@code right} are
     * empty when done. Nodes are moved alternately from {@code left} and
     * {@code right} into {@code this}. {@code this} may be empty. May call any
     * appropriate {@code SingleLink} helper methods available. {@code left} and
     * {@code right} are not necessarily the same length.
     *
     * @param left  the first {@code SingleList} to extract nodes from
     * @param right the second {@code SingleList} to extract nodes from
     */
    public void combine(final SingleList<T> left, final SingleList<T> right) {

	// your code here
	while (!(left.isEmpty()) || !(right.isEmpty())) {
	    if (!(left.isEmpty())) {
		this.moveFrontToRear(left);
	    }

	    if (!(right.isEmpty())) {
		this.moveFrontToRear(right);
	    }
	}

    }

    /**
     * Determines if {@code this} contains {@code key}.
     *
     * @param key the key object to look for
     * @return {@code true} if {@code key} is in {@code this}, {@code false}
     *         otherwise
     */
    public boolean contains(final T key) {

	// your code here
	SingleNode<T> node = this.linearSearch(key);

	return (node != null && node.getNext() != null)
		|| (node == null && this.front != null && this.front.getDatum().compareTo(key) == 0);
    }

    /**
     * Finds the number of times {@code key} appears in {@code this}.
     *
     * @param key the object to look for
     * @return the number of times {@code key} appears in {@code this}
     */
    public int count(final T key) {

	// your code here
	int count = 0;
	SingleNode<T> node = this.front;

	while (node != null) {
	    if (node.getDatum().compareTo(key) == 0) {
		count++;
	    }
	    node = node.getNext();
	}

	return count;
    }

    /**
     * Finds and returns the object in {@code this} that matches {@code key}.
     *
     * @param key the object to search for
     * @return the object that matches {@code key}, {@code null} otherwise
     */
    public T find(final T key) {

	// your code here

	SingleNode<T> prev = this.linearSearch(key);
	T obj = null;

	if (prev == null && this.front != null && this.front.getDatum().compareTo(key) == 0) {

	    obj = this.front.getDatum();

	} else if (prev != null && prev.getNext() != null) {
	    obj = prev.getNext().getDatum();
	}

	return obj;
    }

    /**
     * Get the {@code n}th object in {@code this}.
     *
     * @param n the index of the object to return
     * @return the nth object in {@code this} if {@code n} is a valid index,
     *         {@code null} otherwise
     */
    public T get(final int n) {

	// your code here

	if (n < 0 || n >= this.length) {
	    return null;
	}

	SingleNode<T> curr = this.front;

	for (int i = 0; i < n; i++) {
	    curr = curr.getNext();
	}

	T obj = curr.getDatum();

	return obj;
    }

    /**
     * Determines whether two lists are identical.
     *
     * @param source the list to compare against {@code this}
     * @return {@code true} if {@code this} contains the same objects in the same
     *         order as {@code source}, {@code false} otherwise
     */
    public boolean equals(final SingleList<T> source) {

	// your code here

	boolean identical = true;
	SingleNode<T> node1 = this.front;
	SingleNode<T> node2 = source.front;

	if (source.length != this.length) {
	    identical = false;
	} else {
	    while (node1 != null && node2 != null && identical == true) {

		if (node1.getDatum().compareTo(node2.getDatum()) != 0) {
		    identical = false;
		}

		node1 = node1.getNext();
		node2 = node2.getNext();
	    }
	}

	return identical;
    }

    /**
     * Finds the first location of {@code key} in {@code this}.
     *
     * @param key the object to search for
     * @return the index of {@code key} in {@code this}, -1 otherwise
     */
    public int index(final T key) {

	// your code here

	SingleNode<T> curr = this.front;
	int i = 0;

	while (curr != null) {

	    if (curr.getDatum().compareTo(key) == 0) {
		return i;
	    }

	    curr = curr.getNext();
	    i++;

	}

	return -1;
    }

    /**
     * Inserts object into {@code this} at index {@code i}. If {@code i} greater
     * than the length of {@code this}, append data to the rear of {@code this}.
     *
     * @param i     The index to insert the new data at.
     * @param datum The new object to insert into this SingleList.
     */
    public void insert(int i, final T datum) {

	// your code here

	if (i <= 0) {
	    this.prepend(datum);
	} else if (i >= this.length) {
	    this.append(datum);
	} else {
	    SingleNode<T> curr = this.front;

	    for (int loop = 1; loop < i; loop++) {
		curr = curr.getNext();
	    }

	    SingleNode<T> node = new SingleNode<>(datum, curr.getNext());
	    curr.setNext(node);
	    this.length++;
	}

    }

    /**
     * Creates an intersection of {@code left} and {@code right} into {@code this}.
     * Copies data to {@code this}. {@code left} and {@code right} are unchanged.
     * Values from {@code left} are copied in order first, then objects from
     * {@code right} are copied in order.
     * <p>
     * In an intersection, data copied to {@code this} must appear in both
     * {@code left} and {@code right}.
     *
     * @param left  the first {@code SingleList} to create an intersection from
     * @param right the second {@code SingleList} to create an intersection from
     */
    public void intersection(final SingleList<T> left, final SingleList<T> right) {

	// your code here

	SingleNode<T> leftNode = left.front;

	while (leftNode != null) {
	    SingleNode<T> rightNode = right.front;

	    while (rightNode != null) {
		if (leftNode.getDatum().compareTo(rightNode.getDatum()) == 0) {
		    this.append(leftNode.getDatum());
		    break;
		}

		rightNode = rightNode.getNext();
	    }

	    leftNode = leftNode.getNext();
	}

    }

    /**
     * Finds the maximum object in {@code this}.
     *
     * @return the maximum object or {@code null} if {@code this} is empty
     */
    public T max() {

	// your code here

	if (this.front == null) {
	    return null;
	}

	T maximum = this.front.getDatum();
	SingleNode<T> curr = this.front.getNext();

	while (curr != null) {
	    if (curr.getDatum().compareTo(maximum) > 0) {
		maximum = curr.getDatum();
	    }

	    curr = curr.getNext();
	}

	return null;
    }

    /**
     * Finds the minimum object in {@code this}.
     *
     * @return the minimum object or {@code null} if {@code this} is empty
     */
    public T min() {

	// your code here
	if (this.front == null) {
	    return null;
	}

	T minimum = this.front.getDatum();
	SingleNode<T> curr = this.front.getNext();

	while (curr != null) {
	    if (curr.getDatum().compareTo(minimum) < 0) {
		minimum = curr.getDatum();
	    }

	    curr = curr.getNext();
	}

	return minimum;
    }

    /**
     * Inserts object into the front of {@code this}.
     *
     * @param datum the object to insert into the front of {@code this}
     */
    public void prepend(final T datum) {

	// your code here

	SingleNode<T> node = new SingleNode<>(datum, this.front);

	this.front = node;

	if (this.rear == null) {
	    this.rear = node;
	}

	this.length++;

    }

    /**
     * Finds, removes, and returns the object in {@code this} that matches
     * {@code key}.
     *
     * @param key the object to search for
     * @return the object matching {@code key}, {@code null} otherwise
     */
    public T remove(final T key) {

	// your code here

	T obj = null;
	SingleNode<T> prev = this.linearSearch(key);

	if (prev == null && this.front != null && this.front.getDatum().compareTo(key) == 0) {
	    obj = this.front.getDatum();
	    this.front = this.front.getNext();
	    this.length--;

	    if (this.front == null) {
		this.rear = null;
	    }
	} else if (prev != null && prev.getNext() != null) {
	    obj = prev.getNext().getDatum();
	    prev.setNext(prev.getNext().getNext());
	    this.length--;

	    if (prev.getNext() == null) {
		this.rear = prev;
	    }
	}

	return obj;
    }

    /**
     * Removes and returns the object at the front of {@code this}.
     *
     * @return the object at the front of {@code this}, if empty return {@code null}
     */
    public T removeFront() {

	// your code here

	T obj = null;

	if (this.front != null) {
	    obj = this.front.getDatum();
	    this.front = this.front.getNext();
	    this.length--;

	    if (this.front == null) {
		this.rear = null;
	    }
	}

	return obj;
    }

    /**
     * Finds and removes all objects in {@code this} that match {@code key}.
     *
     * @param key the object to search for
     */
    public void removeMany(final T key) {

	// your code here

	while (this.front != null && this.front.getDatum().compareTo(key) == 0) {
	    this.front = this.front.getNext();
	    this.length--;
	}

	if (this.front != null) {
	    SingleNode<T> curr = this.front;

	    while (curr.getNext() != null) {

		if (curr.getNext().getDatum().compareTo(key) == 0) {
		    curr.setNext(curr.getNext().getNext());
		    this.length--;

		} else {
		    curr = curr.getNext();
		}
	    }

	    this.rear = curr;
	} else {
	    this.rear = null;
	}

    }

    /**
     * Reverses the order of the objects in {@code this}.
     */
    public void reverse() {

	// your code here

	if (this.front != null && this.front.getNext() != null) {
	    this.rear = this.front;

	    SingleNode<T> curr = this.front;
	    SingleNode<T> prev = null;
	    SingleNode<T> next = null;

	    while (curr != null) {
		next = curr.getNext();
		curr.setNext(prev);
		prev = curr;
		curr = next;

	    }
	    this.front = prev;
	}

    }

    /**
     * Splits the contents of {@code this} into {@code left} and {@code right}.
     * Moves nodes only - does not move data or call high-level methods.
     * {@code this} is empty when done.The first half of {@code this} is moved to
     * {@code left}, and the last half of {@code this} is moved to {@code right}. If
     * the resulting lengths are not the same, left should have one more object than
     * right. Order is preserved. {@code left} and {@code right} may already contain
     * data.
     *
     * @param left  the first {@code SingleList} to move nodes to
     * @param right the second {@code SingleList} to move nodes to
     */
    public void split(final SingleList<T> left, final SingleList<T> right) {

	// your code here

	if (this.front != null) {

	    int leftLen = (this.length + 1) / 2;
	    int rightLen = this.length - leftLen;

	    left.front = this.front;

	    SingleNode<T> curr = this.front;

	    for (int i = 1; i < leftLen; i++) {
		curr = curr.getNext();
	    }

	    right.front = curr.getNext();
	    right.rear = this.rear;
	    left.rear = this.rear;
	    curr.setNext(null);

	    left.length = leftLen;
	    right.length = rightLen;

	    this.front = null;
	    this.rear = null;
	    this.length = 0;
	}

    }

    /**
     * Splits the contents of {@code this} into {@code left} and {@code right}.
     * Moves nodes only - does not move data or call the high-level methods
     * {@code insert} or {@code remove}. {@code this} is empty when done. Nodes are
     * moved alternately from {@code this} to the rear of {@code left} and
     * {@code right}. {@code left} and {@code right} may already contain data.
     * <p>
     * This is the opposite of the combine method.
     *
     * @param left  the first {@code SingleList} to move nodes to
     * @param right the second {@code SingleList} to move nodes to
     */
    public void splitAlternate(final SingleList<T> left, final SingleList<T> right) {

	// your code here

	boolean leftSide = true;

	while (this.front != null) {

	    if (leftSide) {
		left.moveFrontToRear(this);

	    } else {
		right.moveFrontToRear(this);
	    }

	    leftSide = !(leftSide);
	}
    }

    /**
     * Creates an union of {@code left} and {@code right} into {@code this}. Copies
     * data to {@code this}. {@code left} and {@code right} are unchanged. Values
     * from {@code left} are copied in order first, then objects from {@code right}
     * are copied in order.
     * <p>
     * In an intersection, data copied to {@code this} must appear in one or both of
     * {@code left} and {@code right}.
     *
     * @param left  the first {@code SingleList} to create an union from
     * @param right the second {@code SingleList} to create an union from
     */
    public void union(final SingleList<T> left, final SingleList<T> right) {

	// your code here

	SingleNode<T> curr = left.front;

	while (curr != null) {
	    this.append(curr.getDatum());
	    curr = curr.getNext();

	}

	curr = right.front;

	while (curr != null) {
	    if (!(this.contains(curr.getDatum()))) {
		this.append(curr.getDatum());
	    }

	    curr = curr.getNext();
	}

    }
}
