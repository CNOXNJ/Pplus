/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.*;
import javax.swing.*;

/**
 * Class CscTreeCellEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscTreeCellEditor extends DefaultCellEditor {

	/**
	 * Constructor CscTreeCellEditor
	 */

	public CscTreeCellEditor() {

		super(new JTextField());
		setClickCountToStart(2);
	}

	/**
	 * Method getTreeCellEditorComponent
	 * 
	 * @param tree
	 * @param obj
	 * @param sel
	 * @param expanded
	 * @param leaf
	 * @param row
	 * @return
	 */

	public Component getTreeCellEditorComponent(JTree tree, Object obj,
	        boolean sel, boolean expanded, boolean leaf, int row) {

		return super.getTreeCellEditorComponent(tree, obj, sel, expanded, leaf,
		        row);
	}
}
