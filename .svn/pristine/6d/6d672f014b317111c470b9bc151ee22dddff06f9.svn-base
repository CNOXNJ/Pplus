package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;
import java.awt.event.*;
import java.io.Serializable;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.functiontree.ParamTreePanel;
import com.csc.fsg.life.xg.ui.textcomponent.*;

public class TextNFuncPanel extends JPanel implements ActionListener {

	private static final long serialVersionUID = -2523372659071102511L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private RulesNFunctions parentFrame;
	private FunctionNOpPanel functionPanel;
	private XGTextComponent textPanel;
	private JSplitPane split;
	private String condition;
	private XGStyledDocument xsdOld;
	private Map<String, Serializable> hash;

	private JPanel funcTreePanel;
	private RoundedButton okBtn;
	// private javax.swing.JScrollPane treeScroll;
	private javax.swing.JPanel btnPanel;
	private RoundedButton cancelBtn;

	private JSplitPane split2;
	private ParamTreePanel paramPanel;

	private List<String> listOfAllFuncNames;
	private List listOfAllRulesnFuncs;

	private Vector<String> onlyTransformations;
	private Vector<String> onlyTranslations;

	public TextNFuncPanel(RulesNFunctions parentFrame, String condition, XGStyledDocument xsdOld) {
		super();
		this.parentFrame = parentFrame;
		this.condition = condition;
		this.xsdOld = xsdOld;
		initComponents();
		loadFunctionsAndOperators();

	}

	private void initComponents() {
		setLayout(new BorderLayout());

		functionPanel = new FunctionNOpPanel(this, condition);
		textPanel = new XGTextComponent(this, condition, xsdOld);
		JPanel bottomPanel = new JPanel(new BorderLayout());
		bottomPanel.add(functionPanel.getOperatorPanel(), BorderLayout.WEST);
		bottomPanel.add(textPanel, BorderLayout.CENTER);
		funcTreePanel = getFunctionTreePanel();

		JPanel funcNBtnPanel = new JPanel(new BorderLayout());
		funcNBtnPanel.add(funcTreePanel, BorderLayout.CENTER);
		funcNBtnPanel.add(getParamTreeButtonPanel(), BorderLayout.EAST);

		split = new JSplitPane();
		split.setDividerSize(5);
		split.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
		split.setTopComponent(funcNBtnPanel);
		split.setBottomComponent(bottomPanel);

		add(functionPanel.getValueTxtField(), BorderLayout.NORTH);
		add(split, java.awt.BorderLayout.CENTER);
	}

	private void loadFunctionsAndOperators() {

		listOfAllFuncNames = new ArrayList<String>();
		listOfAllRulesnFuncs = new ArrayList();
		List funcList = getFunctions(condition);

		if (funcList != null) {
			hash = new Hashtable<String, Serializable>();
			onlyTransformations = getTransformations((List) funcList.get(0));
			// functionPanel.getTransformationsList().setModel( new
			// XGListModel(onlyTransformations));

			onlyTranslations = getTranslations((Map) funcList.get(1));
			// functionPanel.getTranslationsList().setModel(new
			// XGListModel(onlyTranslations));

			if (condition.equals(RulesPanel.RULE_TYPE)) {
				functionPanel.getOpList().setModel(getAllOperators());
				// listOfAllRulesnFuncs = (List) funcList.get(2);
			} else {
				functionPanel.getOpList().setModel(getFunctionOperators());
			}
			listOfAllRulesnFuncs = (List) funcList.get(2);
		}

	}

	private List getFunctions(String cond) {
		List functionsList = null;

		List<String> toSend = new ArrayList<String>();
		toSend.add("ALLFUNCTIONS");
		toSend.add(cond);

		try {
			Object obj = HttpObjectComm.postObject(getServerURL() + "servlet/TranslationInfoServlet", toSend, false, parentFrame
					.getApplet().getWaitCursor());
			if (obj != null)
				functionsList = (List) obj;
		} catch (Exception e) {
			log.error("", e);
		}

		return functionsList;
	}

	/**
	 * Gets the Primitive object from the server for the specified translation.
	 */
	private Primitive getTranslationFunction(String func) {
		List<String> toSend = new ArrayList<String>();
		toSend.add("TRANSLATION_PRIMITIVE");
		toSend.add(func);

		try {
			Object obj = HttpObjectComm.postObject(getServerURL() + "servlet/TranslationInfoServlet", toSend, false, parentFrame
					.getApplet().getWaitCursor());
			if (obj != null)
				return (Primitive) obj;
		} catch (Exception e) {
			log.error("", e);
		}

		return null;
	}

	private String getServerURL() {
		return parentFrame.getServerURL();
	}

	public RulesNFunctions getParentFrame() {
		return parentFrame;
	}

	public XGTextComponent getTextPanel() {
		return textPanel;
	}

	public FunctionNOpPanel getFunctionPanel() {
		return functionPanel;
	}

	// requests coming from function/oerator panel AND TextcomponentPanel

	public void performAction(String s, Object obj, String valueType) {
		try {
			parentFrame.performAction(s, obj, valueType);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
			return;
		}
	}

	public void validateRule() {
		parentFrame.validateRule(false);
	}

	public void done() {
		parentFrame.done();
	}

	public void customDone(String s) {
		parentFrame.customDone(s);
	}

	public boolean customValidate(String s, boolean b) {
		return parentFrame.customValidate(s, b);
	}

	public void exit() {
		parentFrame.exit();
	}

	public ListModel getFunctionOperators() {
		DefaultListModel lm = new DefaultListModel();
		lm.add(0, "+");
		lm.add(1, "-");
		lm.add(2, "*");
		lm.add(3, "/");
		return lm;

	}

	public ListModel getAllOperators() {
		DefaultListModel lm = new DefaultListModel();
		lm.add(0, "+");
		lm.add(1, "-");
		lm.add(2, "*");
		lm.add(3, "/");
		lm.add(3, "<");
		lm.add(3, ">");
		lm.add(3, "<=");
		lm.add(3, ">=");
		lm.add(3, "=");
		lm.add(3, "<>");
		return lm;
	}

	public void setSplitLocation() {
		split.setDividerLocation(0.65);
	}

	public void disableAll() {
		functionPanel.disableAll();
		textPanel.disableAll();
	}

	public void enableAll() {
		functionPanel.enableAll();
		textPanel.enableAll();
	}

	public void changeTextComponent(XGTextComponent txtPanel, boolean withScroll) {
		textPanel = null;
		split.setBottomComponent(null);
		if (withScroll)
			split.setBottomComponent(new JScrollPane(txtPanel));
		else
			split.setBottomComponent(txtPanel);
		textPanel = txtPanel;
		updateUI();
	}

	private Vector<String> getTransformations(List list) {
		Vector<String> transformations = new Vector<String>();
		try {
			for (int i = 0; i < list.size(); i++) {
				Primitive func = (Primitive) list.get(i);

				FunctionObject c = (FunctionObject) func.getHandlerClass();

				listOfAllFuncNames.add(func.getLabel());
				String funcName = c.getName();

				int retType = c.getReturnTypeAsInt();

				if (funcName != null) {
					transformations.add(funcName);
					hash.put(funcName, c);
				}
			}
		} catch (Exception e) {
			log.error("", e);
		}

		return transformations;

	}

	private Vector<String> getTranslations(Map transMap) {
		Vector<String> translations = new Vector<String>();

		try {
			Set entries = transMap.entrySet();
			for (Iterator itt = entries.iterator(); itt.hasNext();) {
				// Get the next translation.
				Map.Entry nextTrans = (Map.Entry) itt.next();
				String transName = (String) nextTrans.getKey();
				List varList = (List) nextTrans.getValue();

				// Iterator over it's variations.
				for (Iterator vitt = varList.iterator(); vitt.hasNext();) {
					String varName = (String) vitt.next();

					listOfAllFuncNames.add(varName);
					translations.add(varName);
					hash.put(varName, transName);
				}
			}
		} catch (Exception e) {
			log.error("", e);
		}

		Collections.sort(translations);
		return translations;

	}

	/**
	 * Gets the FunctionObject for the specified transformation or translation
	 * function. If not available in the map, it is fetched from the server.
	 */
	public FunctionObject getFunctionClass(String funcName) {
		Object func = hash.get(funcName);

		// If null, bail.
		if (func == null)
			return null;

		// If we already have the function object, bail.
		if (func instanceof FunctionObject)
			return (FunctionObject) func;

		// Otherwise, Translations need to be fetched when accessed so get
		// it and save it.

		Primitive p = getTranslationFunction((String) func);
		if (p == null)
			return null;

		// Pull out correct variation from Primitive.
		List varList = p.getTranslationModel().getVariations();
		for (Iterator itt = varList.iterator(); itt.hasNext();) {
			Variation nextVarT = (Variation) itt.next();

			if (nextVarT.getHandlerClass().equals(funcName)) {
				// Found variation.
				FunctionObject fo = nextVarT.getHandlerClassObject();
				hash.put(funcName, fo);
				return fo;
			}
		}

		// If we get here variation not found? rut-roh!
		return null;
	}

	private JPanel getFunctionTreePanel() {
		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.setBackground(Color.white);

		Font titleFont = new Font("verdana", Font.BOLD, 12);
		Border etched = BorderFactory.createLineBorder(Color.black);
		centerPanel.setBorder(BorderFactory.createTitledBorder(etched, "Function Parameter Assignment ", TitledBorder.CENTER,
				TitledBorder.DEFAULT_POSITION, titleFont, Color.black));

		return centerPanel;
	}

	private JPanel getParamTreeButtonPanel() {
		JPanel buttonPanel = new JPanel(new BorderLayout());
		buttonPanel.setBorder(new EtchedBorder());

		okBtn = new RoundedButton("Ok");
		okBtn.setEnabled(false);
		okBtn.addActionListener(this);

		cancelBtn = new RoundedButton("Clear");
		cancelBtn.setEnabled(false);
		cancelBtn.addActionListener(this);

		if (!condition.equals(RulesPanel.CUSTOM_TYPE)) {
			buttonPanel.add(okBtn, BorderLayout.NORTH);
		}
		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.add(cancelBtn, BorderLayout.NORTH);
		buttonPanel.add(centerPanel, BorderLayout.CENTER);
		return buttonPanel;
	}

	public void addtoTreeScroll(ParamTreePanel panel) {
		paramPanel = panel;
		funcTreePanel.add(paramPanel, BorderLayout.CENTER);
		funcTreePanel.doLayout();
		funcTreePanel.updateUI();
		okBtn.setEnabled(true);
		cancelBtn.setEnabled(true);
	}

	public void actionPerformed(ActionEvent ae) {
		if (paramPanel == null)
			return;

		Object src = ae.getSource();
		if (src.equals(okBtn)) {
			if (paramPanel.buttonActions())
				removeTreePanel();
			else {
				JOptionPane.showMessageDialog(parentFrame, "Enter All Parameters");
				return;
			}

		} else
			removeTreePanel();

	}

	private void removeTreePanel() {
		funcTreePanel.remove(paramPanel);
		funcTreePanel.doLayout();
		funcTreePanel.updateUI();
		paramPanel = null;
		okBtn.setEnabled(false);
		cancelBtn.setEnabled(false);
		parentFrame.removeParamPanel();
	}

	public List<String> getListOfAllFuncNames() {
		return listOfAllFuncNames;
	}

	public List getListOfAllRulesnFuncs() {
		return listOfAllRulesnFuncs;
	}

	public Vector<String> getOnlyTransformations() {
		return onlyTransformations;
	}

	public Vector<String> getOnlyTranslations() {
		return onlyTranslations;
	}

}
