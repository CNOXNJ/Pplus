package com.csc.fsg.life.xg.ui;

import java.applet.*;
import java.awt.Image;
import java.io.*;
import java.net.URL;
import java.util.*;

import javax.swing.JOptionPane;

public class XGAppletContext implements AppletContext {

	private XGApplet xgApplet;

	public XGAppletContext(XGApplet xgApplet) {

		this.xgApplet = xgApplet;
	}

	public Applet getApplet(String name) {

		return null;
	}

	public Iterator<String> getStreamKeys() {

		return null;
	}

	public void setStream(String key, InputStream stream) {

	}

	public InputStream getStream(String key) {

		return null;
	}

	public AudioClip getAudioClip(URL url) {

		return null;
	}

	public Image getImage(URL url) {

		return null;
	}

	public Enumeration<Applet> getApplets() {

		return null;
	}

	public void showDocument(URL url) {

		JOptionPane.showOptionDialog(xgApplet, "Cannot show document: \n" + url, "Browser Not Available", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, null, null);
	}

	public void showDocument(URL url, String target) {

		showDocument(url);
	}

	public void showStatus(String status) {

	}
}
