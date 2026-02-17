/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.xgtree;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import com.csc.fsg.life.xg.ui.actions.ActionExpandSchemaNodes;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

/**
 **/
abstract public class XGTreeMenuListener implements PopupMenuListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	public static final String SHOW_MORE = "Show More";
	protected XGTree tree = null;
	protected DNDFrame parentFrame = null;

	public XGTreeMenuListener(XGTree tree, DNDFrame parentFrame) {
		this.tree = tree;
		this.parentFrame = parentFrame;
	}

	abstract void showPopupMenuItems(PopupMenuEvent e, TreePath path);

	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
		try {
			TreePath path = tree.getSelectionPath();
			if (path == null)
				return;
			showPopupMenuItems(e, path);
		} catch (Exception ex) {
			log.error("", ex);
		}
	}

	public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
		cleanup(e);
	}

	public void popupMenuCanceled(PopupMenuEvent e) {
		cleanup(e);
	}

	private void cleanup(PopupMenuEvent e) {
		JPopupMenu m = (JPopupMenu) e.getSource();
		m.removeAll();
	}
	
	/**
	 * Method showMoreOccurs.
	 * @param m
	 * @param selected tree node
	 */
	protected void showMoreOccurs(JPopupMenu m, XGTreeNode node) {
	
	    final CopyBookTreeNode treeNode = (CopyBookTreeNode) node;
	
	    // NOT APPLICABLE FOR ROOT NODES
	    if (treeNode.isCopybookRoot())
	        return;
	
	    // FOR NON-OCCURING FIELDS DONOT SHOW 'SHOW MORE' MENU ITEM
	    if (treeNode.getNbrOfOccurs() <= 1)
	        return;
	
	    // BUILD 'SHOW MORE' MENU ITEM
	    JMenuItem showItem = new JMenuItem("Show more...");
	    showItem.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent ae) {
	            String out =  JOptionPane.showInputDialog( parentFrame, "How many ? (total allowed " + treeNode.getNbrOfOccurs() + ")");
	            if( out != null && out.trim().length() != 0) {
	                int count = -1;
	                try {
	                    count = Integer.parseInt(out);
	                } catch (Exception e) {
	                    JOptionPane.showMessageDialog(parentFrame,  "Try again...Enter a numeric value", "Gateway Error Message", JOptionPane.ERROR_MESSAGE);
	                    return;
	                }
	                treeNode.addAdditionalSiblings(count);
	                tree.updateUI();
	            }
	        }
	    });
	    m.add(showItem);
	}

	protected void showMoreItems(JPopupMenu m, XGTreeNode node, XGTree tree) {
	    JMenuItem expandNodes = new JMenuItem(SHOW_MORE);
	    expandNodes.addActionListener(new ActionExpandSchemaNodes(SHOW_MORE, node, parentFrame, tree));
	    ValueMutableTreeNode tNode = (ValueMutableTreeNode) node;
	    if (tNode.getMaxOccurs() == Constants.MAX_OCCURS_UNBOUNDED || tNode.getMaxOccurs() > 1)
	    {
	        m.add(expandNodes);
	        m.addSeparator();
	    }
	}
}
