package com.csc.fsg.life.xg.ui.translation;

import java.awt.BorderLayout;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.StringHelper;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.clientutils.*;

public class VariationsPanel extends JPanel implements ActionListener, ItemListener {

	private static final long serialVersionUID = -4054419362184571643L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private JTextField variationName = null;
	private JComboBox variations = null;
	private RoundedButton saveBtn, resetBtn, addnewBtn;
	private IOColumnsPanel listPanel = null;
	private TranslationFrame parent = null;
	private Hashtable<String, TLColumn> hash = null;
	private Vector<String> variationNames = null;

	private RoundedButton varGoBtn = null;
	private HashMap<String, Variation> variationMap = null;
	private Primitive pm = null;
	private JPanel varPanel = null;
	private String functionName = null;

	public VariationsPanel(TranslationFrame parent) throws Exception {
		super();
		this.parent = parent;
		functionName = parent.getFunctionName();
		initialize();
	}

	private void initialize() throws Exception {

		BorderLayout bLayout = new BorderLayout();
		setLayout(bLayout);
		add(getListPanel(), BorderLayout.CENTER);
		add(getButtonsPanel(), BorderLayout.SOUTH);

		pm = parent.getPrimitive();
		setAvailColumnList();
		setInputOutputModels();
		this.updateUI();
	}

	private JPanel getButtonsPanel() {
		JPanel panel = new JPanel();
		saveBtn = new RoundedButton("Save");
		saveBtn.addActionListener(this);
		saveBtn.setEnabled(false);
		panel.add(saveBtn);
		resetBtn = new RoundedButton("Reset");
		resetBtn.addActionListener(this);
		resetBtn.setEnabled(false);
		panel.add(resetBtn);
		return panel;
	}

	public JPanel getListPanel() throws Exception {

		if (listPanel == null)
			listPanel = new IOColumnsPanel();

		JPanel bottomPanel = new JPanel(new BorderLayout());

		createVarPanel();
		bottomPanel.add(varPanel, BorderLayout.NORTH);
		bottomPanel.add(listPanel, BorderLayout.CENTER);
		return bottomPanel;
	}

	public void createVarPanel() {
		varPanel = new JPanel(new BorderLayout());
		varPanel.add(new JLabel(" Variation  "), BorderLayout.WEST);

		if (functionName != null) {
			variations = new JComboBox();
			variations.addItemListener(this);
			varGoBtn = new RoundedButton("Go");
			varGoBtn.addActionListener(this);
			varPanel.add(variations, BorderLayout.CENTER);
			listPanel.enableButtons(false);

		} else {
			variationName = new JTextField();
			JTextFieldFilter filter = new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC + "-_");
			filter.setMaximunLength(25);
			variationName.setDocument(filter);
			varPanel.add(variationName, BorderLayout.CENTER);
			listPanel.enableButtons(true);
		}
		addnewBtn = new RoundedButton("Add New");
		addnewBtn.addActionListener(this);
		addnewBtn.setEnabled(parent.getApplet().hasUpdateAuthority());
		varPanel.add(addnewBtn, BorderLayout.EAST);
	}

	public void actionPerformed(ActionEvent ae) {
		try {
			Object src = ae.getSource();

			if (src.equals(addnewBtn)) {
				varPanel.remove(variations);
				variationName = new JTextField();
				JTextFieldFilter filter = new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC + "-_");
				filter.setMaximunLength(25);
				variationName.setDocument(filter);
				varPanel.add(variationName, BorderLayout.CENTER);
				varPanel.updateUI();
				listPanel.clearInputList();
				listPanel.clearOutputList();
				listPanel.enableButtons(true);
				addnewBtn.setEnabled(false);
				saveBtn.setEnabled(true);
				resetBtn.setEnabled(true);
				return;

			} else if (src.equals(saveBtn)) {
				if (variationName.getText().trim().equals("")) {
					JOptionPane.showMessageDialog(this, "Enter Variation Name!");
					return;
				}
				String name = formatVariationName(functionName) + "_" + variationName.getText();

				if (variationNames.contains(name.toUpperCase())) {
					JOptionPane.showMessageDialog(this, "TranslationName already exists! Enter new name");
					return;
				}

				List<String> inputList = listPanel.getInputList();
				List<String> outputList = listPanel.getOutputList();

				if (inputList.isEmpty() || outputList.isEmpty()) {
					JOptionPane.showMessageDialog(this, "EnterInput/Output Columns");
					return;
				}

				String response = prepareClass(name);
				JOptionPane.showMessageDialog(this, response);
				if (response.trim().equals("SUCCESS")) {
					// add the variation to the variations list
					// probably primitive should be set to the frame
					// parent.showDefinition();
					// parent.changeButtonLabel("Data/Variations");
					parent.dispose();
				}
				addnewBtn.setEnabled(true);
				saveBtn.setEnabled(false);
				resetBtn.setEnabled(false);
			} else if (src.equals(resetBtn)) {
				reset();
				return;
			}

		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(parent, e.getMessage());
		}
	}

	private void reset() {

		varPanel.remove(variationName);
		varPanel.add(variations, BorderLayout.CENTER);
		listPanel.clearInputList();
		listPanel.clearOutputList();
		listPanel.enableButtons(true);
		addnewBtn.setEnabled(true);
		saveBtn.setEnabled(false);
		resetBtn.setEnabled(false);

		if (variations.getModel().getSize() > 0) {
			variations.setSelectedIndex(0);
			setInputOutputModels();
		}
		varPanel.updateUI();
	}

	private String prepareClass(String actualName) throws Exception {
		StringBuffer bodyBuffer = new StringBuffer();
		List<String> inputList = listPanel.getInputList();
		List<String> outputList = listPanel.getOutputList();

		bodyBuffer.append("public static Object process(ArrayList paramList) throws Exception{\n\n");
		bodyBuffer.append("String functionName = \"" + functionName + "\";\n");
		bodyBuffer.append("ArrayList inputColumns = new ArrayList();\n");
		bodyBuffer.append("String outputColumn = \""
		// + hash.get((String) outputList.get(0))
				+ hash.get(outputList.get(0)).getColumnName() + "\";\n");
		for (int i = 0; i < inputList.size(); i++)
			bodyBuffer.append("inputColumns.add(\""
			// + hash.get((String) inputList.get(i))
					+ hash.get(inputList.get(i)).getColumnName() + "\");\n");
		bodyBuffer.append("return TranslationHelper.getTranslatedValue(functionName,inputColumns,outputColumn,paramList);\n");
		bodyBuffer.append("}\n");

		bodyBuffer.append("\npublic  String getName() {\n\n");
		bodyBuffer.append("return \"" + actualName + "\";\n }\n\n");

		bodyBuffer.append("\npublic  int getParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  int getMaxParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  int getMinParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  String getReturnType() {\n\n");
		bodyBuffer.append("return Datatypes.getLabel(getReturnTypeAsInt());\n }\n\n");

		bodyBuffer.append("\npublic  int getReturnTypeAsInt() {\n\n");
		bodyBuffer.append("return Datatypes.STRING;\n }\n\n");

		bodyBuffer.append("\npublic  int[] getParamTypesAsInt() {\n\n");
		bodyBuffer.append("int count = getParameterCount();\n");
		bodyBuffer.append("int[] types = new int[count];\n");
		bodyBuffer.append("for (int i=0;i<count;i++)\n");
		bodyBuffer.append("types[i]= Datatypes.STRING;\n");
		bodyBuffer.append("return types;\n }");

		bodyBuffer.append("\npublic  String[] getParameterTypes() {\n\n");
		bodyBuffer.append("int[] paramTypes = getParamTypesAsInt();\n");
		bodyBuffer.append("int count = getParameterCount();\n");
		bodyBuffer.append("String[] types = new String[count];\n");
		bodyBuffer.append("for (int i=0;i<count;i++)\n");
		bodyBuffer.append("types[i] = Datatypes.getLabel(paramTypes[i]);\n");
		bodyBuffer.append("return types;\n}");

		bodyBuffer.append("\npublic  String[] getParameterNames() {\n\n");
		bodyBuffer.append("ArrayList iList = new ArrayList();\n");

		List<String> tempList = listPanel.getInputList();

		for (int i = 0; i < tempList.size(); i++) {
			String disName = tempList.get(i).toLowerCase();
			bodyBuffer.append("iList.add(\"" + disName + "\");\n");
		}
		bodyBuffer.append("int count = iList.size();\n");
		bodyBuffer.append("String[] names = new String[count];\n");
		bodyBuffer.append("for (int j=0;j<count;j++)\n");
		bodyBuffer.append("names[j] = (String)iList.get(j);\n");
		bodyBuffer.append("return names;\n }\n\n");

		bodyBuffer.append("\npublic  int getFunctionType() {\n\n");
		bodyBuffer.append("return TRANSLATE;\n }\n\n");

		// System.out.println(bodyBuffer.toString());

		preparePrimitive(outputList, tempList, actualName);

		String valid = sendToServer(pm, bodyBuffer, actualName);

		return valid;
	}

	/**
	 * this method updates the contents of the original primitive to hold the
	 * new variation
	 * 
	 * @param ArrayList
	 *            outputList
	 * @param ArrayList
	 *            tempList
	 * @param String
	 *            name
	 */
	private void preparePrimitive(List<String> outputList, List<String> tempList, String name) {

		pm.setIsComplex(false);
		// this flag indicates that this primitive is a user defined function

		Variation variation = new Variation(pm.getTranslationModel().getColumnMetaData());
		variation.setHandlerClass(name);

		TLColumn tempColumn = null;
		for (int i = 0; i < tempList.size(); i++) {
			String disName = tempList.get(i);
			tempColumn = hash.get(disName);
			variation.addInputColumn(tempColumn.getColumnName());
		}
		tempColumn = hash.get(outputList.get(0));
		variation.setOutputColumn(tempColumn.getColumnName());

		TranslationModel tm = parent.getModel();
		tm.addVariation(variation);

		pm.setTranslationModel(tm);
	}

	private String sendToServer(Primitive pm, StringBuffer classInfo, String varName) throws Exception {

		List list = new ArrayList();
		list.add("DYNAMICCLASS");
		list.add(varName);
		list.add(classInfo.toString());
		list.add(pm);
		String valid = (String) HttpObjectComm.postObject(parent.getApplet().getServerURL() + "servlet/TranslationBaseServlet",
				list, false, parent.getApplet().getWaitCursor());
		return valid;
	}

	private void setAvailColumnList() {
		DefaultListModel lm = new DefaultListModel();
		hash = new Hashtable<String, TLColumn>();
		variationMap = new HashMap<String, Variation>();

		ColumnMetaData colMetaData = pm.getTranslationModel().getColumnMetaData();
		List<TLColumn> columns = colMetaData.getColumns();
		for (int j = 0; j < columns.size(); j++) {
			TLColumn colInfo = columns.get(j);
			lm.add(j, colInfo.getDisplayName());
			// hash.put(colInfo.getDisplayName(), colInfo.getColumnName());
			hash.put(colInfo.getDisplayName(), colInfo);
		}
		listPanel.setAvailColumnList(lm);

		variationNames = new Vector<String>();
		List<Variation> variationList = pm.getTranslationModel().getVariations();
		for (int i = 0; i < variationList.size(); i++) {
			Variation tName = variationList.get(i);
			variationNames.addElement(tName.getHandlerClass());
			variationMap.put(tName.getHandlerClass(), tName);
		}
		DefaultComboBoxModel model = new DefaultComboBoxModel(variationNames);
		variations.setModel(model);
	}

	private String formatVariationName(String s) {
		s = StringHelper.replaceAll(s, "-", "");
		s = StringHelper.replaceAll(s, " ", "");
		s = s.substring(0, 1).toUpperCase() + s.substring(1);
		return s;
	}

	public void itemStateChanged(ItemEvent ie) {
		//JComboBox box = (JComboBox) ie.getSource();
		if (ie.getStateChange() == ItemEvent.SELECTED)
			setInputOutputModels();
	}

	private void setInputOutputModels() {
		Object selItem = variations.getSelectedItem();

		if (selItem != null && selItem.toString().trim().length() > 0) {
			String selValue = selItem.toString().trim();

			Variation tName = variationMap.get(selValue);
			List<String> list = tName.getInputColumns();
			List<String> inputList = new ArrayList<String>();
			String output = tName.getColumnDisplayName(tName.getOutputColumn());

			for (int i = 0; i < list.size(); i++) {
				String cName = list.get(i);
				inputList.add(tName.getColumnDisplayName(cName));
			}

			DefaultListModel inputModel = new DefaultListModel();
			for (int k = 0; k < inputList.size(); k++)
				inputModel.add(k, inputList.get(k));
			listPanel.setInputList(inputModel);
			DefaultListModel outputModel = new DefaultListModel();
			outputModel.add(0, output);
			listPanel.setOutputList(outputModel);
		}
	}
}
