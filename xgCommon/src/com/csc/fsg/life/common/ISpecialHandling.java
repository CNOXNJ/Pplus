package com.csc.fsg.life.common;

import java.util.List;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Interface ISpecialHandling.
 */
public interface ISpecialHandling {

	/**
	 * Gets the node value.
	 * 
	 * @param allResults the 'collection' of TreePath(s) matching the sourcePath
	 * @return the node value
	 * @throws XGException the XG exception
	 */
	public abstract XGObject getNodeValue(List<TreePath> allResults)
			throws XGException;

}
