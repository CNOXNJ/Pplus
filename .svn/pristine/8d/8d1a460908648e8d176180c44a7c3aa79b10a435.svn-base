/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.transformation;

import java.awt.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.functiontree.*;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;
import com.csc.fsg.life.xg.ui.textcomponent.*;

public class NewTransformationPanel extends RulesNFunctions {

	private static final long serialVersionUID = -260781034524996250L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private InsertParams insParams;
	private JTextField nameField;
	private JSplitPane split1;
	private XGRuleTree selTree;

	private NewTransformationFrame parentFrame;
	private DNDFrame dndFrame = null;
	private String newTransformationName;
	private ParamTreePanel paramPanel;

	public NewTransformationPanel(NewTransformationFrame frame) {
		super(frame.getParentFrame().getParentFrame(), "NewTransformationPanel");
		this.parentFrame = frame;
		this.dndFrame = frame.getParentFrame();
		initComponents();
	}

	private void initComponents() {

		JPanel leftPanel = new JPanel();
		leftPanel.setLayout(new BorderLayout());

		JPanel namePanel = new JPanel(new BorderLayout());
		namePanel.add(new JLabel(" NAME "), BorderLayout.WEST);
		nameField = new JTextField();
		JTextFieldFilter filter = new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC + "-_");
		filter.setMaximunLength(25);
		nameField.setDocument(filter);
		namePanel.add(nameField, BorderLayout.CENTER);
		namePanel.setBorder(new EtchedBorder(EtchedBorder.RAISED));

		split1 = new javax.swing.JSplitPane();
		split1.setDividerSize(5);

		JPanel treePanel = null;
		XGSrcTree sourceTree = dndFrame.getSourceTree();
		if (sourceTree != null){
			JScrollPane treeScroll = new javax.swing.JScrollPane();
			selTree = new XGRuleTree(sourceTree.getModel(), this, dndFrame);
			treeScroll.setViewportView(selTree);
			treePanel = new JPanel(new BorderLayout());
			treePanel.add(treeScroll, BorderLayout.CENTER);
		}
		// expandPath( selTree,rulesFrame.getMappedNodes());
		setLayout(new java.awt.BorderLayout());

		leftPanel.add(namePanel, java.awt.BorderLayout.NORTH);

		rightpane = new TextNFuncPanel(this, "TRANSFORMATION", null);
		FunctionNOpPanel funcOpPanel = new FunctionNOpPanel(rightpane, "TRANSFORMATION");

		JPanel transformationsPanel = funcOpPanel.getTransformationPanel();
		JPanel translationsPanel = funcOpPanel.getTranslationPanel();

		JPanel cards = createCardsPanel(null,treePanel,transformationsPanel,translationsPanel);
		leftPanel.add(cards, BorderLayout.CENTER);

		split1.setLeftComponent(leftPanel);
		split1.setRightComponent(rightpane);

		add(split1, java.awt.BorderLayout.CENTER);
		nameField.requestFocus();
	}

	public void setSplitLocations() {
		rightpane.setSplitLocation();
		rightpane.updateUI();
		split1.setDividerLocation(0.27);
	}

	public XGRuleTree getFunctionTree() {
		return selTree;
	}

	public void performAction(String s, Object obj, String valueType) throws Exception {
		updateTextPane(s, obj, valueType);
	}

	public void updateTextPane(String label, Object obj, String element) throws Exception {

		XGTextComponent tc = rightpane.getTextPanel();

		if (element.endsWith("FUNCTION")) {

			if (paramPanel != null) {
				insParams.insertFunction(obj);
				paramPanel.selectNextParamNode();
				return;
			}

			paramPanel = new ParamTreePanel(this, obj);
			insParams = new InsertParams(paramPanel);
			rightpane.addtoTreeScroll(paramPanel);

			// XGTextComponent txtPanel = rightpane.getTextPanel();
			// txtPanel.add(paramPanel, BorderLayout.NORTH);
			// rightpane.changeTextComponent(txtPanel, true);
			paramPanel.selectNextParamNode();
			this.updateUI();

		} else if (element.equals("NODE")) {

			XGTreeNode node = (XGTreeNode) obj;

			if (paramPanel != null) {
				insParams.insertNode(node);
				paramPanel.selectNextParamNode();
				return;
			}

			tc.insertNode(node);

		} else if (element.equals("ANDORBTN")) {

			if (paramPanel == null)
				tc.insertSimpleText("ANDORBTN", "\n" + label);

		} else if (element.equals("PARENTHESIS")) {
			if (paramPanel != null)
				return;
			tc.insertSimpleText("PARENTHESIS", label + " ");

		} else if (element.equals("OPERATOR")) {
			if (paramPanel != null)
				return;

			String valideLbl = null;
			if (label.trim().equals("="))
				valideLbl = " == ";
			else if (label.trim().equals("<>"))
				valideLbl = " != ";
			else
				valideLbl = label;

			tc.insertSimpleText("OPERATOR", valideLbl + " ");

		} else if (element.equals("VALUE")) {

			if (paramPanel != null) {
				insParams.insertValue(label);
				paramPanel.selectNextParamNode();
				return;
			}

			tc.insertSimpleText("VALUE", label + " ");

		}
	}

	private void updateTextPaneWithFunction(ParamNode root, boolean firstTime) {

		XGTextComponent tc = rightpane.getTextPanel();
		String trans = "TRANSFORMATION";
		if (!root.isTransformation())
			trans = "TRANSLATION";

		if (firstTime)
			tc.insertFunction(trans, root.toString());
		else
			tc.insertFunctionInFunction(trans, root.toString());

		if (firstTime)
			tc.insertSimpleText("BEGINFUNCTION", "( ");
		else
			tc.insertSimpleText("BEGININNERFUNCTION", "( ");

		int count = root.getChildCount();

		for (int i = 0; i < count; i++) {

			ParamNode paramNode = (ParamNode) root.getChildAt(i);
			ParamNode childNode = null;

			int cCount = paramNode.getChildCount();
			if (cCount == 0) {

				tc.insertSimpleText("SIMPLEPARAMETER\t" + paramNode.getDataType(), paramNode.toString());
				if (i < (count - 1))
					tc.insertSimpleText("SIMPLECOMMA", ",");
				continue;
			}
			if (cCount > 1) {
				for (int k = 0; k < paramNode.getChildCount(); k++) {
					ParamNode cNode = (ParamNode) paramNode.getChildAt(k);
					if (cNode.isSelected()) {
						childNode = cNode;
						childNode.setType("VALUE");
					}
				}
			} else
				childNode = (ParamNode) paramNode.getChildAt(0);

			if (childNode.getType().equals("NODE"))
				tc.insertNodeInFunction(childNode);

			else if (childNode.getType().equals("FUNCTION"))
				updateTextPaneWithFunction(childNode, false);

			else if (childNode.getType().equals("VALUE"))
				tc.insertSimpleText("VALUEINFUNCTION", childNode.toString());

			if (i != count - 1)
				tc.insertSimpleText("COMMAINFUNCTION", ", ");

		}
		if (firstTime)
			tc.insertSimpleText("ENDFUNCTION", " ) ");
		else
			tc.insertSimpleText("ENDINNERFUNCTION", " ) ");
	}

	public void disableAll() {
		// list.setEnabled(false);
		rightpane.disableAll();
	}

	public void enableAll() {
		// list.setEnabled(true);
		rightpane.enableAll();
	}

	public void exit() {
		parentFrame.dispose();
	}

	public void removeParamPanel() {
		paramPanel = null;
	}

	public void setParamModel(ParamTreeModel model) {

		// XGTextComponent txtPanel = rightpane.getTextPanel();
		// rightpane.changeTextComponent(txtPanel, false);
		ParamNode root = (ParamNode) model.getRoot();
		updateTextPaneWithFunction(root, true);

	}

	public String getType() {
		return "NEWFUNCTION";
	}

	public void done() {

		if (nameField.getText().trim().equals("")) {
			JOptionPane.showMessageDialog(this, "Enter FunctionName!");
			return;
		}
		newTransformationName = nameField.getText().trim();

		if (rightpane.getListOfAllFuncNames().contains(newTransformationName)) {
			JOptionPane.showMessageDialog(this, "Transformation Name already exists! Enter New Name");
			return;
		}

		String text = rightpane.getTextPanel().getTextPane().getText();
		if (text.trim().equals("")) {
			JOptionPane.showMessageDialog(this, "No Expression!");
			return;
		}

		// Get the expression as XML.
		Expression expression = null;
		try {
			ExpressionBuilder builder = new ExpressionBuilder(rightpane);
			expression = builder.buildExpression();
		} catch (BadLocationException ex) {
			JOptionPane.showMessageDialog(this, "Exception While Saving " + ex);
			return;
		}

		String expr_xml = expression.toXML();
		log.info(expr_xml);

		Primitive pm = new Primitive();
		pm.setLabel(newTransformationName);
		pm.setIsComplex(true);
		pm.setType(Primitive.TRANSFORM_FUNCTION);
		pm.setHandlerClassPath(newTransformationName);

		try {
			String response = sendToServer(pm, expr_xml);
			JOptionPane.showMessageDialog(this, response);
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
		exit();
	}

	private String sendToServer(Primitive pm, String expr_xml) throws Exception {
		List list = new ArrayList();
		list.add(newTransformationName);
		list.add(expr_xml);
		list.add(pm);
		String valid = (String) HttpObjectComm.postObject(getServerURL() + "servlet/TransformationBaseServlet", list, false,
				parentFrame.getParentFrame().getParentFrame().getWaitCursor());
		return valid;
	}

}
