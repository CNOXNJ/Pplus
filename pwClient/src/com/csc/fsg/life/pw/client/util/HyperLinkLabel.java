/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.JLabel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/**
 * Class HyperLinkLabel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
 
 /* Modifications:  ENH961, WMABASEIXI-3860 */

public class HyperLinkLabel extends JLabel implements MouseListener {

	private ProductWizardApplet _applet = null;

	private String _url = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor HyperLinkLabel
	 */

	public HyperLinkLabel() {
	}

	/**
	 * Constructor HyperLinkLabel
	 * 
	 * @param label
	 * @param container
	 * @param url
	 */

	public HyperLinkLabel(String label, ProductWizardApplet container,
	        String url) {

		super();
		setText("<html><font color=blue><u>" + label + "</u></font>");
		_applet = container;
		_url = url;
		addMouseListener(this);

	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
		// WMABASEIXI-3860 - call showHelpDocument
		_applet.showHelpDocument(_url);
	}

	/**
	 * Method mouseEntered
	 * 
	 * @param e
	 */

	public void mouseEntered(MouseEvent e) {
		this.setCursor(new Cursor(Cursor.HAND_CURSOR));
	}

	/**
	 * Method mouseExited
	 * 
	 * @param e
	 */

	public void mouseExited(MouseEvent e) {
		this.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
	}

	/**
	 * Method mousePressed
	 * 
	 * @param e
	 */

	public void mousePressed(MouseEvent e) {
	}

	/**
	 * Method mouseReleased
	 * 
	 * @param e
	 */

	public void mouseReleased(MouseEvent e) {
	}
}
