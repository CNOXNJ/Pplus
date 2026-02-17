package com.csc.fsg.life.pw.client.util;

import java.awt.Component;
import java.awt.Container;
import java.awt.FocusTraversalPolicy;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.ComboBoxEditor;
import javax.swing.ComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.JTextComponent;
import javax.swing.text.PlainDocument;

import com.csc.fsg.life.pw.client.table.CscAutoCompleteEditor;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.VerticalTable;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: WMABASEIXI-2578 */

/*
 * This work is hereby released into the Public Domain. To view a copy of the
 * public domain dedication, visit
 * http://creativecommons.org/licenses/publicdomain/
 */
public class AutoCompletion extends PlainDocument {
	JComboBox comboBox;

	ComboBoxModel model;

	JTextComponent editor;

	// flag to indicate if setSelectedItem has been called
	// subsequent calls to remove/insertString should be ignored
	boolean selecting = false;

	boolean hidePopupOnFocusLoss;

	boolean hitBackspace = false;

	boolean hitBackspaceOnSelection;

	KeyListener editorKeyListener;

	FocusListener editorFocusListener;

	// MouseListener editorMouseListener;

	public AutoCompletion(final JComboBox comboBox) {
		this.comboBox = comboBox;
		model = comboBox.getModel();
		// Bug 5100422 on Java 1.5: Editable JComboBox won't hide popup when
		// tabbing out
		//hidePopupOnFocusLoss = System.getProperty("java.version").startsWith("1.5");
		hidePopupOnFocusLoss = true;

		addComboListeners();
		addAdapters();

		// Highlight whole text when gaining focus

		configureEditor(comboBox.getEditor());
		// Handle initially selected object
		NVPair selected = (NVPair) comboBox.getSelectedItem();
		if (selected != null) {
			String selectedValue = selected.getName().trim();
			setText(selectedValue);
		}
		highlightCompletedText(0);
	}

	public static void enable(JComboBox comboBox) {
		// has to be editable
		comboBox.setEditable(true);
		// change the editor's document
		new AutoCompletion(comboBox);
	}

	private void addAdapters() {
		editorKeyListener = new KeyAdapter() {
			public void keyPressed(KeyEvent e) {				
				// WMABASEIXI-2578 - fix down/up arrow bug
				if ( comboBox.isDisplayable() && !comboBox.isPopupVisible() )
					comboBox.setPopupVisible(true);
				hitBackspace = false;
				switch (e.getKeyCode()) {
					// determine if the pressed key is backspace (needed by the
					// remove method)
					case KeyEvent.VK_BACK_SPACE:
						hitBackspace = true;
						hitBackspaceOnSelection = editor.getSelectionStart() != editor
								.getSelectionEnd();
						break;
					// ignore delete key
					case KeyEvent.VK_DELETE:
						e.consume();
						comboBox.getToolkit().beep();
						break;
					// WMABASEIXI-2578 - remove special TAB and ENTER handling
					/*
					// workaround for JDK1.4 bug #4684090 SPR-PH1-531
					case KeyEvent.VK_TAB:
					case KeyEvent.VK_ENTER:
						e.consume();
						NVPair selected = (NVPair) comboBox.getSelectedItem();
						String selected1 = selected.getValue();
						if (selected1 != null)
							setSelectedItem(selected);
						comboBox.setPopupVisible(false);
						Container rootAncestor1 = comboBox
								.getFocusCycleRootAncestor();
						if (rootAncestor1 != null) {
							FocusTraversalPolicy policy = rootAncestor1
									.getFocusTraversalPolicy();
							Component toFocus2 = policy.getComponentAfter(
									rootAncestor1, comboBox);

							if (toFocus2 instanceof VerticalTable) {
								VerticalTable t = (VerticalTable) toFocus2;
								t.removeEditor(comboBox, selected);
							}
							if (toFocus2 instanceof CscTable) {
								CscTable t = (CscTable) toFocus2;
								t.removeEditor(comboBox, selected);
							}
							comboBox.transferFocus();

						}
						break;
					*/
				}
			}
		};

		editorFocusListener = new FocusAdapter() {
			public void focusGained(FocusEvent e) {
				highlightCompletedText(0);
			}

			public void focusLost(FocusEvent e) {
				// Workaround for Bug 5100422 - Hide Popup on focus loss
				if (hidePopupOnFocusLoss)
					comboBox.setPopupVisible(false);
			}
		};

	}

	private void addComboListeners() {
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!selecting)
					highlightCompletedText(0);
			}
		});
		comboBox.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent e) {
				if (e.getPropertyName().equals("editor"))
					configureEditor((ComboBoxEditor) e.getNewValue());
				if (e.getPropertyName().equals("model"))
					model = (ComboBoxModel) e.getNewValue();
			}
		});

	}

	void configureEditor(ComboBoxEditor newEditor) {
		if (editor != null) {
			editor.removeKeyListener(editorKeyListener);
			editor.removeFocusListener(editorFocusListener);
		}

		if (newEditor != null) {
			editor = (JTextComponent) newEditor.getEditorComponent();
			editor.addKeyListener(editorKeyListener);
			editor.addFocusListener(editorFocusListener);
			editor.setDocument(this);
		}
	}

	public void remove(int offs, int len) throws BadLocationException {
		// return immediately when selecting an item
		if (selecting)
			return;
		if (hitBackspace) {
			// user hit backspace => move the selection backwards
			// old item keeps being selected
			if (offs > 0) {
				if (hitBackspaceOnSelection)
					offs--;
			} else {
				// User hit backspace with the cursor positioned on the start =>
				// beep
				comboBox.getToolkit().beep(); // when available use:
				// UIManager.getLookAndFeel().provideErrorFeedback(comboBox);
			}
			highlightCompletedText(offs);
		} else {
			super.remove(offs, len);
		}
	}

	public void insertString(int offs, String str, AttributeSet a)
			throws BadLocationException {

		// return immediately when selecting an item
		if (selecting)
			return;
		// insert the string into the document
		super.insertString(offs, str, a);
		// lookup and select a matching item
		Object item = lookupItem(getText(0, getLength()));
		if (item != null) {
			setSelectedItem(item);
		} else {
			// keep old item selected if there is no match
			item = comboBox.getSelectedItem();
			// imitate no insert (later on offs will be incremented by
			// str.length(): selection won't move forward)
			offs = offs - str.length();
			// provide feedback to the user that his input has been received but
			// can not be accepted
			comboBox.getToolkit().beep(); // when available use:
			// UIManager.getLookAndFeel().provideErrorFeedback(comboBox);
		}
		setText(((NVPair) item).getName());
		// select the completed part
		// if (comboBox.isDisplayable()) comboBox.setPopupVisible(true);
		highlightCompletedText(offs + str.length());
	}

	private void setText(String text) {
		try {
			// remove all text and insert the completed string
			super.remove(0, getLength());
			super.insertString(0, text, null);
		} catch (BadLocationException e) {
			throw new RuntimeException(e.toString());
		}
	}

	private void highlightCompletedText(int start) {
		editor.setCaretPosition(getLength());
		editor.moveCaretPosition(start);
	}

	private void setSelectedItem(Object item) {
		selecting = true;
		model.setSelectedItem(item);
		selecting = false;
	}

	private Object lookupItem(String pattern) {
		NVPair selectedItem = null;
		String selectedItemAsString;
		if ((model.getSelectedItem()) instanceof NVPair) {
			selectedItem = (NVPair) model.getSelectedItem();
		} else {
			selectedItemAsString = (String) comboBox.getSelectedItem();
			if (selectedItemAsString.indexOf("-") != 0) {
				String sValue = selectedItemAsString.substring(0,
						selectedItemAsString.indexOf("-"));
				selectedItem = new NVPair(selectedItemAsString, sValue, true);
			} else {
				selectedItem = new NVPair(selectedItemAsString,
						selectedItemAsString, true);
			}
			comboBox.setSelectedItem(selectedItem);
		}
		String selectedName = selectedItem.getName().toString();
		String selectedValue = selectedItem.getValue().toString();
		// only search for a different item if the currently selected does not
		// match
		if (selectedValue != null
				&& startsWithIgnoreCase(selectedName, pattern)) {
			// return NVPAIR in case match is found
			return selectedItem;
		}
		// Value selected is the first or the default entry
		if (selectedValue != null && selectedName.trim().equals("")) {
			return selectedItem;
		} else {
			// iterate over all items
			for (int i = 0, n = model.getSize(); i < n; i++) {
				NVPair currentItem = (NVPair) model.getElementAt(i);
				String currentValue = currentItem.getValue();
				// current item starts with the pattern?
				if (currentValue != null
						&& startsWithIgnoreCase(currentValue, pattern)) {
					return currentItem;
				}
			}
		}
		// no item starts with the pattern => return null
		return null;
	}

	// checks if str1 starts with str2 - ignores case
	private boolean startsWithIgnoreCase(String str1, String str2) {
		return str1.toUpperCase().startsWith(str2.toUpperCase());
	}

	private static void createAndShowGUI() {
		/*
		 * // the combo box (add/modify items if you like to) final JComboBox
		 * comboBox = new JComboBox(new Object[] {"Ester", "Jordi", "Jordina",
		 * "Jorge", "Sergi"}); enable(comboBox); // create and show a window
		 * containing the combo box final JFrame frame = new JFrame();
		 * frame.setDefaultCloseOperation(3);
		 * frame.getContentPane().add(comboBox); frame.pack();
		 * frame.setVisible(true);
		 */

		final JFrame frame = new JFrame();
		Object[][] rowData = new String[][] { { "98-43", "AraAra! SL" },
				{ "81-31", "Aragones Transports SA" }, { "12-72", "Rocca SL" },
				{ "99-10", "Rodriguez e Hijos SA" },
				{ "00-65", "Rimbau Motors SL" } };
		JTable table = new JTable(rowData,
				new String[] { "Part No", "Provider" });

		JComboBox companyComboBox = new JComboBox(new Object[] { "AraAra! SL",
				"Aragones Transports SA", "Rocca SL", "Rodriguez e Hijos SA",
				"Rimbau Motors SL" });
		companyComboBox.setEditable(true);
		enable(companyComboBox);

		// setup the ComboBoxCellEditor, DefaultCellEditor won't work!
		table.getColumnModel().getColumn(1).setCellEditor(
				new CscAutoCompleteEditor(companyComboBox));

		// table.setPreferredScrollableViewportSize(new Dimension(400, 100));
		JScrollPane scrollPane = new JScrollPane(table);

		frame.getContentPane().setLayout(new java.awt.FlowLayout());
		frame.getContentPane().add(scrollPane);
		frame.getContentPane().add(new JTextField("HALLO."));
		frame.pack();
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createAndShowGUI();
			}
		});
	}
}
