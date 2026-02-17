/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treemodels;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treenodes.*;

import java.io.IOException;
import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * The Class SearchableDefaultTreeModel.
 */
public class SearchableDefaultTreeModel extends HideableTreeModel {

	private static final long serialVersionUID = -8612718724850249949L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	/**
	 * Constructor for SearchableDefaultTreeModel.
	 * 
	 * @param rootNode the root node
	 */
	public SearchableDefaultTreeModel(TreeNode rootNode) {
		super(rootNode);
	}

	private void checkSearchString(String searchString) throws XGException {
		if (searchString == null) {
			throw new XGException("SearchString is null");
		}
	}

	private boolean doesItMatch(String str, XGTreeNode rootOfSubTree,
			boolean searchOnValue, boolean matchCase, boolean exactWord) {

		String matchWith = null;
		try {
			if (searchOnValue) {
				// matchWith = ((IValueNode)rootOfSubTree).getNodeValue();
				matchWith = rootOfSubTree.getNodeValue().toString();
			} else {
				// matchWith = ((IValueNode)rootOfSubTree).getNodeName();
				matchWith = rootOfSubTree.toString();
			}
		} catch (XGException e) {
			log.error("", e);
		}
		if (matchWith == null || str == null) {
			return false;
		}
		matchWith = matchWith.trim();
		str = str.trim();

		if (!matchCase) {
			matchWith = matchWith.toUpperCase();
			str = str.toUpperCase();
		}
		if (exactWord) {
			if( str.indexOf("(") != -1 && str.indexOf(")") != -1){
				return matchWith.equals(str);				
			}
			else{
				matchWith = matchWith.indexOf("(") != -1 ? matchWith.substring(0, matchWith.indexOf("("))
					: matchWith;
				str = str.indexOf("(") != -1 ? str.substring(0, str.indexOf("("))	: str;
				return matchWith.equals(str);
			}
		}
		return matchWith.indexOf(str) >= 0;
	}

	@SuppressWarnings("unchecked")
	private XGTreeNode findSubTree(String str, XGTreeNode rootOfSubTree,
			boolean searchOnValue, boolean matchCase, boolean exactWord) {

		XGTreeNode matchingNode = null;
		if (doesItMatch(str, rootOfSubTree, searchOnValue, matchCase, exactWord)) {
			return rootOfSubTree;
		}
		for (Enumeration<MutableTreeNode> children = rootOfSubTree.children(); children.hasMoreElements();) {
			matchingNode = findSubTree(str, (XGTreeNode) children.nextElement(), searchOnValue, matchCase, exactWord);
			if (matchingNode != null) {
				return matchingNode;
			}
		}

		return matchingNode;
	}

	private XGTreeNode findNextSibling(String str, XGTreeNode current,
			boolean searchOnValue, boolean matchCase, boolean exactWord) {
		XGTreeNode matchingNode = null;
		for (XGTreeNode nextSibling = (XGTreeNode) current.getNextSibling(); nextSibling != null; nextSibling = (XGTreeNode) nextSibling.getNextSibling()) {
			matchingNode = findSubTree(str, nextSibling, searchOnValue, matchCase, exactWord);
			if (matchingNode != null) {
				return matchingNode;
			}
		}

		XGTreeNode parent = (XGTreeNode) current.getParent();
		if (parent == null)
			return matchingNode;
		return findNextSibling(str, parent, searchOnValue, matchCase, exactWord);
	}

	private XGTreeNode findLastNodeOfSubTree(XGTreeNode currentNode) {
		int childCount = currentNode.getChildCount();
		if (childCount == 0)
			return currentNode;
		return findLastNodeOfSubTree((XGTreeNode) currentNode.getChildAt(childCount - 1));
	}

	@SuppressWarnings("unchecked")
	private void findAll(String str, XGTreeNode rootOfSubTree,
			List<XGTreeNode> matchingNodes, boolean searchOnValue,
			boolean matchCase, boolean exactWord) {

		if (doesItMatch(str, rootOfSubTree, searchOnValue, matchCase, exactWord)) {
			matchingNodes.add(rootOfSubTree);
		}
		Enumeration<MutableTreeNode> children = rootOfSubTree.children();
		while (children.hasMoreElements()) {
			findAll(str, (XGTreeNode) children.nextElement(), matchingNodes, searchOnValue, matchCase, exactWord);
		}
	}

	/**
	 * Find.
	 * 
	 * @param findString the find string
	 * @param currentNode the current node
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the xG tree node
	 * @throws Exception the exception
	 */
	public XGTreeNode find(String findString, XGTreeNode currentNode,
			boolean searchOnValue, boolean matchCase, boolean exactWord)
			throws Exception {
		checkSearchString(findString);
		XGTreeNode matchingNode = findSubTree(findString, currentNode, searchOnValue, matchCase, exactWord);
		if (matchingNode == null) {
			matchingNode = findNextSibling(findString, currentNode, searchOnValue, matchCase, exactWord);
		}
		return matchingNode;
	}

	@SuppressWarnings("unchecked")
	private XGTreeNode findSubTreeWihoutCurrent(String str,
			XGTreeNode rootOfSubTree, boolean searchOnValue, boolean matchCase,
			boolean exactWord) {

		XGTreeNode matchingNode = null;
		for (Enumeration<MutableTreeNode> children = rootOfSubTree.children(); children.hasMoreElements();) {
			matchingNode = findSubTree(str, (XGTreeNode) children.nextElement(), searchOnValue, matchCase, exactWord);
			if (matchingNode != null) {
				return matchingNode;
			}
		}

		return matchingNode;
	}

	private XGTreeNode findPreviousSibling(String str, XGTreeNode current,
			boolean searchOnValue, boolean matchCase, boolean exactWord) {

		XGTreeNode matchingNode = null;
		XGTreeNode previousSibling;
		for (previousSibling = (XGTreeNode) current.getPreviousSibling(); previousSibling != null; previousSibling = (XGTreeNode) previousSibling.getPreviousSibling()) {
			matchingNode = findSubTreeInReverseOrder(str, previousSibling, searchOnValue, matchCase, exactWord);
			if (matchingNode != null) {
				return matchingNode;
			}
		}

		XGTreeNode parent = (XGTreeNode) current.getParent();
		if (previousSibling == null && parent != null
				&& parent.toString().indexOf(str) >= 0) {
			return parent;
		}
		if (parent == null) {
			return matchingNode;
		}
		matchingNode = findPreviousSibling(str, parent, searchOnValue, matchCase, exactWord);
		if (matchingNode != null) {
			return matchingNode;
		}
		if (doesItMatch(str, parent, searchOnValue, matchCase, exactWord))
			return parent;
		return matchingNode;
	}

	private XGTreeNode findSubTreeInReverseOrder(String str,
			XGTreeNode rootOfSubTree, boolean searchOnValue, boolean matchCase,
			boolean exactWord) {

		XGTreeNode matchingNode = null;
		int size = rootOfSubTree.getChildCount();
		if (size > 0) {
			for (int i = size - 1; i >= 0; i--) {
				matchingNode = findSubTreeInReverseOrder(str, (XGTreeNode) rootOfSubTree.getChildAt(i), searchOnValue, matchCase, exactWord);
				if (matchingNode != null) {
					return matchingNode;
				}
			}

		}
		if (doesItMatch(str, rootOfSubTree, searchOnValue, matchCase, exactWord))
			return rootOfSubTree;
		return matchingNode;
	}

	/**
	 * Find next.
	 * 
	 * @param searchString the search string
	 * @param currentNode the current node
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the xG tree node
	 * @throws Exception the exception
	 */
	public XGTreeNode findNext(String searchString, XGTreeNode currentNode,
			boolean searchOnValue, boolean matchCase, boolean exactWord)
			throws XGException {

		checkSearchString(searchString);
		XGTreeNode matchingNode = findSubTreeWihoutCurrent(searchString, currentNode, searchOnValue, matchCase, exactWord);
		if (matchingNode == null) {
			matchingNode = findNextSibling(searchString, currentNode, searchOnValue, matchCase, exactWord);
		}
		return matchingNode;
	}

	/**
	 * Find previous.
	 * 
	 * @param searchString the search string
	 * @param currentNode the current node
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the xG tree node
	 * @throws Exception the exception
	 */
	public XGTreeNode findPrevious(String searchString, XGTreeNode currentNode,
			boolean searchOnValue, boolean matchCase, boolean exactWord)
			throws XGException {

		checkSearchString(searchString);
		XGTreeNode matchingNode = findPreviousSibling(searchString, currentNode, searchOnValue, matchCase, exactWord);
		return matchingNode;
	}

	/**
	 * Find first one.
	 * 
	 * @param searchString the search string
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the xG tree node
	 * @throws Exception the exception
	 */
	public XGTreeNode findFirstOne(String searchString, boolean searchOnValue,
			boolean matchCase, boolean exactWord) throws XGException {

		checkSearchString(searchString);
		XGTreeNode matchingNode = findSubTreeWihoutCurrent(searchString, (XGTreeNode) getRoot(), searchOnValue, matchCase, exactWord);
		if (matchingNode == null) {
			matchingNode = findNextSibling(searchString, (XGTreeNode) getRoot(), searchOnValue, matchCase, exactWord);
		}
		return matchingNode;
	}

	/**
	 * Find last one.
	 * 
	 * @param searchString the search string
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the xG tree node
	 * @throws Exception the exception
	 */
	public XGTreeNode findLastOne(String searchString, boolean searchOnValue,
			boolean matchCase, boolean exactWord) throws XGException {

		checkSearchString(searchString);
		XGTreeNode currentNode = findLastNodeOfSubTree((XGTreeNode) getRoot());
		XGTreeNode matchingNode = null;
		if (doesItMatch(searchString, currentNode, searchOnValue, matchCase, exactWord)) {
			matchingNode = currentNode;
		}
		if (matchingNode == null) {
			matchingNode = findPreviousSibling(searchString, currentNode, searchOnValue, matchCase, exactWord);
		}
		return matchingNode;
	}

	/**
	 * Find all.
	 * 
	 * @param searchString the search string
	 * @param currentNode the current node
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the list< xg tree node>
	 * @throws Exception the exception
	 */
	public List<XGTreeNode> findAll(String searchString,
			XGTreeNode currentNode, boolean searchOnValue, boolean matchCase,
			boolean exactWord) throws XGException {

		checkSearchString(searchString);
		List<XGTreeNode> currentMatches = new ArrayList<XGTreeNode>();
		findAll(searchString, (XGTreeNode) getRoot(), currentMatches, searchOnValue, matchCase, exactWord);
		return currentMatches;
	}

	/**
	 * Find all subtree.
	 * 
	 * @param searchString the search string
	 * @param currentNode the current node
	 * @param searchOnValue the search on value
	 * @param matchCase the match case
	 * @param exactWord the exact word
	 * @return the list< xg tree node>
	 * @throws Exception the exception
	 */
	public List<XGTreeNode> findAllSubtree(String searchString,
			XGTreeNode currentNode, boolean searchOnValue, boolean matchCase,
			boolean exactWord) throws XGException {

		checkSearchString(searchString);
		List<XGTreeNode> currentMatches = new ArrayList<XGTreeNode>();
		findAll(searchString, currentNode, currentMatches, searchOnValue, matchCase, exactWord);
		return currentMatches;
	}
	
	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
