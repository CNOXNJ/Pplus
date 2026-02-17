/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
 
 package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.mapper.*;

public class NewViewRuleFrame implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private DNDFrame parentFrame;
	private JInternalFrame newViewIFrame;
	private JList jcb = null;
	private XGTreeNode node = null;
	private boolean isRule;
	private boolean isTransformation;
	private boolean onSrc;
	private Object[] defModel = null;
	private JTextField filterField;
	private JCheckBox matchCaseCheck;

	public NewViewRuleFrame(DNDFrame parentFrame, XGTreeNode node, boolean onSrc, boolean isRule, boolean isTransformation) 
	{
		try {
			this.parentFrame = parentFrame;
			this.node = node;
			this.onSrc = onSrc;
			this.isRule = isRule;
			this.isTransformation = isTransformation;

			List ruleNames = (List) getModel(isRule, isTransformation, parentFrame, true, "");
			Collections.sort(ruleNames);

			JPanel filterPanel = new JPanel(new BorderLayout());
			filterPanel.add(new JLabel("Filter"), BorderLayout.WEST);
			filterField = new JTextField(20);
			filterField.requestFocus();
			filterPanel.add(filterField, BorderLayout.CENTER);
			filterField.addKeyListener(new KeyAdapter() {

				public void keyReleased(KeyEvent e) {
					SwingUtilities.invokeLater(new Runnable() {

						public void run() {
							filter();
						}
					});

				}
			});

			defModel = ruleNames.toArray();
			jcb = new JList(defModel);
			JScrollPane scrollPane = new JScrollPane(jcb);

			jcb.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

			JPanel mainPanel = new JPanel(new BorderLayout());
			mainPanel.add(filterPanel, BorderLayout.NORTH);
			mainPanel.add(scrollPane, BorderLayout.CENTER);

			matchCaseCheck = new JCheckBox("Match Case");
			matchCaseCheck.addItemListener(new ItemListener() {

				public void itemStateChanged(ItemEvent e) {
			        if( filterField.getText() != null && 
			                filterField.getText().trim().length() != 0 ){
						SwingUtilities.invokeLater(new Runnable() {

							public void run() {
								filter();
							}
						});
					}
				}
			});

			Object[] btns = new Object[] { matchCaseCheck, getButton("Apply"),
					getButton("Cancel") };

			JOptionPane jop =
				new JOptionPane(
					mainPanel,
					JOptionPane.PLAIN_MESSAGE,
					JOptionPane.NO_OPTION,
					null,
					btns);

			StringBuffer title = new StringBuffer("Choose a ");
			if (isRule) {
				title.append("Rule");
			} else {
				title.append("Function");
			}
			newViewIFrame = jop.createInternalFrame(parentFrame, title.toString());
			newViewIFrame.setFrameIcon(parentFrame.getParentFrame().getCscIcon());
			newViewIFrame.show();
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}

	private void filter() {
		String filterText = filterField.getText();
		boolean matchCase = matchCaseCheck.isSelected();

		int defSize = defModel.length;

		Vector<String> filtered = new Vector<String>();
		boolean wildCard = false;
		if (filterText.startsWith("*")) {
			filterText = filterText.substring(1);
			wildCard = true;
		}

		String rhs = matchCase ? filterText : filterText.toUpperCase();

		for (int i = 0; i < defSize; i++) {
			String currentElem = (String) defModel[i];

			String lhs = matchCase ? currentElem : currentElem.toUpperCase();

			if (wildCard) {
				if (lhs.indexOf(rhs) != -1)
					filtered.add(currentElem);
			} else if (lhs.startsWith(rhs))
				filtered.add(currentElem);
		}

		jcb.setListData(filtered);
	}

	private RoundedButton getButton(String title) {
		RoundedButton btn = new RoundedButton(title);
		btn.addActionListener(this);
		return btn;
	}

	/**
	 * Gets the list of all rules or a single rule.
	 * 
	 * @throws Exception
	 */
	public static Object getModel(boolean isRule, boolean isTransformation, DNDFrame parentFrame,
			boolean getAll, String rfLabel) throws Exception {
		
		List<String> toSend = new ArrayList<String>();
		Object obj ;
		
		if (isTransformation) {
			
			if (getAll)
				toSend.add("INITIALINFO");
			else
				toSend.add("FUNCTIONINFO");
		} else if (isRule) {
			if (getAll)
				toSend.add("RULES");
			else
				toSend.add("RULE");
		} else {
			if (getAll)
				toSend.add("FUNCTIONS");
			else
				toSend.add("FUNCTION");
		}
		if (!getAll) {
			toSend.add(rfLabel);
		}
		if(isTransformation){
			obj = HttpObjectComm.postObject(
					parentFrame.getParentFrame().getServerURL()
					+ "servlet/TransformationInfoServlet",
					toSend,
					false,
					parentFrame.getParentFrame().getWaitCursor());
		}else{

			obj = HttpObjectComm.postObject(
					parentFrame.getParentFrame().getServerURL()
					+ "servlet/TranslationInfoServlet",
					toSend,
					false,
					parentFrame.getParentFrame().getWaitCursor());
		}
		return obj;
	}

	public void actionPerformed(ActionEvent e) {
		try {

			String command = e.getActionCommand();

			String msg = "Please select a ";
			if (isRule)
				msg = msg + "Rule ";
			else
				msg = msg + "Function ";

			if (command.equals("Apply")) 
			{
				// if (jcb.getSelectedIndex() == 0) {
				// JOptionPane.showMessageDialog(
				// parentFrame,msg );
				// return;
				// }

				// Fetch the RuleFunction object from the server.
				String selectedRF = (String) jcb.getSelectedValue();
				RuleFunction obj = (RuleFunction) getModel(isRule, isTransformation, parentFrame, false, selectedRF);

				if (!onSrc) {
					RuleFunctionUtil.createMapElement(parentFrame.getMap(), node, obj, isRule);
				} else {
					RuleFunctionUtil.createMapElementSourcePath(parentFrame.getMap(), node, obj, isRule);
				}

				XGTreeModel model = (XGTreeModel) parentFrame.getTargetTree().getModel();
				model.nodeChanged(node);
				newViewIFrame.dispose();

			} else if (command.equals("Cancel")) {
				newViewIFrame.dispose();
			}
			parentFrame.setSelected(true);

		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(parentFrame, ex.getMessage());
		}
	}

	private static final String getExpressionString(RuleFunction rf) {
		String html = "";
		String xml = "";
		try {
			xml = rf.getExpression();
			if (xml.equalsIgnoreCase("not used"))
				throw new Exception("No Expression Available");

			Expression e = Expression.parse(xml);
			ExpressionFormatter ef = new ExpressionFormatter();
			ef.setPathLength(ExpressionFormatter.FULL_PATH);
			ef.setFormat(ExpressionFormatter.HTML);
			html = ef.toString(e);
		} catch (Throwable t) {
			log.error("", t);
			html = "<html><b>Invalid Expression XML:</b> " + t.getMessage()
					+ "<pre>" + xml + "<pre></html>";
		}
		return html;
	}

}
