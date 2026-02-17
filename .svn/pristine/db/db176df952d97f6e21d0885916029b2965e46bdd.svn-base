/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * SPR V-E325 Fix 
 */
package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.event.*;
import javax.swing.text.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.functiontree.*;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.textcomponent.*;
import com.csc.fsg.life.xg.utils.Converter;

public class RulesPanel extends RulesNFunctions implements DocumentListener {

	private static final long serialVersionUID = 6865334164104845530L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private RulesFrame rulesFrame = null;
	private DNDFrame dndFrame = null;
	private JScrollPane treeScroll;
	private JSplitPane split1;
	private XGRuleTree tree;
	// private String ruleName;
	private JTextField ruleNameField;
	private Document document;
	private XGStyledDocument xsdOld;
	private TreePath selPathBefore;
	private String oldRName;

	public static final String CUSTOM_TYPE = "@CUSTOM@";
	public static final String RULE_TYPE = "RULES";
	// Bharathi - WebService Controller - Start.
	public static final String SERVICE_RULE_TYPE = "@SERVICE RULE@";
	public static final String ERROR_RULE_TYPE = "@ERROR_RULE@";
	// Bharathi - WebService Controller - End.
	private String frameType;

	JRadioButton customError;
	JRadioButton customRule;
	JRadioButton customFunction;

	public RulesPanel(RulesFrame parentFrame, XGStyledDocument xsdOld,
			String rName) {
		super(parentFrame.getParentFrame().getParentFrame(), "RulePanel");
		this.rulesFrame = parentFrame;
		this.xsdOld = xsdOld;
		this.dndFrame = rulesFrame.getParentFrame();

		frameType = (rName != null && rName.equals(CUSTOM_TYPE)) ? CUSTOM_TYPE
				: RULE_TYPE;
		initComponents();

		if (rName != null && !rName.equals(CUSTOM_TYPE)) {
			document.removeDocumentListener(this);
			ruleNameField.setText(rName);
			oldRName = rName;
		}

	}

	private JPanel getButtonPanel() {
		customError = new JRadioButton("Error Rule");
		customRule = new JRadioButton("Rule");
		customFunction = new JRadioButton("Function");
		ButtonGroup group = new ButtonGroup();
		group.add(customError);
		group.add(customRule);
		group.add(customFunction);
		JPanel panel = new JPanel();
		panel.add(customError);
		panel.add(customRule);
		panel.add(customFunction);
		customRule.setSelected(true);
		return panel;
	}

	private void initComponents() {
		JPanel leftPanel = new JPanel();
		JPanel namePanel = new JPanel();

		leftPanel.setLayout(new BorderLayout());
		namePanel.setLayout(new BorderLayout());
		namePanel.setBorder(new EtchedBorder(EtchedBorder.RAISED));

		split1 = new javax.swing.JSplitPane();
		split1.setDividerSize(5);

		JList list = new JList(rulesFrame.getMappedNodes().toArray());
		list.setFont(new Font("Dialog", Font.PLAIN, 12));
		list.setSelectionMode(DefaultListSelectionModel.SINGLE_SELECTION);
		list.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent me) {
				if (me.getClickCount() == 2) {
					JList list = (JList) me.getSource();
					XGTreeNode node = (XGTreeNode) list.getSelectedValue();
					try {
						updateTextPane(node.toString(), node, "NODE");
					} catch (Exception e) {
					}
				}
			}
		});

		JScrollPane listScroll = new JScrollPane(list);
		JPanel listPanel = new JPanel(new BorderLayout());
		listPanel.add(listScroll, BorderLayout.CENTER);

		treeScroll = new javax.swing.JScrollPane();
		tree = new XGRuleTree(dndFrame.getSourceTree().getModel(), this,
				dndFrame);
		treeScroll.setViewportView(tree);
		expandPath(tree, rulesFrame.getMappedNodes());
		setLayout(new java.awt.BorderLayout());
		JPanel treePanel = new JPanel(new BorderLayout());
		treePanel.add(treeScroll, BorderLayout.CENTER);


		leftPanel.add(namePanel, java.awt.BorderLayout.NORTH);

		if (frameType.equals(CUSTOM_TYPE))
			leftPanel.add(getButtonPanel(), java.awt.BorderLayout.SOUTH);

		JLabel lbl = new JLabel("Rule Name");
		lbl.setFont(new Font("Verdana", Font.BOLD, 12));
		lbl.setForeground(Color.darkGray);
		namePanel.add(lbl, java.awt.BorderLayout.WEST);

		ruleNameField = new JTextField();
		JTextFieldFilter filter = new JTextFieldFilter(
				JTextFieldFilter.ALPHA_NUMERIC + "_");
		filter.setMaximunLength(25);
		ruleNameField.setDocument(filter);
		namePanel.add(ruleNameField, java.awt.BorderLayout.CENTER);

		split1.setLeftComponent(leftPanel);
		split1.setDividerLocation(250);

		rightpane = new TextNFuncPanel(this, frameType, xsdOld);
		FunctionNOpPanel funcOpPanel = new FunctionNOpPanel(rightpane,
				frameType);

		JPanel transformationsPanel = funcOpPanel.getTransformationPanel();
		JPanel translationsPanel = funcOpPanel.getTranslationPanel();

		JPanel cards = createCardsPanel(listPanel,treePanel,transformationsPanel,translationsPanel);
		leftPanel.add(cards, BorderLayout.CENTER);

		split1.setRightComponent(rightpane);
		rightpane.setSplitLocation();
		rightpane.updateUI();
		add(split1, java.awt.BorderLayout.CENTER);

		document = ruleNameField.getDocument();
		document.addDocumentListener(this);
		ruleNameField.requestFocus();

	}

	public void setTree(XGRuleTree selectedTree) {
		tree = selectedTree;
		treeScroll.setViewportView(selectedTree);
	}

	public XGRuleTree getTree() {
		return tree;
	}

	public RulesFrame getRulesFrame() {
		return rulesFrame;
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
			if (cCount != 0) {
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
			} else {
				childNode = new ParamNode(root.getDefaultValue());
				childNode.setType("VALUE");
			}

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

	public void setParamModel(ParamTreeModel model) {
		ParamNode root = (ParamNode) model.getRoot();
		updateTextPaneWithFunction(root, true);
		paramPanel = null;
	}

	public boolean validateRule(boolean whenDone) {

		String text = rightpane.getTextPanel().getTextPane().getText();
		if (text.trim().equals("")) {
			JOptionPane.showMessageDialog(this, "No Expression!!!");
			return false;
		}

		StringBuffer sb = new StringBuffer("if ( ");

		// XGStyledDocument doc = rightpane.getTextPanel().getXSDoucument();

		Element section = rightpane.getTextPanel().getXSDoucument().getDefaultRootElement();

		int paraCount = section.getElementCount();
		try {

			for (int i = 0; i < paraCount; i++) {
				Element para = section.getElement(i);
				for (int j = 0; j < para.getElementCount(); j++) {
					Element element = para.getElement(j);

					AttributeSet set = element.getAttributes();

					int rangeStart = element.getStartOffset();
					int rangeEnd = element.getEndOffset();
					String word = rightpane.getTextPanel().getTextPane().getText(rangeStart, rangeEnd
							- rangeStart);

					String property = (String) set.getAttribute(word);

					if (property != null) {
						StringTokenizer tokens = new StringTokenizer(property,
								"\t");
						String fToken = tokens.nextToken();

						// log.info(fToken);
						if (fToken.equals("NODE")) {
							String fullPath = tokens.nextToken();
							String dataType = tokens.nextToken();

							String defValue = null;
							try {
								defValue = Datatypes.getDefaultValue(Integer.parseInt(dataType));
							} catch (Exception e) {
								JOptionPane.showMessageDialog(this, "Datatype not defined for "
										+ fullPath);
								return false;
							}
							sb.append(defValue + " ");

						} else if (fToken.equals("FUNCTION")) {

							String functionName = tokens.nextToken();
							try {

								FunctionObject obj = rightpane.getFunctionClass(functionName);
								int returnType = obj.getReturnTypeAsInt();

								String defValue = Datatypes.getDefaultValue(returnType);
								sb.append(defValue + " ");
							} catch (Exception e) {
								log.error("", e);
							}

						} else if (fToken.equals("PARENTHESIS")
								|| fToken.equals("VALUE")
								|| fToken.equals("ANDORBTN")
								|| fToken.equals("OPERATOR")) {
							if (word.trim().equals("AND"))
								word = " && ";
							else if (word.trim().equals("OR"))
								word = " || ";
							sb.append(word + " ");
						}
					}
				}
			}
		} catch (BadLocationException ex) {
		}
		sb.append(" )");
		return responseValidity(whenDone, sb.toString());
	}

	private boolean responseValidity(boolean whenDone, String sb) {
		List<String> toSend = new ArrayList<String>();
		toSend.add("VALIDATE");
		toSend.add(sb);

		if (frameType.equals(CUSTOM_TYPE))
			toSend.add("CUSTOM");
		else
			toSend.add("RULE");

		toSend.add(ruleNameField.getText().trim());

		String valid = "";
		try {
			valid = (String) HttpObjectComm.postObject(getServerURL()
					+ "servlet/RulesBaseServlet", toSend, false, applet.getWaitCursor());
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(this, ex.getMessage());
			return false;
		}

		try {

			if (valid.equals("true")) {
				if (!whenDone)
					JOptionPane.showMessageDialog(this, "Valid Expression");
				return true;
			}
			JOptionPane.showMessageDialog(this, "InValid Expression::Incompatible Types");
			return false;
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "InValid Expression::Incompatible Types"
					+ e);
		}
		return false;
	}

	public void done() {

		if (!validateParams())
			return;

		if (!validateRule(true))
			return;

		List response = null;
		try {
			ExpressionBuilder builder = new ExpressionBuilder(rightpane);
			Expression expression = builder.buildExpression();

			// Get the expression as XML.
			String expr_xml = expression.toXML();
			log.info(expr_xml);

			// Send the new rule to the server.
			response = sendToServer(getRule(expr_xml));
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, " " + ex);
			return;
		}

		String result = (String) response.get(0);
		Rule rule = (Rule) response.get(1);

		if (updateMapInfo(result, rule))
			exit();
	}

	private boolean validateParams() {
		String rName = ruleNameField.getText().trim();

		if (rName.equals("")) {
			JOptionPane.showMessageDialog(this, "Enter RuleName!");
			return false;
		}

		if (Character.isDigit(rName.charAt(0))) {
			JOptionPane.showMessageDialog(this, "RuleName should start with an alpha character");
			return false;
		}

		List listOfAllRulesnFuncs = rightpane.getListOfAllRulesnFuncs();
		for (int i = 0; i < listOfAllRulesnFuncs.size(); i++) {
			String ruleRFunc = (String) listOfAllRulesnFuncs.get(i);
			if (ruleRFunc.equalsIgnoreCase(rName)) {

				JOptionPane.showMessageDialog(this, "Rule Name Already Exists!");
				return false;

			}
		}

		if (oldRName != null && oldRName.equals(rName)) {
			JOptionPane.showMessageDialog(this, "Cannot Save with same name.Change Rule Name!", "Message", JOptionPane.PLAIN_MESSAGE);
			return false;

		}

		return true;
	}

	private boolean updateMapInfo(String result, Rule rule) {
		if (result.equalsIgnoreCase("SUCCESS") && rule != null) {
			try {
				XGMap map = dndFrame.getMap();
				XGTreeNode node = rulesFrame.getActionNode();

				if (node != null) {
					if (!rulesFrame.isSrcRule())
						RuleFunctionUtil.createMapElement(map, node, rule, true);
					else
						RuleFunctionUtil.createMapElementSourcePath(map, node, rule, true);

					XGTreeModel model = (XGTreeModel) dndFrame.getTargetTree().getModel();
					model.nodeChanged(node);
				} else if (!rulesFrame.isServiceRule()){
					map.setErrorRule(rule);
				}

			} catch (Exception e) {
				JOptionPane.showMessageDialog(this, "Created Rule but exception while creating MapElement "
						+ e.getMessage());
				return false;
			}

			JOptionPane.showMessageDialog(this, "Rule created successfully");

		} else {
			JOptionPane.showMessageDialog(this, "Failed to create the Rule");
			return false;
		}
		return true;
	}

	private List sendToServer(Rule rule) throws Exception {
		List request = new ArrayList();
		// String name = ruleNameField.getText().trim();

		request.add("SAVENDYNAMICCLASS");
		request.add(rule);

		if (frameType.equals(CUSTOM_TYPE))
			request.add("CUSTOM");
		else
		// Bharathi - WebService Controller - Start.
		{
			if (frameType.equals(SERVICE_RULE_TYPE))
				request.add("SERVICE RULE");
			else if (frameType.equals(ERROR_RULE_TYPE))
				request.add("ERROR RULE");
			else
				request.add("RULE");
		}
		// Bharathi - WebService Controller - End.

		XGApplet applet = dndFrame.getParentFrame();

		List response = (List) HttpObjectComm.postObject(applet.getServerURL()
				+ "servlet/RulesBaseServlet", request, false, applet.getWaitCursor());
		return response;
	}

	public Rule getRule(String s) throws Exception {
		Rule rule = new Rule();
		rule.setHandlerClassName(ruleNameField.getText().trim());
		rule.setName(ruleNameField.getText().trim());
		rule.setType(Rule.RULE);

		if (rulesFrame.isServiceRule()) {
			rule.setRuleLevel(Rule.SERVICE_RULE);
		} else if (rulesFrame.isErrorRule()) {
			rule.setRuleLevel(Rule.ERROR_RULE);
		} else {
			rule.setRuleLevel(Rule.MAP_ELEM_RULE);
		}

		rule.setIsComplex(false);
		rule.setExpression(s);
		return rule;
	}

	public void removeParamPanel() {
		paramPanel = null;
	}

	public void setSplitLocations() {
		rightpane.setSplitLocation();
		rightpane.updateUI();
		split1.setDividerLocation(0.25);
	}

	public void disableAll() {
		selPathBefore = tree.getSelectionPath();
		tree.clearSelection();
		tree.setEnabled(false);
		rightpane.disableAll();
		ruleNameField.requestFocus();
	}

	public void enableAll() {
		tree.setSelectionPath(selPathBefore);
		tree.setEnabled(true);
		rightpane.enableAll();
	}

	public void exit() {
		rulesFrame.dispose();
	}

	public void insertUpdate(DocumentEvent event) {
		if (!frameType.equals(CUSTOM_TYPE))
			enableAll();
		document.removeDocumentListener(this);
	}

	public void removeUpdate(DocumentEvent event) {
	}

	public void changedUpdate(DocumentEvent event) {
	}

	public String getType() {
		return "RULE";
	}

	public String getDroppedNodePath() {
		String complPath = rulesFrame.getActionNode().getCompletePath(Constants.TREE_PATH_DELIMTER);
		return Converter.removeString(complPath, "Destination/");
	}

	public JTextField getRuleNameField() {
		return ruleNameField;
	}

}
