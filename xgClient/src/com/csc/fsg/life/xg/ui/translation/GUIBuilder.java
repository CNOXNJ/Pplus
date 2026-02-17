package com.csc.fsg.life.xg.ui.translation;

import java.awt.Dimension;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;

public final class GUIBuilder {

	public static JPanel getPnl() {
		JPanel panel = new JPanel();
		panel.setAlignmentX(JPanel.CENTER_ALIGNMENT);
		return panel;
	}

	public static JLabel getLbl(String text) {
		JLabel label = new JLabel(text);
		label.setAlignmentX(JLabel.RIGHT_ALIGNMENT);
		return label;
	}

	public static JTextField getTF(
		String text,
		int size,
		String allowedChars) {
		if (size == 100)
			size = 50;
		JTextField tf = new JTextField(size);
		tf.setAlignmentX(JTextField.LEFT_ALIGNMENT);
		JTextFieldFilter doc = new JTextFieldFilter(allowedChars);
		doc.setMaximunLength(size);
		tf.setDocument(doc);
		Dimension dim = null;
		if (TranslationFrame.compHeight != 0) {
			dim =
				new Dimension(
					(int) tf.getPreferredSize().getWidth(),
					TranslationFrame.compHeight);
		} else {
			dim = new Dimension((int) tf.getPreferredSize().getWidth(), 22);
		}
		tf.setSize(dim);
		tf.setMinimumSize(dim);
		tf.setMaximumSize(dim);
		tf.setPreferredSize(dim);
		if (text != null)
			tf.setText(text);
		return tf;
	}

	public static JPanel getEmptyPanel() {
		JPanel emptyPanel = GUIBuilder.getPnl();
		emptyPanel.setLayout(new BoxLayout(emptyPanel, BoxLayout.X_AXIS));
		emptyPanel.add(Box.createRigidArea(new Dimension(40, 0)));
		return emptyPanel;
	}

}
