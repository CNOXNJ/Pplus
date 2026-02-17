/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.wizards.WizListener;

/* Modifications: CCCV-E814 */
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class CloneMainFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneMainFrame extends JInternalFrame {

//	private Dimension appSize = null;

	private JScrollPane ivjJScrollPane1 = null;

	private FirstScreen screen = null;

	private ProductWizardApplet _applet = null;

	private boolean _isPayoutContext = false;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor CloneMainFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 */

	public CloneMainFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, Dimension iSize,
	        ProductWizardApplet papp, boolean isPayout) {

		super(title, resizable, closable, maximizable, iconifiable);
	//	appSize = iSize;
		_applet = papp;
		_isPayoutContext = isPayout;
		addInternalFrameListener(new WizListener(this));
		initialize();
	}

	public boolean isPayout() {
		return _isPayoutContext;
	}

	private javax.swing.JScrollPane getJScrollPane1() {

		if (ivjJScrollPane1 == null) {
			try {
				ivjJScrollPane1 = getFirstScreen().get_crsScroll();
				ivjJScrollPane1.setName("JScrollPane1");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjJScrollPane1;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			setName("CloneMainFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setContentPane(getJScrollPane1());
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

			int xEF = (int) ((screen.getWidth() / 5 - 70));
			int yEF = 27;

			setBounds(xEF, yEF, (int) (screen.getWidth() / 1.4), (int) (screen
			        .getHeight() / 1.50));
			requestFocus();
			setVisible(true);
			setSelected(true);
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	/**
	 * Method getFirstScreen
	 * 
	 * @return
	 */

	public FirstScreen getFirstScreen() {

		if (screen == null) {
			screen = new FirstScreen(this, _applet);
		}
		return screen;
	}

	/**
	 * Method close
	 */

	public void close() {
		setVisible(false);
	}
}
