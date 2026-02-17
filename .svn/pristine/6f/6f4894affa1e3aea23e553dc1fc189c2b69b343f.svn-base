/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import javax.swing.JInternalFrame;
import javax.swing.event.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;

/* Modifications: CCCV-E814 */
// CCCV-E814 - rewrite to manage applet wizard frames

/**
 * Class WizListener
 * 
 */
public class WizListener extends InternalFrameAdapter {

	private JInternalFrame wizFrame = null;
	
	public WizListener(JInternalFrame frame) {
		wizFrame = frame;
	}

	public void internalFrameOpened(InternalFrameEvent e) {
		ProductWizardApplet.getInstance().addToWizFrames(wizFrame);
	} 
	

	public void internalFrameClosed(InternalFrameEvent event) {
		ProductWizardApplet.getInstance().removeFromWizFrames(wizFrame);
	}
}
