/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.functiontree;

import javax.swing.JPopupMenu;
import javax.swing.event.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.actions.ActionDeleteParam;

/**
 * @author smunigun
 */
public class ParamTreePopUpMenu implements PopupMenuListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private ParamTree tree;

	public ParamTreePopUpMenu(ParamTree tree) {
		super();
		this.tree = tree;
	}

	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

		TreePath path = tree.getSelectionPath();

		if (path == null) {
			return;
		}

		try {

			JPopupMenu m = (JPopupMenu) e.getSource();
			ParamNode node = (ParamNode) path.getLastPathComponent();

			if (!node.getType().equals("PARAM")
				&& !node.getType().equals("ALLOWVALUE")
				&& !node.isRoot()) {
				m.add(new ActionDeleteParam("Delete..", node, tree));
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
