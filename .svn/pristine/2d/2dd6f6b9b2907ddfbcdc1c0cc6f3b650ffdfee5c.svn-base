package com.csc.fsg.life.pw.client.tree.action;

import java.awt.Point;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;

/* Modification: ENH961 */
// ENH961 - added class

public class ActionShowTableidSubset extends AbstractAction {

	ProductWizardApplet _applet;

	
	public ActionShowTableidSubset(String text, ProductWizardApplet applet) {
		super(text);
		setEnabled(false); 
		_applet = applet;
	}
	
	public void actionPerformed(ActionEvent e) {
		EnvironmentFrame _frame = _applet.getCurrentFrame();
		_frame.toggleShowTableidSubset();
		_frame.restoreStatus();		
	}

}
