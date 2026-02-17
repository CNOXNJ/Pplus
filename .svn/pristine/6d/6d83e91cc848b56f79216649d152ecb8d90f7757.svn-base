package com.csc.fsg.life.xg.ui.translation;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.util.List;
import java.util.Vector;

import javax.swing.*;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.clientutils.*;

/**
 * @author mchintal
 */
public class TranslationFrame extends JInternalFrame {

	private static final long serialVersionUID = -6785879976744770619L;
	private XGApplet applet = null;
	private DefinitionPanel defnPanel = null;
	private DataPanel dataPanel = null;
	private VariationsPanel varPanel = null;

	private RoundedButton viewnewBtn = null, defDataBtn = null;
	private JTabbedPane tabbedPane = null;
	private JScrollPane scrollPane = null;
	private JTextField functionTF, descTF;
	private JComboBox functionCmb;
	public static int compHeight = 0;
	private TranslationModel model;
	private Vector<String> functions;
	private Primitive primitive = null;
	private String functionName;
	private Vector<IXgRow> tableData;
	private boolean newFn = true;
	private boolean externalSystem = false;
	private boolean modifiable = true;
	private boolean externalLinked = false;
	private boolean externalCopy = false;
	private boolean firstCopy = false;
	private boolean externalReference = false;
	private DataInterpreter dataInterpreter = null;
	private JPanel headerPanel = null, northPanel = null;
	private String systemName;
	private JRadioButton copyBtn, linkBtn;

	/**
	 * This constructor is used for new native XG translations.
	 *
	 * @param applet the applet
	 * @param functions the functions
	 *
	 * @throws Exception the exception
	 */
	public TranslationFrame(XGApplet applet, List<String> functions) throws Exception {
		super("Translation Definition", true, true);
		this.applet = applet;
		this.functions = new Vector<String>(functions);
		systemName = TranslationModel.NATIVE_SYSTEM;
		model = new TranslationModel();
		initialize();
	}

	/**
	 * This constructor is used for new external translations and maintenance of
	 * existing native and external translations. When it's maintenance mode, the
	 * native/external decision does not come from the calling module, but is
	 * determined during initialize() method.
	 *
	 * @param applet
	 * @param system
	 * @param functions
	 * @param funName
	 * @throws Exception
	 */
	public TranslationFrame(XGApplet applet, String system, List<String> functions, String funName) throws Exception {
		super("Translation Definition", true, true);
		this.applet = applet;
		this.functions = new Vector<String>(functions);
		this.functionName = funName;
		systemName = system;
		if (system.equals(TranslationModel.NATIVE_SYSTEM)) {
			newFn = false;
		} else {
			newFn = true;
			externalSystem = true;
		}
		initialize();
	}

	private void initialize() throws Exception {
		setFrameProperties();
		tableData = new Vector<IXgRow>();
		scrollPane = new JScrollPane();
		dataInterpreter = new DataInterpreter(this);

		// When function name is not null, the possibilities are:
		// new, external translation maintain, native translation maintain,
		// external translation. In the latter two cases, the determination is
		// made during the data fetch, so the systemName must be reset
		// afterwards.
		if (functionName != null) {
			dataInterpreter.getData(functionName, systemName);
			if (!model.getSystemName().equals(TranslationModel.NATIVE_SYSTEM)) {
				systemName = model.getSystemName();
				externalSystem = true;
				modifiable = model.isModifiable();
				externalLinked = model.isLinked();
			} else if (model.getExternalSystemName() != null) {
				externalReference = true;
				externalLinked = model.isLinked();
				if (externalLinked)
					modifiable = model.isModifiable();
			}
		} else {
			model.setSystemName(TranslationModel.NATIVE_SYSTEM);
		}
		createDefinitionPanel();
		scrollPane.getViewport().setView(defnPanel);
		getContentPane().add(getNorthPanel(), BorderLayout.NORTH);
		getContentPane().add(scrollPane, BorderLayout.CENTER);
		getContentPane().add(GUIBuilder.getEmptyPanel(), BorderLayout.WEST);
		getContentPane().add(GUIBuilder.getEmptyPanel(), BorderLayout.EAST);
		getContentPane().add(getButtonsPanel(), BorderLayout.SOUTH);
		prefill();

	}

	private JPanel getNorthPanel() {

		northPanel = GUIBuilder.getPnl();
		northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS));
		northPanel.add(Box.createRigidArea(new Dimension(0, 20)));
		northPanel.add(getMetaPanel());
		northPanel.add(Box.createRigidArea(new Dimension(0, 20)));
		northPanel.add(getHeaderPanel());
		northPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		return northPanel;
	}

	private JPanel getMetaPanel() {
		JPanel panel = GUIBuilder.getPnl();
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.gridwidth = 1;
		constraints.gridheight = 1;
		constraints.fill = GridBagConstraints.NONE;
		constraints.anchor = GridBagConstraints.WEST;
		constraints.weightx = 1.0;
		constraints.weighty = 1.0;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		constraints.insets = new Insets(3, 3, 3, 3);

		panel.setLayout(new GridBagLayout());

		JLabel label = new JLabel("Function Name");
		constraints.anchor = GridBagConstraints.EAST;
		constraints.gridx = 0;
		constraints.gridy = 0;
		panel.add(label, constraints);

		if (newFn) {
			functionTF = GUIBuilder.getTF(null, 25, JTextFieldFilter.ALPHA_NUMERIC + "_");

			constraints.anchor = GridBagConstraints.WEST;
			constraints.gridx = 1;
			constraints.gridy = 0;
			if (externalSystem)
				functionTF.setText(functionName);
			panel.add(functionTF, constraints);
		} else {
			JPanel comboPanel = new JPanel();
			functionCmb = new JComboBox();
			DefaultComboBoxModel model = new DefaultComboBoxModel(functions);
			functionCmb.setModel(model);
			comboPanel.add(functionCmb);

			viewnewBtn = new RoundedButton(new ChangeViewAction(this, "View", null));
			comboPanel.add(viewnewBtn);

			constraints.anchor = GridBagConstraints.WEST;
			constraints.gridx = 1;
			constraints.gridy = 0;
			panel.add(comboPanel, constraints);
		}

		label = new JLabel("Description");
		constraints.anchor = GridBagConstraints.EAST;
		constraints.gridx = 0;
		constraints.gridy = 1;
		panel.add(label, constraints);

		descTF = GUIBuilder.getTF(null, 100, JTextFieldFilter.ALPHA_NUMERIC + "-_ ");
		constraints.anchor = GridBagConstraints.WEST;
		constraints.gridx = 1;
		constraints.gridy = 1;
		panel.add(descTF, constraints);

		if (externalSystem || externalReference) {
			label = new JLabel("External System");
			constraints.anchor = GridBagConstraints.EAST;
			constraints.gridx = 0;
			constraints.gridy = 2;
			panel.add(label, constraints);

			JTextField esTF = new JTextField();
			esTF.setEnabled(false);
			esTF.setText(systemName);
			esTF.setColumns(30);
			esTF
					.setMinimumSize(new Dimension((int) esTF.getPreferredSize().getWidth(), (int) esTF.getPreferredSize()
							.getHeight()));
			constraints.anchor = GridBagConstraints.WEST;
			constraints.gridx = 1;
			constraints.gridy = 2;
			panel.add(esTF, constraints);

			label = new JLabel("External Name");
			constraints.anchor = GridBagConstraints.EAST;
			constraints.gridx = 0;
			constraints.gridy = 3;
			panel.add(label, constraints);

			JTextField esnTF = new JTextField();
			esnTF.setEnabled(false);
			esnTF.setText(functionName);
			esnTF.setColumns(30);
			esnTF.setMinimumSize(new Dimension((int) esnTF.getPreferredSize().getWidth(), 22));
			constraints.anchor = GridBagConstraints.WEST;
			constraints.gridx = 1;
			constraints.gridy = 3;
			panel.add(esnTF, constraints);

			label = new JLabel("Reference");
			constraints.anchor = GridBagConstraints.EAST;
			constraints.gridx = 0;
			constraints.gridy = 4;
			panel.add(label, constraints);

			JPanel radioPanel = new JPanel();
			ButtonGroup group = new ButtonGroup();
			linkBtn = new JRadioButton("Link");
			group.add(linkBtn);
			radioPanel.add(linkBtn);

			copyBtn = new JRadioButton("Copy");
			copyBtn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (copyBtn.isSelected()) {
						externalCopy = true;
						firstCopy = true;
					} else {
						externalCopy = false;
						firstCopy = false;
					}
				}
			});
			group.add(copyBtn);
			radioPanel.add(copyBtn);

			if (externalLinked) {
				linkBtn.setSelected(true);
			} else {
				copyBtn.setSelected(true);
				linkBtn.setEnabled(false);
				copyBtn.setEnabled(false);
			}

			constraints.anchor = GridBagConstraints.WEST;
			constraints.gridx = 1;
			constraints.gridy = 4;
			panel.add(radioPanel, constraints);
		}

		return panel;
	}

	private JPanel getHeaderPanel() {

		headerPanel = GUIBuilder.getPnl();
		headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));

		headerPanel.add(GUIBuilder.getEmptyPanel());
		headerPanel.add(Box.createRigidArea(new Dimension(50, 0)));

		JLabel label = new JLabel("Column Name");
		label.setAlignmentX(JLabel.RIGHT_ALIGNMENT);
		headerPanel.add(label);
		headerPanel.add(Box.createRigidArea(new Dimension(100, 0)));

		label = new JLabel("Type");
		headerPanel.add(label);
		headerPanel.add(Box.createRigidArea(new Dimension(80, 0)));
		label = new JLabel("Size");

		label.setAlignmentX(JLabel.RIGHT_ALIGNMENT);
		headerPanel.add(label);
		headerPanel.add(GUIBuilder.getEmptyPanel());
		headerPanel.setVisible(true);
		return headerPanel;
	}

	private void createTabbedPane() throws Exception {
		tabbedPane = new JTabbedPane();
		createDataPanel();
		tabbedPane.addTab("Data", dataPanel);

		if (!newFn) {
			addVariationsTab();
		}
	}

	public void addVariationsTab() throws Exception {
		if (varPanel == null) {
			createVariationsPanel();
		}
		tabbedPane.addTab("Variations", varPanel);
		disableFunctionFields();
	}

	private void createDefinitionPanel() throws Exception {
		defnPanel = new DefinitionPanel(this);
	}

	private void createDataPanel() throws Exception {
		dataPanel = new DataPanel(this);
	}

	private void createVariationsPanel() throws Exception {
		varPanel = new VariationsPanel(this);
	}

	private JPanel getButtonsPanel() {

		JPanel buttonsPanel = new JPanel();
		ToggleDefDataAction toggleAction = new ToggleDefDataAction(this, "Data/Variations", null);
		defDataBtn = new RoundedButton(toggleAction);
		buttonsPanel.add(defDataBtn);
		RoundedButton btn = new RoundedButton(new TranslCancelAction(this, "Cancel", null));
		buttonsPanel.add(btn);
		return buttonsPanel;
	}

	public void changeTitle(String label) {
		if (label.equals("Data/Variations")) {
			setTitle(label);
		} else {
			setTitle("Translation Definition");
		}
	}

	private void setFrameProperties() throws PropertyVetoException {

		int iframeWidth = applet.getWidth() - 350;
		int iframeHeight = applet.getHeight() - 150;

		setSize(iframeWidth, iframeHeight);
		Utils.centerComponent(this, applet);

		setSelected(true);
		setVisible(true);
		setFrameIcon(applet.getCscIcon());
	}

	public void showDataVar() throws Exception {
		fillModel();
		defnPanel.fillModel(model);
		getContentPane().remove(scrollPane);

		dataInterpreter.createTableData(model, defnPanel.getColumns());
		northPanel.remove(headerPanel);
		createTabbedPane();
		changeTitle("Data/Variations");
		if (functionCmb != null && !newFn) {
			functionCmb.setEnabled(false);
			viewnewBtn.setEnabled(false);
		}
		getContentPane().add(tabbedPane, BorderLayout.CENTER);
		getContentPane().repaint();
	}

	public void showDefinition() throws Exception {
		getContentPane().remove(tabbedPane);

		changeTitle("Back to Definition");
		scrollPane.getViewport().remove(defnPanel);
		createDefinitionPanel();
		scrollPane.getViewport().setView(defnPanel);
		getContentPane().add(scrollPane, BorderLayout.CENTER);

		if (functionCmb != null && !newFn) {
			functionCmb.setEnabled(true);
			viewnewBtn.setEnabled(true);
		} else if (functionCmb == null && !newFn) {
			// hide the existing columns
			functionTF.setEnabled(false);
			descTF.setEnabled(false);
			defnPanel.hideExistingColumns();
		}
		northPanel.add(headerPanel);
		getContentPane().repaint();
	}

	private void prefill() throws Exception {
		// if (dataInterpreter != null) {
		if (functionCmb != null) {
			functionCmb.setSelectedItem(functionName);
			functionCmb.setEditable(false);
			descTF.setText(model.getDesc());
			descTF.setEditable(false);
		}
	}

	public XGApplet getApplet() {
		return this.applet;
	}

	public DataPanel getDataPanel() {
		return dataPanel;
	}

	public JTabbedPane getTabbedPane() {
		return tabbedPane;
	}

	public DefinitionPanel getDefnPanel() {
		return defnPanel;
	}

	public VariationsPanel getVarPanel() {
		return varPanel;
	}

	public boolean isNewFn() {
		return newFn;
	}

	public String getFunctionName() throws Exception {
		if (newFn) {
			functionName = functionTF.getText();
			if (functionName == null || functionName.trim().length() <= 0) {
				throw new Exception("Please Enter the Function Name.");
			}
		}
		return functionName;
	}

	private void fillModel() throws Exception {
		// function name
		model.setFunctionName(getFunctionName());
		model.setDesc(descTF.getText());
	}

	public TranslationModel getModel() {
		return model;
	}

	public void setModel(TranslationModel model) {
		this.model = model;
	}

	public void resetAll(TranslationModel model) throws Exception {
		this.model = model;
		createDefinitionPanel();
		dataInterpreter.createTableData(model, defnPanel.getColumns());
		((TransDataModel) dataPanel.getTable().getModel()).fireTableDataChanged();
		JTable dt = dataPanel.getTable();

		if (!model.getSystemName().equals(TranslationModel.NATIVE_SYSTEM)) {
			modifiable = model.isModifiable();
			externalLinked = model.isLinked();
		} else if (model.getExternalSystemName() != null) {
			externalReference = true;
			externalLinked = model.isLinked();
			if (externalLinked)
				modifiable = model.isModifiable();
		}

		if (externalLinked && !modifiable)
			dt.setEnabled(false);
		else
			dt.setEnabled(true);
		if (externalLinked) {
			linkBtn.setSelected(true);
		} else if (externalSystem || externalReference) {
			copyBtn.setSelected(true);
			linkBtn.setEnabled(false);
			copyBtn.setEnabled(false);
		}
	}

	public Vector<IXgRow> getTableData() {
		return tableData;
	}

	public void changeFunction() throws Exception {
		functionName = functionCmb.getSelectedItem().toString();
		dataInterpreter.getData(functionName, systemName);
		scrollPane.getViewport().removeAll();
		varPanel = null;
		createDefinitionPanel();
		scrollPane.getViewport().setView(defnPanel);
	}

	public Primitive getPrimitive() {
		return primitive;
	}

	public void setPrimitive(Primitive primitive) {
		this.primitive = primitive;
	}

	public void setNewFn(boolean newFn) {
		this.newFn = newFn;
	}

	public void disableFunctionFields() {
		if (functionTF != null)
			functionTF.setEditable(false);
		descTF.setEditable(false);
	}

	public void changeButtonLabel(String lable) {
		defDataBtn.setText("Data/Variations");
	}

	public boolean isExternalSystem() {
		return externalSystem;
	}

	public boolean isExternalLinked() {
		return externalLinked;
	}

	public boolean isExternalCopy() {
		return externalCopy;
	}

	public boolean isModifiable() {
		return modifiable;
	}

	public boolean isFirstCopy() {
		return firstCopy;
	}
}
