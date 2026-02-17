package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.CscDouble;
import com.csc.fsg.life.pw.client.table.CscString;
import com.csc.fsg.life.pw.client.table.WizTable;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ListChooser;

/* Modifications: T0091, ENH961, CCCV-E814 */
// CCCV-E814 - use dispose to close frame

/**
 * @author CT07492 This class implements the Fund Wizard FAV screen (STP
 *         SP2-ENH653)
 */
public class FundFAVPage implements ActionListener {

	public static final int FAV_TBL_NBR_COLS = 5;

	public static final String FAV_TBL_NAME = "FAV";

	public static final String FAV_TBL_ID = "FAV";

	private JScrollPane _favScrollPane;

	private JPanel _favPanel;

	private ListChooser _favFundLC;

	private JButton _favTblUpdButton;

	private JButton _backButton;
	
	private JButton _cancelButton;

	private JButton _finishButton;

	private JButton _resetButton;

	private JScrollPane _favMainScroll;

	private WizTable favTable;

	private ProductWizardApplet _parent;

	private FundInternalFrame _inter;

	private JPanel _favCommandPanel;

	private JTextPane _favTextPane;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor FundFAVPage
	 * 
	 * @param ProductWizardApplet
	 * @param interlob
	 */

	public FundFAVPage(ProductWizardApplet applet, FundInternalFrame inter) {

		super();
		_parent = applet;
		_inter = inter;
		initialize();
		resetChooser();
	}

	private void initialize() {
		try {
			get_favScroll();
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	private JScrollPane get_favScroll() {
		if (_favScrollPane == null) {
			_favScrollPane = new JScrollPane(get_favPanel());
		}
		return _favScrollPane;
	}

	protected JPanel get_favPanel() {
		if (_favPanel == null) {

			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("favTextPane", get_favTextPane());
			compMap.put("favFundList", get_favFundLC());
			compMap.put("mainScroll", get_favMainScroll());
			compMap.put("tblUpdButton", get_favTblUpdButton());
			compMap.put("commandPanel", getCommandPanel());

			_favPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "FundFAVPage.pls.txt"), compMap);
		}
		return _favPanel;
	}

	private JTextPane get_favTextPane() {
		if (_favTextPane == null) {
			_favTextPane = new JTextPane();
			_favTextPane
			        .setText(" This page allows you to specify FAV codes that will applied to the new fund(s). "
			                + "\n Your input will update the FAV Rules Table (T113X). "
			                + "\n\n Use the shuttle boxes below to specify the allowable FAV codes the new fund(s) will use and then update the related information in the grid below.");
			_favTextPane.setEditable(false);
		}
		return _favTextPane;
	}

	private JPanel get_favFundLC() {
		if (_favFundLC == null) {
			_favFundLC = new ListChooser(532, 103);
			_favFundLC.addListener(this, ListChooser.ADD);
			_favFundLC.addListener(this, ListChooser.REMOVE);
		}
		return _favFundLC.getMainPanel();
	}

	protected JPanel getCommandPanel() {

		if (_favCommandPanel == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("resetButton", get_resetButton());
				compMap.put("backButton", get_backButton());
				compMap.put("cancelButton", get_cancelButton());
				compMap.put("finishButton", get_finishButton());

				_favCommandPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("ResetBackFinish.pls.txt"), compMap);

				_favCommandPanel.setName("CommandPanel");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _favCommandPanel;
	}

	/**
	 * @see java.awt.event.ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent ae) {

		if (ae.getSource().equals(_favTblUpdButton)) {
			_inter.getMainScroll().setViewportView(
			        _inter.getTblUpdatePage().get_tblUpdPanel());
		}

		else if (ae.getSource().equals(_backButton)) {
			_inter.getMainScroll().setViewportView(
			        _inter.getMainPage().getFundPanel());
		}

		else if (ae.getSource().equals(_finishButton)) {
			(_inter.getMainPage()).finish();
		}
		
		else if (ae.getSource().equals(_cancelButton)) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
	
			if (userResponse == CscModalDialog.OPTION_YES) {
				_inter.dispose();
				_inter = null;
			}
		}

		else if (ae.getSource().equals(_resetButton)) {
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
					try {
						resetChooser();
						if (favTable != null) {
							favTable.getCscModel().cleanup();
							favTable = null;
						}
						favTable = new FavTableManager(_parent).buildTable(
						        buildTableData(false,null), FAV_TBL_NBR_COLS,
						        FAV_TBL_NAME, FAV_TBL_ID);
						get_favMainScroll().setViewportView(favTable);
					} catch (Exception e) {
						handleException(e);
					}
				}
			});
		}

		else if (ae.getActionCommand().equals("Add")) {		
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
					try {
						String[] selections = _favFundLC.getSelections();
						Vector<String> row = new Vector<String>();
						
						if (selections != null && favTable.getCscModel().getRowCount()!=0){						
							for (String selection : selections) {	
								boolean found=false;
								for(int j = 0; j < favTable.getCscModel().getRowCount(); j++){
									String value=selection.substring(0, selection.indexOf("-"));
								if(value.equals(((CscString)favTable.getCscModel().getValueAt(j, 0)).toString())){
									row.add(((CscString)(favTable.getCscModel().getValueAt(j, 0))).toString());
									row.add(((CscString)(favTable.getCscModel().getValueAt(j, 1))).toDBString(false));
									//String newval=((CscString)(favTable.getCscModel().getValueAt(j, 2))).toString();
									row.add(((CscString)(favTable.getCscModel().getValueAt(j, 2))).toDBString(false));
									row.add(((CscDouble)(favTable.getCscModel().getValueAt(j, 3))).toString());
									row.add(((CscString)(favTable.getCscModel().getValueAt(j, 4))).toString());
									found=true;
								}
								}
								if(!found){
									row.add(FundMainPage.parseSelectedItem(selection)); // FAV
									// Code
									row.add("A"); // FAV Calc Indicator
									row.add("N"); // FAV Calc Indicator
									row.add("0"); // FAV Factor
									row.add(""); // FAV Description
								}
							}
						}
								
							if (favTable != null) {
								favTable.getCscModel().cleanup();
								favTable = null;
							}
							favTable = new FavTableManager(_parent).buildTable(
							        buildTableData(false,row), FAV_TBL_NBR_COLS,
							        FAV_TBL_NAME, FAV_TBL_ID);
						get_favMainScroll().setViewportView(favTable);
					} catch (Exception e) {
						handleException(e);
					}
				}
			});
		}
		else if (ae.getActionCommand().equals("Remove")) {	
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
			
			try{
				String[] selections = _favFundLC.getSelections();
				Vector<String> row = new Vector<String>();
				//Since rows have been already added we just find the items selected in the list box
				//and get the values added by the user 
				if (selections != null && favTable.getCscModel().getRowCount()!=0){						
					for (String selection : selections) {	
						for(int j = 0; j < favTable.getCscModel().getRowCount(); j++){
							String value=selection.substring(0, selection.indexOf("-"));
						if(value.equals(((CscString)favTable.getCscModel().getValueAt(j, 0)).toString())){
							row.add(((CscString)(favTable.getCscModel().getValueAt(j, 0))).toDBString(false));
							row.add(((CscString)(favTable.getCscModel().getValueAt(j, 1))).toDBString(false));
							row.add(((CscString)(favTable.getCscModel().getValueAt(j, 2))).toDBString(false));
//							String newval=((CscString)(favTable.getCscModel().getValueAt(j, 1))).toString();
//							row.add(newval.substring(0,newval.indexOf("-")));
							row.add(((CscDouble)(favTable.getCscModel().getValueAt(j, 3))).toString());
							row.add(((CscString)(favTable.getCscModel().getValueAt(j, 4))).toString());
						}
						}
					}
				}
					
				if (favTable != null) {
						favTable.getCscModel().cleanup();
						favTable = null;
					}
					favTable = new FavTableManager(_parent).buildTable(
					        buildTableData(false,row), FAV_TBL_NBR_COLS,
					        FAV_TBL_NAME, FAV_TBL_ID);

				get_favMainScroll().setViewportView(favTable);
			} catch (Exception e) {
				handleException(e);
			}
		}
	});
}

		}

	/**
	 * Method getAddTabUpd1
	 * 
	 * @return
	 */

	public JButton get_favTblUpdButton() {

		if (_favTblUpdButton == null) {
			try {
				_favTblUpdButton = new JButton("Table Update Info");
				_favTblUpdButton.setName("TblUpdtInfo");
				_favTblUpdButton
				        .setToolTipText("View an \'Information Page\' which guides you to other business rule tables that may need updating");
				_favTblUpdButton.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _favTblUpdButton;
	}

	/**
	 * Method getBackBut
	 * 
	 * @return
	 */

	public JButton get_backButton() {

		if (_backButton == null) {
			try {
				_backButton = new JButton("Back");
				_backButton.setName("BackPB");
				_backButton.setEnabled(true);
				_backButton.setToolTipText("Navigate back to the Main Page");
				_backButton.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _backButton;
	}

	/**
	 * Method getFinishBut
	 * 
	 * @return
	 */

	public JButton get_finishButton() {

		if (_finishButton == null) {
			try {
				_finishButton = new JButton("Finish");
				_finishButton.setName("FinishPB");
				_finishButton
				        .setToolTipText("Save your changes and Exit the Wizard");
				_finishButton.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _finishButton;
	}
	
	/**
	 * Method get_cancelButton
	 *
	 * @return
	 */
	private JButton get_cancelButton() {

		if (_cancelButton == null) {
			try {
				_cancelButton = new JButton("Cancel");
				_cancelButton.setName("CancelBut");
				_cancelButton.setEnabled(true);
				_cancelButton.setToolTipText("Cancel your changes and Exit the Wizard");
				_cancelButton.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _cancelButton;
	}

	/**
	 * Method getResetBut
	 * 
	 * @return
	 */

	public JButton get_resetButton() {

		if (_resetButton == null) {
			try {
				_resetButton = new JButton("Reset");
				_resetButton.setName("ResetPB");
				_resetButton
				        .setToolTipText("Erase input and reset all values back to their original state");
				_resetButton.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _resetButton;
	}

	/**
	 * Method getMainScroll
	 * 
	 * @return
	 */

	public JScrollPane get_favMainScroll() {

		if (_favMainScroll == null) {
			try {
				_favMainScroll = new JScrollPane();
				_favMainScroll.setName("MainScroll");
				_favMainScroll.getViewport().setScrollMode(
				        JViewport.BACKINGSTORE_SCROLL_MODE);
				if (favTable == null) {
					favTable = new FavTableManager(_parent).buildTable(
					        buildTableData(false,null), FAV_TBL_NBR_COLS,
					        FAV_TBL_NAME, FAV_TBL_ID);
				}
				get_favMainScroll().setViewportView(favTable);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _favMainScroll;
	}

	/**
	 * Returns the favTable.
	 * 
	 * @return CscTable
	 */
	public WizTable getFavTable() {
		return favTable;
	}

	/**
	 * Sets the favTable.
	 * 
	 * @param favTable
	 *            The favTable to set
	 */
	public void setFavTable(WizTable favTable) {
		this.favTable = favTable;
	}

	private Object[] buildTableData(boolean firstRow,Vector<String> row1) {
		Object[] tableData = new Object[2];
		HashMap<String, Serializable> metaData = new HashMap<String, Serializable>();
		metaData.put("favCode", _inter.getFavCodes());
		metaData.put("favCalcInd", _inter.getFavCalcIndicators());
		metaData.put("favUseInd", _inter.getFavUseIndicators());
		metaData.put("favFactor", _inter.getFavFactors());
		

		tableData[0] = metaData;
		Vector<Vector<String>> data = new Vector<Vector<String>>();
		if(row1!=null && row1.size()!=0){
			Vector<String> row;
			for (int i = 0; i < row1.size(); i+=5) {
				row = new Vector<String>();
				row.add(row1.elementAt(i)); // FAV
				row.add(row1.elementAt(i+1)); // FAV
				row.add(row1.elementAt(i+2)); // FAV
				row.add(row1.elementAt(i+3)); // FAV
				row.add(row1.elementAt(i+4)); // FAV
//				// Code
//				row.add("A"); // FAV Calc Indicator
//				row.add("0"); // FAV Factor
//				row.add(""); // FAV Description
				data.add(row);
			}
			
		}
		else{
		Vector<String> row;
		String[] selections = _favFundLC.getSelections();
		if (selections != null) {
			for (String selection : selections) {
				row = new Vector<String>();
				row.add(FundMainPage.parseSelectedItem(selection)); // FAV
				// Code
				row.add("A"); // FAV Calc Indicator
				row.add("N"); // FAV Use Indicator
				row.add("0"); // FAV Factor
				row.add(""); // FAV Description
				data.add(row);
			}
		}
		}
			tableData[1] = data;
		

		return tableData;
	}
	
	private Vector<String> convertToList(TreeMap<String, String> map) {
		Vector<String> list = new Vector<String>();
		Iterator<String> iter = map.keySet().iterator();
		Object key;
		while (iter.hasNext()) {
			key = iter.next();
			list.add(key + "-" + map.get(key));
		}
		return list;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	public void resetChooser() {
		_favFundLC.initLists();
		Vector<String> favCodes = convertToList(_inter.getFavCodes());
		_favFundLC.addListElements(favCodes);
	}

}
