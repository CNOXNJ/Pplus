package com.csc.fsg.life.xg.treemodels.schema;

import org.w3c.dom.*;

public class ReturnNode {

	int failedIndex = -1;
	Node node = null;
	Node currentParent = null;
	public void setFailedIndex(int i) {
		failedIndex = i;
	}

	public void setMatchedNode(Node node) {
		this.node = node;
	}

	public Node getMatchedNode() {
		return node;
	}

	public int getFailedIndex() {
		return failedIndex;
	}

	public void setCurrentParent(Node currentParent) {
		this.currentParent = currentParent;
	}

	public Node getCurrentParent() {
		return currentParent;
	}

}
