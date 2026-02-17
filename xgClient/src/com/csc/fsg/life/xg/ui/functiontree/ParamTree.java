/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.functiontree;

import java.awt.event.MouseEvent;

import javax.swing.JPopupMenu;
import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ParamTree extends XGTree {

	private static final long serialVersionUID = -6896202303404471627L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private JPopupMenu rightClickPop;
	private ParamTreePopUpMenu popupMenuListener;
	private ParamTreePanel parentPanel;

	public ParamTree(TreeModel newModel, ParamTreePanel parentPanel) {
		super(newModel);
		this.parentPanel = parentPanel;
		getSelectionModel().setSelectionMode(
			TreeSelectionModel.SINGLE_TREE_SELECTION);
		setCellRenderer(new ParamTreeRenderer());
		rightClickPop = buildTreePopupMenu();
		addMouseListener(this);
		add(rightClickPop);

	}

	private JPopupMenu buildTreePopupMenu() {
		JPopupMenu m = new JPopupMenu();
		popupMenuListener = new ParamTreePopUpMenu(this);
		m.addPopupMenuListener(popupMenuListener);
		return m;
	}

	private void checkPopup(MouseEvent e) {

		TreePath path = getSelectionPath();
		if ((path != null) && e.isPopupTrigger())
			rightClickPop.show(this, e.getX(), e.getY());
	}

	public void mouseClicked(MouseEvent me) {
		if (me.getClickCount() == 2) {
			try {

				ParamNode node =
					(ParamNode) getSelectionPath().getLastPathComponent();

				if (!node.getType().equals("ALLOWVALUE"))
					return;

				// clear the earlier selected ones.. if any
				ParamNode parentNode = (ParamNode) node.getParent();
				for (int i = 0; i < parentNode.getChildCount(); i++)
					((ParamNode) parentNode.getChildAt(i)).setSelected(false);

				node.setSelected(true);
				parentPanel.selectNextParamNode();

			} catch (Exception e) {
				log.error("", e);
			}
		} else
			checkPopup(me);

	}

	public void mousePressed(MouseEvent e) {
		checkPopup(e);
	}

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}
}
