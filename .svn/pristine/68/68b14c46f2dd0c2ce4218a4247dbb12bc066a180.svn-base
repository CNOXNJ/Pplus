/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Dimension;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.*;

/* Modifications ENH764, T0091, ENH961 */
// ENH961 - use ModalInternalFrame 

/**
 * This class implements the dialog box used to support the Replace
 * functionality.
 */
public class ReplaceDialog {
	public static final Integer REPLACE_DESKTOP_LAYER = new Integer(998);

	private JLabel columnNameLabel = null;
	private JTextField fromValue = null;
	private JTextField toValue = null;
	//private JComboBox toCombo = null;
	private JList toList = null;
	JScrollPane listScroll = null;
	private JButton goButton = null;
	private JButton cancelButton = null;

	protected HttpComm _httpComm = null;

	protected WaitCursor _waitCursor = null;

	private ProductWizardApplet parent;
	private EnvironmentFrame ef;
	private CscTable table;
	private CscColumn column;
	private String columnName;

	private ModalInternalFrame modalFrame = null;

	private static Log _log = PWClientLogManager.getLog();

	public ReplaceDialog(ProductWizardApplet parent, CscTable table, CscColumn column) {
		this.parent = parent; 
		_httpComm = parent.getHttpComm();
		ef = parent.getCurrentFrame();
		this.table = table;
		this.column = column;
		columnName = (table.useDBColNames()) ? column.getName()
				: column.getDisplayName();

		buildComponents();

	}
	
	/**
	 * Construct GUI components
	 */
	private void buildComponents()
	{
		int selectedRow = table.getSelectedRow();
		if ( selectedRow == -1 )
			selectedRow = 0;
		
		String initialValue = "";
		try {
			Object editObj = table.getCscModel().getEditValue(selectedRow, column.getName());
			initialValue = editObj.toString();
		} catch ( Exception e ) {
			_log.error("Error getting inital value", e);
		}
		
		columnNameLabel = new JLabel(columnName);
		
		fromValue = new JTextField(initialValue);		
		fromValue.addFocusListener(new FocusListener() {
		    public void focusGained(FocusEvent e) {
		    	if ( !e.isTemporary() ) {
	    			fromValue.selectAll();
		    	}
		    }

		    public void focusLost(FocusEvent e) {
		    }
		} );

		if ( column.hasValues() ) {
			/*
			toCombo = new JComboBox();
			List<Object> nvPairs = column.getNameValuePairs();
			if ( nvPairs != null ) {
				Iterator<Object> it = nvPairs.iterator();
				while ( it.hasNext() ) {
					NVPair nv = (NVPair) it.next();
					toCombo.addItem(nv);
				}
			}
			*/
			Vector<Object> listItems = new Vector<Object>(column.getNameValuePairs());
			toList = new JList(listItems);
			toList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			listScroll = new JScrollPane(toList);
			Dimension size = listScroll.getPreferredSize();
			if ( size.height > 64 )
				size.height = 64;
			listScroll.setPreferredSize(size);
		} else {
			toValue = new JTextField(initialValue);
			toValue.addFocusListener(new FocusListener() {
			    public void focusGained(FocusEvent e) {
			    	if ( !e.isTemporary() ) {
		    			toValue.selectAll();
			    	}
			    }

			    public void focusLost(FocusEvent e) {
			    }
			} );
		}
		
		goButton = new JButton(new GoAction());
		goButton.setMnemonic('G');

		cancelButton = new JButton(new CancelAction());
		cancelButton.setMnemonic('C');
		cancelButton.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					cancelButton.doClick();
				}
			}
		});

		// use PanelBuilderFactory to construct panel
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("columnName", columnNameLabel);
		compMap.put("fromValue", fromValue);
		if ( column.hasValues() ) {
			//compMap.put("toValue", toCombo);
			compMap.put("toValue", listScroll);
		} else {
			compMap.put("toValue", toValue);
		}
		compMap.put("goButton", goButton);
		compMap.put("cancelButton", cancelButton);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("ReplaceDialog.pls.txt"), compMap);
		
        modalFrame = new ModalInternalFrame("Replace '" + columnName + "' Values", 
                parent.getRootPane(), parent.getDesktopPane(), panel,
                fromValue, goButton);
        modalFrame.setResizable(false);

        //getRootPane().setDefaultButton(goButton);

		// Associate the Cancel button with pressing of the Escape key
		ActionMap aMap = panel.getActionMap();
		aMap.put("Cancel", new CancelAction());
		InputMap iMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		iMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "Cancel");
	}
	
	public void setVisible(boolean visible) {
		modalFrame.setVisible(visible);
	}
	
	/**
	 * Close this dialog.
	 */
	void close() {
		setVisible(false);
	}
	
	/**
	 * This class encapsulates logic used to perform action in response to click
	 * on the Go button.
	 */
	private class GoAction extends AbstractAction {
		/**
		 * Constructor.
		 */
		public GoAction() {
			super("Go");
		}

		/**
		 * Respond to the event e.
		 * 
		 * @param e
		 */
		public void actionPerformed(ActionEvent e) {
			
			String findValue = null;
			String replaceValue = null;
			if ( column.hasValues() ) {
				// handle name/value string in "find" value
				String tmp = fromValue.getText().trim();
				String[] tokens = tmp.split("-");
				findValue = tokens[0].trim();
				
				// get selected name/value pair from dropdown
				//NVPair selectedPair = (NVPair) toCombo.getSelectedItem();
				NVPair selectedPair = (NVPair) toList.getSelectedValue();
				if ( selectedPair == null ) {
					displayError("Please select a replacement value.");
					return;
				}
				replaceValue = selectedPair.getValue().trim(); 
			} else {
				findValue = fromValue.getText().trim();
				replaceValue = toValue.getText().trim();
			}

			// V1 SPR 45 - Convert strings to upper case
			if ( column instanceof CscStringColumn ) {
				if ( !SpecialHandling.getInstance().isMixedCase(table.getName(), column.getName()) ) {
					findValue = findValue.toUpperCase();
					if ( !column.hasValues() )
						replaceValue = replaceValue.toUpperCase();
				}
			}
			
			if ( !(column instanceof CscStringColumn) ) {
				// validate entered "find" text.  Necessary to get DB value from CSC object.
				try {
					findValue = validateValue(findValue);
				} catch (Exception ex) {
					displayError("Find value error: " + ex.getMessage());
					return;
				}
			}
			
			// validate "replace with" value and get DB replace string.
			try {
				replaceValue = validateValue(replaceValue);
			} catch (Exception ex) {
				displayError("Replace value error: " + ex.getMessage());
				return;
			}
			
			if ( findValue.equals(replaceValue) ) {
				displayError("Find value and replace value are the same.");
				return;
			}
			
			CscTree _tree = ef.getTree();
			ICscTree _itree = ef.getTreeInterface();
			EnvironmentElement _env = _itree.getEnvironmentElement();
			
			TreePath path = _tree.getLeadSelectionPath();
			if (path==null){
				displayError("Tree path is null");
				return;
			}		
	
			SpecialHandling sh = SpecialHandling.getInstance();
			
			CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
			CscTreeNode companyNode = node.getParentNode(CscTreeNode.NODE_COMPANY);
	    	_waitCursor = new WaitCursor(modalFrame.getGlassPane());
			_waitCursor.on();
			
			// add productPrefix and subset params based on situation
			if (node.isTableSubset() || node.isOrphanTableSubset()) {			
				CscTreeNode pParent = (CscTreeNode) node.getParent();
				while (pParent.getProductPrefix().trim().length() == 0) 
					pParent = (CscTreeNode) pParent.getParent();
				
				if (!_tree.is_isEntireTableFilter()) {
					if (sh.isPlanRelatedCombinedTable(node.getName())){
						_httpComm.addFormParameter(	"productPrefix", pParent.getProductPrefix());
					} else{
						String pprx = sh.getProductPrefix(node.getName());
						if (pprx != null) 
							_httpComm.addFormParameter("productPrefix", pprx);
						else 
							_httpComm.addFormParameter("productPrefix", "N");
						
					}
				}
				
				_httpComm.addFormParameter("subset", node.getTableSubset());				
			} else {
				// handle common table and entire table
				_itree.setCurrentCompanyCode(companyNode.getCompanyCode());
				_itree.setCurrentSubsetName(null);

				if (!_tree.is_isEntireTableFilter()) {				
					if (node.isCommonTable()) {
						_httpComm.addFormParameter("productPrefix", "C");
					} else if (sh.isPlanRelatedCombinedTable(node.getName())) {
						CscTreeNode p = node.getParentPlanOrRider();
						_httpComm.addFormParameter("productPrefix", p.getProductPrefix());
					} else {
						String pprx = sh.getProductPrefix(node.getName());
						if (pprx != null) {
							_httpComm.addFormParameter("productPrefix", pprx);
						} else {
							_httpComm.addFormParameter("productPrefix", "N");
						}
					}
				}
			}
			
			try {				
				_httpComm.addFormParameter("environment", _env.getSchema());
				_httpComm.addFormParameter("company", node.getCompanyCode()==null ? companyNode.getCompanyCode(): node.getCompanyCode());
				_httpComm.addFormParameter("tableId", table.getId());
				_httpComm.addFormParameter("columnName", column.getName());
				_httpComm.addFormParameter("findValue", findValue);
				_httpComm.addFormParameter("replaceValue", replaceValue);
				_httpComm.addFormParameter(Actions.ACTION,Actions.ReplaceAction);

				String eProject = ef.getProject();				
				if (eProject != null && eProject.length() > 0)
					_httpComm.addFormParameter("project", eProject);
				
				// pass to server
				StringBuffer results = new StringBuffer();
				int rc = _httpComm.postForm(results, true);

				if (rc == 200) {
					// success.  Display results.
					String response = results.toString();
					CscModalDialog.showInfo(response, "Replace Results");
					// V1 SPR 45 - parse result to see if table re-open is needed
					String[] tokens = response.split(" ");
					boolean reopen = !response.startsWith(Constants.REPLACE_VALUE_NOT_FOUND_MSG);
					
					// and re-open table
					ef.setSelected(true);
					if ( reopen )
						ef.getTree().explodeNode();
				} else{
					CscModalDialog.handleErrorResponse(rc, _httpComm, "Replace Error");
				}
			}catch (Exception ex) {
				displayError(ex.getMessage());
			} finally {
				_waitCursor.off();
				close();
			}
		}

		private void displayError(String msg) {
			CscModalDialog.showError(msg, "Replace Error");
		}
		
		/**
		 * Validate value based on column type.
		 * Also translate value to proper DB string.
		 * Use Csc cell objects to verify.
		 * @param value
		 * @return DB string for value.
		 * @throws Exception
		 */
		private String validateValue(String value) throws Exception {
			if ( column.isRequired() && (value.length() == 0) )
				throw new Exception("Column is required.  Value cannot be blank.");
			if ( column instanceof CscDateColumn ) {
				CscDate date = new CscDate(value);	// throws exception if invalid
				date.setUseYYYY_MM_DD(SpecialHandling.getInstance().useYYYY_MM_DD(ClientConfig.getInstance().isCompDesigner(),table.getName(), column.getName()));
				if ( value.length() > column.getDBLen() )
					throw new Exception("Value cannot be more than " + column.getDBLen() + " characters.");
				value = date.toDBString(false);
			} else if ( column instanceof CscDoubleColumn ) {
				String s = value.replaceAll(",", "");
				CscDouble tmpVal = (CscDouble) column.createCellObject(s);
				if ( tmpVal.hasError() )
					throw new Exception(tmpVal.getErrorMessage());

				int stringLength = s.length();
				int sizeIncludingScale = 0;
				int noOfZeroes = 0;
				int scaleLength = column.getScale();
				if (stringLength != 0) {
					if (s.indexOf(".") == -1) {
						sizeIncludingScale = stringLength + scaleLength;
					} else {
						sizeIncludingScale = (s.substring(0,
								s.indexOf(".")).length() + 1)
								+ scaleLength;
						noOfZeroes = s.substring(s.indexOf(".") + 1).length();
					}

				}

				if ( noOfZeroes > scaleLength )
					throw new Exception("Maximum of " + scaleLength + " digits after decimal point.");

				int maxChars = column.getDBLen();
				if (  s.startsWith("-") )
					maxChars++;
				if (  s.indexOf(".") != -1 )
					maxChars++;
				if ( sizeIncludingScale > maxChars )
					throw new Exception("Maximum of " + column.getDBLen() + " digits.");
				value = tmpVal.toDBString(false);
			} else if ( column instanceof CscIntegerColumn ) {
				CscInteger tmpVal = (CscInteger) column.createCellObject(value);
				if ( tmpVal.hasError() )
					throw new Exception(tmpVal.getErrorMessage());
				int maxChars = column.getDBLen();
				if (  value.startsWith("-") )
					maxChars++;
				if ( value.length() > maxChars )
					throw new Exception("Maximum of " + column.getDBLen() + " digits.");
				value = tmpVal.toDBString(false);
			} else if ( column instanceof CscLongColumn ) {
				CscLong tmpVal = (CscLong) column.createCellObject(value);
				if ( tmpVal.hasError() )
					throw new Exception(tmpVal.getErrorMessage());
				int maxChars = column.getDBLen();
				if (  value.startsWith("-") )
					maxChars++;
				if ( value.length() > maxChars )
					throw new Exception("Maximum of " + column.getDBLen() + " digits.");
				value = tmpVal.toDBString(false);
			} else if ( column instanceof CscStringColumn ) {				
				if ( value.length() > column.getDBLen() )
					throw new Exception("Value cannot be more than " + column.getDBLen() + " characters.");
			}
			return value;
		}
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
			close();
		}
	}
}