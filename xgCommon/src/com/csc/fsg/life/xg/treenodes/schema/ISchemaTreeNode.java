package com.csc.fsg.life.xg.treenodes.schema;

import java.util.List;

import com.csc.fsg.life.xg.treenodes.ITreeNode;

public interface ISchemaTreeNode extends ITreeNode {

	/**
	 * This method return the type of the node. Nodes are of three
	 * Constants.ATTRIBUTE_NODE_TYPE Constants.ELEMENT_NODE_TYPE Their visual
	 * display and behavior changes by their type
	 */
	public String getNodeType();

	/**
	 * This method returns true if a node is clonable i.e., the max occurances
	 * is not set to one or the current the of existing siblings has not
	 * exceeded the max occurances.
	 */
	public boolean isCloneable();


	/**
	 * Returns true if this is a Root Node.
	 */
	public boolean isRoot();

	/**
	 * Returns true if this node can have a comment node
	 */
	public boolean canHaveComments();

	/**
	 * Returns true if this node can be Deleted.
	 */
	public int canBeDeleted();

	/**
	 * indicates if the node had any activity
	 */

	public boolean hasChanged();

	/**
	 * Check if this node is required or not.
	 */
	public boolean isRequired();

	public String getDisplayName();

	public boolean hasEnumList();

	public List<String> getEnumList();

	// public String getDataType();
	public int getDataType();

	public int getOccurancesCount();

	public int getMinOccurs();

	public int getIndex();

	public void undoChange(boolean changed);

	public int getIndexAtDeletion();

	public List<ISchemaTreeNode> getSiblingsOfType(ISchemaTreeNode node);

}
