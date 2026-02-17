/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.ColorUIResource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.XGLookAndFeel;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeCellRenderer;

public class ColorChooser extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = -7382791787525515078L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private JComboBox colorSelection;
	private Color currentColor;
	private XGApplet applet;

	public ColorChooser() {
		super();
	}

	public ColorChooser(XGApplet applet) {
		super("ColorChooser");
		this.applet = applet;
		setResizable(true);

		JPanel panel = getNorthPanel();

		final JColorChooser tcc = new JColorChooser(Color.white);
		tcc.getSelectionModel().addChangeListener(new ChangeListener() {

			public void stateChanged(ChangeEvent e) {
				currentColor = tcc.getColor();
			}
		});
		tcc.setBorder(BorderFactory.createTitledBorder("Choose Text Color"));

		Container contentPane = getContentPane();
		contentPane.add(tcc, BorderLayout.CENTER);
		contentPane.add(panel, BorderLayout.NORTH);
		contentPane.add(getSouthPanel(), BorderLayout.SOUTH);
		Dimension d = tcc.getPreferredSize();
		setSize((int) d.getWidth(), (int) d.getHeight() + 175);
		Utils.centerComponent(this, applet);
	}

	private JPanel getNorthPanel() {
		JPanel panel = new JPanel();

		Vector<String> bg = new Vector<String>();
		bg.add("primary1");
		bg.add("primary2");
		bg.add("primary3");
		bg.add("secondary1");
		bg.add("secondary2");
		bg.add("secondary3");
		bg.add("User Text Color");
		bg.add("System Text Color");
		bg.add("Control Info");

		colorSelection = new JComboBox(bg);

		panel.add(colorSelection);
		return panel;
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
		return panel;
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getActionCommand().equals("Apply"))
			changeColors();
		else if (ae.getActionCommand().equals("Close"))
			this.dispose();
		else if (ae.getActionCommand().equals("Set Defaults")) {
			XGLookAndFeel lf = new XGLookAndFeel();
			try {
				applet.setLookAndFeel(lf);
				refreshNow(lf);
			} catch (Exception e) {
			}
			SwingUtilities.updateComponentTreeUI(applet);
		}
	}

	public void changeColors() {
		try {
			XGLookAndFeel lf = (XGLookAndFeel) applet.getLookAndFeel();

			String selectedValue = colorSelection.getSelectedItem().toString();
			// JOptionPane.showMessageDialog( applet,selectedValue );

			if (selectedValue.equals("primary1"))
				lf.getTheme().setPrimary1(new ColorUIResource(currentColor));
			else if (selectedValue.equals("primary2"))
				lf.getTheme().setPrimary2(new ColorUIResource(currentColor));
			else if (selectedValue.equals("primary3"))
				lf.getTheme().setPrimary3(new ColorUIResource(currentColor));
			else if (selectedValue.equals("secondary1"))
				lf.getTheme().setSecondary1(new ColorUIResource(currentColor));
			else if (selectedValue.equals("secondary2"))
				lf.getTheme().setSecondary2(new ColorUIResource(currentColor));
			else if (selectedValue.equals("secondary3"))
				lf.getTheme().setSecondary3(new ColorUIResource(currentColor));
			else if (selectedValue.equals("User Text Color"))
				lf.getTheme().setUserTextColor(new ColorUIResource(currentColor));
			else if (selectedValue.equals("System Text Color"))
				lf.getTheme().setSystemTextColor(new ColorUIResource(
						currentColor));
			else if (selectedValue.equals("Control Info"))
				lf.getTheme().setControlInfo(new ColorUIResource(currentColor));

			refreshNow(lf);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public void refreshNow(XGLookAndFeel lf) throws Exception {
		applet.getDNDFrame().setSelected(true);

		UIManager.setLookAndFeel(lf);

		SwingUtilities.updateComponentTreeUI(applet);
		SwingUtilities.updateComponentTreeUI(applet.getDNDFrame().getSourceTree());
		applet.getDNDFrame().getSourceTree().setCellRenderer(new XGTreeCellRenderer());
		SwingUtilities.updateComponentTreeUI(applet.getDNDFrame().getTargetTree());
		applet.getDNDFrame().getTargetTree().setCellRenderer(new XGTreeCellRenderer());
	}

	public static void main(String[] args) {
		JFrame frame = new JFrame();

		ColorChooser cc = new ColorChooser();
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
