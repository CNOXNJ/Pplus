/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class RulesFrame extends javax.swing.JInternalFrame {

	private DNDFrame dndFrame;
	private ArrayList mappedNodes;
	private XGTreeNode actionNode;
	private RulesPanel panel;
	private XGStyledDocument xsdOld;
	boolean srcRule;
	private String oldRNname;
	//Bharathi - WebService Controller - Start.
	boolean isServiceRule;
	private boolean errorRule;
	//Bharathi - WebService Controller - End.
	public RulesFrame(	DNDFrame dndFrame,XGTreeNode node,XGStyledDocument xsdOld,boolean srcRule,String rName)
	{
		//Bharathi - WebService Controller - Start.
		//super("Rule Builder", true, false, true, true);
		super(rName, true, false, true, true);
		//Bharathi - WebService Controller - End.
		this.dndFrame = dndFrame;
		this.actionNode = node;
		this.xsdOld = xsdOld;
		this.srcRule = srcRule;
		this.oldRNname = rName;

		initializeChildren(node);

		try {
			panel = buildRulesPanel();
			initComponents();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private void initializeChildren(XGTreeNode tempActionNode)
	{
		mappedNodes = new ArrayList();
		if (tempActionNode == null) return;

		int childCount = tempActionNode.getChildCount();

		XGTreeNode tempCNode = null;
		if (isSrcRule())
		{
			XGTreeNode pNode = (XGTreeNode) tempActionNode.getParent();
			childCount = pNode.getChildCount();
			for (int i = 0; i < childCount; i++) {
				tempCNode = (XGTreeNode) pNode.getChildAt(i);
				if( tempCNode.isDraggedNDropped() && (!tempCNode.isAssignedValue()) )
					mappedNodes.add( tempCNode );
				}
		} else {
			for (int i = 0; i < childCount; i++) {
				tempCNode = (XGTreeNode) tempActionNode.getChildAt(i);
				if( tempCNode.isDraggedNDropped() && (!tempCNode.isAssignedValue()) )
					mappedNodes.add( tempCNode );
				}
			}
		}

	private String getFrameTitle() {

		StringBuffer sb = new StringBuffer("Source( ");
		int childCount = mappedNodes.size();
		for (int i = 0; i < childCount; i++) {
			sb.append(mappedNodes.get(i));
			if (i != (childCount - 1))
				sb.append(", ");
			}
		sb.append(" ), ");
		sb.append("Target( " + actionNode + " )");

		return sb.toString();

	}

	private void initComponents() throws Exception {

		JPanel mappingLbl = new JPanel(new BorderLayout());

		String frameTitle = "";
		if (actionNode!=null)
			frameTitle = getFrameTitle();

		JLabel lbl = new JLabel(frameTitle);

		lbl.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lbl.setForeground(Color.darkGray);

		mappingLbl.add(lbl, BorderLayout.CENTER);
		mappingLbl.setBorder(new EtchedBorder(EtchedBorder.RAISED));
		getContentPane().add(panel, java.awt.BorderLayout.CENTER);
		getContentPane().add(mappingLbl, java.awt.BorderLayout.NORTH);

		if (oldRNname == null )
			panel.disableAll();

		Utils.setRelativeSize(this, dndFrame, 8, 4);

		setVisible(true);
		setSelected(true);
		requestFocus();
		setFrameIcon(dndFrame.getParentFrame().getCscIcon());

	}

	private RulesPanel buildRulesPanel()
	{
		panel = new RulesPanel(this, xsdOld, oldRNname);
		return panel;
	}

	public DNDFrame getParentFrame() {
		return dndFrame;
	}

	public void setSplitLocations() {
		panel.setSplitLocations();
		panel.updateUI();
	}

	public XGTreeNode getActionNode() {
		return actionNode;
	}

	public XGTree getRuleTree() {
		return panel.getTree();
	}

	public boolean isSrcRule() {
		return srcRule;
	}

	public RulesPanel getPanel() {
		return panel;
	}

	public boolean isServiceRule() {
		return isServiceRule;
	}

	public void setIsServiceRule(boolean isServiceRule) {
		this.isServiceRule = isServiceRule;
	}

	public ArrayList getMappedNodes()
	{
		return mappedNodes;
	}

	public void setErrorRule(boolean isErrorRule) {
		this.errorRule = isErrorRule;

	}

	public boolean isErrorRule() {
		return errorRule;
	}

}
