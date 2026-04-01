package cp213;

/**
 * A single linked priority queue structure of {@code T} objects. These data
 * objects must be Comparable - i.e. they must provide the {@code compareTo}
 * method. Only the {@code T} data at the front of the priority queue is visible
 * through the standard priority queue methods. Extends the {@code SingleLink}
 * class.
 *
 * @author Mwilu Siakachoma, 169107092, siak7092@mylaurier.ca
 * @version 2025-11-03
 * @param <T> the {@code SingleNode} data type
 */
public class SinglePriorityQueue<T extends Comparable<T>> extends SingleLink<T> {

    /**
     * Combines the contents of {@code left} and {@code right} into {@code this}.
     * Moves nodes only - does not refer to data in any way, or call the high-level
     * methods {@code insert} or {@code remove}. {@code left} and {@code right} are
     * empty when done. Nodes are moved such that they are inserted in order into
     * {@code this}. May call any appropriate {@code SingleLink} helper methods
     * available. {@code left} and {@code right} are not necessarily the same
     * length. {@code this} must be empty at start, or the method throws an
     * {@code AssertionError}. (This significantly simplifies the code.)
     *
     * @param left  the first {@code SingleQueue} to extract nodes from
     * @param right the second {@code SingleQueue} to extract nodes from
     */
    public void combine(final SinglePriorityQueue<T> left, final SinglePriorityQueue<T> right) {
	assert this.front == null : "May combine into an empty Priority Queue only";

	// your code here

	SingleNode<T> left2 = left.front;
	SingleNode<T> right2 = right.front;
	SingleNode<T> node = null;

	while (right2 != null || left2 != null) {
	    SingleNode<T> node2;

	    if (right2 != null && (right2.getDatum().compareTo(left2.getDatum()) >= 0 || left2 != null)) {
		node2 = right2;
		right2 = right2.getNext();

	    } else {
		node2 = left2;
		left2 = left2.getNext();
	    }

	    if (this.front == null) {
		this.front = node2;

	    } else {
		node.setNext(node2);

	    }

	    node = node2;
	}

	left.front = null;
	left.length = 0;
	right.front = null;
	right.length = 0;

    }

    /**
     * Adds object to {@code this}. Data is stored in priority order, with highest
     * priority object at the front of {@code this}, and lowest at the rear.
     * Priority is determined by simple comparison - lower valued objects have
     * higher priority. For example, 1 has a higher priority than 2. (Think of the
     * phrase, "We're number one!" as an indication of priority.)
     * <p>
     * When inserting object int the priority queue, the queue must remain sorted.
     * Hence you need to find the proper location for the inserted object.
     *
     * @param datum object to insert in sorted order in priority queue
     */
    public void insert(final T datum) {

	// your code here

	SingleNode<T> node = new SingleNode<>(datum, null);

	if (this.front == null || datum.compareTo(this.front.getDatum()) < 0) {

	    node.setNext(this.front);
	    this.front = node;

	} else {

	    SingleNode<T> node2 = this.front;

	    while (node2.getNext() != null && datum.compareTo(node2.getNext().getDatum()) >= 0) {

		node2 = node2.getNext();

	    }

	    node.setNext(node2.getNext());
	    node2.setNext(node);
	}

	this.length++;

    }

    /**
     * Removes and returns the highest priority object in {@code this}, which is
     * located at the front node. Decrements the count.
     *
     * @return the highest priority object currently in {@code this} or {@code null}
     *         if {@code this} is empty
     */
    public T remove() {

	// your code here

	if (this.front == null) {
	    return null;
	}

	T obj = this.front.getDatum();
	this.front = this.front.getNext();
	this.length--;

	return obj;
    }

    /**
     * Splits the contents of {@code this} into {@code higher} and {@code lower}.
     * Moves nodes only - does not move data or call the high-level methods
     * {@code insert} or {@code remove}. {@code this} is empty when done. Nodes with
     * priority object higher than {@code key} are moved to {@code higher}. Nodes
     * with a priority object lower than or equal to {@code key} are moved to
     * {@code lower}.
     *
     * @param key    object to compare against node objects in SinglePriorityQueue
     * @param higher an initially empty {@code SinglePriorityQueue} queue that ends
     *               up with all objects with priority higher than {@code key}
     * @param lower  an initially empty {@code SinglePriorityQueue} queue that ends
     *               up with all objects with priority lower than or equal to
     *               {@code key}
     */
    public void splitByKey(final T key, final SinglePriorityQueue<T> higher, final SinglePriorityQueue<T> lower) {

	// your code here

	while (this.front != null) {
	    T obj = this.front.getDatum();
	    SingleNode<T> node = this.front.getNext();
	    this.front.setNext(null);

	    if (obj.compareTo(key) < 0) {

		if (higher.front == null) {
		    higher.front = this.front;

		} else {
		    SingleNode<T> temp = higher.front;

		    while (temp.getNext() != null) {

			temp = temp.getNext();
		    }

		    temp.setNext(this.front);
		}

		higher.length++;
	    } else {
		if (lower.front == null) {
		    lower.front = this.front;

		} else {
		    SingleNode<T> temp = lower.front;

		    while (temp.getNext() != null) {

			temp = temp.getNext();
		    }

		    temp.setNext(this.front);
		}

		lower.length++;
	    }

	    this.front = node;
	}

	this.length = 0;

    }
}
