/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.PrimarySelection;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ActionEditPrimary extends AbstractAction {

	private static final long serialVersionUID = -6104330850952020358L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGTreeNode node;
	private DNDFrame parentFrame;

	public ActionEditPrimary() {
		super();
	}

	public ActionEditPrimary(String s, XGTreeNode node, XGTree tree,
			DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	public void actionPerformed(ActionEvent arg0) {

		try {
			PrimarySelection primaryFrame = new PrimarySelection(parentFrame,
					node);
			parentFrame.getParentFrame().getDesktopPane().add(primaryFrame, Integer.valueOf(
					2));
			primaryFrame.setSelected(true);
		} catch (Exception e) {
			log.error("", e);
		}
	}
}
