/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;
import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;

public class FunctionFrame extends JInternalFrame {

	private static final long serialVersionUID = -4617796937921154241L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private DNDFrame parentFrame = null;
	private List<TreeNode> childNodes;
	private XGTreeNode droppedNode;
	private FunctionPanel panel;
	private JPanel mappingLbl;
	private XGStyledDocument xsdOld;
	private boolean srcFunc;

	public FunctionFrame(DNDFrame parentFrame, XGTreeNode node,
			XGStyledDocument xsdOld, boolean srcFunc) {

		super("Function Builder", true, true, true, true);
		this.parentFrame = parentFrame;
		this.droppedNode = node;
		this.xsdOld = xsdOld;
		this.srcFunc = srcFunc;
		initializeChildren(node);
		try {
			initComponents();
		} catch (Exception ex) {
			log.error("", ex);
		}
	}

	private void initializeChildren(XGTreeNode actionNode) {
		childNodes = new ArrayList<TreeNode>();

		if (actionNode != null) {
			XGTreeNode tempCNode = null;
			int childCount = actionNode.getChildCount();
			if (srcFunc) {
				XGTreeNode pNode = (XGTreeNode) actionNode.getParent();
				childCount = pNode.getChildCount();
				for (int i = 0; i < childCount; i++) {
					tempCNode = (XGTreeNode) pNode.getChildAt(i);
					if (tempCNode.isDraggedNDropped())
						childNodes.add(tempCNode);
				}
			} else {
				for (int i = 0; i < childCount; i++) {
					tempCNode = (XGTreeNode) actionNode.getChildAt(i);
					if (tempCNode.isDraggedNDropped())
						childNodes.add(actionNode.getChildAt(i));
				}
			}
		}
	}

	private String getFrameTitle() {

		StringBuffer sb = new StringBuffer("Source( ");
		int childCount = childNodes.size();
		for (int i = 0; i < childCount; i++) {
			sb.append(childNodes.get(i));
			if (i != (childCount - 1))
				sb.append(", ");
		}
		sb.append(" ), ");
		sb.append("Target( " + droppedNode + " )");

		return sb.toString();

	}

	private void initComponents() throws Exception {

		mappingLbl = new JPanel(new BorderLayout());

		String frameTitle = "";
		if (droppedNode != null)
			frameTitle = getFrameTitle();

		JLabel lbl = new JLabel(frameTitle);

		lbl.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lbl.setForeground(Color.blue);

		mappingLbl.add(lbl, BorderLayout.CENTER);

		mappingLbl.setBorder(new EtchedBorder(EtchedBorder.RAISED));
		panel = buildFunctionPanel();

		getContentPane().add(panel, java.awt.BorderLayout.CENTER);
		getContentPane().add(mappingLbl, java.awt.BorderLayout.NORTH);

		Utils.setRelativeSize(this, parentFrame, 4, 4);
		setSelected(true);
		setVisible(true);
		setFrameIcon(parentFrame.getParentFrame().getCscIcon());
	}

	private FunctionPanel buildFunctionPanel() {
		panel = new FunctionPanel(this, childNodes, xsdOld);
		return panel;
	}

	public DNDFrame getParentFrame() {
		return parentFrame;
	}

	public Dimension getFrameSize() {
		return getSize();
	}

	public XGRuleTree getRuleTree() {
		return panel.getTree();
	}

	public void exit() {
		this.dispose();
	}

	public void setSplitLocations() {
		panel.setSplitLocations();
		panel.updateUI();
	}

	public XGTreeNode getDroppedNode() {
		return droppedNode;
	}

	public boolean isSrcFunc() {
		return srcFunc;
	}

	public void setSrcFunc(boolean srcFunc) {
		this.srcFunc = srcFunc;
	}

}
