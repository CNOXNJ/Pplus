/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;

import javax.swing.*;
import javax.swing.tree.*;

import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.functiontree.*;
import com.csc.fsg.life.xg.ui.textcomponent.*;

public class RulesNFunctions extends JPanel{

	private static final long serialVersionUID = 4349401295095432330L;
	protected XGApplet applet;
	protected TextNFuncPanel rightpane;
	protected ParamTreePanel paramPanel;
	protected InsertParams insParams;
	private String type = null;

	public RulesNFunctions(XGApplet applet,String type) {
		super();
		this.applet = applet;
		this.type = type;
	}

	public static void addTab(JTabbedPane tabPane, String text, Component comp){ 
		if (comp == null) {
			return;
		}
	    int tabPlacement = tabPane.getTabPlacement(); 
	    switch(tabPlacement){ 
	        case JTabbedPane.LEFT: 
	        case JTabbedPane.RIGHT: 
	            tabPane.addTab(null, new VerticalTextIcon(text, tabPlacement==JTabbedPane.RIGHT), comp); 
	            return; 
	        default: 
	            tabPane.addTab(text, null, comp); 
	    } 
	} 
	
	protected JPanel createCardsPanel(JPanel mappedFields, JPanel sourceTree, JPanel trfPanel, JPanel trlPanel){

		final JPanel cards = new JPanel(new BorderLayout());
		
		JTabbedPane tabbedPane = Utils.createTabbedPane(JTabbedPane.LEFT);
		cards.add(tabbedPane,BorderLayout.CENTER);

		addTab(tabbedPane, "Mappings", mappedFields);
		addTab(tabbedPane, "Source Tree", sourceTree);
		addTab(tabbedPane, "Transformations", trfPanel);
		addTab(tabbedPane, "Translations", trlPanel);

		return cards;
	}
	
	public String getServerURL() {
		return applet.getServerURL();
	}

	public void performAction(String s, Object obj, String valueType)
		throws Exception
	{
		updateTextPane(s, obj, valueType);
	}

	public boolean validateRule(boolean whenDone) {
		return false;
	}

	public void customDone(String s){
	}
		
	public boolean customValidate(String s,boolean b){
		return false;
	}
	
	public void done() {}
	public void exit() {}
	public void setParamModel(ParamTreeModel model) {}

	public void removeParamPanel()
	{
		paramPanel = null;
	}

	public XGApplet getApplet() {
		return applet;
	}

	public String getType() {
		return null;
	}

	public TextNFuncPanel getTextNFuncPanel() {
		return rightpane;
	}

	public void updateTextPane(String label, Object obj, String element)
		throws Exception {

		XGTextComponent tc = rightpane.getTextPanel();
		
		if (element.endsWith("FUNCTION")) 
		{
			if (paramPanel != null) {
				insParams.insertFunction(obj);
				paramPanel.selectNextParamNode();
				return;
			}
			paramPanel = new ParamTreePanel(this, obj);
			insParams = new InsertParams(paramPanel);
			rightpane.addtoTreeScroll(paramPanel);
			paramPanel.selectNextParamNode();
			this.updateUI();

		}
		else if (element.equals("NODE")) 
		{
			XGTreeNode node = (XGTreeNode) obj;

			if (paramPanel != null) {
				insParams.insertNode(node);
				paramPanel.selectNextParamNode();
				return;
			}

			tc.insertNode(node);

		}
		else if (element.equals("VALUE")) 
		{
			if (paramPanel != null) {
				insParams.insertValue(label);
				paramPanel.selectNextParamNode();
				return;
			}

			tc.insertSimpleText("VALUE", label + " ");

		}
		else if (
			element.equals("ANDORBTN")
				|| element.equals("PARENTHESIS")
				|| element.equals("OPERATOR")) {

			if (paramPanel != null)
				return;

			String valideLbl = null;
			if (label.trim().equals("="))
				valideLbl = " == ";
			else if (label.trim().equals("<>"))
				valideLbl = " != ";
			else
				valideLbl = label;

			tc.insertSimpleText(element, valideLbl + " ");

		}
	}
	
	protected void expandPath(XGRuleTree srcTree,java.util.List nodes) {
		TreePath path2bSelected = null;
		
		if (nodes.isEmpty()) return;
		else {
			for (int i = 0; i < nodes.size(); i++)
			{			
				XGTreeNode tempChild = (XGTreeNode) nodes.get(i);
				if( tempChild.isAssignedValue() ) continue;
				path2bSelected = tempChild.getOldParentPath();	
			}			
		}
		
		if (path2bSelected != null) {
			XGTreeNode srcNode =
				(XGTreeNode) path2bSelected.getLastPathComponent();
			TreePath treePath = new TreePath(srcNode.getPath());
		
			srcTree.expandPath(treePath);
			srcTree.setSelectionPath(treePath);
			srcTree.scrollPathToVisible(treePath);
		}
	}	
	
}



