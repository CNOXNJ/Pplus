package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.*;

public class ActionPrint extends AbstractAction {

	private static final long serialVersionUID = -985282699759249282L;
	private XGApplet parentFrame;

	public ActionPrint(XGApplet parentFrame) {
		this.parentFrame = parentFrame;
	}

	public void actionPerformed(ActionEvent event) {
		PrintUtilities.printComponent(parentFrame.getDNDFrame(), true, true);
	}
}
