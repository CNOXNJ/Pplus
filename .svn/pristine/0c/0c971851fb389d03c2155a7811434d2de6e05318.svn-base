package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;

/**
 * A visitor pattern class used to walk tree paths.
 */
abstract public class PathSegmentVisitor {

	/** Full path. */
	private String treePath;

	/** Path as a list. */
	private List<String> pathList = new ArrayList<String>();

	/** Walking up or down a path. */
	private boolean forward = true;

	/** Build nodes if not found?. */
	private boolean buildMode = false;

	/**
	 * The Constructor.
	 * 
	 * @param path the path
	 */
	public PathSegmentVisitor(String path) {

		this(path, true);
	}

	/**
	 * The Constructor.
	 * 
	 * @param forward the forward
	 * @param path the path
	 */
	public PathSegmentVisitor(String path, boolean forward) {

		this.forward = forward;

		// Normalize and remove occurrence numbers.
		treePath = NodeSelector.normalizePath(XGTreeModel.deleteOccuranceNumber(path));

		// Tokenize the path.
		StringTokenizer tok = new StringTokenizer(treePath, "/");
		while (tok.hasMoreTokens()) {
			// Get the next token.
			String nextTok = tok.nextToken();

			// If the next token is empty then skip it.
			// This handles the case where the sub-path matches a target
			// node that can be repeated so you get a first token of (00).
			String simpleNextTok = XGTreeModel.deleteOccuranceNumber(nextTok);
			if (simpleNextTok.trim().length() == 0) {
				continue;
			}

			if (forward) {
				pathList.add(nextTok);
			} else {
				pathList.add(0, nextTok);
			}
		}
	}

	/**
	 * Sets the build mode.
	 * 
	 * @param val the val
	 */
	public void setBuildMode(boolean val) {

		buildMode = val;
	}

	/**
	 * Visit.
	 * 
	 * @param context the context
	 * @throws XGException the XG exception
	 */
	public void visit(TreeNode context) throws XGException {

		List<TreeNode> currentContext = new ArrayList<TreeNode>();
		currentContext.add(context);
		for (Iterator<String> itt = pathList.iterator(); itt.hasNext();) {
			String nextPathSegment = itt.next();
			String simplePathSegment = XGTreeModel.deleteOccuranceNumber(nextPathSegment);

			// Collect all matching nodes for this segment and put in a list.
			List<TreeNode> matchingContext = new ArrayList<TreeNode>();
			if (forward) {
				// Moving forward, so go to children and collect all that match.
				for (Iterator<TreeNode> ctxItt = currentContext.iterator(); ctxItt.hasNext();) {
					TreeNode nextCurrentContext = ctxItt.next();
					int childCount = nextCurrentContext.getChildCount();
					for (int i = 0; i < childCount; i++) {
						TreeNode nextChild = nextCurrentContext.getChildAt(i);
						String elemName = ((ITreeNode) nextChild).getElementName();

						// If this child matches then ...
						if (elemName.equals(simplePathSegment)) {
							matchingContext.add(nextChild);
						}
					}
				}
			} else {
				// Moving backward, so get the parent.
				// TODO: Really assume only one?
				TreeNode firstCtx = currentContext.get(0);
				TreeNode parent = firstCtx.getParent();
				// TODO: Assert it matches the segment.
				matchingContext.add(parent);
			}

			// If there weren't any matches and we in building
			// mode then build one.
			if ((matchingContext.size() == 0) && buildMode) {
				// Add a new node with the specified name to the
				// current context.
				// TODO: Really assume only one? - for now yes.
				TreeNode firstCtx = currentContext.get(0);
				if (firstCtx instanceof XMLNode) {
					XMLNode ctxNode = (XMLNode) firstCtx;
					XMLNode newChildNode = ctxNode.addNode(simplePathSegment);
					matchingContext.add(newChildNode);
				}
			}

			// Visit this segment, if the sub-class indicates to
			// stop visiting, then break.
			boolean continueVisiting = visitPathSegment(nextPathSegment, matchingContext);
			if (!continueVisiting) {
				break;
			}

			// If there weren't any matches then don't continue.
			if (matchingContext.size() == 0) {
				break;
			}

			// Reset the current context
			currentContext = matchingContext;
		}
	}

	/**
	 * Called each time a path segment is visited.
	 * 
	 * @param pathSegment the path segment
	 * @param matchingContext the matching context
	 * @return true, if visit path segment
	 */
	abstract public boolean visitPathSegment(String pathSegment,
			List<TreeNode> matchingContext);

}
