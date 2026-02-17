/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Dimension;
import java.awt.datatransfer.Clipboard;
import java.awt.event.*;
import java.beans.*;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.tree.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.action.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.*;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.tree.dnd.ChangeNodeInfo;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.stream.WhereUsedStream;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.AssertionException;

/**
 * Class EnvironmentFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH761, T0103, ENH885, V-E190, V-E105, T0091, T0093, ENH961,
	ENH960, T0114, CCCV-E529, ENH992, CCCV-E814, T0120 */
// CCCV-E814 - applet frame management moved to EnvFrameListener

public class EnvironmentFrame extends JInternalFrame implements
		ActionListener, VetoableChangeListener, ICscTree, ICscTable {

	public static final String CSCPROP_PROJECT = "csc.stp.pw.project";

	public static final String PROMOTION = "Promotion";

	public static final String APPLY_CHANGES = "ApplyChanges";

	private static SpecialHandling _sh = SpecialHandling.getInstance();

	private int _behavior = Integer.MIN_VALUE;

	protected int _viewMode;

	private ProductWizardApplet _parent;

	private JComboBox _projects;

	private JSplitPane _splitPane = null;

	private CscTree _tree;

	private CscTable _table;

	private JTable _rowHeader = null;

	private VerticalTable _vtable = null;

	private JTable _vrowHeader = null;

	private boolean _previousWasEnabled = false;

	private boolean _nextWasEnabled = false;

	private boolean _useDBColNames = false; // DPDNOTE - set to "false" to

	// default to display name

	private String _name;

	private String _schema;

	private String _project;

	private String _filter;

	private EnvironmentElement _env;

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	private ActionSave _saveAction;

	private ActionPagingNext _nextAction;

	private ActionPagingPrevious _previousAction;

	private NVPair _filterParms[];

	private JScrollPane _efScroll = null;

	private JPanel _efPanel = null;

	private JLabel _status = null;

	private JScrollPane _treeScrollPane = new JScrollPane();

	private JScrollPane _tableScrollPane = new JScrollPane();

	private ItemListener _projectsListener = null;

	private JButton _pageUpButton;

	private JButton _pageDownButton;

	private BooleanChangeSupport _bcs;

	private Vector<ChangeNodeInfo> _changeRecordVector = null;

	private Hashtable _changeRecordHash = null;

	private Hashtable<String, ChangeNodeInfo> _hashForVector = null;

	private StringBuffer sb = new StringBuffer();

	private String _promotionSchema = null;

	private CscTreeNode oldPlanNode;

	private boolean isPlanKeyExists = false;

	protected boolean _isEntireTableFilter;

	protected boolean _isPromotionFilter;

	protected boolean _isApplyChangesFilter;

	protected boolean _actionCancelled = false;

	private String projects = null;

	private JLabel _criteriaLabel = null;

	private String userIds = null;

	private String busRules = null;

	private JButton _saveButton;

	private JButton _saveWIPButton;

	private JButton _exportButton;

	// ENH960 - add report button
	private JButton _reportButton;

	private JButton _applyButton;

	private JButton _promoteButton;

	private JLabel _projectLabel;
	
	protected boolean withShift_bypassGLV = false;

	protected boolean withControl_forceCompValidation = false;

	protected boolean withAlt = false;
	
	protected boolean with_M_bypassMinPlanValidation = false;
	
	protected boolean with_U_bypassULGuideLineLGen = false;
	
	protected boolean with_R_bypassReservesGenaration = false;
	
//	protected boolean appUpdate = false;
	
	/**
	 * Method setUserIds
	 * 
	 * @param userIds
	 */

	public void setUserIds(String userIds) {
		this.userIds = userIds;
	}

	/**
	 * Method getUserIds
	 * 
	 * @return
	 */

	public String getUserIds() {
		return userIds;
	}

	/**
	 * Method setBusRules
	 * 
	 * @param busRules
	 */

	public void setBusRules(String busRules) {
		this.busRules = busRules;
	}

	/**
	 * Method getBusRules
	 * 
	 * @return
	 */

	public String getBusRules() {
		return busRules;
	}

	/**
	 * Method setProjects
	 * 
	 * @param projects
	 */

	public void setProjects(String projects) {
		this.projects = projects;
	}

	/**
	 * Method getProjects
	 * 
	 * @return
	 */

	public String getProjects() {
		return projects;
	}

	/**
	 * Method get_projects
	 * 
	 * @return Returns the _projects.
	 */
	public JComboBox get_projects() {
		if (_projects == null) {
			try {
				_projects = new JComboBox();
				// WMA TT SPR# 618
				_projects.setEditor(new CscProjectComboBoxEditor());

				ArrayList<String> prj = _parent.getProjects(_schema);
				_projects.addItem("");
				for (int i = 0; i < prj.size(); i++) {
					_projects.addItem((prj.get(i) != null) ? prj.get(i)
							.toString().trim() : "NULL");
				}

				_projects.setSelectedIndex(0);
				_projects.setEditable(true);
				_projectsListener = new ActionProject("projects", this, _parent);
				_projects.addItemListener(_projectsListener);
				_projects.setEnabled(true);
			} catch (Exception ioe) {
				_log.error(ioe.getMessage(), ioe);
			}
		}
		return _projects;
	}

	/**
	 * Method get_criteriaLabel
	 * 
	 * @return _crteriaLabel
	 */
	public JLabel get_criteriaLabel() {
		if (_criteriaLabel == null) {
			_criteriaLabel = new JLabel(" Filter Criteria ");
			_criteriaLabel.setToolTipText(getCriteriaInfo());
		}
		return _criteriaLabel;
	}

	/**
	 * Method get_projectLabel
	 * 
	 * @return _projectLabel
	 */
	public JLabel get_projectLabel() {
		if (_projectLabel == null) {
			_projectLabel = new JLabel(" Project:  ");
		}
		return _projectLabel;
	}

	
	/**
	 * Method setProjectsComboEnabled
	 * 
	 * @param flag
	 */
	public void setProjectsComboEnabled(boolean flag) {

		if (_projects == null) {
			return;
		}

		// clear project when disabling
		if (flag) {
			String selPrj = (String) _projects.getSelectedItem();
			if ( selPrj != null )
				selPrj = selPrj.trim();
			setProject(selPrj);
		} else {
			_projects.setSelectedItem(null);
			setProject("");
		}
		_projects.setEnabled(flag);
	}

	/**
	 * Constructor EnvironmentFrame
	 * 
	 * @param env
	 * @param filterType
	 * @param parent
	 * @param desktop
	 * @param filterParms
	 */

	public EnvironmentFrame(EnvironmentElement env, String filterType,
			ProductWizardApplet parent, JDesktopPane desktop,
			NVPair[] filterParms) {

		super(env.getName(), true, true, true, true);
		_env = env;
		_name = _env.getName();
		_schema = _env.getSchema();
		addVetoableChangeListener(this);
		_parent = parent;
		_httpComm = _parent.getHttpComm();
		_bcs = _parent.getBooleanChangeSupport();
		_filter = filterType;
		_filterParms = filterParms;

		_isEntireTableFilter = _filter.equals(EntireTableFilter.FILTER_TYPE);
		_isPromotionFilter = _filter.equalsIgnoreCase(PROMOTION);
		_isApplyChangesFilter = _filter.equalsIgnoreCase(APPLY_CHANGES);


		NVPair nvIter;

//		appUpdate = _parent.getUser().isPermitted(_schema,
//		        _parent.getCurrentCompanyCode(), PolicyConstants.UPDATE);

		// T0103 refactor plan key
		String changesParam = null;
		PlanCriteriaTO planCriteria = null;
		for (NVPair parm : _filterParms) {
			nvIter = parm;
			if (nvIter.getName().trim().equals("changes")) {
				changesParam = nvIter.getValue();
				break;
			}
			if ( parm.getName().equals(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY) ){
				planCriteria = new PlanCriteriaTO(new MapStream(parm.getValue()));
			}
		}

		if (changesParam != null) {
			if (changesParam.trim().equals("only")) {
				_viewMode = AppletConstants.VIEW_CHANGES_ONLY;
			} else if (changesParam.trim().equals("with")) {
				_viewMode = AppletConstants.VIEW_WITH_CHANGES;
			} else if (changesParam.trim().equals("without")) {
				_viewMode = AppletConstants.VIEW_WITHOUT_CHANGES;
			}
		} else if ( planCriteria != null ) {
			if ( planCriteria.isViewChanges() )
				_viewMode = AppletConstants.VIEW_WITH_CHANGES;
			else
				_viewMode = AppletConstants.VIEW_WITHOUT_CHANGES;
		}
		resetTitle(null);
		try {
			if ((_isPromotionFilter || _isApplyChangesFilter)
					&& (_viewMode != 2)) {
				initPromotionComponents();
				// don't let user minimize apply or promote, lest they forget it
				setIconifiable(false);
			} else {
				initComponents();
			}

			setFrameIcon(ImageLoader.getFrameIcon());
			addInternalFrameListener(new EnvFrameListener(this));
			setContentPane(get_efPanel());

			_parent.setFrameBounds(this);
			requestFocus();

		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}

		_changeRecordVector = new Vector<ChangeNodeInfo>();
		_changeRecordHash = new Hashtable();
		_hashForVector = new Hashtable<String, ChangeNodeInfo>();

	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		removeVetoableChangeListener(this);
		cleanupTree();
		cleanupTable();
	}

	public boolean isEntireTableView() {
		return _isEntireTableFilter;
	}

	public boolean isApplyChangesView() {
		return _isApplyChangesFilter;
	}

	/**
	 * Method getEnvFrame
	 * 
	 * @return
	 */

	public EnvironmentFrame getEnvFrame() {
		return this;
	}

	/**
	 * Method setBehavior
	 * 
	 * @param i
	 */

	public void setBehavior(int i) {
		_behavior = i;
	}

	/**
	 * Method getBehavior
	 * 
	 * @return
	 */

	public int getBehavior() {
		return _behavior;
	}

	/**
	 * Method getTableInterface
	 * 
	 * @return
	 */

	public ICscTable getTableInterface() {
		return this;
	}

	/**
	 * Method getTreeInterface
	 * 
	 * @return
	 */

	public ICscTree getTreeInterface() {
		return this;
	}

	/**
	 * Method isReadOnly
	 * 
	 * @return
	 */

	public boolean isReadOnly() {

		if ((_project == null) || (_project.length() == 0)) {
			return true;
		}

		return false;
	}

	/**
	 * Method isCompDesign
	 * 
	 * @return
	 */

	public boolean isCompDesign() {
		return _behavior == AppletConstants.COMP_DESIGNER;
	}

	/**
	 * Method isProdWiz
	 * 
	 * @return
	 */

	public boolean isProdWiz() {
		return _behavior == AppletConstants.PROD_WIZARD;
	}

	/**
	 * Method enableEditing
	 */

	public void enableEditing() {

		boolean b;

		b = ((_tree != null) && _tree.isImportable());
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT, b);

		b = ((_tree != null) && _tree.isT025XImportable());
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_DECLARED_RATES,
				b);

		b = ((_tree != null) && _tree.isT026XImportable());
		_bcs.fireBooleanChange(this,
				AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES, b);

		b = ((_tree != null) && _tree.isT060XImportable());
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_RESERVE_RATES,
				b);

		enableRowEditing();

		b = ((_tree != null) && _tree.isClipBoardDataOk());
		_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE, b);

		if (!(_isApplyChangesFilter || _isPromotionFilter)) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_SAVE, _saveAction
					.isEnabled());
		}

		if (_viewMode == AppletConstants.VIEW_WITHOUT_CHANGES){
			enableWizards(false);
		}else{
			enableWizards(true);
		}
	}

	/**
	 * Method enableRowEditing
	 */

	public void enableRowEditing() {

		if (_table == null) {
			disableRowEditing();
		} else {
			String table = _table.getName();

			if (_sh.isSystemMaintained(table)) {
				disableRowEditing();
			} else {
				boolean b = _table.hasSelection();

				_bcs.fireBooleanChange(this, AppletConstants.BPC_COPY_TABLE, b);
				_bcs.fireBooleanChange(this, AppletConstants.BPC_CUT_TABLE, b);
				_bcs.fireBooleanChange(this, AppletConstants.BPC_DELETE_ROW, b);
				_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TABLE,
						_table.isClipBoardDataOk());
				_bcs.fireBooleanChange(this,
						AppletConstants.BPC_INSERT_ROW_AT_END, true);
			}
		}
	}

	/**
	 * Method disableRowEditing
	 */

	void disableRowEditing() {

		_bcs.fireBooleanChange(this, AppletConstants.BPC_COPY_TABLE, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_CUT_TABLE, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TABLE, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_INSERT_ROW_AT_END,
				false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_DELETE_ROW, false);
	}

	/**
	 * Method disableEditing
	 */

	public void disableEditing() {

		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_DECLARED_RATES,
				false);
		_bcs.fireBooleanChange(this,
				AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_RESERVE_RATES,
				false);

		_bcs.fireBooleanChange(this, AppletConstants.BPC_SAVE, false);

		disableRowEditing();

		_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE, false);

		enableWizards(false);
	}

	/**
	 * Method getWaitCursor
	 * 
	 * @return
	 */

	public WaitCursor getWaitCursor() {
		return _parent.getWaitCursor();
	}

	/**
	 * Method getAction
	 * 
	 * @param id
	 * @return
	 */

	public Action getAction(int id) {
		return _parent.getAction(id);
	}

	/**
	 * Method getBooleanChangeSupport
	 * 
	 * @return
	 */

	public BooleanChangeSupport getBooleanChangeSupport() {
		return _bcs;
	}

	/**
	 * Method getClipboard
	 * 
	 * @return
	 */

	public Clipboard getClipboard() {
		return _parent.getClipboard();
	}

	/**
	 * Method getApplet
	 * 
	 * @return
	 */

	public ProductWizardApplet getApplet() {
		return _parent;
	}

	/**
	 * Method getServerUrl
	 * 
	 * @return
	 */

	public String getServerUrl() {
		return _parent.getServerUrl();
	}

	/**
	 * Method isPromotion
	 * 
	 * @return
	 */

	public boolean isPromotion() {

		if ((getFilterType().equals(PROMOTION) || getFilterType().equals(
				APPLY_CHANGES))
				&& (_viewMode != 2)) {
			return true;
		}
		return false;
	}

	/**
	 * Method getHttpComm
	 * 
	 * @return
	 */

	public HttpComm getHttpComm() {
		return _httpComm;
	}

	/**
	 * Method setCurrentTablename
	 * 
	 * @param name
	 */

	public void setCurrentTablename(String name) {
		_parent.setCurrentTablename(name);
	}

	/**
	 * Method setCurrentSubsetName
	 * 
	 * @param name
	 */

	public void setCurrentSubsetName(String name) {
		_parent.setCurrentSubsetName(name);
	}

	/**
	 * Method setCurrentCompanyCode
	 * 
	 * @param name
	 */

	public void setCurrentCompanyCode(String name) {
		_parent.setCurrentCompanyCode(name);
	}

	/**
	 * Method getPackageName
	 * 
	 * @return
	 */

	public String getPackageName() {
		return _parent.getPackageName();
	}

	/**
	 * Method setPackageName
	 * 
	 * @param packageName
	 */

	public void setPackageName(String packageName) {
		_parent.setPackageName(packageName);
	}

	/**
	 * Method getViewMode
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public String getViewMode() 
	{

		String mode = _parent.getViewMode(_viewMode);
		return mode;
	}

	/**
	 * Method enableSaveButton
	 * 
	 * @param b
	 */

	public void enableSaveButton(boolean b) {

		if (!isPromotion()) {
			_saveAction.setEnabled(b);
			_bcs.fireBooleanChange(this, AppletConstants.BPC_SAVE, b);
		}
	}

	/**
	 * Method enableNextButton
	 * 
	 * @param b
	 */

	public void enableNextButton(boolean b) {
		_nextAction.setEnabled(b);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_NEXT, b);
	}

	/**
	 * Method enablePreviousButton
	 * 
	 * @param b
	 */

	public void enablePreviousButton(boolean b) {
		_previousAction.setEnabled(b);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_PREVIOUS, b);
	}

	public boolean isPreviousButtonEnabled() {
		return _previousAction.isEnabled();
	}
	
	public boolean isNextButtonEnabled() {
		return _nextAction.isEnabled();
	}

	/**
	 * Method getFilterType
	 * 
	 * @return
	 */

	public String getFilterType() {
		return _filter;
	}

	/**
	 * Method getFilterParms
	 * 
	 * @return
	 */

	public NVPair[] getFilterParms() {
		return _filterParms;
	}

	/**
	 * Method getProject
	 * 
	 * @return
	 */

	public String getProject() {
		return _project;
	}

	/**
	 * Method getSchema
	 * 
	 * @return
	 */

	public String getSchema() {
		return _schema;
	}

	/**
	 * Method getPromotionTarget
	 * 
	 * @return
	 */

	public String getPromotionTarget() {
		return _promotionSchema;
	}

	/**
	 * Method setPromotionTarget
	 * 
	 * @param targetSchema
	 */

	public void setPromotionTarget(String targetSchema) {
		_promotionSchema = targetSchema;
	//	appUpdate = _parent.getUser().isPermitted(_promotionSchema,
	//	        _parent.getCurrentCompanyCode(), PolicyConstants.UPDATE);
	//	get_saveWIPButton().setEnabled(appUpdate);
	//	get_promoteButton().setEnabled(appUpdate);
	}

	/**
	 * Method getEnvironmentElement
	 * 
	 * @return
	 */

	public EnvironmentElement getEnvironmentElement() {
		return _env;
	}

	/**
	 * Method getStatusBar
	 * 
	 * @return
	 */

	public JLabel getStatusBar() {
		if (_status == null) {
			_status = new JLabel();
		}
		return _status;
	}

	/**
	 * Method getTreeScrollPane
	 * 
	 * @return
	 */

	public JScrollPane getTreeScrollPane() {
		return _treeScrollPane;
	}

	/**
	 * Method getTableScrollPane
	 * 
	 * @return
	 */

	public JScrollPane getTableScrollPane() {
		return _tableScrollPane;
	}

	/**
	 * Method getTree
	 * 
	 * @return
	 */

	public CscTree getTree() {
		return _tree;
	}

	/**
	 * Method getTable
	 * 
	 * @return
	 */

	public CscTable getTable() {
		return _table;
	}

	public boolean isVerticalView() {
		return (_vtable != null);
	}

	public VerticalTable getVerticalTable() {
		return _vtable;
	}

	/**
	 * Method setProject
	 * 
	 * @param project
	 */

	public void setProject(String project) {

		firePropertyChange(CSCPROP_PROJECT, _project, project);
		_project = project;

		// V1 SPR 89 - don't set editing unless this is current frame
		if ( _parent.getCurrentFrame() == this ) {
			// check for blank project as well as null
			if (_project != null && _project.trim().length() > 0 ) {
				enableEditing();
			} else {
				disableEditing();
			//	if (appUpdate) {
					if ( _viewMode != AppletConstants.VIEW_WITHOUT_CHANGES )
						enableWizards(true);
			//	}
			}
		}
		
		resetTitle(_project);
	}

	/**
	 * Method setViewMode
	 * 
	 * @param mode
	 */

	public void setViewMode(int mode) {

		_viewMode = mode;
	}

	/**
	 * Method copyTree
	 * 
	 * @param clipboard
	 */

	public void copyTree(Clipboard clipboard) {
		_tree.copy(clipboard);
	}

	/**
	 * Method cutTree
	 * 
	 * @param clipboard
	 */

	public void cutTree(Clipboard clipboard) {
		_tree.cut(clipboard);
	}

	/**
	 * Method pasteTree
	 * 
	 * @param clipboard
	 */

	public void pasteTree(Clipboard clipboard) {
		_tree.paste(clipboard);
	}

	/**
	 * Method disassociateSubset
	 * 
	 * @param clipboard
	 */

//	public void disassociateSubset(Clipboard clipboard) {
//		_tree.disassociateSubset(clipboard);
//	}

	/**
	 * Method insertTree
	 * 
	 * @param clipboard
	 */

	public void insertTree(Clipboard clipboard) {
		_tree.insert(clipboard);
	}

	/**
	 * Method save
	 */

	public void save() {

		boolean treeLockBool = _tree.isLockSetOnNode();
		boolean isTableDirty = (_table != null) && _table.isDirty();

		if (getIsPlanAlreadyExists()) {
			CscModalDialog.showError("Please change the plan key of the cloned plan",
					"Void Save Attempt");
			return;
		}

		if (isTableDirty) {
			// WMA TT SPR #259 - swap to horizontal before saving
			if (isVerticalView())
				swapToHorizontalView();
			_table.refreshMenus();
			_table.save();
		}

		if (!treeLockBool && _tree.isDirty() && (_changeRecordVector != null)
				&& (_changeRecordVector.size() > 0)) {
			treeSave();
		} else if (!isTableDirty) {
			CscModalDialog.showError("No Changes Made", "Void Save Attempt");
			enableSaveButton(false);
		}
		isTableDirty = (_table != null) && _table.isDirty();
		if (!(isTableDirty || _tree.isDirty())) {
			enableSaveButton(false);
		}

	}


	/**
	 * Method copyTable
	 * 
	 * @param clipboard
	 */

	public void copyTable(Clipboard clipboard) {
		_table.copy(clipboard);
	}

	/**
	 * Method cutTable
	 * 
	 * @param clipboard
	 */

	public void cutTable(Clipboard clipboard) {
		_table.cut(clipboard);
	}

	/**
	 * Method pasteTable
	 * 
	 * @param clipboard
	 */

	public void pasteTable(Clipboard clipboard) {
		_table.paste(clipboard);
	}

	/**
	 * Method deleteTableRows
	 */

	public void deleteTableRows() {
		_table.deleteRows();
	}

	/**
	 * Method insertRowAfter
	 */

	public void insertRowAfter() {
		_table.insertAfter();
	}

	/**
	 * Method insertRowBefore
	 */

	public void insertRowBefore() {
		_table.insertBefore();
	}

	/**
	 * Method insertAtEnd
	 */

	public void insertAtEnd() {
		_table.insertAfter();
		if (isVerticalView()) {
			int rownum = _table.getSelectedRow();
			if (rownum != -1)
				_vtable.setMainRow(rownum);
		}
	}

	/**
	 * Method undoTree
	 */

	public void undoTree() {
		_tree.undo();
	}

	/**
	 * Method redoTree
	 */

	public void redoTree() {
		_tree.redo();
	}

	/**
	 * Method undoTable
	 */

	public void undoTable() {
		_table.undo();
	}

	/**
	 * Method redoTable
	 */

	public void redoTable() {
		_table.redo();
	}

	/**
	 * Method vetoableChange
	 * 
	 * @param pce
	 * @throws PropertyVetoException
	 */

	public void vetoableChange(PropertyChangeEvent pce)
			throws PropertyVetoException {

		if (pce.getPropertyName().equals(IS_CLOSED_PROPERTY)) {

			if (_actionCancelled) { // this prevents double dialog boxes
				_actionCancelled = false;
				return;
			}

			if ((_isPromotionFilter || _isApplyChangesFilter)
					&& (_viewMode != 2)) {

				doApplyPromoteClosing(pce);

			} else {
				boolean changed = ((Boolean) pce.getNewValue()).booleanValue();

				if (changed) {
					if (!getIsPlanAlreadyExists()) {
						boolean treeChanged = false;
						boolean tableChanged = false;

						if ((_tree != null) && _tree.isDirty()) {
							treeChanged = true;
						}
						if ((_table != null) && _table.isDirty()) {
							tableChanged = true;
						}
						if (((treeChanged && (_changeRecordVector != null) && (_changeRecordVector
								.size() > 0)))
								|| tableChanged) {

							showSaveChangesDialog(pce, treeChanged,
									tableChanged);
						}
					} else if (getIsPlanAlreadyExists()
							|| _tree.isLockSetOnNode()) {

						showChangePlankeyDialog(pce);
					}
				} // end - if changed
			} // end - if promotion or apply

			_parent.rebuildMenuEditTree(); // WMA TT SPR# 208-214
		}
	}

	private void showChangePlankeyDialog(PropertyChangeEvent pce)
			throws PropertyVetoException {

		int confirm = CscModalDialog.askYesNo("The cloned plan's key information is not saved. \nDo you want to continue with the close operation?",
						"Close Frame", CscModalDialog.WARNING_MESSAGE);
		if ( confirm != CscModalDialog.OPTION_YES ) {
			_actionCancelled = true;
			throw new PropertyVetoException("Cancelled", pce);
		}
	}

	private void showSaveChangesDialog(PropertyChangeEvent pce,
			boolean treeChanged, boolean tableChanged)
			throws PropertyVetoException {

		int confirm = CscModalDialog.askYesNoCancel("Save changes to "
				+ getTitle() + "?", "Save Changes", CscModalDialog.QUESTION_MESSAGE);
		if ( confirm == CscModalDialog.OPTION_YES ) {
			if (treeChanged) {
				treeSave();
			}
			if (tableChanged) {
				_table.save();
			}
		} else if ( confirm == CscModalDialog.OPTION_CANCEL ){
			_actionCancelled = true;
			throw new PropertyVetoException("Cancelled", pce);
		}
	}

	private void doApplyPromoteClosing(PropertyChangeEvent pce)
			throws PropertyVetoException {

		int confirm = -1;
		if (_isPromotionFilter) {
			confirm = CscModalDialog.askYesNo("Do you want to cancel the Promotion process? ",
							"Promotion", CscModalDialog.QUESTION_MESSAGE);
		} else if (_isApplyChangesFilter) {
			confirm = CscModalDialog.askYesNo("Do you want to cancel the Apply process? ",
					"Apply Changes", CscModalDialog.QUESTION_MESSAGE);
		}
		
		if ( confirm == CscModalDialog.OPTION_YES ) {
			_parent.getToolsFrame().resetFilterPage(_isPromotionFilter);
			(EnvironmentFrame.this)
					.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
			setPackageName(null);
			// invoke a separate thread to unlock the rows, using
			// 'SwingWorker'
			invokeUnlockRows();
			cleanup();
		} else {
			_actionCancelled = true;
			throw new PropertyVetoException("Cancelled", pce);
		}
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(_exportButton)) {
			_parent.sendBrowserRequest("jsp/rcmExport.jsp", "WIP Export");
		}
	}

	/**
	 * Method removeTable
	 */

	public void removeTable() {

		if (_table != null) {
			if (_table.isDirty()) {
				int confirm = CscModalDialog.askYesNo("Save "	+ _table.getName()
						+ " table changes?", "Save Table Changes", CscModalDialog.QUESTION_MESSAGE);

				if (confirm == CscModalDialog.OPTION_YES) {
					_table.save();
				} else {
					if ((_tree != null) && !_tree.isDirty()) {
						enableSaveButton(false); // SPR2221
					}
					if (_tree.isLockSetOnNode()
							&& (_tree.getSelectedNode())
									.isClonedPlanOrRider()) {
						((DefaultTreeModel) _tree.getModel())
								.removeNodeFromParent(_tree.getSelectedNode());
						_tree.setLockOnNode(false);
					}
				}

				if ((_tree != null) && !_tree.isDirty()) {
					enableSaveButton(false);
				}
			}

			cleanupTable();

		}
	}

	/**
	 * Method buildTable
	 * 
	 * @param input
	 * @param delim
	 * @throws DataException
	 * @throws Exception
	 */

	public void buildTable(StringBuffer input, char delim)
			throws DataException, Exception {
		buildTable(input, delim, Integer.MIN_VALUE);
	}

	/**
	 * Method buildTable
	 * 
	 * @param input
	 * @param delim
	 * @param behavior
	 * @throws DataException
	 * @throws Exception
	 */

	public void buildTable(StringBuffer input, char delim, int behavior)
			throws DataException, Exception {

		long start = System.currentTimeMillis();

		try {

			removeTable();

			_table = new CscTable(input, delim, this, false);

			if (behavior != Integer.MIN_VALUE) {
				_table.setBehavior(behavior);
			}

			// start rpy 04/12/2002 9:57:15 AM spr 2270
			boolean test = (_tree.getSelectedNode())
					.isClonedPlanOrRider();
			// String project = getProject();
			int rows = _table.getRowCount();

			if (test) {
				for (int i = 0; i < rows; i++) {
					Row row = _table.getCscModel().getRow(i);

					row.clearAuditInfo();
				}
			}
			// end rpy 04/12/2002 9:57:15 AM spr 2270

			initTable();
		} finally {
			_log.debug("buildTable msec: "
					+ (System.currentTimeMillis() - start));
		}
	}

	/**
	 * Method setTable
	 * 
	 * @param table
	 * @throws DataException
	 * @throws Exception
	 */

	public void setTable(CscTable table) throws DataException, Exception {

		long start = System.currentTimeMillis();

		try {

			int behavior;

			if (_table != null) {
				behavior = _table.getBehavior();
			} else {
				behavior = Integer.MIN_VALUE;
			}

			removeTable();

			_table = table;

			if (behavior != Integer.MIN_VALUE) {
				_table.setBehavior(behavior);
			}

			initTable();
		} finally {
			_log
					.debug("setTable msec: "
							+ (System.currentTimeMillis() - start));

		}
	}

	private void initTable() {

		_tableScrollPane.getViewport().add(_table);
		addPropertyChangeListener(_table);

		// add row header to table scroll pane
		initRowHeader();
		if (_rowHeader != null) {
			_tableScrollPane.setRowHeaderView(_rowHeader);

			// use table header of row header table for scroll pane corner
			JTableHeader corner = _rowHeader.getTableHeader();
			corner.setReorderingAllowed(false);
			corner.setResizingAllowed(false);
			_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, corner);
		}

		getAction(AppletConstants.BPC_COPY_TABLE).setEnabled(false);

		// don't disable insert new row
		//getAction(AppletConstants.BPC_INSERT_ROW_AT_END).setEnabled(false);
		getAction(AppletConstants.BPC_DELETE_ROW).setEnabled(false);
		// TT wmA SPR 6162 - enable/disable locator here
		boolean enableLocator = !_sh.isTableZeroOrXA(_table.getName()); 
		getAction(AppletConstants.BPC_LOCATOR).setEnabled(enableLocator);
		_parent.getMenuEditTable().setEnabled(true);
		_table.refreshMenus();
	}

	private void initRowHeader() {
		// create a row header linked to main table model
		CscRowHeaderTableModel headerData = new CscRowHeaderTableModel(_table);
		_rowHeader = new JTable(headerData);
		_rowHeader.addMouseListener(new RowHeaderMouseListener(_rowHeader,
				_table));

		LookAndFeel.installColorsAndFont(_rowHeader, "TableHeader.background",
				"TableHeader.foreground", "TableHeader.font");

		_rowHeader.setIntercellSpacing(new Dimension(0, 0));

		resizeRowHeaders();

		_rowHeader.setRowHeight(_table.getRowHeight());
		_rowHeader.setDefaultRenderer(Object.class, new CscRowHeaderRenderer());

		// set header value for use in scroll pane corner
		// no header because we shrink the width too small
		_rowHeader.getTableHeader().getColumnModel().getColumn(0)
				.setHeaderValue("");
	}

	// WMA TT SPR# 829 - Resize row header width based on number of columns.
	public void resizeRowHeaders() {
		Dimension d = _rowHeader.getPreferredScrollableViewportSize();
		int maxRowNum = _table.getModel().getRowCount();
		String sMaxRowNum = Integer.toString(maxRowNum);
		int maxDigits = (sMaxRowNum.length() > 1) ? sMaxRowNum.length() : 2;
		// allow 8 pixels per digit
		d.width = 3 + (maxDigits * 8) + 3;
		_rowHeader.setPreferredScrollableViewportSize(d);
	}

	public void swapToVerticalView() {
		if (isVerticalView())
			return;

		if (_table.getRowCount() < 1) {
			CscModalDialog.showInfo("Vertical View requires at least one row to display.",
					"Vertical View");
			return;
		}

		try {
			_table.stopCellEditing(); // WMA TT SPR #258
			if (_table.getSelectedRow() == -1)
				_table.setRowSelectionInterval(0, 0);
			int selectedRow = _table.getSelectedRow();
			_vtable = new VerticalTable(_table, selectedRow, this);
			setPagingButtons(true);
			_previousWasEnabled = _previousAction.isEnabled();
			_nextWasEnabled = _nextAction.isEnabled();
			enablePreviousButton((selectedRow > 0) || _previousWasEnabled);
			enableNextButton((selectedRow < (_table.getRowCount() - 1))
					|| _nextWasEnabled);

			_table.removeScrollPaneMouseListener();
			_tableScrollPane.getViewport().remove(_table);
			_tableScrollPane.setRowHeaderView(null);
			_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, null);

			_tableScrollPane.getViewport().add(_vtable);

			// add row header to table scroll pane
			if (_vrowHeader == null)
				initVerticalRowHeader();
			if (_vrowHeader != null) {
				_tableScrollPane.setRowHeaderView(_vrowHeader);

				// use table header of row header table for scroll pane corner
				JTableHeader corner = _vrowHeader.getTableHeader();
				corner.setReorderingAllowed(false);
				corner.setResizingAllowed(false);
				_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER,
						corner);
			}
			_table.refreshMenus();
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	public void swapToHorizontalView() {
		if (isVerticalView()) {
			if (_vrowHeader != null) {
				VerticalRowHeaderTableModel model = (VerticalRowHeaderTableModel) _vrowHeader
						.getModel();
				model.cleanup();
				_tableScrollPane.setRowHeader(null);
				_vrowHeader = null;
			}
			_vtable.cleanup();
			_tableScrollPane.setRowHeaderView(null);
			_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, null);
			_tableScrollPane.getViewport().remove(_vtable);
			_vtable = null;
			setPagingButtons(false);
			enablePreviousButton(_previousWasEnabled);
			enableNextButton(_nextWasEnabled);

			_tableScrollPane.getViewport().add(_table);
			_table.addScrollPaneMouseListener();

			// add row header to table scroll pane
			if (_rowHeader != null) {
				_tableScrollPane.setRowHeaderView(_rowHeader);

				// use table header of row header table for scroll pane corner
				JTableHeader corner = _rowHeader.getTableHeader();
				corner.setReorderingAllowed(false);
				corner.setResizingAllowed(false);
				_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER,
						corner);
			}
			_table.refreshMenus();
		}
	}

	private void initVerticalRowHeader() {
		// create a row header linked to main table model
		VerticalRowHeaderTableModel headerData = new VerticalRowHeaderTableModel(
				_vtable);
		_vrowHeader = new JTable(headerData);
		// T0114 - add mouse motion listener
		VerticalRowHeaderMouseListener mouseListener =
			new VerticalRowHeaderMouseListener(_vrowHeader, _vtable);
		_vrowHeader.addMouseListener(mouseListener);
		_vrowHeader.addMouseMotionListener(mouseListener);

		LookAndFeel.installColorsAndFont(_vrowHeader, "TableHeader.background",
				"TableHeader.foreground", "TableHeader.font");

		_vrowHeader.setIntercellSpacing(new Dimension(0, 0));

		Dimension d = _vrowHeader.getPreferredScrollableViewportSize();

		d.width = headerData.getPreferredWidth() + 5;
		_vrowHeader.setPreferredScrollableViewportSize(d);

		_vrowHeader.setRowHeight(_table.getRowHeight());
		_vrowHeader.setDefaultRenderer(Object.class,
				new VerticalRowHeaderRenderer());

		// set header value for use in scroll pane corner
		_vrowHeader.getTableHeader().getColumnModel().getColumn(0)
				.setHeaderValue("");

		_vrowHeader.setRowSelectionAllowed(false);
	}

	// used at the table level but kept sticky at the frame level
	public boolean useDBColNames() {
		return _useDBColNames;
	}

	public void setUseDBColNames(boolean use) {
		_useDBColNames = use;
	}

	public void rebuildVertRowHeader() {
		if (isVerticalView()) {
			_tableScrollPane.setRowHeaderView(null);
			_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, null);
			if (_vrowHeader != null) {
				VerticalRowHeaderTableModel model = (VerticalRowHeaderTableModel) _vrowHeader
						.getModel();
				model.cleanup();
				_tableScrollPane.setRowHeader(null);
				_vrowHeader = null;
			}

			initVerticalRowHeader();
			if (_vrowHeader != null) {
				_tableScrollPane.setRowHeaderView(_vrowHeader);

				// use table header of row header table for scroll pane corner
				JTableHeader corner = _vrowHeader.getTableHeader();
				corner.setReorderingAllowed(false);
				corner.setResizingAllowed(false);
				_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER,
						corner);
			}
		}
	}

	/**
	 * Method removeTree
	 */

	public void removeTree() {

		if (_tree != null) {
			if (_tree.isDirty()) {
				int confirm = CscModalDialog.askYesNo("Save tree changes to " + getTitle() + "?",
						"Save Tree Changes", CscModalDialog.QUESTION_MESSAGE);

				if (confirm == CscModalDialog.OPTION_YES) {
					treeSave();
				}
			}

			cleanupTree();
		}
	}

	/**
	 * Method buildTree
	 * 
	 * @param input
	 * @param delim
	 * @throws Exception
	 */

	public void buildTree(StringBuffer input, char delim) throws Exception {
		buildTree(input, delim, Integer.MIN_VALUE);
	}

	/**
	 * Method buildTree
	 * 
	 * @param input
	 * @param delim
	 * @param behavior
	 * @throws Exception
	 */

	public void buildTree(StringBuffer input, char delim, int behavior)
			throws Exception {

		long start = System.currentTimeMillis();

		removeTree();

		_tree = new CscTree(input, delim, this);

		if (behavior != Integer.MIN_VALUE) {
			_tree.setBehavior(behavior);
		}

		CscTreeNode root = (CscTreeNode) _tree.getModel().getRoot();

		_tree.setAutoExpanding(true);
		if (_isEntireTableFilter || _isPromotionFilter || _isApplyChangesFilter) {
			_tree.putClientProperty("JTree.lineStyle", "Angled");

			// To Expand the Tree to last leaf
			_tree
					.scrollPathToVisible(new TreePath(root.getLastLeaf()
							.getPath()));
		} else {
			CscTreeNode child = (CscTreeNode) root.getFirstChild();

			_tree.scrollPathToVisible(new TreePath(((CscTreeNode) child
					.getFirstChild()).getPath()));
		}
		_tree.setAutoExpanding(false);

		_treeScrollPane.getViewport().add(_tree);
		addPropertyChangeListener(_tree);

		if (!(_isApplyChangesFilter || _isPromotionFilter)) {
			_saveAction.setEnabled(false);
		}
		_log.debug("buildTree msec: " + (System.currentTimeMillis() - start));

	}

	/**
	 * Method setTree
	 * 
	 * @param tree
	 * @param behavior
	 * @throws Exception
	 */

	public void setTree(CscTree tree, int behavior) throws Exception {

		long start = System.currentTimeMillis();

		removeTree();

		_tree = tree;

		if (behavior != Integer.MIN_VALUE) {
			_tree.setBehavior(behavior);
		}

		CscTreeNode root = (CscTreeNode) _tree.getModel().getRoot();

		_tree.setAutoExpanding(true);
		if (_isEntireTableFilter || _isPromotionFilter || _isApplyChangesFilter) {
			_tree.putClientProperty("JTree.lineStyle", "Angled");

			// To Expand the Tree to last leaf
			_tree
					.scrollPathToVisible(new TreePath(root.getLastLeaf()
							.getPath()));
		} else {
			CscTreeNode child = (CscTreeNode) root.getFirstChild();

			_tree.scrollPathToVisible(new TreePath(((CscTreeNode) child
					.getFirstChild()).getPath()));
		}
		_tree.setAutoExpanding(false);

		_treeScrollPane.getViewport().add(_tree);
		addPropertyChangeListener(_tree);

		if (!(_isApplyChangesFilter || _isPromotionFilter)) {
			_saveAction.setEnabled(false);
		}

		_log.debug("setTree msec: " + (System.currentTimeMillis() - start));

	}

	private void cleanupTree() {

		if (_tree != null) {
			removePropertyChangeListener(_tree);
			_treeScrollPane.getViewport().remove(_tree);
			_tree.cleanup();
			_tree = null;
		}
	}

	/**
	 * Method cleanupTable
	 */

	public void cleanupTable() {

		if (_table != null) {
			// clean up row header as well
			if (_rowHeader != null) {
				CscRowHeaderTableModel model = (CscRowHeaderTableModel) _rowHeader
						.getModel();
				model.cleanup();
				_tableScrollPane.setRowHeader(null);
				_rowHeader = null;
			}
			removePropertyChangeListener(_table);
			_tableScrollPane.getViewport().remove(_table);
			_table.cleanup();
			_table = null;
			// WMA TT SPR# 208-214
			getAction(AppletConstants.BPC_COPY_TABLE).setEnabled(false);
			getAction(AppletConstants.BPC_INSERT_ROW_AT_END).setEnabled(false);
			getAction(AppletConstants.BPC_DELETE_ROW).setEnabled(false);
			getAction(AppletConstants.BPC_LOCATOR).setEnabled(false);
		}

		if (_vtable != null) {
			// clean up row header as well
			if (_vrowHeader != null) {
				VerticalRowHeaderTableModel model = (VerticalRowHeaderTableModel) _vrowHeader
						.getModel();
				model.cleanup();
				_tableScrollPane.setRowHeader(null);
				_vrowHeader = null;
			}
			removePropertyChangeListener(_vtable);
			_tableScrollPane.getViewport().remove(_vtable);
			_vtable.cleanup();
			_vtable = null;

			setPagingButtons(false);
		}
		_parent.getMenuEditTable().setEnabled(false);
	}

	protected void enableWizards(boolean b) {

		if (_parent.getAction(AppletConstants.BPC_ADD_NEW_LOB) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_ADD_NEW_LOB, b);
		}
		if (_parent.getAction(AppletConstants.BPC_ADD_NEW_FUND) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_ADD_NEW_FUND, b);
		}
		if (_parent.getAction(AppletConstants.BPC_BILLDATE_DIRECT) != null) {
			_bcs
					.fireBooleanChange(this,
							AppletConstants.BPC_BILLDATE_DIRECT, b);
		}
		if (_parent.getAction(AppletConstants.BPC_BILLDATE_PAC) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_BILLDATE_PAC, b);
		}
		if (_parent.getAction(AppletConstants.BPC_UPDATE_RESERVE_INT_RATES) != null) {
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_UPDATE_RESERVE_INT_RATES, b);
		}
		if (_parent.getAction(AppletConstants.BPC_UPDATE_ANNUAL_STMT_RATES) != null) {
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_UPDATE_ANNUAL_STMT_RATES, b);
		}
		if (_parent.getAction(AppletConstants.BPC_CLONE_PLAN) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_CLONE_PLAN, b);
		}
		if (_parent.getAction(AppletConstants.BPC_CLONE_PAYOUT_PLAN) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_CLONE_PAYOUT_PLAN,
					b);
		}
		if (_parent.getAction(AppletConstants.BPC_CLONE_RIDER) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_CLONE_RIDER, b);
		}
		if (_parent.getAction(AppletConstants.BPC_UPDATE_INT_RATES) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_UPDATE_INT_RATES,
					b);
		}
		// WMA-PH1-SPR-1322 Adding Condition to enable Allocation Model
		// option only when View is Rules with Changes.
		if (_viewMode == 0) {
			if (_parent.getAction(AppletConstants.BPC_ALLOC_MODEL_WIZ) != null) {
				_bcs.fireBooleanChange(this,
						AppletConstants.BPC_ALLOC_MODEL_WIZ, b);
			}
			if (_parent.getAction(AppletConstants.BPC_ALLOC_MODEL_PAYOUT_WIZ) != null) {
				_bcs.fireBooleanChange(this,
						AppletConstants.BPC_ALLOC_MODEL_PAYOUT_WIZ, b);
			}
		}
		if (_parent.getAction(AppletConstants.BPC_AVAIL_FUNDS_WIZ) != null) {
			_bcs
					.fireBooleanChange(this,
							AppletConstants.BPC_AVAIL_FUNDS_WIZ, b);
		}
		if (_parent.getAction(AppletConstants.BPC_AVAIL_FUNDS_PAYOUT_WIZ) != null) {
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_AVAIL_FUNDS_PAYOUT_WIZ, b);
		}
		// ENH992
		if (_parent.getAction(AppletConstants.BPC_UNREG_SUBSETS_WIZ) != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_UNREG_SUBSETS_WIZ, b);
		}

	}

	/**
	 * Method resetTitle
	 * 
	 * @param project
	 */

	public void resetTitle(String project) {

		StringBuffer sb = new StringBuffer(80);

		sb.append(_name);

		if ((project != null) && (project.length() > 0)) {
			sb.append(": ");
			sb.append(project.toUpperCase());
		}

		if (_viewMode != AppletConstants.VIEW_CHANGES_ONLY) {
			sb.append(" [");

			if(!_isEntireTableFilter){
				for (NVPair parm : _filterParms) {	
					if ( parm.getName().equals(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY) ){
						PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(parm.getValue()));
						if ( planCriteria.getCompanyCode().length() > 0 )
							sb.append(planCriteria.getCompanyCode()).append(", ");
						if ( planCriteria.getProductCode().length() > 0 )
							sb.append(planCriteria.getProductCode()).append(", ");
						if ( planCriteria.getPlanCode().length() > 0 )
							sb.append(planCriteria.getPlanCode()).append(", ");
						if ( planCriteria.getIssueState().length() > 0 )
							sb.append(planCriteria.getIssueState()).append(", ");
						if ( planCriteria.getLineOfBusiness().length() > 0 )
							sb.append(planCriteria.getLineOfBusiness()).append(", ");
						if ( planCriteria.getEffectiveDate().length() > 0 )
							sb.append(planCriteria.getEffectiveDate()).append(", ");
						continue;
					}

					if (parm.getName().equals("orphans") ){ 
						if (parm.getValue().equals("true")){ 
							sb.append("Show orphan subsets");
							sb.append(", ");
						}
					}
				}
			}else{
				for (NVPair parm : _filterParms) {
					if ( parm.getName().equals("company") ){
						if(parm.getValue().length() > 0 )
							sb.append(parm.getValue());
					}
				}
			}
			int index = sb.lastIndexOf(",");
			if (index!=-1){
				sb = sb.deleteCharAt(index);
				int index2 = sb.lastIndexOf(" ");
				if (index2!=-1)
					sb = sb.deleteCharAt(index2);
			}
			sb.append("]");
		}

		String viewStr = "";

//		if (project != null) {
			String tabType = null;

			if (_isEntireTableFilter) {
				tabType = "Entire Table:";
			} else {
				tabType = "Business Rule Search:";
			}

			switch (_viewMode) {

				case AppletConstants.VIEW_WITH_CHANGES:
					viewStr = tabType + " "
							+ AppletConstants.RULES_WITH_CHANGES;
					break;
				case AppletConstants.VIEW_WITHOUT_CHANGES:
					viewStr = tabType + " " + AppletConstants.RULES;
					break;
				case AppletConstants.VIEW_CHANGES_ONLY:
					viewStr = "Changes Only";
					break;
			}
			setTitle(viewStr + " " + sb.toString());
//		} else {
//			setTitle(sb.toString());
//		}

	}

	/**
	 * @return Returns the _efPanel.
	 */
	// ENH960 - add report button
	public JPanel get_efPanel() {
		if (_efPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("pgUpButton", get_pageUpButton());
			compMap.put("pgDnButton", get_pageDownButton());
			compMap.put("splitPanel", get_splitPane());
			compMap.put("statusBar", getStatusBar());

			// separate changes only from other frames
			//     Also, no export/report in apply or promote
			if ( _viewMode == AppletConstants.VIEW_CHANGES_ONLY ) {
				compMap.put("projLbl", get_projectLabel());
				compMap.put("projCombo", get_projects());
				compMap.put("saveButton", get_saveButton());
				compMap.put("exportButton", get_exportButton());
				compMap.put("reportButton", get_reportButton());
				compMap.put("filterLabel", get_criteriaLabel());

				_efPanel = PanelBuilderFactory.createPanel(getClass()
						.getResource("EnvironmentFrame_ChangesOnly.pls.txt"), compMap);
			} else if (_isApplyChangesFilter) {

				compMap.put("applyButton", get_applyButton());

				_efPanel = PanelBuilderFactory
						.createPanel(getClass().getResource(
								"EnvironmentFrame_Apply.pls.txt"), compMap);

			} else if (_isPromotionFilter) {

				compMap.put("saveWIPButton", get_saveWIPButton());
				compMap.put("promoteButton", get_promoteButton());

				_efPanel = PanelBuilderFactory.createPanel(getClass()
						.getResource("EnvironmentFrame_Promote.pls.txt"),
						compMap);

			} else {
				compMap.put("projLbl", get_projectLabel());
				compMap.put("projCombo", get_projects());
				compMap.put("saveButton", get_saveButton());
				compMap.put("filterLabel", get_criteriaLabel());

				_efPanel = PanelBuilderFactory.createPanel(getClass()
						.getResource("EnvironmentFrame.pls.txt"), compMap);

			}
		}
		return _efPanel;
	}

	// export button no longer uses BPC_EXPORT action
	public JButton get_exportButton() {
		if (_exportButton == null) {
			_exportButton = new JButton("Export...");
			_exportButton.addActionListener(this);
			_exportButton.setEnabled(true);
		}
		return _exportButton;
	}

	private JButton get_reportButton() {
		if (_reportButton == null) {
			_reportButton = new JButton("Report");
			_reportButton.setAction(getAction(AppletConstants.BPC_REPORT));
			//_reportButton.setEnabled(true);
		}
		return _reportButton;
	}

	private JButton get_applyButton() {
		if (_applyButton == null) {
			_applyButton = new JButton("Apply Changes");
			_applyButton
					.setAction(getAction(AppletConstants.BPC_PROMOTE_CHANGES));
			//_applyButton.setEnabled(appUpdate);
			_applyButton.addKeyListener(new EnvKeyListener(this));
		}
		return _applyButton;
	}

	private JButton get_promoteButton() {
		if (_promoteButton == null) {
			_promoteButton = new JButton("Promote Changes");
			_promoteButton.setAction(getAction(AppletConstants.BPC_PROMOTION));
		//	_promoteButton.setEnabled(appUpdate);
			_promoteButton.addKeyListener(new EnvKeyListener(this));
		}
		return _promoteButton;
	}

	private JButton get_saveWIPButton() {
		if (_saveWIPButton == null) {
			_saveWIPButton = new JButton("Save To WIP");
			_saveWIPButton
					.setToolTipText("Stop this promotion, and save package to Work-In-Progress");
			_saveWIPButton.setAction(getAction(AppletConstants.BPC_SAVE_WIP));
		//	_saveWIPButton.setEnabled(appUpdate);
		}
		return _saveWIPButton;
	}

	private JButton get_saveButton() {
		if (_saveButton == null) {
			_saveButton = new JButton("Save");
			_saveAction = new ActionSave("Save", _parent);
			_saveButton.setAction(_saveAction);
		}
		return _saveButton;
	}

	private JSplitPane get_splitPane() {
		if (_splitPane == null) {
			_splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
					getTreeScrollPane(), getTableScrollPane());
			_splitPane.setOneTouchExpandable(true);
			_splitPane.setResizeWeight(.15D); // WMA TT SPR# 217
			_splitPane.setDividerLocation(250 + _splitPane.getInsets().left);// WMA-PH1
			// SPR
			// #641
		}
		return _splitPane;
	}

	/**
	 * @return Returns the _efScroll.
	 */
	public JScrollPane get_efScroll() {
		if (_efScroll == null) {
			_efScroll = new JScrollPane(get_efPanel());
		}
		return _efScroll;
	}

	private void initComponents() throws Exception {

		boolean showProject = true;
		if ( _viewMode == AppletConstants.VIEW_WITHOUT_CHANGES ||
				(_isApplyChangesFilter && (_viewMode != AppletConstants.VIEW_CHANGES_ONLY)) ) {
			showProject = false;
		}
		get_projectLabel().setVisible(showProject);
		get_projects().setVisible(showProject);
		get_saveButton().setVisible(showProject);
		
		/*
		if (_viewMode == AppletConstants.VIEW_WITHOUT_CHANGES)
			get_projectLabel().setVisible(false);
		else
			get_projectLabel().setVisible(true);

		if (_viewMode == AppletConstants.VIEW_WITHOUT_CHANGES)
			get_projects().setVisible(false);
		else
			get_projects().setVisible(true);

		if (_viewMode != AppletConstants.VIEW_WITHOUT_CHANGES)
			get_saveButton().setVisible(true);
		else
			get_saveButton().setVisible(false);
		*/
		
		if (!(getFilterType().trim().equals(Constants.ENTIRE_TABLE)
				|| getFilterType().trim().equals("whereused") || getViewMode()
				.trim().equals("without"))) {
			get_criteriaLabel().setVisible(true);
		} else
			get_criteriaLabel().setVisible(false);

		_parent.rebuildMenuEditTree(); // WMA TT SPR# 208-214

		// get_efScroll();

	}

	private void initPromotionComponents() throws Exception {
		setTitle(_filter);
		// get_efScroll();
	}

	/**
	 * Method planSummary
	 * 
	 * @param treeNode
	 */

	public void planSummary(CscTreeNode treeNode) {

		if ((treeNode.getPlanType() != null)
				&& (treeNode.getPlanType().equalsIgnoreCase("B") || treeNode
						.getPlanType().equalsIgnoreCase("W"))) {

			try {
				String url = _parent.getServerUrl();
				// String servlet = "servlet/AdvPlanSummaryServlet";
				String urlSuffix = HttpComm.urlSuffix;

				// WMA TT SPR #132
				Date dt = new Date();
				SimpleDateFormat fmt = new SimpleDateFormat(
						Constants.DB_DATE_FORMAT);
				String sdate = fmt.format(dt);
				// refactor plan key.
				NVPair parms[] = getParameters(treeNode, sdate);
				_parent.sendBrowserRequest(getURLObject(url, urlSuffix, parms), "Plan Summary");
			} catch (Exception e) {
				_log.error(e.getMessage(), e);
			}
		} else {
			CscModalDialog.showInfo("Plan Summary is only available for Base and Payout Plans.",
					"Plan Summary");
		}

	}

	
	private NVPair[] getParameters(CscTreeNode treeNode, String declIntDate) {
		ArrayList<NVPair> al = new ArrayList<NVPair>();
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(treeNode.getPlanRow());
		
	   	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream()));

	   	if (declIntDate != null) {
			al.add(new NVPair("declIntRateEffDate", declIntDate));
		}
		
	   	al.add(new NVPair(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true"));
		al.add(new NVPair(Actions.ACTION, Actions.PlanSummaryAction));
		
		NVPair nvp[] = new NVPair[al.size()];
		
		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}
		
		return nvp;
	}
	// refactor plan key.
	/*
	private NVPair[] getParameters(String company, String product, String plan,
			String lob, String state, String effDate, String declIntDate) {

		ArrayList al = new ArrayList();

		if (company != null) {
			al.add(new NVPair("company", company));
		}

		if (product != null) {
			al.add(new NVPair("product", product));
		}

		if (plan != null) {
			al.add(new NVPair("plan_code", plan));
		}

		if (lob != null) {
			al.add(new NVPair("lob", lob));
		}

		if (state != null) {
			al.add(new NVPair("issue_state", state));
		}

		if (effDate != null) {
			al.add(new NVPair("eff_date", effDate));
		}

		if (declIntDate != null) {
			al.add(new NVPair("declIntRateEffDate", declIntDate));
		}

		al.add(new NVPair(Actions.ACTION, Actions.PlanSummaryAction));

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = (NVPair) al.get(i);
		}

		return nvp;
	}
	*/

	private URL getURLObject(String serverURL, String file, NVPair[] parms)
			throws MalformedURLException, UnsupportedEncodingException {

		StringBuffer sb = new StringBuffer().append(serverURL).append(file);
		String completeURL = addFormParms(sb, parms);
		URL urlObject = new URL(completeURL);

		return urlObject;
	}

	private String addFormParms(StringBuffer sb, NVPair[] parms)
			throws UnsupportedEncodingException {

		sb.append("?");
		sb.append(URLEncoder.encode("environment", "UTF-8"));
		sb.append("=");
		sb.append(URLEncoder.encode(_schema, "UTF-8"));
		if (parms != null) {
			for (NVPair parm : parms) {
				String name = parm.getName();
				String value = parm.getValue();

				sb.append("&");
				sb.append(URLEncoder.encode(name, "UTF-8"));
				sb.append("=");
				sb.append(URLEncoder.encode(value, "UTF-8"));
			}
		}
		return sb.toString();
	}

	/**
	 * Method whereUsed
	 * 
	 * @param treeNode
	 */

	// ENH885 - change args such that method can be called from tree or ET view table
	public void whereUsed(PlanCriteriaTO planCriteria, String display) {
		whereUsed(planCriteria, display, _env);
	}

	/**
	 * Method addDataToChangeRecord
	 * 
	 * @param ChangeData
	 */

	public void addDataToChangeRecord(Vector<Object> ChangeData) {

		ChangeNodeInfo chngNodeInfo = null;
		String hashKey = "";
		int vectIndex;

		if (ChangeData != null) {
			ChangeData.elementAt(0).toString();
			hashKey = ChangeData.elementAt(1).toString();
			chngNodeInfo = (ChangeNodeInfo) ChangeData.elementAt(2);

			ChangeNodeInfo fromHash;

			if (!_hashForVector.containsKey(hashKey)) {
				_changeRecordVector.add(chngNodeInfo);
				_hashForVector.put(hashKey, chngNodeInfo);
			} else {
				fromHash = _hashForVector.get(hashKey);
				if (chngNodeInfo.getHashEntryKey().trim().equals(
						fromHash.getHashEntryKey().trim())
						&& (chngNodeInfo.getOperation() == ChangeNodeInfo.DELETE)
						&& (fromHash.getOperation() == ChangeNodeInfo.INSERT)
						&& (_changeRecordVector.size() > 0)) {

					vectIndex = _changeRecordVector.indexOf(fromHash);
					_changeRecordVector.removeElementAt(vectIndex);
					_hashForVector.remove(hashKey);
				} else if (chngNodeInfo.getHashEntryKey().trim().equals(
						fromHash.getHashEntryKey().trim())
						&& (chngNodeInfo.getOperation() == ChangeNodeInfo.INSERT)
						&& (fromHash.getOperation() == ChangeNodeInfo.DELETE)
						&& (_changeRecordVector.size() > 0)) {
					vectIndex = _changeRecordVector.indexOf(fromHash);
					_changeRecordVector.removeElementAt(vectIndex);
					_hashForVector.remove(hashKey);
				}
			}
		}

	}

	/**
	 * Method treeClonePlanSave
	 * 
	 * @param tree
	 * @param treeNode
	 * @return
	 */

//	public TreeSaveResponse treeClonePlanSave(CscTree tree, CscTreeNode treeNode) {
//
//		return (_parent.treeClonePlanSave(tree, treeNode, oldPlanNode,
//				getProject(), getSchema()));
//	}

	/**
	 * Method printRecordVector
	 */

	public void printRecordVector() {

		for (int i = 0; i < _changeRecordVector.size(); i++) {
			_log.debug(_changeRecordVector.elementAt(i));
		}

	}

	/**
	 * Method treeSave
	 */

	public void treeSave() {

		ChangeNodeInfo changeNodeInfo;
		CscTreeNode treeNode;

		sb = new StringBuffer();
		sb.append(Actions.SaveToWipAction).append(Constants.EOL);
		int delIndex, nextPos;
		String planKeyInfo = "", cmpyCode = "";

		if ((_changeRecordVector != null) && (_changeRecordVector.size() > 0)) {
			changeNodeInfo = _changeRecordVector.elementAt(0);
			planKeyInfo = changeNodeInfo.getPlanKeyInfo();
			planKeyInfo = planKeyInfo.trim();
			delIndex = planKeyInfo.indexOf("|");

			if (delIndex != -1) {
				cmpyCode = planKeyInfo.substring(0, delIndex);
				nextPos = ++delIndex;
				delIndex = planKeyInfo.indexOf("|", nextPos);
			}
		}

		sb.append(Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE);
		sb.append(Constants.HTAB);
		sb.append(PlanRowTO.PLAN_ROW_KEYS);
		sb.append(Constants.HTAB);
		sb.append(Constants.TABLE_ZERO_NAME);
		sb.append(Constants.HTAB);
		sb.append(Constants.TABLE_ZERO_ID);
		sb.append("\n");
		sb.append(_env.getSchema());
		sb.append(Constants.HTAB);
		sb.append(cmpyCode);
		sb.append(Constants.HTAB);
		sb.append("");
		sb.append(Constants.HTAB);
		sb.append(getProject());
		sb.append(Constants.HTAB);
		sb.append(_parent.getUserId());
		sb.append("\n");

		for (int lcChangeVect = 0; lcChangeVect < _changeRecordVector.size(); lcChangeVect++) {
			changeNodeInfo = _changeRecordVector
					.elementAt(lcChangeVect);
			treeNode = changeNodeInfo.getNode();
			if (treeNode.hasAuditInfo()) {
				sb.append(Constants.TABLE_ATTR_INSERT
						| Constants.TABLE_ATTR_HAS_AUDIT_INFO);
			} else {
				sb.append(Constants.TABLE_ATTR_INSERT);
			}
			sb.append(Constants.HTAB);
			if (changeNodeInfo.getOperation() == 1) {
				sb.append(Constants.INSERT_OPERATION);
			} else if (changeNodeInfo.getOperation() == 4) {
				sb.append(Constants.DELETE_OPERATION);
			} else if (changeNodeInfo.getOperation() == 2) {
				sb.append(Constants.UPDATE_OPERATION);
			}
			sb.append(Constants.HTAB);
			sb.append("-1");
			sb.append(Constants.HTAB);

			// refactor plan key.
			sb.append(treeNode.getPlanRow().getProductPrefix());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getPlanRow().getPlanRowKey("\t"));
			/*
			sb.append(treeNode.getCompanyCode());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getProductPrefix());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getProductSuffix());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getPlanCode());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getIssueState());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getLOB());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getEffectiveDate());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getPlanType());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getTableId());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getTableVariance());
			sb.append(Constants.HTAB);
			sb.append(treeNode.getTableSubset());
			*/
			sb.append(Constants.HTAB);
			sb.append(Constants.TREE_ALL_ONES);
			sb.append(Constants.HTAB);
			if (changeNodeInfo.getOperation() == 2) {
				sb.append(changeNodeInfo.getDestPlanKeyInfo());
			} else {
				sb.append(changeNodeInfo.getPlanKeyInfo());
			}
			sb.append("\n");
		}
		try {

			_httpComm.addStreamData(sb.toString(), false);
			StringBuffer results = new StringBuffer(4096);
			int rc = _httpComm.postStream(results, true);

			if (rc == 200) {
				enableSaveButton(false);
				_tree.setDirtyTree(false);
				parseResults(results);
			} else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Error saving the tree changes");
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError(_httpComm.getMessage(),"Error saving tree changes");
		} finally {
			_changeRecordVector.clear();
			_changeRecordHash.clear();
			_hashForVector.clear();
			_tree.setDirtyTree(false); // SPR2221
		}

	}

	// handle "more..." in error lines
	private void parseResults(StringBuffer results) throws IOException {

		int start, end;
		String line;
		BufferedReader br = new BufferedReader(new StringReader(results
				.toString()));
		StringBuffer sb = new StringBuffer(
				"Tree save encountered the following error(s):"
						+ Constants.SEOL);
		String errorMessage = null;
		String messages = null;

		line = br.readLine();

		end = line.indexOf(Constants.HTAB);
		int errorCount = Integer.parseInt(line.substring(0, end));
		int count = 1;

		start = ++end;
		errorMessage = line.substring(start);

		if (errorCount != -1) {
			while ((line = br.readLine()) != null) {
				// parse key
				end = line.indexOf(Constants.HTAB);
				String errorInd = line.substring(0, end);

				start = ++end;
				end = line.indexOf(Constants.HTAB, start);
				//Integer.parseInt(line.substring(start, end));

				start = ++end;
				String result = line.substring(start);

				if (!errorInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE)) {
					sb.append("Row " + count + ": " + result + Constants.SEOL);
				}
				count++;
			}
		}
		messages = sb.toString();
		sb = null;
		if (errorCount == 0) {
			CscModalDialog.showInfo("Tree Changes saved successfully", "Save Successful");
		} else if (errorCount == -1) {
			CscModalDialog.showInfo(errorMessage, "Tree Save Unsuccessful");
		} else {
			// T0093 - save is all or nothing now.  No "Success with errors".
			CscModalDialog.showInfo(messages, "Tree Save Unsuccessful");
		}

		br.close();
	}

	/**
	 * Method validatePlan
	 * 
	 * @param treeNode
	 */

	public void validatePlan(CscTreeNode treeNode) {
	
		try {

			StringBuffer selProjects = new StringBuffer();
			Vector<String> projVector = getProjectsAsVector(selProjects);
			if (!projVector.isEmpty()) {
				ProjectsDialog pd = new ProjectsDialog(this,
						getProjectsAsVector(selProjects), selProjects);
				boolean cancelled = pd.show();
				if (cancelled)
					return;
				selProjects = pd.getSelectedProjects();
			}
			
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(treeNode.getPlanRow());
			planCriteria.setEnvironment(getSchema());
			planCriteria.setUserName(_parent.getUserId());
			planCriteria.setProjects(selProjects.toString());
				
			NVPair[] parms = new NVPair[3];
			parms[0] = new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			parms[1] = new NVPair(Actions.ACTION, Actions.ValidatePlanAction);
			parms[2] = new NVPair(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true");

			_parent.sendBrowserRequest(getURLObject(getApplet().getServerUrl(), HttpComm.urlSuffix, parms), "Plan validation");
					

		} catch (Exception malFormedException) {
			_log.error(malFormedException.getMessage(), malFormedException);
		}
	}

	/**
	 * Method validateCompany
	 * 
	 * @param treeNode
	 */

	public void validateCompany(CscTreeNode treeNode) {
		String prjList = "";

		// pop message
		int userSelection = CscModalDialog.askYesNo("This action will validate the pointers for all the plans in the company you have selected. Do you want to continue?",
						"Validate Company", CscModalDialog.QUESTION_MESSAGE);

		if (userSelection == CscModalDialog.OPTION_YES) {
			try {

				StringBuffer selProjects = new StringBuffer();
				Vector<String> projVector = getProjectsAsVector(selProjects);
				if (!projVector.isEmpty()) {
					ProjectsDialog pd = new ProjectsDialog(this,
							getProjectsAsVector(selProjects), selProjects);
					boolean cancelled = pd.show();
					if (cancelled)
						return;
					selProjects = pd.getSelectedProjects();
				}

				
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(treeNode.getPlanRow());
				planCriteria.setEnvironment(getSchema());
				planCriteria.setUserName(_parent.getUserId());
				planCriteria.setProjects(selProjects.toString());
				planCriteria.setCompanyCode(treeNode.getCompanyCode());
					
				NVPair[] parms = new NVPair[3];
				parms[0] = new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
				parms[1] = new NVPair(Actions.ACTION, Actions.ValidateCompanyAction);
				parms[2] = new NVPair(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true");
	
				_parent.sendBrowserRequest( getURLObject(getApplet().getServerUrl(), HttpComm.urlSuffix, parms), "Company validation");

			} catch (Exception malFormedException) {
				_log.error(malFormedException.getMessage(), malFormedException);
			}
		}
	}

	/**
	 * Method deletePlan
	 * 
	 * @param treeNode
	 */

	// T0093 - delete plan now goes to WIP
	public void deletePlan(CscTreeNode treeNode) {

		// pop message
		int userSelection = CscModalDialog.askYesNo("Do you want to delete this Plan?",
							"Delete Plan", CscModalDialog.QUESTION_MESSAGE);

		if (userSelection == CscModalDialog.OPTION_YES) {
			try {
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(treeNode.getPlanRow());
				planCriteria.setEnvironment(getSchema());
				planCriteria.setUserName(_parent.getUserId());
				planCriteria.setProjectName(getProject());
				_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
				/*
				_httpComm.addFormParameter("plankey", treeNode.getPlanKeyInfo());
				_httpComm.addFormParameter("environment", getSchema());
				_httpComm.addFormParameter("user_id", _parent.getUserId());
				_httpComm.addFormParameter("project_name", getProject());
				_httpComm
						.addFormParameter("company", treeNode.getCompanyCode());
				_httpComm.addFormParameter("prd_prefix", treeNode
						.getProductPrefix());

				_httpComm.addFormParameter("prd_suffix", treeNode
						.getProductSuffix());

				_httpComm.addFormParameter("plan_code", treeNode.getPlanCode());

				_httpComm.addFormParameter("issu_state", treeNode
						.getIssueState());
				_httpComm.addFormParameter("lob", treeNode.getLOB());

				_httpComm.addFormParameter("eff_date", treeNode
						.getEffectiveDate());
				_httpComm.addFormParameter("plan_type", treeNode.getPlanType());
				*/
				StringBuffer sb = new StringBuffer(256);
				_httpComm.addFormParameter(Actions.ACTION,
						Actions.DeletePlanAction);
				int rc = _httpComm.postForm(sb, false);

				if (rc == 200) {

					if (sb.toString().trim().equals("")) {
						CscModalDialog.showInfo("The deleted Plan rows have been saved to the WIP.\nThe tree view will now be refreshed.",
										"Delete Plan");
						cleanupTable();
						((DefaultTreeModel) _tree.getModel())
								.removeNodeFromParent(treeNode);
					} else {
						CscModalDialog.showError("Delete " + treeNode.getDisplay() + " Plan failed:\n" + sb.toString(), "Delete Plan");
					}

				} else {
					CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
				}
			} catch (Exception malFormedException) {
				_log.error(malFormedException.getMessage(), malFormedException);
			}
		}
	}

	// C-S comm fix

	/**
	 * Method renameSubset
	 * 
	 * @param treeNode
	 * @return
	 */

	public void renameSubset(CscTreeNode treeNode) {
		
		if (!treeNode.isOrphanTableSubset()){
			int userResponse = CscModalDialog.askYesNo("Subset name will be changed for all plans using this subset.\nDo you want to continue?",
							"Confirm Rename Subset", CscModalDialog.QUESTION_MESSAGE);
	
			if (userResponse != CscModalDialog.OPTION_YES)
				return;// tResponse;
		}

		CscInputDialog dialog = new CscInputDialog(_parent,
				"Please enter the new subset name:", "Rename Subset", true, 1,
				16,16, null, true);

		String newSubsetName = dialog.show();
		if (newSubsetName == null || newSubsetName.trim().length() == 0)
			return;

		try {
			// REMOVE TABLE FROM VIEW
			removeTable();

			_httpComm.addFormParameter("environment", getSchema());
			_httpComm.addFormParameter("user_id", _parent.getUserId());
			_httpComm.addFormParameter("project_name", getProject());
			_httpComm.addFormParameter("company", treeNode.getCompanyCode());
			_httpComm.addFormParameter("prd_prefix", treeNode
					.getProductPrefix());
			_httpComm.addFormParameter("prd_suffix", treeNode
					.getProductSuffix());
			_httpComm.addFormParameter("table_id", treeNode.getTableId());
			_httpComm
					.addFormParameter("subset_name", treeNode.getTableSubset());
			_httpComm.addFormParameter("new_subset_name", newSubsetName);

			StringBuffer results = new StringBuffer(256);
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.RenameSubsetAction);

			// ENH961 - use TaskFrame
			//int rc = _httpComm.postForm(results, false);

			TaskFrame dlg = new TaskFrame(_parent, "Rename Subset", _httpComm);
			dlg.setVisible(true);
			if ( dlg.isSuccessful() ) {
				String oldSubset = treeNode.getTableSubset();
				treeNode.setTableSubset(newSubsetName);
				treeNode.setOldTableSubset(oldSubset);
				updateOtherSubsetOccurences(treeNode);
				if (treeNode.isOrphanTableSubset()){// || treeNode.isPointedByOrphan()){
					treeNode.setDisplay(treeNode.getTableId()+"-"+newSubsetName);
				}
			}					
		} catch (Exception e) {
			CscModalDialog.showError(e.getMessage(), "Rename failed");
			_log.error(e.getMessage(), e);
		}

	}
	
	public void updateOtherSubsetOccurences(CscTreeNode node) {

		CscTreeNode root = (CscTreeNode) node.getRoot();

		String company = node.getCompanyCode();
		String tableId = node.getTableId();
		String subset = node.getTableSubset();
		String oldSubset = node.getOldTableSubset();

		Enumeration envChildren = root.children();
		while (envChildren.hasMoreElements()) {
			CscTreeNode companyNode = (CscTreeNode) envChildren.nextElement();
			if (!(companyNode.getCompanyCode().trim().equalsIgnoreCase(company
					.trim())))
				continue;

			Enumeration cmpChildren = companyNode.children();
			while (cmpChildren.hasMoreElements()) {
				CscTreeNode prodNode = (CscTreeNode) cmpChildren.nextElement();
				if (prodNode.getProductPrefix().trim().equalsIgnoreCase("C")
						|| prodNode.getProductPrefix().trim().equalsIgnoreCase(
								"P"))
					continue;

				Enumeration prodChildren = prodNode.children();
				while (prodChildren.hasMoreElements()) {
					CscTreeNode planNode = (CscTreeNode) prodChildren
							.nextElement();
					processSubtree(planNode, tableId, subset, oldSubset);
				}
			}
		}
	}

	public void processSubtree(CscTreeNode parentNode, String tableId,
			String subset, String oldSubset) {
		String currentTableId = parentNode.getTableId();
		String currentSubset = parentNode.getTableSubset();

		if (currentTableId != null
				&& currentTableId.trim().equalsIgnoreCase(tableId.trim())) {
			if (currentSubset != null
					&& currentSubset.trim().equalsIgnoreCase(oldSubset.trim())) {
				parentNode.setTableSubset(subset);
			}
		}
		Enumeration children = parentNode.children();
		while (children.hasMoreElements()) {
			CscTreeNode childNode = (CscTreeNode) children.nextElement();
			processSubtree(childNode, tableId, subset, oldSubset);
		}
	}
	
	public void deleteSubset(CscTreeNode treeNode) {
		
		StringBuffer msg = new StringBuffer("Do you want to delete");
		String msgTitle = "";
		if ( treeNode.isOrphanGroup()){
			msg.append(" all the orphan subsets?");
			msgTitle = "Delete Orphan Subsets";
		}else{
			msg.append(" the orphan subset?");
			msgTitle = "Delete Orphan Subset";
		}
		
			int userResponse = CscModalDialog.askYesNo(msg.toString(), msgTitle, CscModalDialog.QUESTION_MESSAGE);
	
			if (userResponse != CscModalDialog.OPTION_YES)
				return;// tResponse;
		try {
			// REMOVE TABLE FROM VIEW
			removeTable();
			_httpComm.addFormParameter("environment", getSchema());
			_httpComm.addFormParameter("user_id", _parent.getUserId());
			_httpComm.addFormParameter("project_name", getProject());
			
			
			StringBuffer sb = new StringBuffer();
			if (treeNode.isOrphanGroup()){
				Enumeration children = treeNode.children();
				CscTreeNode cnode = null;
				while (children.hasMoreElements()){
					cnode = (CscTreeNode)children.nextElement();
					if (cnode.isOrphanTableSubset()){
						sb.append(cnode.getTableId()+"\t"+cnode.getTableSubset()+"\t"+cnode.getTableVariance()+"\n");
					}
				}
				_httpComm.addFormParameter("company", cnode.getCompanyCode());
				_httpComm.addFormParameter("prd_prefix", cnode.getProductPrefix());
				_httpComm.addFormParameter("nodeInfo", sb.toString());
			}else{
				sb.append(treeNode.getTableId()+"\t"+treeNode.getTableSubset()+"\t"+treeNode.getTableVariance());
				_httpComm.addFormParameter("company", treeNode.getCompanyCode());
				_httpComm.addFormParameter("prd_prefix", treeNode.getProductPrefix());
				_httpComm.addFormParameter("nodeInfo", sb.toString());
			}
			
			
			
			
			StringBuffer results = new StringBuffer(256);
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.DeleteSubsetAction);

			// ENH961 - use TaskFrame
			//int rc = _httpComm.postForm(results, false);

			TaskFrame dlg = new TaskFrame(_parent, "Delete Orphan Subsets", _httpComm);
			dlg.setVisible(true);
			if ( dlg.isSuccessful() ) {
				int childrenCount = treeNode.getParent().getChildCount();								
				if(childrenCount > 1){
					((DefaultTreeModel) _tree.getModel()).removeNodeFromParent(treeNode);
				}
				else{
					((DefaultTreeModel) _tree.getModel()).removeNodeFromParent(((CscTreeNode)treeNode.getParent()));
				}
			}
		

		} catch (Exception e) {
			CscModalDialog.showError(e.getMessage(),"Delete Failed");
			_log.error(e.getMessage(), e);
		}
	}

	/**
	 * Method renamePlan
	 * 
	 * @param treeNode
	 */

	public void renamePlan(CscTreeNode treeNode) {
	}

	/**
	 * Method setStatus
	 * 
	 * @param status
	 */

	public void setStatus(String status) {
		_status.setText(status);
	}

	/**
	 * Method setOldPlanNode
	 * 
	 * @param planNode
	 */

	public void setOldPlanNode(CscTreeNode planNode) {
		oldPlanNode = planNode;
	}

	/**
	 * Method getOldPlanNode
	 * 
	 * @return
	 */

	public CscTreeNode getOldPlanNode() {
		return oldPlanNode;
	}

	/**
	 * Method toAsterisk
	 * 
	 * @param s
	 * @return
	 */

	public String toAsterisk(String s) {

		int len = s.length();
		StringBuffer sb = new StringBuffer(len);

		for (int i = 0; i < len; i++) {
			sb.append("*");
		}
		return sb.toString();
	}

	/**
	 * Method startsWithByte
	 * 
	 * @param s
	 * @param b1
	 * @return
	 */

	public boolean startsWithByte(String s, byte b1) {

		if (s.length() == 0) {
			return false;
		}

		byte b[] = s.getBytes();
		byte b2 = (byte) (b[0] & 0xff);

		return b1 == b2;
	}

	/**
	 * Method setIsPlanAlreadyExists
	 * 
	 * @param b
	 */

	public void setIsPlanAlreadyExists(boolean b) {
		isPlanKeyExists = b;
	}

	/**
	 * Method getIsPlanAlreadyExists
	 * 
	 * @return
	 */

	public boolean getIsPlanAlreadyExists() {
		return isPlanKeyExists;
	}

	/**
	 * Insert the method's description here. Creation date: (09/10/2001 12:53:39
	 * PM)
	 * 
	 * @param b
	 *            javax.swing.AbstractButton
	 * @param a
	 *            javax.swing.Action
	 */

	public void setButtonAction(AbstractButton b, Action a) {

		try {
			java.lang.reflect.Method m = b.getClass().getMethod("setAction",
					new Class[] { Action.class });

			m.invoke(b, new Object[] { a });
		} catch (NoSuchMethodException e) {
			_log
					.debug("*** Use of setAction method on JButton requires Java 1.3.0 or greater");
			_log.debug("*** Using addActionListener(action) instead but "
					+ (String) a.getValue(Action.NAME)
					+ " button will always be enabled");
			b.setText((String) a.getValue(Action.NAME));
			b.addActionListener(a);
		} catch (Exception e) {
			_log
					.debug("Error calling setAction(action) method on JButton:"
							+ e);
		}
	}

	/**
	 * Insert the method's description here. Creation date: (09/04/2001 1:51:18
	 * PM)
	 * 
	 * @param value
	 *            double
	 */

	public void setSplitPaneResizeWeight(double value) {

		// This a helper method to support Java 1.2.2 compliance
		// Once Java 1.2.2 compliance is not required it can be removed and
		// the setResizeWeight method can be called directly
		try {
			// Set ResizeWeight using reflection
			java.lang.reflect.Method m = _splitPane.getClass().getMethod(
					"setResizeWeight", new Class[] { Double.TYPE });

			m.invoke(_splitPane, new Object[] { new Double(value) });
		} catch (NoSuchMethodException e) {
			_log
					.debug("*** setResizeWeight method cannot be called on JSplitPane requires Java 1.3.0 or greater");
		} catch (Exception e) {
			_log.debug("Error calling setResizeWeight() method on JSplitPane:"
					+ e);
		}
	}

	public void unlockRows(String filterType, String source, String target)
			throws Exception {

		if (target != null) {
			_httpComm.addFormParameter("TargetEnv", target);
		}

		_httpComm.addFormParameter("Environment", source);
		_httpComm.addFormParameter("FilterType", filterType);
		_httpComm.addFormParameter(Actions.ACTION, Actions.UnLockRowsAction);
		int rc = _httpComm.postForm(new StringBuffer(), false);
		if (rc != 200) {
			CscModalDialog.showError(_httpComm.getMessage(),"Unlock rows failed");
		}
	}

	private void invokeUnlockRows() {

		final CscSwingWorker worker = new CscSwingWorker() {

			public Object construct() {

				try {
					String targetSchema = getPromotionTarget();
					String sourceSchema = _env.getSchema();

					unlockRows(_filter, sourceSchema, targetSchema);
				} catch (Exception ex) {
					_log.error(ex.getMessage(), ex);
				}
				return "TRUE";
			}

			// Runs on the event-dispatching thread.
			public void finished() {
			}
		};

		worker.start();
	}

	/* Data-Integrity */
	private String getCriteriaInfo() {

		int len = _filterParms.length;

		if (len <= 0) {
			return "No Info";
		}

		String projectInfo = null;
		String tableInfo = null;
		String userInfo = null;

		for (int i = 0; i < len; i++) {
			// T0103 - refactor plan key
			if (_filterParms[i].getName().equalsIgnoreCase(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY)) {
				String pcStream = _filterParms[i].getValue();
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(pcStream));
				projectInfo = planCriteria.getProjectsStr();
			}
			if (_filterParms[i].getName().equalsIgnoreCase("Projects")) {
				projectInfo = _filterParms[i].getValue();
			}
			if (_filterParms[i].getName().equalsIgnoreCase("Tables")) {
				tableInfo = _filterParms[i].getValue();
			}
			if (_filterParms[i].getName().equalsIgnoreCase("UserIds")) {
				userInfo = _filterParms[i].getValue();
			}
		}

		if (projectInfo != null) {
			setProjects(projectInfo);
			if ((tableInfo != null) && (userInfo != null)) {
				setBusRules(tableInfo);
				setUserIds(userInfo);
				return getCriteriaTable(projectInfo, tableInfo, userInfo);
			} else {
				return getCriteriaTable(projectInfo);
			}
		} else {
			// T0103 - refactor plan key
			return getCriteriaTable("None");
		}
	}

	private String getCriteriaTable(String info) {

		IOTokenizer str = new IOTokenizer(info, "\t");
		ArrayList<String> list = new ArrayList<String>();

		while (str.hasMoreTokens()) {
			String s = str.nextToken().trim();

			if (s.length() > 0) {
				if (!list.contains(s)) {
					list.add(s);
				}
			}
		}
		str = null;

		StringBuffer tooltip = new StringBuffer(
				"<html><font size='-1' ><table border='1'  CELLPADDING=0 CELLSPACING=0>");

		tooltip.append("<tr><th>Projects</th></tr>");

		if (list.get(0).equalsIgnoreCase("None")) {
			list.clear();
			list.add("All");
			list.trimToSize();
		}

		int arrayLen = list.size();

		for (int i = 0; i < arrayLen; i++) {
			tooltip.append("<tr>");
			tooltip.append("<td>" + list.get(i) + "</td>");
			tooltip.append("</tr>");
		}
		tooltip.append("</font></table></html>");
		return tooltip.toString();
	}

	private String getCriteriaTable(String projectInfo, String tableInfo,
			String userInfo) {

		String[] info = new String[3];

		info[0] = tableInfo;
		info[1] = projectInfo;
		info[2] = userInfo;

		IOTokenizer str = null;
		ArrayList[] list = new ArrayList[3];

		list[0] = new ArrayList<String>();
		list[1] = new ArrayList<String>();
		list[2] = new ArrayList<String>();

		for (int i = 0; i < 3; i++) {
			str = new IOTokenizer(info[i], "\t");
			while (str.hasMoreTokens()) {
				String s = str.nextToken();

				if (s.trim().length() > 0) {
					list[i].add(s);
				}
			}
			str = null;
		}

		for (int i = 0; i < 3; i++) {
			if (((String) list[i].get(0)).equalsIgnoreCase("None")) {
				list[i].clear();
				list[i].add("All");
				list[i].trimToSize();
			}
		}

		int arrayLen = Math.max((Math.max(list[0].size(), list[1].size())),
				list[2].size());

		for (int i = 0; i < 3; i++) {
			for (int j = list[i].size(); j < arrayLen; j++) {
				list[i].add(j, new String(""));
			}
		}

		StringBuffer tooltip = new StringBuffer(
				"<html><font size='-1' ><table border='1'  CELLPADDING=0 CELLSPACING=0>");

		tooltip
				.append("<tr><th>Projects</th><th>Rules</th><th>User Id</th></tr>");
		for (int i = 0; i < arrayLen; i++) {
			tooltip.append("<tr>");
			tooltip.append("<td>" + list[1].get(i) + "</td>");
			tooltip.append("<td>" + list[0].get(i) + "</td>");
			tooltip.append("<td>" + list[2].get(i) + "</td>");
			tooltip.append("</tr>");
		}
		tooltip.append("</font></table></html>");
		list = null;

		return tooltip.toString();

	}

	private Vector<String> getProjectsAsVector(StringBuffer selProjects)
			throws Exception {

		Vector<String> list = new Vector<String>();
		list.addAll(_parent.getProjects(_schema));

		if (getProjects() != null && (!getProjects().equalsIgnoreCase("none")))
			selProjects.append(getProjects());

		return list;
	}

	/**
	 * Method setnewProjInCriteriaList
	 * 
	 * @param newProj
	 */
	public void setnewProjInCriteriaList(String newProj) {

		if (_criteriaLabel != null) {
			StringBuffer sbf = new StringBuffer();

			sbf.append(getProjects());
			sbf.append("\t");
			sbf.append(newProj);
			if ((getBusRules() != null) && (getUserIds() != null)) {
				_criteriaLabel.setToolTipText(getCriteriaTable(sbf.toString(),
						getBusRules(), getUserIds()));
			} else {
				_criteriaLabel.setToolTipText(getCriteriaTable(sbf.toString()));
			}
			_criteriaLabel.repaint();
		}
	}

	// end

	public JButton get_pageUpButton() {
		if (_pageUpButton == null) {
			_pageUpButton = new JButton("Page Up");
			_previousAction = new ActionPagingPrevious("Page Up",
					ImageLoader.UP_ICON, _parent);
			_pageUpButton.setAction(_previousAction);
		}
		return _pageUpButton;
	}

	public JButton get_pageDownButton() {
		if (_pageDownButton == null) {
			_pageDownButton = new JButton("Page Down");
			_nextAction = new ActionPagingNext("Page Down",
					ImageLoader.DOWNICON, _parent);
			_pageDownButton.setAction(_nextAction);
		}
		return _pageDownButton;
	}

	private void setPagingButtons(boolean vertical) {
		if (vertical) {
			_pageUpButton.setText("Previous Row");
			_pageDownButton.setText("Next Row");
		} else {
			_pageUpButton.setText("Page Up");
			_pageDownButton.setText("Page Down");
		}
	}

	public void previousVerticalRow() {
		if (isVerticalView()) {
			int row = _vtable.getMainRow();
			row--;
			if (row >= 0) {
				_vtable.stopCellEditing();
				_table.setRowSelectionInterval(row, row);
				_vtable.setMainRow(row);
				enablePreviousButton((row > 0) || _previousWasEnabled);
				enableNextButton(true);
			}
		}
	}

	public void nextVerticalRow() {
		if (isVerticalView()) {
			int row = _vtable.getMainRow();
			row++;
			if (row < _table.getRowCount()) {
				_vtable.stopCellEditing();
				_table.setRowSelectionInterval(row, row);
				_vtable.setMainRow(row);
				enablePreviousButton(true);
				enableNextButton((row < (_table.getRowCount() - 1))
						|| _nextWasEnabled);
			}
		}
	}

	/**
	 * getSelectedCompany returns the active company for this environment frame.
	 * This will be either be: 1) The filtered company if present, or 2) The
	 * company node from the parent company of the selected node
	 * 
	 * @return String companyCode
	 * @since May 2003 for Wizards by Environment & Company fix
	 */
	public String getSelectedCompany() {
		String company = null;
		NVPair[] filter = getFilterParms();
		for (NVPair element : filter) {
			if (element._name.equalsIgnoreCase(PlanClientDO.COMPANY_CODE_PROMPT)) {
				company = element._value;
				break;
			}
		}
		if (company == null || company.trim().length() == 0) {
			if ((_tree != null) && (_tree.getSelectedNode() != null)) {
				// if any node below company is selected, this should return the
				// parent company node
				company = _tree.getSelectedNode().getCompanyCode();
			}
		}
		return company;
	}

	/**
	 * Method restoreStatus Restores status bar text based on current node
	 * selection.
	 * 
	 * @return
	 */

	public void restoreStatus() {
		setStatus(" ");

		// WMA TT SPR# 534 - Update status bar with selected table info
		TreePath currPath = getTree().getSelectionPath();
		if (currPath == null) {
			return;
		}
		CscTreeNode currentNode = (CscTreeNode) currPath.getLastPathComponent();
		if (currentNode != null) {
			// Update status bar
			// ENH961 - show table name, not ID
			String tableName = currentNode.getName();
			String subset = currentNode.getTableSubset();
			String variation = currentNode.getTableVariance();			
			StringBuffer st = new StringBuffer("<HTML><B>");
			int type = currentNode.getType();
			String displayName;
			
			if(!( type == CscTreeNode.NODE_ANNUITIY_FOLDER 
					|| type == CscTreeNode.NODE_UNIV_LIFE_FOLDER
					|| type == CscTreeNode.NODE_TRADITIONAL_FOLDER
					|| type == CscTreeNode.NODE_COMMON_TABLE_FOLDER
					|| type == CscTreeNode.NODE_PLAN_FOLDER
					|| type == CscTreeNode.NODE_RIDER_FOLDER
					|| type == CscTreeNode.NODE_PDFPLAN_FOLDER
					|| type == CscTreeNode.NODE_ORPHAN_FOLDER
					|| type == CscTreeNode.NODE_PAYOUTPLAN_FOLDER)){
				
				if(!_tree.isShowTableidSubsetSelected()){
					if (tableName != null && tableName.trim().length() != 0)
						st.append("Table: " + tableName);
					if (subset != null && subset.trim().length() != 0)
						st.append("&nbsp;&nbsp;Subset: " + subset);
					if (variation != null && (!_tree.is_isApplyChangesFilter() && !_tree.is_isPromotionFilter())) {
						if ( variation.trim().length() == 0 ) {
							if ( currentNode.showBlankVariation() )
								st.append("&nbsp;&nbsp;Variation: Blank");
						} else {
							st.append("&nbsp;&nbsp;Variation: " + variation);
						}
					}
				}else{
					
					if(type == CscTreeNode.NODE_TABLE_SUBSET && (_tree.is_isApplyChangesFilter() || _tree.is_isPromotionFilter())){
						displayName = ((CscTreeNode)currentNode.getParent()).getDisplay();
					}else if((type == CscTreeNode.NODE_PLAN || type == CscTreeNode.NODE_RIDER || type == CscTreeNode.NODE_PAYOUT_PLAN)
								 && (!_tree.is_isApplyChangesFilter() && !_tree.is_isPromotionFilter())){
						displayName = "Plan Table";
					}else if(type == CscTreeNode.NODE_ORPHAN_GROUP){
						displayName = ((CscTreeNode)currentNode.children().nextElement()).getDisplay();
					}else{
						displayName = currentNode.getDisplay();
					}
					
					if ((tableName != null && tableName.trim().length() != 0)&&(displayName != null && displayName.trim().length() != 0)){
						st.append("Table Name: " + displayName);
					}
				}		
			}	
			st.append("</HTML>");
			setStatus(st.toString());
		}
	}
	
	public boolean isAltPressed() {
		return withAlt;
	}
	
	public boolean isShift_bypassGLV_Pressed() {
		return withShift_bypassGLV;
	}
	
	public boolean isControl_forceCompValidation_Pressed() {
		return withControl_forceCompValidation;
	}
	
	public boolean is_M_bypassMinPlanValidation_Pressed() {
	    return with_M_bypassMinPlanValidation;
	}
	
	public boolean is_U_bypassULGuideLineLGen_Pressed() {
	    return with_U_bypassULGuideLineLGen;
	}
	
	public boolean is_R_bypassReservesGenaration_Pressed() {
	    return with_R_bypassReservesGenaration;
	}
	
    public Vector<ChangeNodeInfo> get_changeRecordVector() {
        return _changeRecordVector;
    }


	/**
	 * Method whereUsed
	 * 
	 * @param treeNode
	 * @param _env
	 */

	// ENH885 - change args such that method can be called from tree or ET view table
	public void whereUsed(PlanCriteriaTO planCriteria, String display, EnvironmentElement _env) {
		int rc;
		StringBuffer results = new StringBuffer();
		HttpComm httpComm = getHttpComm();

		try {
			_parent.getWaitCursor().on();

			httpComm.addFormParameter("environment", _env.getEnvironmentSchema());
			NVPair[] parms = getWhereUsedParameters(planCriteria, display, _env);
			if (parms != null) {
				for (NVPair parm : parms) {
					String name = parm.getName();
					String value = parm.getValue();
					httpComm.addFormParameter(name, value);
				}
			}
			if ( display == null )
				display = "";
			String subset = (planCriteria != null) ? planCriteria.getTablePtrSubset() : "";

			httpComm.addFormParameter(Actions.ACTION, Actions.WhereUsedAction);
			rc = httpComm.postForm(results, true);

			if (rc == 200) {
				String response = results.toString();
				// remove trailing newline
				if (response.endsWith("\n"))
					response = response.substring(0, response.length() - 1);

				WhereUsedStream wus = new WhereUsedStream();
				if(ClientConfig.getInstance().isCompDesigner())
					wus.fromCDStream(response);
				else
					wus.fromStream(response);
				
				WhereUsedDialog wuDialog = null;
				if(!ClientConfig.getInstance().isCompDesigner())
					wuDialog = new WhereUsedDialog(wus, _parent, "Where " + display + " (" + subset + ") Used");
				else
					wuDialog = new WhereUsedDialog(wus, _parent, "Where Subset: " + " (" + subset + ") is Used");
				
				wuDialog.show();
				
		} else{
			CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
		}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error obtaining where used information", "Communication Error");
		} finally {
			_parent.getWaitCursor().off();
		}
	}

	// ENH885 - change args such that method can be called from tree or ET view table
	private NVPair[] getWhereUsedParameters(PlanCriteriaTO planCriteria, String display, EnvironmentElement env) {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		int viewMode = _parent.getViewMode();
		
		// refactor plan key.
		planCriteria.setEnvironment(env.getSchema());
		planCriteria.setViewChanges(viewMode==AppletConstants.VIEW_WITH_CHANGES);
		al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY,planCriteria.toStream()));
		
		al.add(new NVPair("filter", "whereused"));
		/*
		al.add(new NVPair("changes", getViewMode(viewMode)));

		if (treeNode.getCompanyCode() != null) {
			al.add(new NVPair("company", treeNode.getCompanyCode()));
		}

		if (treeNode.getTableId() != null) {
			al.add(new NVPair("tableid", treeNode.getTableId()));
		}

		if (treeNode.getTableSubset() != null) {
			al.add(new NVPair("tablesubset", treeNode.getTableSubset()));
		}

		if (treeNode.getProductPrefix() != null) {
			al.add(new NVPair("productprefix", treeNode.getProductPrefix()));
		}
		*/
		al.add(new NVPair("userauthority", "0"));

		if (display != null) {
			al.add(new NVPair("display", display));
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}	
	
	public void toggleShowTableidSubset(){
		_tree.toggleShowTableidSubsetState();
		_tree.repaint();
	}
	
	public boolean isShowTableidSubsetSelected(){
		return _tree.isShowTableidSubsetSelected();
	}
	
	// provide projects/tables/users for rcm export/report
	public String getExportProjects() {
		String projects = "None";
		for (NVPair parm : _filterParms) {
			if ( parm.getName().equals("Projects") ){
				projects = parm.getValue();
			}
		}
		return projects;
	}
	
	public String getExportTableIds() {
		String tableIds = "None";
		for (NVPair parm : _filterParms) {
			if ( parm.getName().equals("Tables") ){
				tableIds = parm.getValue();
			}
		}
		return tableIds;
	}
	
	public String getExportUserIds() {
		String userIds = "None";
		for (NVPair parm : _filterParms) {
			if ( parm.getName().equals("UserIds") ){
				userIds = parm.getValue();
			}
		}
		return userIds;
	}
}
