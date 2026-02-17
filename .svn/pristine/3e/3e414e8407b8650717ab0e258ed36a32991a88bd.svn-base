/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.xgtree;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;

public class XGRulePopupMenuListener implements PopupMenuListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGTree tree;
	private DNDFrame parentFrame;
	private JApplet applet;

	public XGRulePopupMenuListener(XGTree tree, DNDFrame parentFrame) {
		this.tree = tree;
		this.parentFrame = parentFrame;
	}

	public XGRulePopupMenuListener(XGTree tree, JApplet parentFrame) {
		this.tree = tree;
		this.applet = parentFrame;
	}

	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

		TreePath path = tree.getSelectionPath();
		if (path == null) return;

		try {
			JPopupMenu m = (JPopupMenu) e.getSource();
			XGTreeNode node = (XGTreeNode) path.getLastPathComponent();

			if (parentFrame != null) {
				JMenuItem pathMenu = new JMenuItem("ShowPath");
				pathMenu.setAction(new ActionShowPath("ShowPath", node, parentFrame));
				pathMenu.setIcon(Images.getInstance().pathMenuIcon);
				m.add(pathMenu);
				
				if( tree instanceof XGRuleTree ){
				    JMenuItem copyPathMenu = new JMenuItem("CopyPath");
				    copyPathMenu.setAction(new ActionCopyPath("CopyPath", node,((XGRuleTree)tree).getParentFrame()));
				    m.add(copyPathMenu);
				}

				JMenuItem propsMenu = new JMenuItem("Properties..");
				propsMenu.setAction(new ActionProperties("Properties..", node, parentFrame));
				propsMenu.setIcon(Images.getInstance().propsMenuIcon);
				m.add(propsMenu);
			} else {
				m.add(new ActionProperties("Properties..", node, applet));
			}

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
}
