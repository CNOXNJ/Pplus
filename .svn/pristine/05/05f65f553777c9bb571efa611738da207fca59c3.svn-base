package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import javax.swing.*;
import javax.swing.table.TableColumnModel;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.table.CscColumn;
import com.csc.fsg.life.pw.client.table.CscDate;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.NVPair;
import com.toedter.calendar.JDateChooser;

/* Modifications: ENH961 */
// ENH961 - added class to use ModalInternalFrame 

public class PlanKeyFrame implements ActionListener {
	private JButton finishBtn, cancelBtn;
	private JLabel companyCode = null;
	private JLabel productPrefix = null;
	private JLabel productSuffix = null;
	private JLabel planType = null;
	private JTextField planCode = null;
	private JTextField lineofBusiness = null;
	private JTextField effectiveDate = null;
	private JList issueState = null;
	JScrollPane listScroll = null;
	private JCheckBox subsetCheckBox = null;
	
	private CscTreeNode node = null;
	private EnvironmentFrame envFrame = null;
	private ModalInternalFrame modalFrame = null;
	
	public PlanKeyFrame(CscTreeNode node,EnvironmentFrame envFrame) {
		this.node = node;
		this.envFrame = envFrame;
		modalFrame = new ModalInternalFrame("Enter New Plan Key", 
				envFrame.getApplet().getRootPane(),
				envFrame.getApplet().getDesktopPane(), getMainPanel(),
				planCode, finishBtn);
	}
	
	public void setVisible(boolean visible) {
		modalFrame.setVisible(visible);
	}
	
	private void cancel() {
		close();
		node.setUserObject("CANCELLED");
	}
	
	/**
	 * Close this dialog.
	 */
	void close() {
		setVisible(false);
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource().equals(cancelBtn)) {
			cancel();
		} else { 
			if ( setkey() ) {
				if (subsetCheckBox.isSelected())
					node.setUserObject("NEW");
				else
					node.setUserObject("OLD");
				close();
			}
		}
	}

	private boolean setkey() {
		String tmp = planCode.getText();
		if ( tmp.trim().length() < 1 ) {
			displayError("Please enter a Plan Code.");
			return false;
		}		
		node.setPlanCode(tmp);
		
		NVPair selectedPair = (NVPair) issueState.getSelectedValue();
		if ( selectedPair == null ) {
			displayError("Please select an Issue State.");
			return false;
		}
		node.setIssueState(selectedPair.getValue().trim());
		
		tmp = lineofBusiness.getText();
		if ( tmp.trim().length() < 1 ) {
			displayError("Please enter a Line of Business.");
			return false;
		}		
		node.setLineOfBusiness(tmp);

		tmp = effectiveDate.getText();
		if ( tmp.length() < 1 ) {
			displayError("Please enter an Effective Date.");
			return false;
		}
		if ( tmp.length() > 10 ) {
			displayError("Effective Date too long.");
			return false;
		}

		try {
			CscDate date = new CscDate(tmp);	// throws exception if invalid
			date.setUseYYYY_MM_DD(SpecialHandling.getInstance().useYYYY_MM_DD(true,"T000X", "EFFECTIVE_DATE"));
			node.setEffectiveDate(date.toDBString(false));
		} catch ( Exception e ) {
			displayError("Invalid Effective Date.");
			return false;
		}
		
		try {
			// V1 SPR 100 - replace plan key info in entire sub branch
			Enumeration eNum = node.preorderEnumeration();			
			while (eNum.hasMoreElements()) {
				CscTreeNode traversedNode = (CscTreeNode) eNum.nextElement();
				//traversedNode.replacePlanKeyInfo(node);
				traversedNode.setPlanKey(new PlanTO(node.getPlanRow()));
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
		return true;
	}
	
	private JPanel getMainPanel(){
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(node.getPlanRow());
		companyCode = new JLabel(planCriteria.getCompanyCode());
		productPrefix = new JLabel(planCriteria.getProductPrefix());
		productSuffix = new JLabel(planCriteria.getProductSuffix());
		planType = new JLabel(planCriteria.getPlanType());
		
		WizardCustomDocument doc = null;

		doc = new WizardCustomDocument(WizardCustomDocument.ALPHANUMERIC_NO_SPACE, 6);		
		planCode = new JTextField(doc, planCriteria.getPlanCode(), 0);
		
		doc = new WizardCustomDocument(WizardCustomDocument.HIGHVALUE, 3);		
		lineofBusiness = new JTextField(doc, planCriteria.getLineOfBusiness(), 0);
		
		effectiveDate = new JTextField(planCriteria.getEffectiveDate());

		subsetCheckBox = new JCheckBox("Create all new subsets for this plan");

		finishBtn = new JButton("Finish");
		finishBtn.setDefaultCapable(true);
		finishBtn.addActionListener(this);
		finishBtn.setEnabled(true);
		cancelBtn =  new JButton("Cancel");
		cancelBtn.addActionListener(this);

		StringBuffer results = new StringBuffer();
		HttpComm _httpComm = envFrame.getApplet().getHttpComm();
		planCriteria.setViewChanges(true);
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
		_httpComm.addFormParameter(Actions.ACTION,Actions.PlanInfoAction);
		try {

			int rc = _httpComm.postForm(results, true);
			
			if (rc == 200) 
			{
				CscTable table = new CscTable(new StringBuffer(results),Constants.HTAB, envFrame, true);
				table.setColumnModel(table.buildColumnModelForPlanKey());
				
				TableColumnModel model = table.getColumnModel();
				int numCols = table.getColumnCount();
				for (int i = 0; i < numCols; i++) {
					CscColumn column = (CscColumn) model.getColumn(i);
					// get state avm values
					if ( column.getName().equals("ISSUE_STATE") ) {
						Vector<Object> listItems = new Vector<Object>(column.getNameValuePairs());
						issueState = new JList(listItems);
						issueState.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
						listScroll = new JScrollPane(issueState);
						Dimension size = listScroll.getPreferredSize();
						if ( size.height > 64 )
							size.height = 64;
						listScroll.setPreferredSize(size);
						
						// set current state
						String state = planCriteria.getIssueState().trim();
						Iterator<Object> it = listItems.iterator();
						while ( it.hasNext() ) {
							NVPair nvp = (NVPair) it.next();
							if ( nvp.getValue().trim().equals(state) ) {
								issueState.setSelectedValue(nvp, true);
								break;
							}
						}
						break;
					}
				}
			}else {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Plan Key Error");
			}
		} catch (Exception e) {
			displayError(e.getMessage());
		}
		
		// use PanelBuilderFactory to construct panel
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("companyCode", companyCode);
		compMap.put("productPrefix", productPrefix);
		compMap.put("productSuffix", productSuffix);
		compMap.put("planType", planType);
		compMap.put("planCode", planCode);
		compMap.put("issueState", listScroll);
		compMap.put("lineOfBusiness", lineofBusiness);
		compMap.put("effectiveDate", effectiveDate);
		compMap.put("subsetCheckBox", subsetCheckBox);
		compMap.put("finishButton", finishBtn);
		compMap.put("cancelButton", cancelBtn);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("PlanKeyFrame.pls.txt"), compMap);
		
		// Associate the Cancel button with pressing of the Escape key
		ActionMap aMap = panel.getActionMap();
		aMap.put("Cancel", new CancelAction());
		InputMap iMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		iMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "Cancel");
		
		return panel;
	}

	private void displayError(String msg) {
		CscModalDialog.showError(msg, "Plan Key Error");
	}
	

	/**
	 * This class encapsulates logic used to perform action in response to click
	 * on the Cancel button.
	 */
	private class CancelAction extends AbstractAction {
		/**
		 * Constructor.
		 */
		public CancelAction() {
			super("Cancel");
		}

		/**
		 * Respond to the event e.
		 * 
		 * @param e.
		 */
		public void actionPerformed(ActionEvent e) {
			cancel();
		}
	}
	

	

}