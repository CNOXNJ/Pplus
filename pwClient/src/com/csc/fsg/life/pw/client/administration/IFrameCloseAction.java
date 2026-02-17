package com.csc.fsg.life.pw.client.administration;

import java.awt.event.ActionEvent;

import javax.swing.*;
import javax.swing.AbstractAction;

public class IFrameCloseAction extends AbstractAction {

	private JInternalFrame inFrame;

	public IFrameCloseAction(JInternalFrame inFrame, String name, Icon icon) {
		super(name, icon);
		this.inFrame = inFrame;
	}

	public void actionPerformed(ActionEvent e) {
		inFrame.dispose();
	}

}
