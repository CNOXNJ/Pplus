/*
 * Modifications: Technical Enhancement #T0106
 */
 
package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.plaf.FontUIResource;

public class FontSelection extends JPanel implements ListSelectionListener {

	private static final long serialVersionUID = -7709228318336452112L;
	private JLabel fontLabel;
	private JLabel sizeLabel;
	private JLabel styleLabel;
	private JScrollPane fontScroll;
	private JScrollPane sizeScroll;
	private JScrollPane styleScroll;
	private FontPanel fontC;
	private JList fonts;
	private JList sizes;
	private JList styles;
	private int index = 0;
	private String fontchoice = "fontchoice";
	private int stChoice = 0;
	String siChoice = "10";

	public void init() {

		setLayout(new BorderLayout());

		JPanel topPanel = new JPanel();
		JPanel fontPanel = new JPanel();
		fontScroll = new JScrollPane(fontPanel,
				JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		JPanel sizePanel = new JPanel();
		sizeScroll = new JScrollPane(sizePanel);
		JPanel stylePanel = new JPanel();
		styleScroll = new JScrollPane(stylePanel);
		JPanel sizeAndStylePanel = new JPanel();

		topPanel.setLayout(new BorderLayout());
		fontPanel.setLayout(new BorderLayout());
		fontPanel.setBorder(BorderFactory.createEtchedBorder());
		sizePanel.setLayout(new BorderLayout());
		sizePanel.setBorder(BorderFactory.createEtchedBorder());
		stylePanel.setLayout(new BorderLayout());
		stylePanel.setBorder(BorderFactory.createEtchedBorder());

		sizeAndStylePanel.setLayout(new BorderLayout());

		topPanel.add(BorderLayout.WEST, fontScroll);
		sizeAndStylePanel.add(BorderLayout.WEST, sizeScroll);
		sizeAndStylePanel.add(BorderLayout.CENTER, styleScroll);
		topPanel.add(BorderLayout.CENTER, sizeAndStylePanel);

		add(topPanel, BorderLayout.CENTER);

		fontLabel = new JLabel();
		fontLabel.setText("Fonts");
		Font newFont = getFont().deriveFont(1);
		fontLabel.setFont(newFont);
		fontLabel.setHorizontalAlignment(JLabel.CENTER);
		fontPanel.add(fontLabel, BorderLayout.NORTH);

		sizeLabel = new JLabel();
		sizeLabel.setText("Sizes");
		sizeLabel.setFont(newFont);
		sizeLabel.setHorizontalAlignment(JLabel.CENTER);
		sizePanel.add(sizeLabel, BorderLayout.NORTH);

		styleLabel = new JLabel();
		styleLabel.setText("Styles");
		styleLabel.setFont(newFont);
		styleLabel.setHorizontalAlignment(JLabel.CENTER);
		stylePanel.add(styleLabel, BorderLayout.NORTH);

		GraphicsEnvironment gEnv = GraphicsEnvironment.getLocalGraphicsEnvironment();
		String[] envfonts = gEnv.getAvailableFontFamilyNames();
		Vector<String> vector = new Vector<String>();
		for (int i = 1; i < envfonts.length; i++) {
			vector.addElement(envfonts[i]);
		}
		fonts = new JList(vector);
		fonts.setVisibleRowCount(3);
		fonts.addListSelectionListener(this);
		fontchoice = envfonts[0];
		fontPanel.add(fonts, BorderLayout.CENTER);

		sizes = new JList(new Object[] { "8", "10", "12", "14", "16", "18" });
		sizes.setVisibleRowCount(9);
		sizes.addListSelectionListener(this);
		sizePanel.add(sizes, BorderLayout.CENTER);

		styles = new JList(new Object[] { "PLAIN", "BOLD", "ITALIC",
				"BOLD & ITALIC" });
		styles.setVisibleRowCount(9);
		styles.addListSelectionListener(this);
		stylePanel.add(styles, BorderLayout.CENTER);

		fontC = new FontPanel();
		add(fontC, BorderLayout.SOUTH);
	}

	/*
	 * Detects a state change in any of the Lists. Resets the variable
	 * corresponding to the selected item in a particular List. Invokes
	 * changeFont with the currently selected fontname, style and size
	 * attributes.
	 */
	public void valueChanged(ListSelectionEvent e) {

		if (e.getValueIsAdjusting()) {
			return;
		}

		Object list = e.getSource();

		if (list == fonts) {
			fontchoice = (String) fonts.getSelectedValue();
		} else if (list == styles) {
			index = styles.getSelectedIndex();
			stChoice = index;
		} else {
			siChoice = (String) sizes.getSelectedValue();
		}
		fontC.changeFont(fontchoice, stChoice, siChoice);
	}

	public static void main(String s[]) {
		JFrame f = new JFrame("FontSelection");
		f.addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		FontSelection fontSelection = new FontSelection();
		f.getContentPane().add(fontSelection, BorderLayout.CENTER);
		fontSelection.init();
		f.setSize(new Dimension(350, 250));
		f.setVisible(true);
	}

	public FontUIResource getCurrentFontResource() {
		return fontC.getCurrentFontResource();
	}

}

class FontPanel extends JPanel {

	private static final long serialVersionUID = 2054316574515517366L;
	private FontUIResource currentFontResource = null;
	private JLabel displayLabel;

	public FontPanel() {
		displayLabel = new JLabel("Pick a font, size, and style to change me");
		add(displayLabel);
	}

	// Resets thisFont to the currently selected fontname, size and style
	// attributes.
	public void changeFont(String f, int st, String si) {
		Integer newSize = new Integer(si);
		int size = newSize.intValue();
		Font font = new Font(f, st, size);
		currentFontResource = new FontUIResource(f, st, size);

		displayLabel.setText("");
		displayLabel.setFont(font);
		displayLabel.setText("Pick a font, size, and style to change me");
	}

	public FontUIResource getCurrentFontResource() {
		return currentFontResource;
	}
}