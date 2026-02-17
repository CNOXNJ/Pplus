package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.event.MouseEvent;

import javax.swing.*;
import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.*;

public class XGRuleTree extends XGTree {

	private static final long serialVersionUID = -6033287099084905814L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private RulesNFunctions parentFrame = null;
	private XGTreeCellRenderer renderer;

	private JPopupMenu rightClickPop;
	private XGRulePopupMenuListener popupMenuListener;

	private DNDFrame frame;

	public XGRuleTree(
		TreeModel dtm,
		RulesNFunctions parentFrame,
		DNDFrame frame) {
		super(dtm);
		this.parentFrame = parentFrame;
		this.frame = frame;
		initComponents();

	}

	private void initComponents() {
		setAutoscrolls(true);
		renderer = new XGTreeCellRenderer();
		setCellRenderer(renderer);
		ToolTipManager.sharedInstance().registerComponent(this);
		rightClickPop = buildTreePopupMenu();
		add(rightClickPop);
	}

	public void mouseClicked(MouseEvent me) {
		if (me.getClickCount() == 2) {
			try {
				XGTreeNode node =
					(XGTreeNode) getSelectionPath().getLastPathComponent();
				parentFrame.updateTextPane(node.toString(), node, "NODE");
			} catch (Exception e) {
				log.error("", e);
			}
		} else
			checkPopup(me);
	}

	private JPopupMenu buildTreePopupMenu() {
		JPopupMenu m = new JPopupMenu();
		popupMenuListener = new XGRulePopupMenuListener(this, frame);
		m.addPopupMenuListener(popupMenuListener);
		return m;
	}

	private void checkPopup(MouseEvent e) {

		TreePath path = getSelectionPath();
		if ((path != null) && e.isPopupTrigger())
			rightClickPop.show(this, e.getX(), e.getY());
	}

	public void mousePressed(MouseEvent e) {
		checkPopup(e);
	}

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

    public RulesNFunctions getParentFrame() {
        return parentFrame;
    }
}
