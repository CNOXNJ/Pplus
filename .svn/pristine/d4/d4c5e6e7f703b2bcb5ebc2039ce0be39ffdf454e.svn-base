package com.csc.fsg.life.pw.client.tree.dnd;

/* Modifications: ENH761 */

import java.awt.*;
import java.awt.event.*;
import java.util.Enumeration;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.table.BaseObject;
import com.csc.fsg.life.pw.client.table.CscColumn;
import com.csc.fsg.life.pw.client.table.CscDate;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.CscTableModel;
import com.csc.fsg.life.pw.client.table.ICscCloneable;
import com.csc.fsg.life.pw.client.table.Row;
import com.csc.fsg.life.pw.client.table.VerticalRowHeaderRenderer;
import com.csc.fsg.life.pw.client.table.VerticalRowHeaderTableModel;
import com.csc.fsg.life.pw.client.table.VerticalTable;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0103, ENH961 */
// ENH961 - use ModalInternalFrame 

public class PlanKeyDialog extends JDialog implements ActionListener {

	private JRadioButton yes,no;
	private JButton finishBtn, cancelBtn;
	
	private CscTreeNode node = null;
	private EnvironmentFrame envFrame = null;
	private CscTable _locatorGrid = null; 
	//private ModalInternalFrame modalFrame = null;
	
	public PlanKeyDialog(CscTreeNode node,EnvironmentFrame envFrame) {
		super(JOptionPane.getFrameForComponent(envFrame), "Clone Plan", true);
		this.node = node;
		this.envFrame = envFrame;
		add(getMainPanel(), BorderLayout.CENTER);
		add(getButtonsPanel(), BorderLayout.SOUTH);
		addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt){
    			cancel();
            }
       });
		pack();
		setLocationRelativeTo(envFrame);

		/*
		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout());
		contentPane.add(getMainPanel(), BorderLayout.CENTER);
		contentPane.add(getButtonsPanel(), BorderLayout.SOUTH);
		modalFrame = new ModalInternalFrame("Clone Plan", 
				envFrame.getApplet().getRootPane(),
				envFrame.getApplet().getDesktopPane(), contentPane);
		*/
	}
	
	public void setVisible(boolean visible) {
		super.setVisible(visible);
		//modalFrame.setVisible(visible);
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
		
	private JPanel getButtonsPanel() {

		JPanel panel = new JPanel();
		panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
		panel.add(Box.createHorizontalGlue());
		finishBtn = new JButton("Finish");
		finishBtn.setDefaultCapable(true);
		panel.add(finishBtn);
		finishBtn.addActionListener(this);
		finishBtn.setEnabled(true);
		cancelBtn =  new JButton("Cancel");
		cancelBtn.addActionListener(this);
		panel.add(Box.createHorizontalStrut(5));
		panel.add(cancelBtn);
		return panel;
	}


	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource().equals(cancelBtn)) {
			cancel();
		} else { 
			setkey();
			if (yes.isSelected())
				node.setUserObject("NEW");
			else
				node.setUserObject("OLD");
			close();
		}
	}

	private void setkey() {
		
		Row row = ((CscTableModel) _locatorGrid.getModel()).getRow(0);
		ICscCloneable cellContents;
		String dbString;
		
		int colCount = row.getColumnCount();
		CscColumn[] cscCol = row.getColumns();
				
		try {
			for (int i = 0; i < colCount; i++) {
				
				cellContents = row.getColumn(i);

				if (cellContents instanceof CscDate)
					dbString = ((CscDate) cellContents).toDBString(false);
				else
					dbString = ((BaseObject) cellContents).toDBString(false);
							
				if (cscCol[i].getName().equals("PLAN_CODE"))
					node.setPlanCode(dbString);
				else if (cscCol[i].getName().equals("ISSUE_STATE"))
					node.setIssueState(dbString);
				else if (cscCol[i].getName().equals("LINE_OF_BUSINESS"))
					node.setLineOfBusiness(dbString);
				else if (cscCol[i].getName().equals("EFFECTIVE_DATE"))
						node.setEffectiveDate(dbString);
			}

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
	}
	
	private JPanel getMainPanel(){
		
		JPanel panel = new JPanel(new BorderLayout());
		
		StringBuffer results = new StringBuffer();
		HttpComm _httpComm = envFrame.getApplet().getHttpComm();
		// refactor plan key
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(node.getPlanRow());
		planCriteria.setViewChanges(true);
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
		/*
		_httpComm.addFormParameter("environment", envFrame.getEnvironmentElement().getSchema());
		_httpComm.addFormParameter("company_code", node.getCompanyCode());
		_httpComm.addFormParameter("product_prefix", node.getProductPrefix());
		_httpComm.addFormParameter("product_suffix", node.getProductSuffix().trim());
		_httpComm.addFormParameter("plan_code", node.getPlanCode());
		_httpComm.addFormParameter("issue_state", node.getIssueState().trim());
		_httpComm.addFormParameter("lob", node.getLineOfBusiness().trim());
		_httpComm.addFormParameter("effdate", node.getEffectiveDate());
		_httpComm.addFormParameter("plantype", node.getPlanType());
		_httpComm.addFormParameter("changes", "with");
		*/
		_httpComm.addFormParameter(Actions.ACTION,Actions.PlanInfoAction);
		try {

			int rc = _httpComm.postForm(results, true);
			
			if (rc == 200) 
			{
				_locatorGrid = new CscTable(new StringBuffer(results),Constants.HTAB, envFrame, true);
				_locatorGrid.setRowSelectionAllowed(false);
				_locatorGrid.setColumnSelectionAllowed(false);
				_locatorGrid.enableSelfContainedMode();
				_locatorGrid.setColumnModel(_locatorGrid.buildColumnModelForPlanKey());
				_locatorGrid.setRowSelectionInterval(0, 0);
				
				TableColumnModel model = _locatorGrid.getColumnModel();
				int numCols = _locatorGrid.getColumnCount();
				for (int i = 0; i < numCols; i++) {
					CscColumn column = (CscColumn) model.getColumn(i);
					if ( column.getName().equals("COMPANY_CODE")
							|| column.getName().equals("PRODUCT_PREFIX") 
							|| column.getName().equals("PRODUCT_SUFFIX") 
							|| column.getName().equals("PLAN_TYPE") ) {
						column.setReadOnly();
					}
				}
				
				VerticalTable _verticalGrid =new VerticalTable(_locatorGrid, 0, envFrame);
				
				VerticalRowHeaderTableModel headerData = new VerticalRowHeaderTableModel(_verticalGrid);
				JTable _vrowHeader = new JTable(headerData);
				LookAndFeel.installColorsAndFont(_vrowHeader, "TableHeader.background",
						"TableHeader.foreground", "TableHeader.font");

				_vrowHeader.setIntercellSpacing(new Dimension(0, 0));
				
				Dimension d = _vrowHeader.getPreferredScrollableViewportSize();
				d.width = headerData.getPreferredWidth();
				_vrowHeader.setPreferredScrollableViewportSize(d);
				_vrowHeader.setRowHeight(_verticalGrid.getRowHeight());
				_vrowHeader.setDefaultRenderer(Object.class,new VerticalRowHeaderRenderer());
				_vrowHeader.getTableHeader().getColumnModel().getColumn(0).setHeaderValue("Plan Key");
				_vrowHeader.setRowSelectionAllowed(false);
				
				JScrollPane scrollPane = new JScrollPane(_verticalGrid);
				
				//if (_vrowHeader != null) 
				//{
					scrollPane.setRowHeaderView(_vrowHeader);
					JTableHeader corner = _vrowHeader.getTableHeader();
					corner.setReorderingAllowed(false);
					corner.setResizingAllowed(false);
					scrollPane.setCorner(ScrollPaneConstants.UPPER_LEFT_CORNER,	corner);
				//}

				panel.add(scrollPane, BorderLayout.CENTER);
				
				
				JPanel southPanel = new JPanel();
				
				southPanel.add(new JLabel("Do you want to create all new subsets for this plan? "));
				
				yes = new JRadioButton("Yes");
				southPanel.add(yes);
				
				no = new JRadioButton("No");
				southPanel.add(no);
				
				ButtonGroup bg = new ButtonGroup();
				bg.add(yes);
				bg.add(no);
				no.setSelected(true);
						
	
				panel.add(southPanel, BorderLayout.SOUTH);
				
				Dimension prefDim = _verticalGrid.getPreferredSize();
				int sizeAdjustment = ((Integer) (UIManager.get("ScrollBar.width"))).intValue();
				prefDim = new Dimension((int) prefDim.getWidth() + sizeAdjustment,(int) prefDim.getHeight() + sizeAdjustment);
				if (prefDim.getHeight() > envFrame.getSize().getHeight()) {
					prefDim = new Dimension((int) prefDim.getWidth(), (int) prefDim.getHeight() - 100);
				}

				_verticalGrid.setPreferredScrollableViewportSize(prefDim);
				
			}else {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Plan key Error");
			}
		}catch (Exception e) {
			CscModalDialog.showError(e.getMessage(), "Plan key Error");
		}
		
		return panel;
	}
	
	

	

}