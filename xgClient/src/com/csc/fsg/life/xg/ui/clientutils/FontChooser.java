/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.XGLookAndFeel;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeCellRenderer;

public class FontChooser extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 4469518871685470830L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	//private ButtonGroup bg = null;
	//private Color currentColor;
	private XGApplet applet;
	private FontSelection fs = null;
	private JComboBox jcb = null;

	public FontChooser() {
		super();
	}

	public FontChooser(XGApplet applet) {
		super("FontChooser");
		this.applet = applet;
		setResizable(true);

		getContentPane().add(getNorthPanel(), BorderLayout.NORTH);
		getContentPane().add(getCenterPanel(), BorderLayout.CENTER);
		getContentPane().add(getSouthPanel(), BorderLayout.SOUTH);

		//Dimension d = fs.getPreferredSize();
		setSize(450, 350);
		Utils.centerComponent(this, applet);
	}

	private JPanel getNorthPanel() {
		JPanel panel = new JPanel();

		Vector<String> v = new Vector<String>();
		v.addElement("ControlFont");
		v.addElement("SystemFont");
		v.addElement("WindowTitleFont");
		v.addElement("UserFont");
		v.addElement("SmallFont");

		jcb = new JComboBox(v);
		panel.add(jcb);
		return panel;
	}

	private JPanel getCenterPanel() {
		fs = new FontSelection();
		fs.init();
		return fs;
	}

	private JPanel getSouthPanel() {
		JPanel panel = new JPanel();

		RoundedButton apply = new RoundedButton("Apply");
		RoundedButton defaults = new RoundedButton("Set Defaults");
		RoundedButton close = new RoundedButton("Close");
		apply.addActionListener(this);
		close.addActionListener(this);
		defaults.addActionListener(this);

		panel.add(apply);
		panel.add(defaults);
		panel.add(close);
		panel.setBorder(BorderFactory.createEtchedBorder());
		return panel;
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getActionCommand().equals("Apply"))
			changeFonts();
		else if (ae.getActionCommand().equals("Close"))
			this.dispose();
		else if (ae.getActionCommand().equals("Set Defaults")) {
			XGLookAndFeel lf = new XGLookAndFeel();
			try {
				applet.setLookAndFeel(lf);
				refreshNow(lf);
			} catch (Exception e) {
				log.error("", e);
			}
			SwingUtilities.updateComponentTreeUI(applet);
		}
	}

	public void changeFonts() {
		try {
			XGLookAndFeel lf = (XGLookAndFeel) applet.getLookAndFeel();

			String selectedValue = jcb.getSelectedItem().toString();

			if (selectedValue.equals("ControlFont"))
				lf.getTheme().setControlFont(fs.getCurrentFontResource());
			else if (selectedValue.equals("SystemFont"))
				lf.getTheme().setSystemFont(fs.getCurrentFontResource());
			else if (selectedValue.equals("WindowTitleFont"))
				lf.getTheme().setWindowTitleFont(fs.getCurrentFontResource());
			else if (selectedValue.equals("UserFont"))
				lf.getTheme().setUserFont(fs.getCurrentFontResource());
			else if (selectedValue.equals("SmallFont"))
				lf.getTheme().setSmallFont(fs.getCurrentFontResource());

			refreshNow(lf);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public void refreshNow(XGLookAndFeel lf) throws Exception {
		applet.getDNDFrame().setSelected(true);
		this.invalidate();
		this.validate();

		UIManager.setLookAndFeel(lf);

		SwingUtilities.updateComponentTreeUI(applet);
		SwingUtilities.updateComponentTreeUI(applet.getDNDFrame().getSourceTree());
		applet.getDNDFrame().getSourceTree().setCellRenderer(new XGTreeCellRenderer());
		SwingUtilities.updateComponentTreeUI(applet.getDNDFrame().getTargetTree());
		applet.getDNDFrame().getTargetTree().setCellRenderer(new XGTreeCellRenderer());

	}

	public static void main(String[] args) {
		JFrame frame = new JFrame();

		FontChooser cc = new FontChooser();
		cc.setVisible(true);
		try {
			cc.setSelected(true);
		} catch (Exception e) {
		}
		JDesktopPane desktop = new JDesktopPane();
		desktop.add(cc);
		frame.getContentPane().add(desktop);
		frame.addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

		frame.setSize(400, 400);
		frame.setVisible(true);
	}
}
