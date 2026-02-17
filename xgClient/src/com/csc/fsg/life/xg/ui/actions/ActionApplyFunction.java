package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.NewViewRuleFrame;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;

public class ActionApplyFunction extends AbstractAction {

	private static final long serialVersionUID = -118525214772272683L;
	private XGTreeNode node;
	private DNDFrame parentFrame;
	private String commandString;
	private XGStyledDocument xsdOld;
	private boolean srcFunc;

	public ActionApplyFunction(String s, XGTreeNode node, DNDFrame parentFrame,
			XGStyledDocument xsdOld, boolean srcFunc) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
		this.commandString = s;
		// int childCount = node.getChildCount();
		this.srcFunc = srcFunc;
	}

	/**
	 * Constructor for ActionTranslation
	 */
	public ActionApplyFunction() {
		super();
	}

	/**
	 * Constructor for ActionTranslation
	 */
	public ActionApplyFunction(String arg0) {
		super(arg0);
	}

	/**
	 * Constructor for ActionTranslation
	 */
	public ActionApplyFunction(String arg0, Icon arg1) {
		super(arg0, arg1);
	}

	/**
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent arg0) {

		if (commandString.equals(ActionConstants.NEW_FUNCTION)) {
			PopUpFrames.popupFunctionsFrame(parentFrame, node, xsdOld, srcFunc);
		}

		if (commandString.equals(ActionConstants.EXISTING_FUNCTION)) {
			new NewViewRuleFrame(parentFrame, node, srcFunc, false, false);
		}

		if (commandString.equals(ActionConstants.VIEW_FUNCTION)) {
			MapperHelper helper = new MapperHelper(parentFrame);
			helper.showAppliedFunction(node, srcFunc);
		}

		// SPR #230
		if (commandString.equals(ActionConstants.REMOVE_FUNCTION)) {
			MapperHelper helper = new MapperHelper(parentFrame);
			helper.deleteAppliedFunction(node, srcFunc);
		}

		if (commandString.equals(ActionConstants.QUICK_TRANSLATE)) {
			PopUpFrames.popupQuickTransFrame(parentFrame, node, xsdOld, srcFunc);
		}

		if (commandString.equals(ActionConstants.QUICK_CONCAT)) {
			PopUpFrames.popupQuickConcatFrame(parentFrame, node, xsdOld, srcFunc);
		}

		if (commandString.equals(ActionConstants.QUICK_SUBSTRING)) {
			PopUpFrames.popupQuickSubstrFrame(parentFrame, node, xsdOld, srcFunc);
		}

		if (commandString.equals(ActionConstants.QUICK_RTJUSTIFY)) {
			PopUpFrames.popupQuickRtJustFrame(parentFrame, node, xsdOld, srcFunc);
		}

		if (commandString.equals(ActionConstants.QUICK_TRIM)) {
			PopUpFrames.popupQuickTrimFrame(parentFrame, node, xsdOld, srcFunc);
		}
	}
}
