package com.csc.fsg.life.pw.client.mdi;

import java.awt.event.*;

public class EnvKeyListener extends KeyAdapter {

	private EnvironmentFrame envFrame;

	public EnvKeyListener(EnvironmentFrame envFrame) {
		this.envFrame = envFrame;
	}

	public void keyPressed(KeyEvent ke) {

//		if (ke.getKeyCode() == KeyEvent.VK_CONTROL) {
//			envFrame.withControl_forceCompValidation = true;
//		}
		if (ke.getKeyCode() == KeyEvent.VK_ALT) {
			envFrame.withAlt = true;
		}
		if (ke.getKeyCode() == KeyEvent.VK_SHIFT) {
			envFrame.withShift_bypassGLV = true;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_M) {
			envFrame.with_M_bypassMinPlanValidation = true;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_R) {
			envFrame.with_R_bypassReservesGenaration = true;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_U) {
			envFrame.with_U_bypassULGuideLineLGen = true;
		}
	}

	public void keyReleased(KeyEvent ke) {

//		if (ke.getKeyCode() == KeyEvent.VK_CONTROL) {
//			envFrame.withControl_forceCompValidation = false;
//		}
		if (ke.getKeyCode() == KeyEvent.VK_ALT) {
			envFrame.withAlt = false;
		}
		if (ke.getKeyCode() == KeyEvent.VK_SHIFT) {
			envFrame.withShift_bypassGLV = false;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_M) {
			envFrame.with_M_bypassMinPlanValidation = false;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_R) {
			envFrame.with_R_bypassReservesGenaration = false;
		}
		
		if (ke.getKeyCode() == KeyEvent.VK_U) {
			envFrame.with_U_bypassULGuideLineLGen = false;
		}
	}

	public void keyTyped(KeyEvent ke) {
	}
}
