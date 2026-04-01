package cp213;

/**
 * A single linked queue structure of {@code T} objects. Only the front
 * {@code T} object contained in the queue is visible through the standard queue
 * methods. Extends the {@code SingleLink} class.
 *
 * @author Mwilu Siakachoma, 169107092, siak7092@mylaurier.ca
 * @version 2025-11-03
 * @param <T> the {@code SingleNode} data type
 */
public class SingleQueue<T> extends SingleLink<T> {

    /**
     * Combines the contents of {@code left} and {@code right} into {@code this}.
     * Moves nodes only - does not refer to data in any way, or call the high-level
     * methods {@code insert} or {@code remove}. {@code left} and {@code right} are
     * empty when done. Nodes are moved alternately from {@code left} and
     * {@code right} into the rear of {@code this}. {@code this} may be empty. May
     * call any appropriate {@code SingleLink} helper methods available.
     * {@code left} and {@code right} are not necessarily the same length.
     *
     * @param left  the first {@code SingleQueue} to extract nodes from
     * @param right the second {@code SingleQueue} to extract nodes from
     */
    public void combine(final SingleQueue<T> left, final SingleQueue<T> right) {

	// your code here

	SingleNode<T> node1 = null;

	while (right.front != null || left.front != null) {
	    SingleNode<T> node2;

	    if (left.front != null) {
		node2 = left.front;
		left.front = left.front.getNext();

	    } else {
		node2 = right.front;
		right.front = right.front.getNext();

	    }

	    if (this.front == null) {
		this.front = node2;
	    } else {
		node1.setNext(node2);
	    }

	    node1 = node2;
	    this.length++;
	}

	left.front = null;
	left.length = 0;
	right.front = null;
	right.length = 0;

    }

    /**
     * Adds data to the rear of {@code this}. Increments the queue length.
     *
     * @param datum the data to add to the rear of the queue
     */
    public void insert(final T datum) {

	// your code here

	SingleNode<T> node = new SingleNode<>(datum, null);

	if (this.front == null) {
	    this.front = node;

	} else {
	    SingleNode<T> curr = this.front;

	    while (curr.getNext() != null) {
		curr = curr.getNext();

	    }

	    curr.setNext(node);
	}

	this.length++;
    }

    /**
     * Returns and removes the front data of {@code this}. The next node in the
     * queue becomes the new front node. Decrements the queue length.
     *
     * @return the object at the front of the queue or {@code null} if {@code this}
     *         is empty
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
     * Splits the contents of {@code this} into {@code left} and {@code right}.
     * Moves nodes only - does not move data or call the high-level methods
     * {@code insert} or {@code remove}. {@code this} is empty when done. Nodes are
     * moved alternately from {@code this} to the rear of {@code left} and
     * {@code right}. {@code left} and {@code right} may already contain data.
     * <p>
     * This is the opposite of the combine method.
     *
     * @param left  the first {@code SingleQueue} to move nodes to
     * @param right the second {@code SingleQueue} to move nodes to
     */
    public void splitAlternate(final SingleQueue<T> left, final SingleQueue<T> right) {

	// your code here

	boolean leftSide = true;

	while (this.front != null) {
	    SingleNode<T> node = this.front;
	    this.front = this.front.getNext();
	    node.setNext(null);

	    if (leftSide) {

		if (left.front == null) {
		    left.front = node;

		} else {
		    SingleNode<T> curr = left.front;

		    while (curr.getNext() != null) {
			curr = curr.getNext();
		    }

		    curr.setNext(node);
		}

		left.length++;
	    } else {

		if (right.front == null) {
		    right.front = node;

		} else {
		    SingleNode<T> curr2 = right.front;

		    while (curr2.getNext() != null) {
			curr2 = curr2.getNext();
		    }

		    curr2.setNext(node);
		}

		right.length++;
	    }

	    leftSide = !(leftSide);
	}

	this.length = 0;
    }
}
