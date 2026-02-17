package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;

public class ActionCopyPath extends AbstractAction {

	private static final long serialVersionUID = -5272576533310459355L;
	private XGTreeNode node;
	private RulesNFunctions rulesNFunctions;

	public ActionCopyPath(String s, XGTreeNode node,
			RulesNFunctions rulesNFunctions) {
		super(s);
		this.node = node;
		this.rulesNFunctions = rulesNFunctions;
	}

	public ActionCopyPath() {
		super();
	}

	public ActionCopyPath(String arg0) {
		super(arg0);
	}

	public ActionCopyPath(String arg0, Icon arg1) {
		super(arg0, arg1);
	}

	public void actionPerformed(ActionEvent arg0) {
		String nodepath = node.getCompletePath("/");
		if (nodepath.startsWith("Source/")) {
			nodepath = nodepath.substring(nodepath.indexOf("/") + 1);
		}
		rulesNFunctions.getTextNFuncPanel().getFunctionPanel().getValueField().setText(nodepath);
	}
}
