package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.NewViewRuleFrame;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;

public class ActionBuildRule extends AbstractAction {

	private static final long serialVersionUID = 6904705103171285223L;
	private XGTreeNode node;
	private DNDFrame parentFrame;
	private String commandString;
	private XGStyledDocument xsdOld;
	private boolean srcRule;

	public ActionBuildRule(String s, XGTreeNode node, DNDFrame parentFrame,
			XGStyledDocument xsdOld, boolean srcRule) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
		this.commandString = s;
		this.srcRule = srcRule;
		if (xsdOld != null) {
			this.xsdOld = xsdOld;
		}

	}

	/**
	 * Constructor for ActionBuildRule
	 */
	public ActionBuildRule() {
		super();
	}

	/**
	 * Constructor for ActionBuildRule
	 */
	public ActionBuildRule(String arg0) {
		super(arg0);
	}

	/**
	 * Constructor for ActionBuildRule
	 */
	public ActionBuildRule(String arg0, Icon arg1) {
		super(arg0, arg1);
	}

	/**
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent ae) {

		if (commandString.equals("New Rule")) {
			PopUpFrames.popupRoolsFrame(parentFrame, node, xsdOld, srcRule, null);
		} else if (commandString.equals("View Rule")) {
			MapperHelper helper = new MapperHelper(parentFrame);
			helper.showAppliedRule(node, srcRule);
		} else if (commandString.equals("Existing Rule")) {
			new NewViewRuleFrame(parentFrame, node, srcRule, true, false);
		}
		if (commandString.equals("Remove Rule")) {
			MapperHelper helper = new MapperHelper(parentFrame);
			helper.deleteAppliedRule(node, srcRule);
		}

	}

}
