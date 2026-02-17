package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.remapper.AutoMapResultsView;

public class ActionLocateTarget extends AbstractAction {

	private static final long serialVersionUID = 3932734018931885483L;
	private XGTreeNode node;
	private DNDFrame parentFrame;

	public ActionLocateTarget(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	/**
	 **/
	public void actionPerformed(ActionEvent arg0) {
		displayMatches(node, parentFrame, null);
	}

	static void displayMatches(XGTreeNode currentNode, DNDFrame dndFrame, List<XGTreeNode> failedNodes) {
		if (failedNodes == null) {
			List<XGTreeNode> possibleMatches = currentNode.getPossibleMatches();
			if (possibleMatches == null || currentNode.getPossibleMatches().isEmpty()) {
				JOptionPane.showMessageDialog(dndFrame, "ZERO MATCHES FOUND", "Information", JOptionPane.ERROR_MESSAGE);
				return;
			}
			else if (possibleMatches.size() == 1) {
//				JOptionPane.showMessageDialog(dndFrame, "Exact match found", "Information", JOptionPane.INFORMATION_MESSAGE);
				
				XGTreeNode match = possibleMatches.get(0);
				TreePath matchPath = new TreePath(match.getPath());
				dndFrame.getTargetTree().scrollPathToVisible(matchPath);
				dndFrame.getTargetTree().setSelectionPath(matchPath);
				
				return;
			}
			failedNodes = new ArrayList<XGTreeNode>();
			failedNodes.add(currentNode);
		}
		
		AutoMapResultsView view = new AutoMapResultsView(dndFrame, failedNodes);
		if(currentNode != null) view.setTitle("List of match(es)");
		dndFrame.getParentFrame().getDesktopPane().add(view, new Integer(2));
		try {
			view.setSelected(true);
		} catch (Exception e) {
		}
		view.show();
	}
}
