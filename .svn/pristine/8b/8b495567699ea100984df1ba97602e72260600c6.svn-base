package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

/**
 * @author smunigun
 */
public class ActionOccurSpecificMapping extends AbstractAction {

	private static final long serialVersionUID = 4946846406200178714L;
	private XGTreeNode node;
	private JPopupMenu menu;

	public ActionOccurSpecificMapping(String name, XGTreeNode node,
			DNDFrame frame, JPopupMenu m) {
		super(name);
		this.node = node;
		this.menu = m;

	}

	/**
	 * Constructor for ActionDeleteParam.
	 * 
	 * @param name
	 */
	public ActionOccurSpecificMapping(String name) {
		super(name);
	}

	/**
	 * Constructor for ActionDeleteParam.
	 * 
	 * @param name
	 * @param icon
	 */
	public ActionOccurSpecificMapping(String name, Icon icon) {
		super(name, icon);
	}

	/**
	 * @see java.awt.event.ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {

		if (node.isOccursSpecificMapping()) {
			node.setOccursSpecificMapping(false);
		} else {
			node.setOccursSpecificMapping(true);
		}

		menu.setVisible(false);
		return;
	}
}
