package cp213;

/**
 * Implements an AVL (Adelson-Velsky Landis) tree. Extends BST.
 *
 * @author Mwilu Siakachoma
 * @author David Brown
 * @version 2025-09-07
 * @param <T> the data structure data type
 */
public class AVL<T extends Comparable<T>> extends BST<T> {

    /**
     * Returns the balance data of node. If greater than 1, then left heavy, if less
     * than -1, then right heavy. If in the range -1 to 1 inclusive, the node is
     * balanced. Used to determine whether to rotate a node upon insertion.
     *
     * @param node The TreeNode to analyze for balance.
     * @return A balance number.
     */
    private int balance(final TreeNode<T> node) {

	// your code here

	int balance = 0;

	if (node == null) {
	    return balance;
	}

	int lHeight = 0;
	int rHeight = 0;

	if (node.getLeft() != null) {

	    lHeight = node.getLeft().getHeight() + 1;
	}

	if (node.getRight() != null) {
	    rHeight = node.getRight().getHeight() + 1;
	}

	balance = lHeight - rHeight;

	return balance;
    }

    /**
     * Rebalances the current node if its children are not balanced.
     *
     * @param node the node to rebalance
     * @return replacement for the rebalanced node
     */
    private TreeNode<T> rebalance(TreeNode<T> node) {

	// your code here

	int balance = balance(node);

	if (balance > 1) {
	    if (balance(node.getLeft()) >= 0) {
		node = rotateRight(node);
	    } else {
		node.setLeft(rotateLeft(node.getLeft()));
		node = rotateRight(node);
	    }
	} else if (balance < -1) {
	    node.setLeft(rotateRight(node.getRight()));
	    node = rotateLeft(node);
	}

	return node;
    }

    /**
     * Performs a left rotation around node.
     *
     * @param node The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateLeft(final TreeNode<T> node) {

	// your code here

	TreeNode<T> nodeRoot = node.getRight();

	if (nodeRoot == null) {
	    return node;
	}

	node.setRight(nodeRoot.getLeft());
	nodeRoot.setLeft(node);
	nodeRoot.updateHeight();
	node.updateHeight();

	return nodeRoot;
    }

    /**
     * Performs a right rotation around node.
     *
     * @param node The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateRight(final TreeNode<T> node) {

	// your code here

	TreeNode<T> nodeRoot = node.getRight();

	if (nodeRoot == null) {
	    return node;
	}

	node.setRight(nodeRoot.getLeft());
	nodeRoot.setLeft(node);
	nodeRoot.updateHeight();
	node.updateHeight();

	return nodeRoot;
    }

    /**
     * Auxiliary method for insert. Inserts data into this AVL. Same as BST
     * insertion with addition of rebalance of nodes.
     *
     * @param node        The current node (TreeNode).
     * @param countedItem Data to be inserted into the node.
     * @return The inserted node.
     */
    @Override
    protected TreeNode<T> insertAux(TreeNode<T> node, final CountedItem<T> countedItem) {

	// your code here

	if (node == null) {
	    node = new TreeNode<T>(countedItem);
	    node.getCountedItem().incrementCount();
	    this.size++;
	} else {

	    final int comparison = node.getCountedItem().compareTo(countedItem);

	    if (comparison < 0) {

		node.setRight(this.insertAux(node.getRight(), countedItem));

		if (this.balance(node) < -1) {

		    if (countedItem.compareTo(node.getRight().getCountedItem()) > 0) {
			node = this.rotateLeft(node);
		    } else {
			node.setRight(this.rotateRight(node.getRight()));
			node = this.rotateLeft(node);
		    }
		}
	    } else if (comparison > 0) {

		node.setLeft(this.insertAux(node.getLeft(), countedItem));

		if (this.balance(node) > 1) {

		    if (countedItem.compareTo(node.getLeft().getCountedItem()) < 0) {
			node = this.rotateRight(node);
		    } else {
			node.setLeft(this.rotateLeft(node.getLeft()));
			node = this.rotateRight(node);
		    }
		}
	    } else {
		node.getCountedItem().incrementCount();
	    }
	}

	node.updateHeight();

	return node;
    }

    /**
     * Auxiliary method for valid. Determines if a subtree based on node is a valid
     * subtree. An AVL must meet the BST validation conditions, and additionally be
     * balanced in all its subtrees - i.e. the difference in height between any two
     * children must be no greater than 1.
     *
     * @param node The root of the subtree to test for validity.
     * @return true if the subtree base on node is valid, false otherwise.
     */
    @Override
    protected boolean isValidAux(final TreeNode<T> node, TreeNode<T> minNode, TreeNode<T> maxNode) {

	// your code here

	boolean valid = true;

	if (node == null) {
	    valid = false;
	} else {
	    int leftH, rightH;

	    if (node.getLeft() != null) {
		leftH = node.getLeft().getHeight();
	    } else {
		leftH = 0;
	    }

	    if (node.getRight() != null) {
		rightH = node.getRight().getHeight();
	    } else {
		rightH = 0;
	    }

	    if ((minNode != null && node.getCountedItem().compareTo(minNode.getCountedItem()) <= 0)
		    || (maxNode != null && node.getCountedItem().compareTo(maxNode.getCountedItem()) >= 0)
		    || (node.getHeight() != Math.max(leftH, rightH) + 1)) {
		valid = false;
	    } else {
		boolean leftValid = isValidAux(node.getLeft(), minNode, node);
		boolean rightValid = isValidAux(node.getRight(), node, maxNode);

		valid = rightValid && leftValid;
	    }

	}

	return valid;
    }

    /**
     * Determines whether two AVLs are identical.
     *
     * @param target The AVL to compare this AVL against.
     * @return true if this AVL and target contain nodes that match in position,
     *         data, count, and height, false otherwise.
     */
    public boolean equals(final AVL<T> target) {
	return super.equals(target);
    }

    /**
     * Auxiliary method for remove. Removes data from this BST. Same as BST removal
     * with addition of rebalance of nodes.
     *
     * @param node        The current node (TreeNode).
     * @param countedItem Data removed from the tree.
     * @return The replacement node.
     */
    @Override
    protected TreeNode<T> removeAux(TreeNode<T> node, final CountedItem<T> countedItem) {

	// your code here

	if (node == null) {
	    return null;
	}

	TreeNode<T> replaceNode = node;
	final int comparison = countedItem.compareTo(node.getCountedItem());

	if (comparison > 0) {
	    replaceNode.setRight(removeAux(node.getRight(), countedItem));
	} else if (comparison < 0) {
	    replaceNode.setLeft(removeAux(node.getLeft(), countedItem));
	} else {
	    if (node.getLeft() == null) {
		replaceNode = node.getRight();
	    } else if (node.getRight() == null) {
		replaceNode = node.getLeft();
	    } else {
		TreeNode<T> copyNode = node;
		TreeNode<T> rightNode = node.getRight();

		while (rightNode.getLeft() != null) {
		    copyNode = rightNode;
		    rightNode = rightNode.getLeft();
		}

		if (copyNode != node) {
		    copyNode.setLeft(rightNode.getRight());
		    rightNode.setRight(node.getRight());
		}

		copyNode.setLeft(node.getLeft());
		replaceNode = rightNode;
	    }
	}

	replaceNode.updateHeight();

	return replaceNode;
    }

}
