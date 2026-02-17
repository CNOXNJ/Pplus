package com.csc.fsg.life.xg.treemodels;

import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.treenodes.*;

/**
 * The Interface ITreeModel.
 * 
 * @author mgandham
 * @date Oct 31, 2002 9:45:04 AM
 * @name ITreeModel.java
 */

public interface ITreeModel {

	/** The Constant COPYBOOK_MODEL. */
	public static final String COPYBOOK_MODEL = "COPYBOOK";

	/** The Constant SCHEMA_MODEL. */
	public static final String SCHEMA_MODEL = "SCHEMA";

	/**
	 * Returns whether droping a node is valid at the target node context.
	 * 
	 * @param srcNode the src node
	 * @param trgNode the trg node
	 * @return '-1' for invalid drop, '0' for valid drop with no constraints,
	 *         '1' for valid drop with constraints.
	 */
	public abstract int isValidDrop(ITreeNode srcNode, ITreeNode trgNode);

	/**
	 * Gets the type.
	 * 
	 * @return the type
	 */
	public abstract String getType();

	// required methods for runtime engine
	// setter sets the value for a node given the path2theNode and value
	// getter gets the value of a node given the path2theNode
	/**
	 * Gets the output.
	 * 
	 * @return the output
	 * @throws XGException the XG exception
	 */
	public abstract Object getOutput() throws XGException;

	/**
	 * Gets the occurance count.
	 * 
	 * @param srcPath the src path
	 * @return the occurance count
	 */
	public abstract int getOccuranceCount(String srcPath);

	/**
	 * Runtime method used for retrieving associated user object (IE. Copybook)
	 * 
	 * @return Object userObject
	 */
	public abstract Object getUserObject();

	/**
	 * Runtime method used for setting associated user object (IE. Copybook)
	 * 
	 * @param obj the obj
	 */
	public abstract void setUserObject(Object obj);
}
