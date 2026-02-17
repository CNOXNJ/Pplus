/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.AssertionException;

/* Modifications: CCCV-D987, ENH961, WMABASEIXI-2812, WMABASEIXI-4577 */
//ENH961 - use ModalInternalFrame 

/**
 * This class implements the dialog box used to support the Locate
 * functionality.
 */
public class LocatorDialog {
	public static final Integer LOCATOR_DESKTOP_LAYER = new Integer(999);

	private CscTable _locatorGrid;

	private VerticalTable _verticalGrid;

	private JTable _vrowHeader;

	private int _sourceGridId;

	protected HttpComm _httpComm = null;

	protected WaitCursor _waitCursor = null;

	private EnvironmentFrame ef;

	private ModalInternalFrame modalFrame = null;
	
	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor.
	 * 
	 * @param applet
	 *            the instance of ProductWizardApplet, which provides the
	 *            run-time environment framework for LocatorDialog.
	 * @param sourceGridId
	 *            an identifier associated with the instance of the CscTable,
	 *            from which the Locate functionality has been invoked.
	 * @param selRow
	 *            index corresponding to source grid's row, which is used to
	 *            populate object of this class with initial values.
	 */
	public LocatorDialog(ProductWizardApplet parent, int sourceGridId,
			int selRow) {
		_httpComm = parent.getHttpComm();
		_sourceGridId = sourceGridId;

		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout());

		JPanel locatorPanel = buildLocatorPanel(parent.getCurrentFrame(),
				selRow);
		JPanel buttonPanel = buildButtonPanel();

		contentPane.add(locatorPanel, BorderLayout.CENTER);
		contentPane.add(buttonPanel, BorderLayout.SOUTH);

        // Establish correct size of the scroll pane's viewport,
		// and adjust size of this dialog accordingly.
		Dimension prefDim = _verticalGrid.getPreferredSize();
		int sizeAdjustment = ((Integer) (UIManager.get("ScrollBar.width")))
				.intValue();
		prefDim = new Dimension((int) prefDim.getWidth() + sizeAdjustment,
				(int) prefDim.getHeight() + sizeAdjustment + 10);
		if (prefDim.getHeight() > parent.getSize().getHeight()) {
			prefDim = new Dimension((int) prefDim.getWidth(), (int) prefDim
					.getHeight() - 100);
		}

		/*
		 * int maxWidth = (int) parent.getSize().getWidth(); if (maxWidth > 100)
		 * maxWidth -= 100; int sizeAdjustment = ((Integer)
		 * (UIManager.get("ScrollBar.width"))).intValue(); if
		 * (prefDim.getWidth() > maxWidth) prefDim = new Dimension(maxWidth,
		 * (int) prefDim.getHeight() + sizeAdjustment+50); else prefDim = new
		 * Dimension((int) prefDim.getWidth(), (int) prefDim.getHeight() +
		 * sizeAdjustment+50);
		 */
		_verticalGrid.setPreferredScrollableViewportSize(prefDim);
        
		ef = parent.getCurrentFrame();
		modalFrame = new ModalInternalFrame("Locate", 
                parent.getRootPane(), parent.getDesktopPane(), contentPane);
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
	 * Establish environment, in which the locator table will exist.
	 * 
	 * @param env
	 *            the environment area associated with the source grid, from
	 *            which the Locator logic has been invoked.
	 * @param selRow
	 *            index corresponding to source grid's row, which is used to
	 *            populate object of this class with initial values.
	 * @return JPanel
	 */
	private JPanel buildLocatorPanel(EnvironmentFrame env, int selRow) {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		try {
			String tableData = null;
			tableData = env.getTable().getRowData(selRow);
			_locatorGrid = new CscTable(new StringBuffer(tableData),
					Constants.HTAB, env, true);
			_locatorGrid.setRowSelectionAllowed(false);
			_locatorGrid.setColumnSelectionAllowed(false);
			_locatorGrid.enableSelfContainedMode();
			_locatorGrid.setKeyColumnsOnly(true);

			_locatorGrid.setRowSelectionInterval(0, 0);
			
			if (!env.isEntireTableView()){
				TableColumnModel model = _locatorGrid.getColumnModel();
				int numCols = _locatorGrid.getColumnCount();
				for (int i = 0; i < numCols; i++) {
					CscColumn column = (CscColumn) model.getColumn(i);
					if ( column.getName().equals("COMPANY_CODE")
							|| column.getName().equals("PRODUCT_PREFIX") 
							|| column.getName().equals("TABLE_SUBSET")) 
						column.setReadOnly();
				}
			}
			
			try {
				_verticalGrid = new VerticalTable(_locatorGrid, 0, env);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}

			initVerticalRowHeader();

			// Associate the table in the scroll pane with this JPanel
			// JScrollPane scrollPane = new JScrollPane(_locatorGrid);
			JScrollPane scrollPane = new JScrollPane(_verticalGrid);
			if (_vrowHeader != null) {
				scrollPane.setRowHeaderView(_vrowHeader);

				// use table header of row header table for scroll pane corner
				JTableHeader corner = _vrowHeader.getTableHeader();
				corner.setReorderingAllowed(false);
				corner.setResizingAllowed(false);
				scrollPane.setCorner(ScrollPaneConstants.UPPER_LEFT_CORNER,
						corner);
			}

			panel.add(scrollPane, BorderLayout.CENTER);
			// panel.add(infoLabel,BorderLayout.SOUTH);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}

		return panel;
	}

	private void initVerticalRowHeader() {
		// create a row header linked to main table model
		VerticalRowHeaderTableModel headerData = new VerticalRowHeaderTableModel(
				_verticalGrid);
		_vrowHeader = new JTable(headerData);

		LookAndFeel.installColorsAndFont(_vrowHeader, "TableHeader.background",
				"TableHeader.foreground", "TableHeader.font");

		_vrowHeader.setIntercellSpacing(new Dimension(0, 0));

		Dimension d = _vrowHeader.getPreferredScrollableViewportSize();

		// WMABASEIXI-4577 - pad width
		d.width = headerData.getPreferredWidth() + 5;
		_vrowHeader.setPreferredScrollableViewportSize(d);

		_vrowHeader.setRowHeight(_verticalGrid.getRowHeight());
		_vrowHeader.setDefaultRenderer(Object.class,
				new VerticalRowHeaderRenderer());

		// set header value for use in scroll pane corner
		_vrowHeader.getTableHeader().getColumnModel().getColumn(0)
				.setHeaderValue("");

		_vrowHeader.setRowSelectionAllowed(false);
	}

	/**
	 * Construct the environment, in which the command buttons will exist.
	 * 
	 * @return JPanel
	 */
	private JPanel buildButtonPanel() {
		GridLayout layout = new GridLayout(1, 2);
		layout.setHgap(10);

		JPanel panel = new JPanel(layout);
		JPanel outerPanel = new JPanel(new BorderLayout());
		outerPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
		outerPanel.add(panel, BorderLayout.EAST);

		JButton cmdLocate = new GoButton(new GoAction());
		JButton cmdCancel = new JButton(new CancelAction());

		cmdLocate.setMnemonic('G');
		cmdCancel.setMnemonic('C');

		// Associate the Cancel button with pressing of the Escape key
		ActionMap aMap = panel.getActionMap();
		aMap.put("Cancel", new CancelAction());
		InputMap iMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		iMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "Cancel");

		panel.add(cmdLocate);
		panel.add(cmdCancel);

		return outerPanel;
	}

	/**
	 * _locatorGrid always has exactly one row, and only those columns, which
	 * correspoind to key fields.
	 * 
	 * @return String
	 * @throws AssertionException
	 */
	public String getConcatKey() throws AssertionException {
		StringBuffer keyData = new StringBuffer();
		ICscCloneable cellContents;
		String dbString;

		Row row = ((CscTableModel) _locatorGrid.getModel()).getRow(0);

		int colCount = row.getColumnCount();
		CscColumn[] cscCol = row.getColumns();
		
		for (int i = 0; i < colCount; i++) {
			
			cellContents = row.getColumn(i);

			if (cellContents instanceof CscDate)
				dbString = ((CscDate) cellContents).toDBString(false);
			else
				dbString = ((BaseObject) cellContents).toDBString(false);

			dbString = formatData(dbString, cscCol[i].getDBLen(), cscCol[i]
					.getType());
			keyData.append(dbString);

			if (i < colCount - 1)
				keyData.append("|");
		}

		return keyData.toString();
	}
	
	public String getLocaterKey() throws AssertionException {
		
		StringBuffer keyData = new StringBuffer();
		ICscCloneable cellContents;
		String dbString;

		Row row = ((CscTableModel) _locatorGrid.getModel()).getRow(0);

		int colCount = row.getColumnCount();
		CscColumn[] cscCol = row.getColumns();
		
		for (int i = 0; i < colCount; i++) {
		
			if (!cscCol[i].isKey())
				continue;
			cellContents = row.getColumn(i);

			if (cellContents instanceof CscDate)
				dbString = ((CscDate) cellContents).toDBString(false);
			else
				dbString = ((BaseObject) cellContents).toDBString(false);

			dbString = formatData(dbString, cscCol[i].getDBLen(), cscCol[i]
					.getType());
			keyData.append(dbString);

			if (i < colCount - 1)
				keyData.append("|");
		}

		return keyData.toString();
	}

	private String formatData(String dbString, short dbLen, int type) {
		int strLen = new Integer(dbLen).intValue() - dbString.length();
		StringBuffer sb = new StringBuffer(dbString);

		for (int i = 0; i < strLen; i++) {
			sb.append(" ");
		}

		return sb.toString();
	}

	/**
	 * Return ID associated with the source grid.
	 * 
	 * @return int
	 */
	public int getSourceGridId() {
		return _sourceGridId;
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
					
			CscTree _tree = ef.getTree();
			ICscTree _itree = ef.getTreeInterface();
			String filter = _itree.getFilterType();
			
			EnvironmentElement _env = _itree.getEnvironmentElement();
			TreePath path = _tree.getLeadSelectionPath();

			if (path==null){
				CscModalDialog.showError("Tree path is null", "Locate Error");
				return;
			}
			
	
			// TT wmA SPR 6162 - expand try block to handle exceptions
			try{

			SpecialHandling sh = SpecialHandling.getInstance();
			
			CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
			CscTreeNode companyNode = node.getParentNode(CscTreeNode.NODE_COMPANY);
			/** SPR 4963- Locator in Changes Only view */
			CscTreeNode projectNode = node.getParentNode(CscTreeNode.NODE_PROJECT);

			String firstKey = ef.getTable().getCscModel().getRow(0).getOldConcatKey();
	    	_waitCursor = new WaitCursor(modalFrame.getGlassPane());
			_waitCursor.on();
			
			// TT wmA SPR 6165 - include orphan table subsets
			if (node.isTableSubset() || node.isOrphanTableSubset()) {
			
				CscTreeNode pParent = (CscTreeNode) node.getParent();
				while (pParent.getProductPrefix().trim().length() == 0) 
					pParent = (CscTreeNode) pParent.getParent();
				
				if (!_tree.is_isEntireTableFilter()) {
					if (sh.isPlanRelatedCombinedTable(node.getName())){
						_httpComm.addFormParameter(	"product_prefix", pParent.getProductPrefix());
					} else{
						String pprx = sh.getProductPrefix(node.getName());
						if (pprx != null) 
							_httpComm.addFormParameter("product_prefix", pprx);
						else 
							_httpComm.addFormParameter("product_prefix", "N");
						
					}
				}
				
				_httpComm.addFormParameter("subset", node.getTableSubset());
				// WMABASEIXI-2812 -add plan key
				_httpComm.addFormParameter("plan_key", node.getPlanRow().getPlanKey("|"));
				
			}else{
								
				if (!_tree.is_isPromotionFilter() && !_tree.is_isApplyChangesFilter()) {
					_itree.setCurrentCompanyCode(companyNode.getCompanyCode());
				}

				_itree.setCurrentSubsetName(null);

				if (!_tree.is_isEntireTableFilter()) {
				
					if (node.isCommonTable()) {
						_httpComm.addFormParameter("product_prefix", "C");
					// TT wmA SPR 6162 - handle table nodes					
					} else if ( node.getType() == CscTreeNode.NODE_TABLE ) {
						CscTreeNode p = node.getProductParent();
						if ( p != null )
							_httpComm.addFormParameter("product_prefix", p.getProductPrefix());
					} else if (sh.isPlanRelatedCombinedTable(node.getName())) {
						CscTreeNode p = node.getParentPlanOrRider();
						_httpComm.addFormParameter("product_prefix", p.getProductPrefix());
					} else {
						String pprx = sh.getProductPrefix(node.getName());
						if (pprx != null) {
							_httpComm.addFormParameter("product_prefix", pprx);
						} else {
							_httpComm.addFormParameter("product_prefix", "N");
						}
					}
				}
			}
			
				// TT wmA SPR 6162 - locate in promote
				String targetSchema = ef.getPromotionTarget();
				if (targetSchema != null) {
					_httpComm.addFormParameter("TargetEnv",	targetSchema);
				}
				
				_httpComm.addFormParameter("company_code", companyNode.getCompanyCode());
				_httpComm.addFormParameter("environment", _env.getSchema());
				_httpComm.addFormParameter("filter", filter);
				_httpComm.addFormParameter("changes", _itree.getViewMode());
				_httpComm.addFormParameter("table", node.getName());
				_httpComm.addFormParameter("table_id", node.getTableId());
				_httpComm.addFormParameter("PAGING_MODE", "NEXT");
				_httpComm.addFormParameter("PAGING_KEY",getConcatKey());
				_httpComm.addFormParameter("LOCATOR", "true");
				_httpComm.addFormParameter(Actions.ACTION,Actions.TableFilterAction);

				// send project in every case except ETV
				if ( !_tree.is_isEntireTableFilter() )
					setProjectsToStream(projectNode);
					
				boolean isPrevEnabled = _itree.getEnvFrame().isPreviousButtonEnabled();
				boolean isNextEnabled = _itree.getEnvFrame().isNextButtonEnabled();
				
				CscTable table = new CscTable(Constants.HTAB, _itree.getTableInterface());
				int rc = _httpComm.postForm(table, true);

				if (rc == 200) {
					if (table.getRowCount() != 0) {
						// TT wmA SPR 6327 - remember if vertical
						boolean vertical = ef.isVerticalView();
						_itree.setTable(table);
						if ( vertical )
							ef.swapToVerticalView();
						// TT wmA SPR 4329 - don't enable previous here
						/*
						String fKey = ef.getTable().getCscModel().getRow(0).getOldConcatKey();
						if (firstKey.equals(fKey))
							_itree.getTableInterface().enablePreviousButton(isPrevEnabled);
						*/
					}
					else{
						_itree.getTableInterface().enablePreviousButton(isPrevEnabled);
						_itree.getTableInterface().enableNextButton(isNextEnabled);
					}
				
				} else{
					CscModalDialog.handleErrorResponse(rc, _httpComm, "Locate Error");
				}
			}catch (Exception ex) {
				CscModalDialog.showError(ex.getMessage(), "Locate Error");
			} finally {
				_waitCursor.off();
				close();
			}
			
			
		}

		/** SPR 4963- Locator in Changes Only view */
		private void setProjectsToStream(CscTreeNode projectNode) {
	
			String sProjects = ef.getProjects();

			if (sProjects != null) {
				_httpComm.addFormParameter("projects", sProjects);
			}
			String eProject = ef.getProject();
	
			if (eProject != null && eProject.length() > 0) {
				_httpComm.addFormParameter("project", eProject);
				ef.setnewProjInCriteriaList(eProject);
			}else {
				if (projectNode != null && projectNode.getProjectName() != null) {
					_httpComm.addFormParameter("project", projectNode
							.getProjectName());
				}
			}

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