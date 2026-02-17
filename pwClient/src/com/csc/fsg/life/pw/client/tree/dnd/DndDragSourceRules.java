/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;

import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.TreeData;

/**
 * Class DndDragSourceRules
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class DndDragSourceRules extends DndRules {

	// Class variables

	private final static int[] VALID_ACTIONS = { DnDConstants.ACTION_NONE, // NODE_DISPLAY
	        DnDConstants.ACTION_NONE, // NODE_PACKAGE
	        DnDConstants.ACTION_NONE, // NODE_PROJECT
	        DnDConstants.ACTION_COPY, // NODE_COMPANY
	        DnDConstants.ACTION_NONE, // NODE_ANNUITIY
	        DnDConstants.ACTION_NONE, // NODE_UNIV_LIFE
	        DnDConstants.ACTION_NONE, // NODE_TRADITIONAL
	        DnDConstants.ACTION_NONE, // NODE_COMMON_TABLE_FOLDER
	        DnDConstants.ACTION_NONE, // NODE_PLAN_FOLDER
	        DnDConstants.ACTION_NONE, // NODE_RIDER_FOLDER
	        DnDConstants.ACTION_COPY, // NODE_PLAN
	        DnDConstants.ACTION_COPY, // NODE_RIDER
	        DnDConstants.ACTION_COPY, // NODE_TABLE
	        DnDConstants.ACTION_COPY, // NODE_COMMON_TABLE
	        DnDConstants.ACTION_COPY, // NODE_TABLE_SUBSET
	        DnDConstants.ACTION_NONE, // DUMMY // WMA TT SPR#2
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_COPY, // NODE_COMMON_FOLDER
	        DnDConstants.ACTION_COPY, // ORPHAN-TABLE-SUBSET
	        DnDConstants.ACTION_COPY, // POINTED-BY-ORPHAN
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_COPY, // NODE_PAYOUT_PLAN
	        DnDConstants.ACTION_NONE, // NODE_PAYOUTPLAN_FOLDER
	        DnDConstants.ACTION_NONE, // ORPHAN-FOLDER
	};

	private static DataFlavor _flavors[];

	static {
		createDragSourceFlavors();
	}

	/**
	 * Method getAllDataFlavors
	 * 
	 * @return
	 */

	public static DataFlavor[] getAllDataFlavors() {
		return _flavors;
	}

	/**
	 * Method getValidActions
	 * 
	 * @param nodeType
	 * @return
	 */

	public static int getValidActions(int nodeType) {
		return VALID_ACTIONS[nodeType];
	}

	/**
	 * Method getDataFlavor
	 * 
	 * @param nodeType
	 * @return
	 */

	public static DataFlavor getDataFlavor(int nodeType) {
		return _flavors[nodeType];
	}

	/**
	 * Method dropEnded
	 * 
	 * @param success
	 * @param action
	 * @param srcNode
	 * @param tree
	 * @return
	 */

	public static boolean dropEnded(boolean success, int action,
	        CscTreeNode srcNode, CscTree tree) {

		// PS code commented by shiva as only copying is enabled
		// if( success && ( action == DnDConstants.ACTION_MOVE ) )
		// {
		// ( (DefaultTreeModel) tree.getModel() ).removeNodeFromParent( srcNode
		// );
		// }

		return true;
	}

	/**
	 * Method isValidDragSource
	 * 
	 * @param node
	 * @return
	 */

	public static boolean isValidDragSource(CscTreeNode node) {
		return true;
		// PS-shiva commented return ( ( _validDragSources & BITMASK[
		// node.getType() ] ) != 0 );
	}

	private static void createDragSourceFlavors() {

		int i;
		int len = CscTreeNode.NODE_TYPES.length;

		_flavors = new DataFlavor[len];

		// shiva changed the boundary value len-1 to len for table-subset
		for (i = 1; i < len; i++) {
			_flavors[i] = new DataFlavor(TreeData
			        .createMimeType(CscTreeNode.NODE_TYPES[i]), TreeData
			        .createHumanPresentableName(CscTreeNode.NODE_TYPES[i]));
		}
	}

	private DndDragSourceRules() { /* this class cannot be instantiated */
	}
}
