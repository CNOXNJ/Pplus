package com.csc.fsg.life.xg.ui.clientutils;

import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;

/**
 * Fixes a bug with JInternalFrames receiving the focus.
 */
public class FocusFix implements Runnable {

	private JInternalFrame gFrame;

	public FocusFix(JInternalFrame _frame) {
		gFrame = _frame;
	}

	public void run() {
		JDesktopPane pane = null;

		while (true) {
			try {
				if (pane == null)
					pane = gFrame.getDesktopPane();

				if (pane != null) {
					if (pane.getPosition(gFrame) == 0)
						break;
					pane.moveToFront(gFrame);
				}
				Thread.sleep(250);
			} catch (InterruptedException e) {
				return;
			}
		}
	}
}
