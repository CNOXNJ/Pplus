package com.csc.fsg.life.xg.ui.mapper;

import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.*;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;
import com.csc.fsg.life.xg.ui.transformation.*;

public class PopUpFrames {

	private  PopUpFrames() {
		super();
	}

    public static void popupViewRoolsFrame(DNDFrame frame)
    {
		ViewAllExpressions viewFrame = new ViewAllExpressions(frame,true, false);
		frame.getParentFrame().getDesktopPane().add(viewFrame, Integer.valueOf(2));
		try {
			viewFrame.setSelected(true);
		} catch (Exception e) {
		}
	}

    public static void popupViewFunctionsFrame(DNDFrame frame)
    {
		ViewAllExpressions viewFrame = new ViewAllExpressions(frame, false, false);
		frame.getParentFrame().getDesktopPane().add(viewFrame, Integer.valueOf(2));
		try {
			viewFrame.setSelected(true);
		} catch (Exception e) {
		}
	}

    public static void popupViewTransformationsFrame(DNDFrame frame)
    {
		ViewAllExpressions viewFrame = new ViewAllExpressions(frame, false, true);
		frame.getParentFrame().getDesktopPane().add(viewFrame, Integer.valueOf(2));
		try {
			viewFrame.setSelected(true);
		} catch (Exception e) {
		}
	}

    public static void popupRoolsFrame(DNDFrame frame,XGTreeNode node,XGStyledDocument xsdOld,boolean srcRule,String ruleName)
    {
		if( checkForExistingRuleBuilder(frame) ){
			JOptionPane.showInternalMessageDialog(frame,
			"You already have a RuleBuilder Open\nPlease close it before you can open a new one");
			return;
		}
		ActionSearch.disposeSearchFrame(frame);
        //Bharathi - WebService Controller - Start.
		boolean isServiceRule = ruleName!= null && ruleName.equalsIgnoreCase(RulesPanel.SERVICE_RULE_TYPE);
		boolean isErrorRule = ruleName!= null && ruleName.equalsIgnoreCase(RulesPanel.ERROR_RULE_TYPE);

        if(!isServiceRule)
        {
			ruleName = "Rule Builder";
		}
        RulesFrame roolsFrame =     new RulesFrame(frame,node, xsdOld, srcRule, ruleName);

		roolsFrame.setIsServiceRule(isServiceRule);
		roolsFrame.setErrorRule(isErrorRule);

		frame.getParentFrame().getDesktopPane().add(roolsFrame, Integer.valueOf(2));
		try {
			roolsFrame.setSelected(true);
		} catch (Exception e) {
		}
		roolsFrame.setSplitLocations();
		roolsFrame.updateUI();
		roolsFrame.getPanel().getRuleNameField().requestFocus();
	}

	private static boolean checkForExistingRuleBuilder(DNDFrame frame) {

		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
            if( allFrames[i] instanceof RulesFrame )
				return true;
			}
		return false;
	}

	private static boolean checkForExistingFunctionBuilder(DNDFrame frame) {

		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
            if( allFrames[i] instanceof FunctionFrame )
				return true;
			}
		return false;
	}

	public static boolean checkForExistingTransformationsBuilder(DNDFrame frame) {

		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
            if( allFrames[i] instanceof NewTransformationFrame )
				return true;
			}
		return false;
	}

    public static void popupFunctionsFrame(DNDFrame frame,
        XGTreeNode node,
        XGStyledDocument xsdOld,
        boolean srcFunc) {
		if( checkForExistingFunctionBuilder(frame) ){
			JOptionPane.showInternalMessageDialog(frame,
			"You already have a FunctionBuilder Open\nPlease close it before you can open a new one");
			return;
		}
		ActionSearch.disposeSearchFrame(frame);
        FunctionFrame functionsFrame =
            new FunctionFrame(frame, node, xsdOld, srcFunc);
		frame.getParentFrame().getDesktopPane().add(
				functionsFrame,
				Integer.valueOf(2));
		try {
			functionsFrame.setSelected(true);
		} catch (Exception e) {
		}
		functionsFrame.setSplitLocations();
		functionsFrame.updateUI();
	}

    public static void popupQuickTransFrame(DNDFrame frame, XGTreeNode node, XGStyledDocument xsdOld, boolean srcFunc)
    {
		QuickTransFrame qtFrame = new QuickTransFrame(frame, node, srcFunc);
		frame.getParentFrame().getDesktopPane().add(qtFrame, Integer.valueOf(2));
		try {qtFrame.setSelected(true);} catch (Exception e) {}
	}

    public static void popupQuickConcatFrame(DNDFrame frame, XGTreeNode node, XGStyledDocument xsdOld, boolean srcFunc)
    {
		QuickConcatFrame qcFrame = new QuickConcatFrame(frame, node, srcFunc);
		frame.getParentFrame().getDesktopPane().add(qcFrame, Integer.valueOf(2));
		try {qcFrame.setSelected(true);} catch (Exception e) {}
	}

    public static void popupQuickSubstrFrame(DNDFrame frame, XGTreeNode node, XGStyledDocument xsdOld, boolean srcFunc)
    {
		QuickSubstringFrame qsFrame = new QuickSubstringFrame(frame, node, srcFunc);
		frame.getParentFrame().getDesktopPane().add(qsFrame, Integer.valueOf(2));
		try {qsFrame.setSelected(true);} catch (Exception e) {}
	}

    public static void popupQuickRtJustFrame(DNDFrame frame, XGTreeNode node, XGStyledDocument xsdOld, boolean srcFunc)
    {
		QuickRightJustifyFrame qrFrame = new QuickRightJustifyFrame(frame, node, srcFunc);
		frame.getParentFrame().getDesktopPane().add(qrFrame, Integer.valueOf(2));
		try {qrFrame.setSelected(true);} catch (Exception e) {}
	}

    public static void popupQuickTrimFrame(DNDFrame frame, XGTreeNode node, XGStyledDocument xsdOld, boolean srcFunc)
    {
		QuickTrimFrame qtFrame = new QuickTrimFrame(frame, node, srcFunc);
		frame.getParentFrame().getDesktopPane().add(qtFrame, Integer.valueOf(2));
		try {qtFrame.setSelected(true);} catch (Exception e) {}
	}
}
