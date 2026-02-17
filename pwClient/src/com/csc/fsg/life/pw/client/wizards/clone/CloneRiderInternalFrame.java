/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.Dimension;
import java.awt.Toolkit;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.wizards.WizListener;

/* Modifications: CCCV-E814 */
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class CloneRiderInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneRiderInternalFrame extends javax.swing.JInternalFrame {

	private javax.swing.JScrollPane ivjMainScroll = null;

	private CloneRiderScr crs = null;

//	private Dimension appSize = null;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor CloneRiderInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 */

	public CloneRiderInternalFrame(String title, boolean resizable,
	        boolean closable, boolean maximizable, boolean iconifiable,
	        Dimension iSize) {

		super(title, resizable, closable, maximizable, iconifiable);
//		appSize = iSize;
		initialize();
	}

	/**
	 * Constructor CloneRiderInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 */

	public CloneRiderInternalFrame(String title, boolean resizable,
	        boolean closable, boolean maximizable, boolean iconifiable,
	        Dimension iSize, ProductWizardApplet papp) {

		super(title, resizable, closable, maximizable, iconifiable);
	//	appSize = iSize;
		_applet = papp;
		initialize();
	}

	/**
	 * Method getMainScroll
	 * 
	 * @return
	 */

	public javax.swing.JScrollPane getMainScroll() {

		if (ivjMainScroll == null) {
			try {
				ivjMainScroll = getCloneRiderScr().get_crsScroll();
				ivjMainScroll.setName("MainScroll");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjMainScroll;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			addInternalFrameListener(new WizListener(this));
			setName("CloneRiderInternalFrame");
			setTitle("Clone A Rider");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Clone A Rider / Benefit ");
			setContentPane(getMainScroll());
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
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			javax.swing.JFrame frame = new javax.swing.JFrame();
			CloneRiderInternalFrame aCloneRiderInternalFrame;

			aCloneRiderInternalFrame = new CloneRiderInternalFrame(
			        "Update Reserves Wizard", false, true, false, true,
			        new Dimension(750, 500));

			frame.setContentPane(aCloneRiderInternalFrame);
			frame.setSize(aCloneRiderInternalFrame.getSize());
			frame.addWindowListener(new java.awt.event.WindowAdapter() {

				public void windowClosing(java.awt.event.WindowEvent e) {
					System.exit(0);
				}
			});
			frame.setVisible(true);
			java.awt.Insets insets = frame.getInsets();

			frame.setSize(frame.getWidth() + insets.left + insets.right, frame
			        .getHeight()
			        + insets.top + insets.bottom);
			frame.setVisible(true);
		} catch (Throwable exception) {
			System.err
			        .println("Exception occurred in main() of javax.swing.JInternalFrame");
			exception.printStackTrace(System.out);
		}
	}

	/**
	 * Method getCloneRiderScr
	 * 
	 * @return
	 */

	public CloneRiderScr getCloneRiderScr() {

		if (crs == null) {
			try {
				crs = new CloneRiderScr(_applet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return crs;
	}
	
	/**
	 * Method close
	 */

	public void close() {
		setVisible(false);
	}
}
