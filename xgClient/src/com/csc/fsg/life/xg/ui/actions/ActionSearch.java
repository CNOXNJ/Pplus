package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.map.SearchDialog;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ActionSearch extends AbstractAction {

	private static final long serialVersionUID = 3948261836765218675L;
	private DNDFrame dndFrame;
	private XGTree tree;
	private XGTreeNode node;

	public ActionSearch(DNDFrame dndFrame) {
		super();
		this.dndFrame = dndFrame;
	}

	public ActionSearch(XGTreeNode node, DNDFrame frame,
			XGTree tree) {
		super();
		this.dndFrame = frame;
		this.node = node;
		this.tree = tree;
	}

	public void actionPerformed(ActionEvent event) {
		disposeSearchFrame(dndFrame);
		new SearchDialog(dndFrame, node, tree);
	}

	private static JInternalFrame getSearchFrame(DNDFrame dndFrame) {
		XGApplet xgApplet = dndFrame.getParentFrame();
		JDesktopPane jdp = xgApplet.getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (JInternalFrame element : allFrames) {
			String frameName = element.getName();
			if (frameName == null) {
				continue;
			}
			if (frameName.equals(SearchDialog.SEARCH_FRAME)) {
				return element;
			}
		}
		return null;
	}

	public static void disposeSearchFrame(DNDFrame dndFrame) {
		JInternalFrame sf = getSearchFrame(dndFrame);
		if (sf != null) {
			sf.dispose();
		}
	}
}
