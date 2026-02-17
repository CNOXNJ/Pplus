package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.border.*;

import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;

public class FunctionNOpPanel
	extends JPanel
	implements MouseListener, ActionListener
{
	private static final long serialVersionUID = 2421052877315796395L;
	private TextNFuncPanel textNFuncPanel;
	private JSplitPane functionsSplit;

	private JList operatorsList;
	private JList tfFunctionsList;
	private JList tlFunctionsList;

	private JPanel tfFunctionsPanel;
	private JPanel tlFunctionsPanel;

	private JTextField valueField;
	private RoundedButton goBtn;
	private String flag;
	
	public FunctionNOpPanel(TextNFuncPanel parentFrame, String flag)
	{
		this.textNFuncPanel = parentFrame;
		this.flag = flag;
	}

	public JPanel getTranslationPanel() {
	
		if( tlFunctionsPanel != null )
			return tlFunctionsPanel;
		tlFunctionsPanel = new JPanel();
		tlFunctionsPanel.setLayout(new BorderLayout());

		JScrollPane tlFunScroll = new JScrollPane();
		tlFunctionsList = new JList();
		tlFunctionsList.setModel( new XGListModel(textNFuncPanel.getOnlyTranslations()));
		tlFunctionsList.setSelectionMode(
			DefaultListSelectionModel.SINGLE_SELECTION);
		tlFunctionsList.addMouseListener(this);
		tlFunScroll.setViewportView(tlFunctionsList);
		tlFunctionsPanel.add(tlFunScroll, BorderLayout.CENTER);
		tlFunctionsList.setFont(new Font("Dialog", Font.PLAIN, 12));

		Border etched = BorderFactory.createEtchedBorder(EtchedBorder.RAISED);
		Font titleFont = new Font("verdana", Font.BOLD, 12);
		Border titled = BorderFactory.createTitledBorder(etched,"Translations",TitledBorder.CENTER,TitledBorder.DEFAULT_POSITION,titleFont,Color.black);
		
		tlFunctionsPanel.setBorder(titled);		
		return tlFunctionsPanel;
	}

	public JPanel getTransformationPanel()
	{
		if( tfFunctionsPanel != null )
			return tfFunctionsPanel;

		tfFunctionsPanel = new JPanel();
		tfFunctionsPanel.setLayout(new BorderLayout());

		JScrollPane tfFunScroll = new JScrollPane();
		tfFunctionsList = new JList();
		tfFunctionsList.setSelectionMode(
			DefaultListSelectionModel.SINGLE_SELECTION);
		tfFunctionsList.addMouseListener(this);
		tfFunctionsList.setFont(new Font("Dialog", Font.PLAIN, 12));
		tfFunctionsList.setModel( new XGListModel(textNFuncPanel.getOnlyTransformations()));
		
		tfFunScroll.setViewportView(tfFunctionsList);
		tfFunctionsPanel.add(tfFunScroll, BorderLayout.CENTER);

		Border etched = BorderFactory.createEtchedBorder(EtchedBorder.RAISED);
		Font titleFont = new Font("verdana", Font.BOLD, 12);
		Border titled = BorderFactory.createTitledBorder(etched,"Transformations",TitledBorder.CENTER,TitledBorder.DEFAULT_POSITION,titleFont,Color.black);
		
		tfFunctionsPanel.setBorder(titled);
		return tfFunctionsPanel;
	}

	public JPanel getOperatorPanel() {
		JPanel operatorsPanel = new JPanel();
		operatorsPanel.setLayout(new BorderLayout());
		JScrollPane opScroll = new JScrollPane();
		operatorsList = new JList();
		operatorsList.setSelectionMode(
			DefaultListSelectionModel.SINGLE_SELECTION);
		operatorsList.setFont(new Font("Dialog", Font.PLAIN, 14));
		operatorsList.addMouseListener(this);
		opScroll.setViewportView(operatorsList);
		operatorsPanel.add(opScroll, BorderLayout.CENTER);

		Border etched = BorderFactory.createEtchedBorder(EtchedBorder.RAISED);
		Font titleFont = new Font("verdana", Font.BOLD, 12);
		Border titled = BorderFactory.createTitledBorder(etched,"Operators",TitledBorder.CENTER,TitledBorder.DEFAULT_POSITION,titleFont,Color.black);

		operatorsPanel.setBorder(titled);
		
		int height = operatorsPanel.getPreferredSize().height;
		operatorsPanel.setPreferredSize(new Dimension(70,height));
		return operatorsPanel;
	}

	/**
	   Create value text field and paste button.
	**/
	public JPanel getValueTxtField()
	{
		JPanel valuePanel = new JPanel();
		valuePanel.setLayout(new BorderLayout());
		valuePanel.setBorder(new EtchedBorder());
		
		valuePanel.add(new JLabel(" Value "), BorderLayout.WEST);
		valueField = new JTextField("");
		valueField.addActionListener(this);
		valuePanel.add(valueField, BorderLayout.CENTER);
		
		goBtn = new RoundedButton("Paste");
		goBtn.addActionListener(this);
		valuePanel.add(goBtn, BorderLayout.EAST);
		
		return valuePanel;
	}

	public JList getOpList() {
		return operatorsList;
	}

	public JList getTranslationsList() {
		return tlFunctionsList;
	}

	public JList getTransformationsList() {
		return tfFunctionsList;
	}

	public void actionPerformed(ActionEvent ae) {
		Object src = ae.getSource();
		if (src.equals(valueField) || src.equals(goBtn)) {
			textNFuncPanel.performAction(
				valueField.getText(),
				valueField.getText(),
				"VALUE");
			valueField.setText("");
		} 
	}

	public void mouseClicked(MouseEvent me) {
		if (me.getClickCount() == 2) {
			if (me.getSource().equals(operatorsList)) {
				JList list = (JList) me.getSource();
				String selected = (String) list.getSelectedValue();
				textNFuncPanel.performAction(selected, null, "OPERATOR");
			} else {

				JList list = (JList) me.getSource();
				String label = (String) list.getSelectedValue();
				Object cls = textNFuncPanel.getFunctionClass(label);

				if (me.getSource().equals(tfFunctionsList))
					textNFuncPanel.performAction(
						label,
						cls,
						"TRANSFORMATIONFUNCTION");
				else
					textNFuncPanel.performAction(
						label,
						cls,
						"TRANSLATIONFUNCTION");
			}

		}
	}

	public void mouseEntered(MouseEvent me) {
	}

	public void mouseExited(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void disableAll() {
		operatorsList.setEnabled(false);
		operatorsList.removeMouseListener(this);

		tfFunctionsList.setEnabled(false);
		tfFunctionsList.removeMouseListener(this);

		tlFunctionsList.setEnabled(false);
		tlFunctionsList.removeMouseListener(this);

		valueField.setEnabled(false);
		goBtn.setEnabled(false);
	}

	public void enableAll() {
		operatorsList.setEnabled(true);
		operatorsList.addMouseListener(this);

		tfFunctionsList.setEnabled(true);
		tfFunctionsList.addMouseListener(this);

		tlFunctionsList.setEnabled(true);
		tlFunctionsList.addMouseListener(this);

		valueField.setEnabled(true);
		goBtn.setEnabled(true);
	}

	public void setSplitLocation() {
		functionsSplit.setDividerLocation(0.50);
	}

    public JTextField getValueField() {
        return valueField;
    }
}
