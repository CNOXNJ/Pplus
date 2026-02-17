/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.textcomponent;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import javax.swing.text.html.HTML;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.functiontree.ParamNode;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;

/**
 * Represents a panel with components to view a rule/function.
 */
public class XGTextComponent extends JPanel implements ActionListener,
		FocusListener, MouseMotionListener {

	private static final long serialVersionUID = 5989667160197736713L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private JTextPane textPane;
	private XGStyledDocument xsd;
	private Map<Object, Action> actions;

	private TextNFuncPanel parentFrame;
	private String conditional;

	private RoundedButton orBtn;
	private RoundedButton andBtn;
	private RoundedButton rightParenthBtn;
	private RoundedButton leftParenthBtn;

	private RoundedButton doneBtn;
	private RoundedButton clearBtn;
	private RoundedButton validateBtn;
	private RoundedButton cancelBtn;

	/**
	 * Creates component from the specified expression.
	 */
	public XGTextComponent(TextNFuncPanel parentFrame, String conditional,
			XGStyledDocument xsdOld) {

		setLayout(new BorderLayout());
		JPanel txtPanePanel = new JPanel(new java.awt.BorderLayout());

		this.parentFrame = parentFrame;
		this.conditional = conditional;

		if (xsdOld == null)
			xsd = new XGStyledDocument();
		else
			xsd = xsdOld;

		textPane = new JTextPane(xsd);
		textPane.setCaretPosition(0);
		textPane.setMargin(new Insets(5, 5, 5, 5));
		JScrollPane scrollPane = new JScrollPane(textPane);
		setLayout(new BorderLayout());

		txtPanePanel.setBorder(buildBorder());
		txtPanePanel.add(scrollPane, BorderLayout.CENTER);
		add(getTopBtnPanel(), BorderLayout.EAST);
		add(getBottomBtnPanel(), BorderLayout.SOUTH);

		add(txtPanePanel, BorderLayout.CENTER);

		CaretListenerLabel caretListenerLabel = new CaretListenerLabel(
				"Caret Status");

		createActionTable(textPane);
		addKeymapBindings();

		xsd.addUndoableEditListener(new XGUndoableEditListener());
		textPane.addCaretListener(caretListenerLabel);
		xsd.addDocumentListener(new XGDocumentListener());

		textPane.addFocusListener(this);
		textPane.addMouseMotionListener(this);
	}

	private Border buildBorder() {
		Border border1 = BorderFactory.createLineBorder(Color.black);
		String titleText = null;
		if (conditional.equals(RulesPanel.RULE_TYPE)
				|| conditional.equals(RulesPanel.CUSTOM_TYPE))
			titleText = "Rule Expression";
		else
			titleText = "Function Expression";

		Font titleFont = new Font("Verdana", Font.BOLD, 12);
		Border titledBorder = BorderFactory.createTitledBorder(border1, titleText, TitledBorder.CENTER, TitledBorder.DEFAULT_POSITION, titleFont, Color.black);
		return titledBorder;
	}

	protected void addKeymapBindings() {
		// Add a new key map to the keymap hierarchy.
		Keymap keymap = JTextPane.addKeymap("MyEmacsBindings", textPane.getKeymap());

		// Ctrl-b to go backward one character
		Action action = getActionByName(DefaultEditorKit.backwardAction);
		KeyStroke key = KeyStroke.getKeyStroke(KeyEvent.VK_B, Event.CTRL_MASK);
		keymap.addActionForKeyStroke(key, action);

		// Ctrl-f to go forward one character
		action = getActionByName(DefaultEditorKit.forwardAction);
		key = KeyStroke.getKeyStroke(KeyEvent.VK_F, Event.CTRL_MASK);
		keymap.addActionForKeyStroke(key, action);

		// Ctrl-p to go up one line
		action = getActionByName(DefaultEditorKit.upAction);
		key = KeyStroke.getKeyStroke(KeyEvent.VK_P, Event.CTRL_MASK);
		keymap.addActionForKeyStroke(key, action);

		// Ctrl-n to go down one line
		action = getActionByName(DefaultEditorKit.downAction);
		key = KeyStroke.getKeyStroke(KeyEvent.VK_N, Event.CTRL_MASK);
		keymap.addActionForKeyStroke(key, action);

		textPane.setKeymap(keymap);
	}

	// The following two methods allow us to find an
	// action provided by the editor kit by its name.
	private void createActionTable(JTextComponent textComponent) {
		actions = new Hashtable<Object, Action>();
		Action[] actionsArray = textComponent.getActions();
		for (int i = 0; i < actionsArray.length; i++) {
			Action a = actionsArray[i];
			actions.put(a.getValue(Action.NAME), a);
		}
	}

	private Action getActionByName(String name) {
		return (actions.get(name));
	}

	/**
	 * Actions supported by the control.
	 */
	public void actionPerformed(ActionEvent ae) {
		Object src = ae.getSource();
		//StringBuffer sb = new StringBuffer();

		if (src.equals(andBtn) || src.equals(orBtn)) {
			parentFrame.performAction(((RoundedButton) src).getActionCommand(), src, "ANDORBTN");
		} else if (src.equals(leftParenthBtn) || src.equals(rightParenthBtn)) {
			parentFrame.performAction(((RoundedButton) src).getActionCommand(), src, "PARENTHESIS");
		} else if (src.equals(validateBtn)) {
			if (conditional.equals(RulesPanel.CUSTOM_TYPE))
				parentFrame.customValidate(textPane.getText(), false);
			else
				parentFrame.validateRule();

		} else if (src.equals(clearBtn)) {
			textPane.setText("");
		} else if (src.equals(doneBtn)) {
			if (conditional.equals(RulesPanel.CUSTOM_TYPE))
				parentFrame.customDone(textPane.getText());
			else
				parentFrame.done();

		} else if (src.equals(cancelBtn)) {
			parentFrame.exit();

		}
	}

	private JPanel getTopBtnPanel() {
		JPanel topPanel = new JPanel();
		topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

		clearBtn = new RoundedButton("Clear");
		clearBtn.addActionListener(this);

		if (conditional.equals(RulesPanel.RULE_TYPE)) {
			// topPanel.add(Box.createGlue());
			andBtn = new RoundedButton(" AND ");
			andBtn.addActionListener(this);
			topPanel.add(andBtn);

			// topPanel.add(Box.createGlue());
			orBtn = new RoundedButton(" OR   ");
			orBtn.addActionListener(this);
			topPanel.add(orBtn);

			topPanel.add(Box.createGlue());

			leftParenthBtn = new RoundedButton("  (     ");
			leftParenthBtn.addActionListener(this);
			topPanel.add(leftParenthBtn);

			// topPanel.add(Box.createGlue());
			rightParenthBtn = new RoundedButton("  )     ");
			rightParenthBtn.addActionListener(this);
			topPanel.add(rightParenthBtn);

			topPanel.add(clearBtn);
			// topPanel.add(Box.createGlue());
		} else {
			topPanel.add(Box.createRigidArea(new Dimension(0, 60)));
			topPanel.add(clearBtn);
		}

		return topPanel;
	}

	private JPanel getBottomBtnPanel() {
		JPanel bottomPanel = new JPanel();

		doneBtn = new RoundedButton("Apply");
		doneBtn.addActionListener(this);
		bottomPanel.add(doneBtn);

		if (conditional.equals(RulesPanel.RULE_TYPE)
				|| conditional.equals(RulesPanel.CUSTOM_TYPE)) {
			validateBtn = new RoundedButton("Validate!");
			validateBtn.addActionListener(this);
			bottomPanel.add(validateBtn);
		}

		cancelBtn = new RoundedButton("Cancel");
		cancelBtn.addActionListener(this);
		bottomPanel.add(cancelBtn);

		return bottomPanel;
	}

	public XGStyledDocument getXSDoucument() {
		return xsd;
	}

	public JTextPane getTextPane() {
		return textPane;
	}

	public void disableAll() {
		setStateAll(false);
	}

	public void enableAll() {
		setStateAll(true);
	}

	private void setStateAll(boolean enable) {
		clearBtn.setEnabled(enable);
		doneBtn.setEnabled(enable);
		leftParenthBtn.setEnabled(enable);
		rightParenthBtn.setEnabled(enable);

		if (conditional.equals("RULES")) {
			validateBtn.setEnabled(enable);
			andBtn.setEnabled(enable);
			orBtn.setEnabled(enable);
		}

		textPane.setEnabled(enable);
	}

	private void insertText(String s, SimpleAttributeSet attr) {

		try {
			boolean removed = checkText();

			// Insert the string at the end.
			xsd.insertString(textPane.getCaret().getDot(), s, attr);

			if (removed)
				textPane.getCaret().setDot(xsd.getLength());
			xsd.insertString(textPane.getCaret().getDot(), " ", getDefaultAttrSet());
		} catch (BadLocationException ex) {
			log.error("", ex);
		}
	}

	public void insertNode(XGTreeNode node) {

		TreePath path = null;
		if (node.isAssignedValue())
			path = new TreePath(node.getPath());
		else if (node.isDraggedNDropped())
			path = node.getOldParentPath();
		else if (node.isDraggable())
			path = new TreePath(node.getPath());
		else
			path = node.getOldParentPath(); // this condition should never arise

		SimpleAttributeSet attr = getDefaultAttrSet();
		StyleConstants.setForeground(attr, Color.blue);
		attr.addAttribute(HTML.Attribute.HREF, path.toString());
		attr.addAttribute(node.toString(), "NODE" + "\t" + path.toString()
				+ "\t" + node.getDataType());
		insertText(node.toString(), attr);
	}

	public void insertNodeInFunction(ParamNode node) {

		String path = node.getFullPath();
		SimpleAttributeSet attr = getDefaultAttrSet();
		attr.addAttribute(node.toString(), "FUNCTIONNODE\t" + path
				+ "\t" + node.getDataType());
		attr.addAttribute("CONSTANT", node.isConstant() + "");
		StyleConstants.setForeground(attr, Color.blue);
		attr.addAttribute(HTML.Attribute.HREF, path);
		insertText(node.toString(), attr);
	}

	public void insertFunction(String type, String s) {
		SimpleAttributeSet attr = getDefaultAttrSet();
		attr.addAttribute(s, "FUNCTION\t" + s + "\t" + type);
		StyleConstants.setBold(attr, true);
		insertFunctionIcon(type);
		insertText(s, attr);

	}

	public void insertFunctionInFunction(String type, String s) {
		SimpleAttributeSet attr = getDefaultAttrSet();
		attr.addAttribute(s, "INNERFUNCTION\t" + s + "\t" + type);
		StyleConstants.setBold(attr, true);
		insertFunctionIcon(type);
		insertText(s, attr);
	}

	public void insertSimpleText(String type, String s) {
		SimpleAttributeSet attr = getDefaultAttrSet();
		attr.addAttribute(s, type + "\t" + s);
		if (type.equals("ANDORBTN"))
			s = "\n" + s;
		insertText(s, attr);
	}

	private SimpleAttributeSet getDefaultAttrSet() {
		SimpleAttributeSet attr = new SimpleAttributeSet();
		StyleConstants.setFontFamily(attr, "SansSerif");
		StyleConstants.setFontSize(attr, 12);
		return attr;
	}

	private void insertFunctionIcon(String type) {
		textPane.insertIcon(Images.getInstance().getDfltTargetNodeFunc());
	}

	public boolean checkText() throws BadLocationException {
		int dot = textPane.getCaret().getDot();
		int mark = textPane.getCaret().getMark();
		if (dot != mark) {
			if (dot < mark)
				xsd.remove(dot, (mark - dot));
			else
				xsd.remove(mark, (dot - mark));
			return true;
		}
		return false;
	}

	public void focusLost(FocusEvent fe) {

		int dot = textPane.getCaret().getDot();
		int mark = textPane.getCaret().getMark();
		try {
			if (dot != mark) {
				//String selText = null;
				SimpleAttributeSet attr = new SimpleAttributeSet();
				StyleConstants.setBackground(attr, Color.red);
				Highlighter hilite = textPane.getHighlighter();

				if (dot < mark)
					hilite.addHighlight(dot, mark, new MyHighlightPainter(
							Color.green));
				else
					hilite.addHighlight(mark, dot, new MyHighlightPainter(
							Color.green));

			}
		} catch (BadLocationException ble) {
			log.error("", ble);
		}
	}

	public void focusGained(FocusEvent fe) {
	}

	class MyHighlightPainter extends DefaultHighlighter.DefaultHighlightPainter {

		public MyHighlightPainter(Color color) {
			super(color);
		}
	}

	public void mouseMoved(MouseEvent ev) {

		Point pt = new Point(ev.getX(), ev.getY());
		int pos = textPane.viewToModel(pt);
		if (pos >= 0) {
			XGStyledDocument doc = (XGStyledDocument) textPane.getDocument();
			Element e = doc.getCharacterElement(pos);
			AttributeSet a = e.getAttributes();
			String href = (String) a.getAttribute(HTML.Attribute.HREF);
			if (href != null) {
				textPane.setToolTipText(href);
				textPane.setCursor(new Cursor(Cursor.HAND_CURSOR));
			} else {
				textPane.setToolTipText(null);
				textPane.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}

		}
	}

	public void mouseDragged(MouseEvent me) {
	}

	/**
	 * Test driver.
	 */
	public static void main(String argv[]) {
		JFrame xgFrame = new JFrame();

		xgFrame.addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent we) {
				System.exit(0);
			}
		});
		xgFrame.setTitle("XML Gateway");

		//Expression e = ExpressionTester.buildSampleExpression();
		XGTextComponent textUI = new XGTextComponent(null, "FUNCTION", null /* e */);
		xgFrame.getContentPane().add(textUI, BorderLayout.CENTER);
		xgFrame.pack();
		xgFrame.setVisible(true);
	}
}
