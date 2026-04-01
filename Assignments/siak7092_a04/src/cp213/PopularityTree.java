package cp213;

/**
 * Implements a Popularity Tree. Extends BST.
 *
 * @author Mwilu Siakachoma
 * @author David Brown
 * @version 2025-09-07
 * @param <T> the data structure data type
 */
public class PopularityTree<T extends Comparable<T>> extends BST<T> {

    /**
     * Auxiliary method for valid. May force node rotation if the retrieval count of
     * the located node data is incremented.
     *
     * @param node The node to examine for key.
     * @param key  The data to search for. Count is updated to count in matching
     *             node data if key is found.
     * @return The updated node.
     */
    private TreeNode<T> retrieveAux(TreeNode<T> node, final CountedItem<T> key) {

	// your code here

	if (node == null) {
	    return null;
	}

	int comparison = node.getCountedItem().compareTo(key);
	this.comparisons++;

	TreeNode<T> updatedNode = null;

	if (comparison == 0) {
	    node.getCountedItem().incrementCount();
	    return node;
	} else if (comparison < 0) {
	    updatedNode = this.retrieveAux(node.getRight(), key);

	    if (updatedNode != null) {
		if (node.getRight().getCountedItem().getCount() < updatedNode.getCountedItem().getCount()) {
		    node.setRight(updatedNode);

		}

		if (node.getCountedItem().getCount() < updatedNode.getCountedItem().getCount()) {
		    TreeNode<T> updatedRoot = this.rotateLeft(node);

		    if (node.getCountedItem().compareTo(this.root.getCountedItem()) == 0) {
			this.root = updatedRoot;
		    }

		    node.updateHeight();
		    updatedRoot.updateHeight();
		}
	    }
	} else {

	    updatedNode = this.retrieveAux(node.getLeft(), key);

	    if (updatedNode != null) {
		if (node.getLeft().getCountedItem().getCount() < updatedNode.getCountedItem().getCount()) {
		    node.setLeft(updatedNode);

		}

		if (node.getCountedItem().getCount() < updatedNode.getCountedItem().getCount()) {
		    TreeNode<T> updatedRoot = this.rotateRight(node);

		    if (node.getCountedItem().compareTo(this.root.getCountedItem()) == 0) {
			this.root = updatedRoot;
		    }

		    node.updateHeight();
		    updatedRoot.updateHeight();
		}
	    }

	}

	return updatedNode;
    }

    /**
     * Performs a left rotation around node.
     *
     * @param parent The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateLeft(final TreeNode<T> parent) {

	// your code here

	TreeNode<T> leftPivot = parent.getRight();
	parent.setRight(leftPivot.getLeft());
	leftPivot.setLeft(parent);
	parent.updateHeight();
	leftPivot.updateHeight();

	return leftPivot;
    }

    /**
     * Performs a right rotation around {@code node}.
     *
     * @param parent The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateRight(final TreeNode<T> parent) {

	// your code here

	TreeNode<T> rightPivot = parent.getLeft();

	if (rightPivot == null) {
	    return parent;
	}

	parent.setLeft(rightPivot.getRight());
	rightPivot.setRight(parent);
	parent.updateHeight();
	rightPivot.updateHeight();

	return rightPivot;
    }

    /**
     * Replaces BST insertAux - does not increment count on repeated insertion.
     * Counts are incremented only on retrieve.
     */
    @Override
    protected TreeNode<T> insertAux(TreeNode<T> node, final CountedItem<T> countedItem) {

	// your code here

	if (node == null) {
	    node = new TreeNode<T>(countedItem);
	    this.size++;

	} else {
	    final int comparison = node.getCountedItem().compareTo(countedItem);

	    if (comparison < 0) {
		node.setRight(this.insertAux(node.getRight(), countedItem));
	    } else {
		if (comparison > 0) {
		    node.setLeft(this.insertAux(node.getLeft(), countedItem));
		}
	    }
	}

	node.updateHeight();

	return node;
    }

    /**
     * Auxiliary method for valid. Determines if a subtree based on node is a valid
     * subtree. An Popularity Tree must meet the BST validation conditions, and
     * additionally the counts of any node data must be greater than or equal to the
     * counts of its children.
     *
     * @param node The root of the subtree to test for validity.
     * @return true if the subtree base on node is valid, false otherwise.
     */
    @Override
    protected boolean isValidAux(final TreeNode<T> node, TreeNode<T> minNode, TreeNode<T> maxNode) {

	// your code here

	boolean valid = true;

	if (node == null) {
	    return valid;
	}

	int leftH, rightH, countL, countR;

	if (node.getLeft() != null) {
	    leftH = node.getLeft().getHeight();
	    countL = node.getLeft().getCountedItem().getCount();

	} else {
	    leftH = 0;
	    countL = 0;
	}

	if (node.getRight() != null) {
	    rightH = node.getRight().getHeight();
	    countR = node.getRight().getCountedItem().getCount();
	} else {
	    rightH = 0;
	    countR = 0;
	}

	if ((minNode != null && node.getCountedItem().compareTo(minNode.getCountedItem()) <= 0)
		|| (maxNode != null && node.getCountedItem().compareTo(maxNode.getCountedItem()) >= 0)
		|| (node.getHeight() != Math.max(leftH, rightH) + 1) || (node.getCountedItem().getCount() < countL)
		|| (node.getCountedItem().getCount() < countR)) {
	    valid = false;

	} else {
	    boolean leftValid = isValidAux(node.getLeft(), minNode, node);
	    boolean rightValid = isValidAux(node.getRight(), node, maxNode);

	    valid = rightValid && leftValid;
	}

	return valid;
    }

    /**
     * Determines whether two PopularityTrees are identical.
     *
     * @param target The PopularityTree to compare this PopularityTree against.
     * @return true if this PopularityTree and target contain nodes that match in
     *         position, data, count, and height, false otherwise.
     */
    public boolean equals(final PopularityTree<T> target) {
	return super.equals(target);
    }

    /**
     * Very similar to the BST retrieve, but increments the data count here instead
     * of in the insertion.
     *
     * @param key The key to search for.
     */
    @Override
    public CountedItem<T> retrieve(CountedItem<T> key) {

	// your code here

	TreeNode<T> node = this.retrieveAux(this.root, key);

	if (node != null) {
	    return node.getCountedItem();
	}

	return null;
    }

}
