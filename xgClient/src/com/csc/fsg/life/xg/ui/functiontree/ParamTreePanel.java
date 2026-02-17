/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.functiontree;

import java.awt.*;
import java.util.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.function.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;

public class ParamTreePanel extends JPanel {

	private static final long serialVersionUID = -359608068020585135L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private RulesNFunctions parentFrame;
	private ParamTree tree;
	private boolean valid = true;
	private JLabel selectLbl = null;

	public ParamTreePanel(RulesNFunctions parentFrame, Object obj) {
		super();
		this.parentFrame = parentFrame;
		initComponents((FunctionObject) obj);
	}

	private void initComponents(FunctionObject obj) {
		setLayout(new BorderLayout());

		int paramCount = 0;
		String name = null;
		String[] paramNames = null;
		int[] paramTypes = null;
		boolean generic = false;
		String defaultValue = "";

		selectLbl = new JLabel(" Select a format by double clicking one ");
		selectLbl.setFont(new Font("Times New Roman", Font.BOLD, 12));
		selectLbl.setForeground(Color.blue);

		// Get the function type.
		boolean isTransformation = false;
		if (obj.getFunctionType() == BaseFunction.TRANSLATE)
			isTransformation = false;
		else
			isTransformation = true;

		try {
			paramCount = obj.getParameterCount();
			name = obj.getName();
			paramNames = obj.getParameterNames();

			if (paramCount == -1) {
				generic = true;
				defaultValue = obj.getDefaultValue();
				paramCount = obj.getMaxParameterCount();
			}

			paramTypes = obj.getParamTypesAsInt();
		} catch (Exception e) {
			log.error("", e);
		}

		ParamNode root = new ParamNode(name);
		root.setType("FUNCTION");
		root.setTransFormation(isTransformation);

		if (generic) {
			root.setGeneric(true);
			root.setDefaultValue(defaultValue);
		}

		for (int i = 0; i < paramCount; i++) {
			ParamNode node = new ParamNode(paramNames[i]);
			node.setInsertAllowed(true);
			node.setType("PARAM");
			if (paramTypes != null)
				node.setDataType(paramTypes[i]);

			// temp need to make generic to all functions
			if (name.trim().equals("ConvertDate") && (i == 0 || i == 1))
				addFormats(node, obj, i);

			root.add(node);
		}

		ParamTreeModel model = new ParamTreeModel(root);
		tree = new ParamTree(model, this);

		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(tree);

		Font titleFont = new Font("verdana", Font.PLAIN, 12);
		Border etched = BorderFactory.createEmptyBorder();
		setBorder(BorderFactory.createTitledBorder(etched, "Please Assign Function Parameters", TitledBorder.LEFT, TitledBorder.DEFAULT_POSITION, titleFont, Color.red));
		add(scroll, BorderLayout.CENTER);
	}

	/**
	 **/
	public boolean buttonActions() {
		validateParams();

		if (!valid && !parentFrame.getType().equals("NEWFUNCTION")) {
			valid = true;
			return false;
		}
		parentFrame.setParamModel((ParamTreeModel) tree.getModel());
		valid = true;

		return true;
	}

	/**
	 * Only called by InsertParams - thus package-protected.
	 */
	ParamTree getParamTree() {
		return tree;
	}

	private void validateParams() {
		visitAllNodes((ParamNode) tree.getModel().getRoot());
	}

	/**
	 * Recursively visit all nodes in tree to ensure each parameter has a value
	 * assignied if required.
	 */
	private void visitAllNodes(ParamNode node) {
		if (node.getType().equals("PARAM")) {
			// If no children, then no value assigned.
			if (node.getChildCount() == 0) {
				// Check the parent - if we are not generic (i.e. building
				// another function) then this is not valid.
				ParamNode parentNode = (ParamNode) node.getParent();
				if (!parentNode.isGeneric()) {
					valid = false;
				} else {
					// temp coding..//atleast 2 params should be there
					if (!parentNode.toString().equals("Concat")) {
						if (parentNode.getChildAt(0).equals(node)
								|| parentNode.getChildAt(1).equals(node))
							valid = false;
					} else {
						if (parentNode.getChildAt(1).equals(node)
								|| parentNode.getChildAt(2).equals(node))
							valid = false;
					}
				}
			} else {
				ParamNode chNode = (ParamNode) node.getChildAt(0);

				if (chNode.getType().equals("ALLOWVALUE")) {
					boolean selected = false;

					for (Enumeration e = node.children(); e.hasMoreElements();) {
						ParamNode cNode = (ParamNode) e.nextElement();
						if (cNode.isSelected())
							selected = true;
					}

					if (!selected)
						valid = false;
				}
			}
		}

		if (node.getChildCount() >= 0) {
			for (Enumeration e = node.children(); e.hasMoreElements();)
				visitAllNodes((ParamNode) e.nextElement());
		}

	}

	public void selectNextParamNode() {
		try {
			nodeSelection((ParamNode) tree.getModel().getRoot());
		} catch (Exception e) {
		}
	}

	public void selectNextParamNode(ParamNode node) {
		try {
			nodeSelection(node);
		} catch (Exception e) {
			// System.out.println(" "+e.getMessage());
		}
	}

	private void nodeSelection(ParamNode node) throws Exception {
		if (node != null && node.getType().equals("PARAM")) {
			if (node.getChildCount() == 0) {
				tree.setSelectionPath(new TreePath(node.getPath()));
				removeChooseFormatBorder();
				throw new Exception("");
			}
			ParamNode chNode = (ParamNode) node.getChildAt(0);
			if (chNode.getType().equals("ALLOWVALUE")) {
				boolean selected = false;
				for (Enumeration e = node.children(); e.hasMoreElements();) {
					ParamNode cNode = (ParamNode) e.nextElement();
					if (cNode.isSelected())
						selected = true;
				}
				if (!selected) {
					TreePath path = new TreePath(node.getPath());
					tree.setSelectionPath(path);
					tree.expandPath(path);
					setChooseFormatBorder();
					throw new Exception("");
				}
			}
		}

		if (node != null && node.getChildCount() >= 0) {
			for (Enumeration e = node.children(); e.hasMoreElements();)
				nodeSelection((ParamNode) e.nextElement());
		}
	}

	/**
	 * Only called by InsertParams - thus package-protected.
	 */
	static void addFormats(ParamNode node, FunctionObject obj, int format) {
		String[] formats = obj.getControlValues();

		ParamNode formatNode;
		for (int i = 0; i < formats.length; i++) {
			if (format == 0 && formats[i].trim().length() < 5)
				continue;

			formatNode = new ParamNode("\"" + formats[i] + "\"");
			formatNode.setType("ALLOWVALUE");
			node.add(formatNode);
		}
		node.setInsertAllowed(false);
	}

	private void setChooseFormatBorder() {
		Font titleFont = new Font("verdana", Font.PLAIN, 12);
		Border etched = BorderFactory.createEmptyBorder();
		String currentLabel = "Please Assign Function Parameters";
		String updatedLabel = currentLabel + "(" + selectLbl.getText() + ")";
		setBorder(BorderFactory.createTitledBorder(etched, updatedLabel, TitledBorder.LEFT, TitledBorder.DEFAULT_POSITION, titleFont, Color.red));
	}

	private void removeChooseFormatBorder() {
		Font titleFont = new Font("verdana", Font.PLAIN, 12);
		Border etched = BorderFactory.createEmptyBorder();
		String currentLabel = "Please Assign Function Parameters";
		setBorder(BorderFactory.createTitledBorder(etched, currentLabel, TitledBorder.LEFT, TitledBorder.DEFAULT_POSITION, titleFont, Color.red));
	}
}
