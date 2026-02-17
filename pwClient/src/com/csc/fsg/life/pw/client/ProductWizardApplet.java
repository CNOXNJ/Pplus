/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client;

import java.applet.Applet;
import java.applet.AppletContext;
import java.applet.AudioClip;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.datatransfer.Clipboard;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

import javax.swing.Action;
import javax.swing.JApplet;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JDesktopPane;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.JViewport;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.ToolTipManager;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.plaf.metal.DefaultMetalTheme;
import javax.swing.plaf.metal.MetalLookAndFeel;

import netscape.javascript.JSObject;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.action.ActionAbout;
import com.csc.fsg.life.pw.client.action.ActionAddNewFund;
import com.csc.fsg.life.pw.client.action.ActionAddNewLOB;
import com.csc.fsg.life.pw.client.action.ActionAllowableValues;
import com.csc.fsg.life.pw.client.action.ActionBillDateDirect;
import com.csc.fsg.life.pw.client.action.ActionBillDatePAC;
import com.csc.fsg.life.pw.client.action.ActionClientLogging;
import com.csc.fsg.life.pw.client.action.ActionClonePlan;
import com.csc.fsg.life.pw.client.action.ActionCloneRider;
import com.csc.fsg.life.pw.client.action.ActionColorTheme;
import com.csc.fsg.life.pw.client.action.ActionCreateCompany;
import com.csc.fsg.life.pw.client.action.ActionDeleteNode;
import com.csc.fsg.life.pw.client.action.ActionDeleteRows;
import com.csc.fsg.life.pw.client.action.ActionExcludeNode;
import com.csc.fsg.life.pw.client.action.ActionExcludeRows;
import com.csc.fsg.life.pw.client.action.ActionExit;
import com.csc.fsg.life.pw.client.action.ActionExport;
import com.csc.fsg.life.pw.client.action.ActionHelpIndex;
import com.csc.fsg.life.pw.client.action.ActionImport;
import com.csc.fsg.life.pw.client.action.ActionImportAnnualStmtRates;
import com.csc.fsg.life.pw.client.action.ActionImportDeclaredRates;
import com.csc.fsg.life.pw.client.action.ActionImportReserveRates;
import com.csc.fsg.life.pw.client.action.ActionPagingNext;
import com.csc.fsg.life.pw.client.action.ActionPagingPrevious;
import com.csc.fsg.life.pw.client.action.ActionReport;
import com.csc.fsg.life.pw.client.action.ActionSave;
import com.csc.fsg.life.pw.client.action.ActionSaveToWIP;
import com.csc.fsg.life.pw.client.action.ActionUnregSubsets;
import com.csc.fsg.life.pw.client.action.ActionUpdateAllocModel;
import com.csc.fsg.life.pw.client.action.ActionUpdateAnnualStatementRates;
import com.csc.fsg.life.pw.client.action.ActionUpdateAvailFunds;
import com.csc.fsg.life.pw.client.action.ActionUpdateInterestRates;
import com.csc.fsg.life.pw.client.action.ActionUpdateReserveInterestRates;
import com.csc.fsg.life.pw.client.action.ActionValidatePlan;
import com.csc.fsg.life.pw.client.action.ActionVerifyAV;
import com.csc.fsg.life.pw.client.action.ActionWizardHelp;
import com.csc.fsg.life.pw.client.mdi.EntireTableFilter;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.PWDesktopManager;
import com.csc.fsg.life.pw.client.mdi.QuickBar;
import com.csc.fsg.life.pw.client.mdi.ScrollingBar;
import com.csc.fsg.life.pw.client.mdi.ToolsFrame;
import com.csc.fsg.life.pw.client.menu.FileMenu;
import com.csc.fsg.life.pw.client.menu.WizardProductMenu;
import com.csc.fsg.life.pw.client.plaf.IPWTheme;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.action.ActionCopyTable;
import com.csc.fsg.life.pw.client.table.action.ActionCutTable;
import com.csc.fsg.life.pw.client.table.action.ActionDeleteRow;
import com.csc.fsg.life.pw.client.table.action.ActionInsertAtEnd;
import com.csc.fsg.life.pw.client.table.action.ActionInsertRowAfter;
import com.csc.fsg.life.pw.client.table.action.ActionInsertRowBefore;
import com.csc.fsg.life.pw.client.table.action.ActionPasteTable;
import com.csc.fsg.life.pw.client.table.action.ActionReplace;
import com.csc.fsg.life.pw.client.table.action.ActionShowLocator;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.NodeCreator;
import com.csc.fsg.life.pw.client.tree.action.ActionCloneSubset;
import com.csc.fsg.life.pw.client.tree.action.ActionCopyTree;
import com.csc.fsg.life.pw.client.tree.action.ActionDisassociateSubset;
import com.csc.fsg.life.pw.client.tree.action.ActionPasteTree;
import com.csc.fsg.life.pw.client.tree.action.ActionRenameSubset;
import com.csc.fsg.life.pw.client.tree.action.ActionShowTableidSubset;
import com.csc.fsg.life.pw.client.tree.action.ActionWhereUsed;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.BooleanChangeEvent;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.CscDialog;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.CscSwingWorker;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.IBooleanChangeListener;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.util.TaskFrame;
import com.csc.fsg.life.pw.client.util.WaitCursor;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.common.util.NVPair;
import com.jgoodies.looks.Options;
import com.jgoodies.looks.plastic.PlasticLookAndFeel;
import com.jgoodies.looks.plastic.PlasticTheme;

/* Modifications: ENH761, ENH764, T0091, T0111, ENH961, T0113, CCCV-E552,
   CCCV-E501, ENH946, ENH962, WMABASEIXI-2220, CCCV-E814, WMABASEIXI-3701 */
// CCCV-E501 - v1mode changes
// ENH962 - get structure nodes by product prefix and plan type.
// T0111 - remove server logging menu item and action
// CCCV-E814 - rework frame management

/**
 * Class ProductWizardApplet
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class ProductWizardApplet extends JApplet implements
		WindowListener, IBooleanChangeListener {

	public static final int DEFAULT_FRAME_X = 178;

	public static final int DEFAULT_FRAME_Y = 57;

	public static final int DEFAULT_FRAME_X_ENV = 282;

	public static final int DEFAULT_FRAME_Y_ENV = 57;
	
	// WMABASEIXI-3701
	public static String ACTIVE_COMPANY_ERROR = "An active company must be selected to continue.\nPlease identify a company by selecting a node from the tree and retry the operation";
	public static String UPDATE_COMPANY_ERROR = "You do not have update permission for any company in this environment.";

	// ENH961 - add instance variable
	public static ProductWizardApplet _instance = null;
	
	private Point _nextFrameLocation = new Point(DEFAULT_FRAME_X,
			DEFAULT_FRAME_Y);

	private Point _nextFrameLocationeEnv = new Point(DEFAULT_FRAME_X_ENV,
			DEFAULT_FRAME_Y_ENV);

	public int _appletViewMode;

	protected ArrayList<Action> _actions = new ArrayList<Action>(AppletConstants.ACTIONS);

	private JLabel _status = new JLabel();

	protected JToolBar _titleBar = new JToolBar();

	protected JLabel _title1 = new JLabel();

	protected JLabel _title2 = new JLabel();

	protected JMenuBar _menuBar = new JMenuBar();

	protected JMenu _menuWindow = new JMenu("Administration");

	protected JMenu  _createCompany = new JMenu("Create New Company..");
	
	protected JMenu _menuAV = new JMenu("Allowable Values");

	protected JMenu _menuLogging = new JMenu("Logging");

	public JMenu _menuFile = new JMenu("File");

	public JMenu _menuFileImport = new JMenu("Import");

	protected JMenu _menuEdit = new JMenu("Edit");

	protected JMenu _menuEditTree = new JMenu("Tree");

	protected JMenu _menuEditTable = new JMenu("Table");

	public JMenu _menuWizards = new JMenu("Wizards");

	protected JMenu _menuHelp = new JMenu("Help");

	private JDesktopPane _desktop = new JDesktopPane();

	private QuickBar _quickBar = new QuickBar(this);

	private PWDesktopManager _pwDesktopManager = new PWDesktopManager(_quickBar);

	private JCheckBoxMenuItem _cbMenuItemToolbar = new JCheckBoxMenuItem(
			"Toolbar");

	private boolean _application;

	private String _sessionId;

	private URL _documentBase;

	// private boolean _staticServerDataStream;
	private static Log _log = PWClientLogManager.getLog();

	private String _userId;

	private User _user;

	private String _packageName = null;

	private Clipboard _clipboard;

	private Container _contentPane;

	private AppletContext _appletContext;

	private String _importTarget;

	private String _importProduct;

	private String _exportSQL;

	//private String _dbSchema;

	// Wizards
	// env&co
	// -
	// carl
	private String _exportSource;

	private String _serverURL;

	private String _currentTable;

	private String _currentSubset;

	private String _currentFilterType;

	private Vector<EnvironmentFrame> _frames = new Vector<EnvironmentFrame>();

	private Vector<JInternalFrame> _wizFrames = new Vector<JInternalFrame>();

	private ToolsFrame _toolsFrame;

	private String _currentCompanyCode;

	private WaitCursor _waitCursor;

	private BooleanChangeSupport _bcs = new BooleanChangeSupport();

	private String[] auditFilter = null;

	private String asuData = null;

	private NodeCreator _nodeCreator;

	private static HashMap<String, List<StructureNode>> structNodeHash;

	private String intRateUpdateWizardParams = null;

	private String resIntWizardParams = null;

	public InstallConfigBean iConfig = null;

	private String _colorTheme = null;

	private boolean useGzip = false;
	
	private JSObject jsObj = null;

	/**
	 * Constructor ProductWizardApplet
	 */

	public ProductWizardApplet() {
		super();
		// ENH961 - initialize instance variable
		_instance = this;
	}

	// ENH961 - static reference to instance variable
	public static ProductWizardApplet getInstance() {
		return _instance;
	}
	

	/**
	 * Method addEnvironmentFrame
	 * 
	 * @param filter
	 * @param env
	 * @param parms
	 */

	public void addEnvironmentFrame(String filter, EnvironmentElement env,
			NVPair[] parms) {
		if(ClientConfig.getInstance().isCompDesigner())
			addEnvironmentFrame(filter, env, parms, AppletConstants.COMP_DESIGNER);
		else
			addEnvironmentFrame(filter, env, parms, AppletConstants.PROD_WIZARD);
	}

	/**
	 * Method addEnvironmentFrame
	 * 
	 * @param filter
	 * @param env
	 * @param parms
	 * @param behavior
	 */

	public void addEnvironmentFrame(String filter, EnvironmentElement env,
			NVPair[] parms, int behavior) {

		int rc;
		StringBuffer rawTree = null;
		EnvironmentFrame ef = null;
		String schema = env.getEnvironmentSchema();
		CscTree tree = null;
		HttpComm httpComm = getHttpComm();

		try {
			_waitCursor.on();

			httpComm.addFormParameter("environment", schema);

			_log.debug("environment: " + schema);

			if (parms != null) {
				for (NVPair parm : parms) {
					String name = parm.getName();
					String value = parm.getValue();

					httpComm.addFormParameter(name, value);

					_log.debug(name + ": " + value);
				}
			}

			ef = new EnvironmentFrame(env, filter, this, _desktop, parms);
			ef.setViewMode(getViewMode());

			if (filter.equals(EntireTableFilter.FILTER_TYPE)) {
				rawTree = new StringBuffer(AppletConstants.RAW_TREE_SIZE);
				httpComm.addFormParameter(Actions.ACTION,
						Actions.EntireTableAction);
				rc = httpComm.postForm(rawTree, true);
				if (rc == 200) {
					if (behavior != Integer.MIN_VALUE)
						ef.setBehavior(behavior);

					_desktop.add(ef, new Integer(2));
					getAction(AppletConstants.BPC_EXIT).setEnabled(true);

					_log.debug("raw tree size: " + rawTree.length());
					ef.buildTree(rawTree, Constants.HTAB);

					ef.setVisible(true);
					ef.setSelected(true);
				}
				// rpy
				else{
					CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
				}
				// rpy
			} else {
				// ENH961 - use TaskFrame
				httpComm.addFormParameter(Actions.ACTION, Actions.PlanFilterAction);
				//rc = httpComm.postForm(tree, true);
				TaskFrame taskDlg = new TaskFrame(ef.getApplet(), "Business Rule Search", httpComm, true);
				taskDlg.setShowResultsDialog(false);
				taskDlg.setVisible(true);
				if ( taskDlg.isSuccessful() ) {
					if (behavior != Integer.MIN_VALUE)
						ef.setBehavior(behavior);

					_desktop.add(ef, new Integer(2));
					getAction(AppletConstants.BPC_EXIT).setEnabled(true);
		
					tree = new CscTree(taskDlg.getPayload(), Constants.HTAB, ef);
					ef.setTree(tree, behavior);

					ef.setVisible(true);
					ef.setSelected(true);
				} else {
					CscModalDialog.showError(taskDlg.getResults(), "Plan Filter Error");
					return;
				}
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error opening tree for environment "
							+ env.getEnvironmentName(), "Communication Error");
			if (ef != null) {
				removeEnvironmentFrame(ef);
			}
		} finally {
			rawTree = null;
			_waitCursor.off();
		}
	}

	/**
	 * Method booleanPropertyChange
	 * 
	 * @param evt
	 */

	public void booleanPropertyChange(BooleanChangeEvent evt) {

		boolean value = evt.getValue();
		Action a = _actions.get(evt.getId());

		if ( a != null )
		a.setEnabled(value);
	}

	/**
	 * Method browserImportDone
	 * 
	 * @param tablename
	 */

	public void browserImportDone() {

		final CscSwingWorker worker = new CscSwingWorker() {
			public Object construct() {
				try {
					processImportResponse();
				} catch (Exception ex) {
					_log.error(ex.getMessage(), ex);
				}
				return "TRUE";
			}

			// Runs on the event-dispatching thread.
			public void finished() {
				_log.debug("Done Importing");
			}
		};
		worker.start();
	}

	// ENH961 - rewritten to use TaskFrame
	public void processImportResponse() {

		try {
			StringBuffer sb = new StringBuffer();
			HttpComm _httpComm = getHttpComm();
			_httpComm.addFormParameter(Actions.ACTION, Actions.ImportAction);
			//int rc = _httpComm.postForm(sb, false);
			
			TaskFrame dlg = new TaskFrame(this, "Import", _httpComm);
			dlg.setVisible(true);
			if ( dlg.isSuccessful() ) {
				EnvironmentFrame ef = getCurrentFrame();
				ef.getTree().explodeNode();
			}
			
			/*
			EnvironmentFrame ef = getCurrentFrame();
			ef.getTree().explodeNode();

			CscDialog dialogBox = new CscDialog("Import Message", this);
			dialogBox.setBounds(40, 40, 600, 400);
			dialogBox.addInformation(message);
			dialogBox.show();
			*/
			
			// if (rc != 200)
			// {
			// CscDialog dialogBox = new CscDialog("Import Failed", this);
			// dialogBox.addInformation(_httpComm.getMessage());
			// dialogBox.show();
			// }
			// else
			// {
			// ef.importTable(sb);
			// }
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscDialog dialogBox = new CscDialog("Import Failed", this);
			dialogBox.addInformation(e.getMessage());
			dialogBox.show();
		}
	}

	private void buildMenu() {

		for (int i = 0; i < AppletConstants.ACTIONS; i++) {
			_actions.add(i, null);
		}

		setActions();
		_cbMenuItemToolbar.setSelected(true);

		// build File Menu
		new FileMenu(this, _actions);
		_menuBar.add(_menuFile);

		// build Edit Menu
		_menuBar.add(_menuEdit);
		_menuEditTree.setEnabled(false);
		_menuEdit.add(_menuEditTree);

		// WMA TT SPR# 208-214
		rebuildMenuEditTree();

		_menuEdit.addSeparator();
		_menuEditTable.setEnabled(false);
		_menuEdit.add(_menuEditTable);

		_menuEditTable.add(getAction(AppletConstants.BPC_COPY_TABLE));
		_menuEditTable.add(getAction(AppletConstants.BPC_PASTE_TABLE));
		_menuEditTable.addSeparator();
		// _menuEditTable.add(getAction(AppletConstants.BPC_INSERT_ROW_BEFORE));
		// _menuEditTable.add(getAction(AppletConstants.BPC_INSERT_ROW_AFTER));
		_menuEditTable.add(getAction(AppletConstants.BPC_INSERT_ROW_AT_END));
		_menuEditTable.add(getAction(AppletConstants.BPC_DELETE_ROW));
		// WMA TT SPR# 208-214
		_menuEditTable.addSeparator();
		_menuEditTable.add(getAction(AppletConstants.BPC_LOCATOR));
		JMenuItem showDB2ColumnNames = new JMenuItem(CscTable.SHOW_DB2_COL_STRING);
		showDB2ColumnNames.setEnabled(false);
		_menuEditTable.add(showDB2ColumnNames);
		JMenuItem verticalView = new JMenuItem(CscTable.VERTICAL_VIEW_STRING);
		verticalView.setEnabled(false);
		_menuEditTable.add(verticalView);
		// build Wizards Menu
		new WizardProductMenu(this, _actions);
		if (!ClientConfig.getInstance().isCompDesigner()) 
		      if (!(_menuWizards.getItemCount() == 0)) {
		         _menuBar.add(_menuWizards);
		      }

		// build Administration (AKA Window) Menu
		_menuBar.add(_menuWindow);
		
		_menuWindow.add(getAction(AppletConstants.BPC_CREATE_COMPANY));
		
		_menuWindow.add(_menuAV);
		_menuAV.add(getAction(AppletConstants.BPC_ALLOWABLE_VALUES));
		_menuAV.add(getAction(AppletConstants.BPC_AV_VERIFY));

		_menuWindow.add(_menuLogging);
		_menuLogging.add(getAction(AppletConstants.BPC_CLIENT_LOGGING));

		// uncomment to add color theme dialog access
		// _menuWindow.add(getAction(AppletConstants.BPC_COLOR_THEME));

		// build Help Menu
		_menuBar.add(_menuHelp);

//		if (!(_menuWizards.getItemCount() == 0)) {
//			_menuHelp.add(getAction(AppletConstants.BPC_WIZARD_HELP));
//		}

		_menuHelp.add(getAction(AppletConstants.BPC_HELP_INDEX));
		_menuHelp.add(getAction(AppletConstants.BPC_ABOUT));

		_menuBar.setBorder(new EmptyBorder(0,0,0,0));
		setMenuColor();

		/*
		Font oldFont = _menuFile.getFont();
		Font newFont = new Font(oldFont.getFamily(), Font.BOLD, oldFont
				.getSize());
		_menuFile.setFont(newFont);
		_menuEdit.setFont(newFont);
		_menuWizards.setFont(newFont);
		_menuWindow.setFont(newFont);
		_menuHelp.setFont(newFont);
		*/
		
		// combine title bar and menu bar to add to the NORTH
		buildTitleBar();
		JPanel top = new JPanel(new BorderLayout());
		top.add(_titleBar, BorderLayout.NORTH);
		top.add(_menuBar, BorderLayout.SOUTH);

		// setJMenuBar(_menuBar);
		getContentPane().add(top, BorderLayout.NORTH);
	}

	private void setMenuColor() {
		Color menuBg = Color.WHITE;
		Color menuFg = Color.BLACK;
		PlasticTheme theme = PlasticLookAndFeel.getPlasticTheme();
		if (theme instanceof IPWTheme) {
			IPWTheme pwTheme = (IPWTheme) theme;
			menuBg = pwTheme.getMenubarBackground();
			menuFg = pwTheme.getMenubarForeground();
		}
		_menuBar.setBackground(menuBg);
		_menuBar.setForeground(menuFg);
		_menuFile.setForeground(menuFg);
		_menuEdit.setForeground(menuFg);
		_menuWizards.setForeground(menuFg);
		_menuWindow.setForeground(menuFg);
		_menuHelp.setForeground(menuFg);
	}

	private void buildTitleBar() {
		String system = ClientConfig.getInstance().getProductSystem();
      if (ClientConfig.getInstance().isCompDesigner()) {
			String html = "<html><table cellborder=\"0\" cellpadding=\"0\" border=\"0\" width=\"100%\" style=\"border-bottom: 2 solid #000000;\">"
				+ "<tr>"
				+ "  <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>"
				+ "  <td align=\"right\"><I>PERFORMANCE</I><br><I>PLUS</I></td>"
				+ "  </tr></table></html>";
			String html2 = "<html><table cellborder=\"0\" cellpadding=\"0\" border=\"0\" width=\"100%\" style=\"border-bottom: 2 solid #000000;\">"
				+ "<tr>"
				+ "  <td><B><I></I> - COMPENSATION DESIGNER</B></td>"
				+ "  </tr></table></html>";

			_titleBar.setLayout(new FlowLayout(FlowLayout.LEFT));
			JLabel logo = new JLabel(ImageLoader.CSC_LOGO);
			logo.setBackground(Color.BLACK);
			_titleBar.add(logo);
			_title1 = new JLabel(html);
			_title1.setFont(new Font(Font.DIALOG , Font.PLAIN, 10));
			_titleBar.add(_title1);
			_title2 = new JLabel(html2);
			_title2.setFont(new Font(Font.DIALOG , Font.PLAIN, 10));
			_titleBar.add(_title2);
		}
		else if (Constants.SYSTEM_WMA.equalsIgnoreCase(system)) {
			String html = "<html><table cellborder=\"0\" cellpadding=\"0\" border=\"0\" width=\"100%\" style=\"border-bottom: 2 solid #000000;\">"
					+ "<tr>"
					+ "  <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>"
					+ "  <td align=\"right\">WEALTH<br>MANAGEMENT</td>"
					+ "  </tr></table></html>";
			String html2 = "<html><table cellborder=\"0\" cellpadding=\"0\" border=\"0\" width=\"100%\" style=\"border-bottom: 2 solid #000000;\">"
					+ "<tr>"
					+ "  <td><B><I>ACCELERATOR</I> - PRODUCT WIZARD ("+ClientConfig.getInstance().getProductVersion()+")</B></td>"
					+ "  </tr></table></html>";

			_titleBar.setLayout(new FlowLayout(FlowLayout.LEFT));
			JLabel logo = new JLabel(ImageLoader.CSC_LOGO);
			logo.setBackground(Color.BLACK);
			_titleBar.add(logo);
			_title1 = new JLabel(html);
			_title1.setFont(new Font(Font.DIALOG , Font.PLAIN, 10));
			_titleBar.add(_title1);
			_title2 = new JLabel(html2);
			_title2.setFont(new Font(Font.DIALOG , Font.PLAIN, 10));
			_titleBar.add(_title2);
		} else {
			_titleBar.setLayout(new FlowLayout(FlowLayout.LEFT));
			_title1 = new JLabel(ClientConfig.getInstance().getProductName()
					.toUpperCase());
			_titleBar.add(_title1);
			_title2 = new JLabel("");
		}

		_titleBar.setBorder(new EmptyBorder(0,0,0,0));
		setTitlebarColor();
	}

	private void setTitlebarColor() {
		Color titleBg = Color.BLACK;
		Color titleFg = Color.WHITE;
		PlasticTheme theme = PlasticLookAndFeel.getPlasticTheme();
		if (theme instanceof IPWTheme) {
			IPWTheme pwTheme = (IPWTheme) theme;
			titleBg = pwTheme.getTitlebarBackground();
			titleFg = pwTheme.getTitlebarForeground();
		}
		_titleBar.setBackground(titleBg);
		_title1.setForeground(titleFg);
		_title2.setForeground(titleFg);
	}

	private void setActions() {

		_actions.set(AppletConstants.BPC_IMPORT, new ActionImport("Rules...",
				this));
		_actions.set(AppletConstants.BPC_IMPORT_DECLARED_RATES,
				new ActionImportDeclaredRates("Declared Rates...", this));
		_actions.set(AppletConstants.BPC_IMPORT_RESERVE_RATES,
				new ActionImportReserveRates("Reserve Rates...", this));
		_actions.set(AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES,
				new ActionImportAnnualStmtRates("Annual Statement Rates...",
						this));
		_actions.set(AppletConstants.BPC_ADD_NEW_LOB, new ActionAddNewLOB(
				"Add New Line of Business...", this));
		_actions.set(AppletConstants.BPC_EXPORT, new ActionExport("Export Rule...",
				this));
		_actions.set(AppletConstants.BPC_SAVE, new ActionSave("Save", this));
		_actions.set(AppletConstants.BPC_SAVE_WIP, new ActionSaveToWIP(
				"Defer Promotion", this));
		_actions.set(AppletConstants.BPC_ADD_NEW_FUND, new ActionAddNewFund(
				"Add New Fund...", this));
		_actions.set(AppletConstants.BPC_BILLDATE_DIRECT,
				new ActionBillDateDirect("Direct...", this));
		_actions.set(AppletConstants.BPC_BILLDATE_PAC, new ActionBillDatePAC(
				"PAC...", this));
		_actions
				.set(AppletConstants.BPC_UPDATE_INT_RATES,
						new ActionUpdateInterestRates(
								"Update Interest Rates...", this));
		_actions.set(AppletConstants.BPC_UPDATE_RESERVE_INT_RATES,
				new ActionUpdateReserveInterestRates(
						"Update Reserve Interest Rates...", this));
		_actions.set(AppletConstants.BPC_UPDATE_ANNUAL_STMT_RATES,
				new ActionUpdateAnnualStatementRates(
						"Update Annual Statement Rates...", this));
		_actions.set(AppletConstants.BPC_CLONE_PLAN, new ActionClonePlan(
				"Clone A Plan...", this, false));
		_actions.set(AppletConstants.BPC_CLONE_PAYOUT_PLAN,
				new ActionClonePlan("Clone A Plan...", this, true));
		_actions.set(AppletConstants.BPC_CLONE_RIDER, new ActionCloneRider(
				"Clone A Rider...", this));
		if (_application) {
			_actions
					.set(AppletConstants.BPC_EXIT, new ActionExit("Exit", this));
		} else {
			_actions.set(AppletConstants.BPC_EXIT, new ActionExit(
					"Exit to Login", this));
		}

		_actions.set(AppletConstants.BPC_CUT_TABLE, new ActionCutTable("Cut",
				this));
		_actions.set(AppletConstants.BPC_COPY_TABLE, new ActionCopyTable(
				"Copy", this));
		_actions.set(AppletConstants.BPC_PASTE_TABLE, new ActionPasteTable(
				"Paste", this));
		_actions.set(AppletConstants.BPC_INSERT_ROW_BEFORE,
				new ActionInsertRowBefore("Insert Row Before", this));
		_actions.set(AppletConstants.BPC_INSERT_ROW_AFTER,
				new ActionInsertRowAfter("Insert Row After", this));
		_actions.set(AppletConstants.BPC_DELETE_ROW, new ActionDeleteRow(
				"Delete Row", this));
		_actions.set(AppletConstants.BPC_INSERT_ROW_AT_END,
				new ActionInsertAtEnd("Insert New Row", this));
		_actions.set(AppletConstants.BPC_ALLOWABLE_VALUES,
				new ActionAllowableValues("Maintain", this));
		// WMA TT SPR# 639
		_actions.set(AppletConstants.BPC_AV_VERIFY, new ActionVerifyAV(
				"Verify...", null, this));
		_actions.set(AppletConstants.BPC_PASTE_TREE, new ActionPasteTree(
				"Paste", this));
		_actions.set(AppletConstants.BPC_EXCLUDE_SUBTREE,
				new ActionExcludeNode("Exclude Node", this));
		_actions.set(AppletConstants.BPC_DELETE_SUBTREE, new ActionDeleteNode(
				"Delete Node", this));
		_actions.set(AppletConstants.BPC_VALIDATE_PLAN, new ActionValidatePlan(
				"Validate Plan", this));
		_actions.set(AppletConstants.BPC_EXCLUDE_TABLEROWS,
				new ActionExcludeRows("Exclude Row(s)", this));
		_actions.set(AppletConstants.BPC_DELETE_TABLEROWS,
				new ActionDeleteRows("Delete Row(s)", this));
		// WMA TT SPR# 639
		_actions.set(AppletConstants.BPC_WIZARD_HELP, new ActionWizardHelp(
				"Wizard Help", this));
		_actions.set(AppletConstants.BPC_HELP_INDEX, new ActionHelpIndex(
				"Index", this));
		_actions.set(AppletConstants.BPC_ABOUT, new ActionAbout("About",
				ImageLoader.CSC_LOGO, this, _userId));
		_actions.set(AppletConstants.BPC_NEXT, new ActionPagingNext(
				"Page Down", ImageLoader.DOWNICON, this));
		_actions.set(AppletConstants.BPC_PREVIOUS, new ActionPagingPrevious(
				"Page Up", ImageLoader.UP_ICON, this));
		_actions.set(AppletConstants.BPC_LOCATOR, new ActionShowLocator(
				"Locate...", this));

		_actions.set(AppletConstants.BPC_CLIENT_LOGGING,
				new ActionClientLogging("Client Logging...", this));
		
		_actions.set(AppletConstants.BPC_CREATE_COMPANY,
				new ActionCreateCompany("Create Company...", this, true));

		_actions.set(AppletConstants.BPC_ALLOC_MODEL_WIZ,
				new ActionUpdateAllocModel("Allocation Model...", this, false,
						null));
		_actions.set(AppletConstants.BPC_ALLOC_MODEL_PAYOUT_WIZ,
				new ActionUpdateAllocModel("Allocation Model...", this, true,
						null));
		_actions.set(AppletConstants.BPC_AVAIL_FUNDS_WIZ,
				new ActionUpdateAvailFunds("Update Available Funds...", this,
						false, null));
		_actions.set(AppletConstants.BPC_AVAIL_FUNDS_PAYOUT_WIZ,
				new ActionUpdateAvailFunds("Update Available Funds...", this,
						true, null));
		// ENH992
		_actions.set(AppletConstants.BPC_UNREG_SUBSETS_WIZ,
				new ActionUnregSubsets("Manage Unregistered Orphan Subsets...", this));

		// WMA TT SPR# 208-214
		_actions.set(AppletConstants.BPC_COPY_TREE, new ActionCopyTree("Copy",
				this));
		_actions.set(AppletConstants.BPC_PASTE_TREE, new ActionPasteTree(
				"Paste", this));

		_actions.set(AppletConstants.BPC_DISASSOCIATE_SUBSET,
				new ActionDisassociateSubset("Disassociate Subset", this));
		_actions.set(AppletConstants.BPC_CLONE_SUBSET, new ActionCloneSubset(
				"Clone Subset", this, null, null));
		_actions.set(AppletConstants.BPC_RENAME_SUBSET, new ActionRenameSubset(
				"Rename Subset", this, null, null));
		/*
		 * SPR 2458 Removed delete subset for now
		 * _actions.set(AppletConstants.BPC_DELETE_SUBSET, new
		 * ActionCloneSubset( "Delete Subset", this, null, null));
		 */
		_actions.set(AppletConstants.BPC_WHERE_IS_USED, new ActionWhereUsed(
				"Where is used", this, null));
		_actions.set(AppletConstants.BPC_SHOW_TABLEID_SUBSET,
				new ActionShowTableidSubset("Show Table ID and Subset", this));

		_actions.set(AppletConstants.BPC_COLOR_THEME, new ActionColorTheme(
				"Color...", this));

		// ENH764
		_actions.set(AppletConstants.BPC_REPLACE, new ActionReplace(
				"Replace...", this));
		
		_actions.set(AppletConstants.BPC_REPORT, new ActionReport(
				"Report...", this));
	}

	private String buildServerUrl(URL url, String contextPath) {

		int port = url.getPort();
		StringBuffer sb = new StringBuffer(160);

		_log.debug("applet code base: '" + url.toString() + "'");
		_log.debug("protocol: '" + url.getProtocol() + "'");
		_log.debug("host: '" + url.getHost() + "'");
		_log.debug("port: '" + port + "'");
		_log.debug("file: '" + url.getFile() + "'");
		_log.debug("context path: '" + contextPath + "'");

		sb.append(url.getProtocol());
		sb.append("://");
		sb.append(url.getHost());

		if (port != -1) {
			sb.append(":");
			sb.append(port);
		}

		sb.append(contextPath);
		sb.append("/");

		return sb.toString();
	}

	private void buildToolsFrame() throws IOException, Exception {

		_toolsFrame = new ToolsFrame(this, _desktop);
		_desktop.add(_toolsFrame, new Integer(1));
		_toolsFrame.setMaximum(true);
	}


	/**
	 * Method destroy
	 */

	public void destroy() {

		_log.debug("destroy called");

		if (_frames.size() != 0) {
			int k = 0;

			for (int i = 0; i < _frames.size(); i++) {
				EnvironmentFrame ef = _frames.elementAt(i);

				if (ef.getFilterType().equals(EnvironmentFrame.PROMOTION)
						|| ef.getFilterType().equals(
								EnvironmentFrame.APPLY_CHANGES)) {
					k++;
					try {
						HttpComm _httpComm = getHttpComm();
						String targetSchema = ef.getPromotionTarget();

						if (targetSchema != null) {
							_httpComm.addFormParameter("TargetEnv",
									targetSchema);
						}

						_httpComm.addFormParameter("Environment", ef
								.getSchema());
						_httpComm.addFormParameter("FilterType", ef
								.getFilterType());
						_httpComm.addFormParameter(Actions.ACTION,
								Actions.UnLockRowsAction);
						int rc = _httpComm.postForm(new StringBuffer(), false);
						if (rc != 200) {
							CscModalDialog.showError(_httpComm.getMessage(), "Unlock rows failed");
						}
					} catch (Exception ex) {
						_log.error(ex.getMessage(), ex);
					}
				}
			}
		}
	}

	/**
	 * Method getAction
	 * 
	 * @param id
	 * @return
	 */

	public Action getAction(int id) {
		return _actions.get(id);
	}

	/**
	 * Method getAppletContext
	 * 
	 * @return
	 */

	public AppletContext getAppletContext() {

		if (_application) {
			return new AppletContext() {

				public Applet getApplet(String name) {
					return null;
				}

				public Iterator getStreamKeys() {
					return null;
				}

				public void setStream(String key, InputStream stream)
						throws IOException {
				}

				public InputStream getStream(String key) {
					return null;
				}

				public AudioClip getAudioClip(URL url) {
					return null;
				}

				public Image getImage(URL url) {
					return null;
				}

				public Enumeration getApplets() {
					return null;
				}

				public void showDocument(URL url) {
					showHTMLDocument(getServerUrl()+url);
				}

				public void showDocument(URL url, String target) {
					showDocument(url);
				}

				public void showStatus(String status) {
				}

			};
		} else {
			return super.getAppletContext();
		}
	}

	/**
	 * Method getAppletInfo
	 * 
	 * @return
	 */

	public String getAppletInfo() {
		return ClientConfig.getInstance().getProductName() + " "
				+ ClientConfig.getInstance().getProductVersion();
	}

	/**
	 * Method getASUData
	 * 
	 * @return
	 */

	public String getASUData() {
		return asuData;
	}

	/**
	 * Method getAuditFilter
	 * 
	 * @return
	 */

	public String getAuditFilter() {

		int k;
		String s = "";

		k = auditFilter.length;
		s = auditFilter[0];
		for (int i = 1; i < k; i++) {
			s += "|" + auditFilter[i];
		}
		return s;
	}

	/**
	 * Method getAuthorizedEnvironments
	 * 
	 * @return
	 */

	public Vector<EnvironmentElement> getAuthorizedEnvironments() {
		return new Vector<EnvironmentElement>(_user.getEnvMap().get(User.VIEW));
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
		return _clipboard;
	}

	/**
	 * Method getCurrentCompanyCode
	 * 
	 * @return
	 */

	public String getCurrentCompanyCode() {
		return _currentCompanyCode;
	}

	/**
	 * Method getCurrentFrame
	 * 
	 * @return
	 */

	public EnvironmentFrame getCurrentFrame() {

		for (int i = 0; i < _frames.size(); i++) {
			EnvironmentFrame f = _frames.elementAt(i);

			if (f.isSelected()) {
				return f;
			}
		}

		return null;
	}

	/**
	 * Method getDesktopPane
	 * 
	 * @return
	 */

	public JDesktopPane getDesktopPane() {
		return _desktop;
	}

	/**
	 * Method getDocumentBase
	 * 
	 * @return
	 */

	public URL getDocumentBase() {

		if (_application) {
			return _documentBase;
		} else {
			return super.getDocumentBase();
		}
	}
	
	public void setDocumentBase(String url) {
		try{
		_documentBase = new URL(url);
		}catch (Exception e) {
			_log.error(e.getMessage(), e);
		}
	}

	/**
	 * Method getExportSource
	 * 
	 * @return
	 */

	public String getExportSource() {
		return _exportSource;
	}

	// WMABASEIXI-3790 - provide projects/tables/users to export/report
	public String getExportProjects() {
		String exportProjects = "None";
		EnvironmentFrame ef = getCurrentFrame();
		if ( ef != null ) {
			exportProjects = ef.getExportProjects();
		}
		return exportProjects;
	}

	public String getExportTableIds() {
		String exportTableIds = "None";
		EnvironmentFrame ef = getCurrentFrame();
		if ( ef != null ) {
			exportTableIds = ef.getExportTableIds();
		}
		return exportTableIds;
	}

	public String getExportUserIds() {
		String exportUserIds = "None";
		EnvironmentFrame ef = getCurrentFrame();
		if ( ef != null ) {
			exportUserIds = ef.getExportUserIds();
		}
		return exportUserIds;
	}

	/**
	 * Method getExportSQL
	 * 
	 * @return
	 */

	public String getExportSQL() {
		return _exportSQL;
	}

	/**
	 * Method getHttpComm
	 * 
	 * @return
	 */

	public HttpComm getHttpComm() {
		return getHttpComm(true);
	}

	// ENH961 - allow for HttpComm without WaitCursor
	public HttpComm getHttpComm(boolean waitCursor) {
		WaitCursor cursor = (waitCursor) ? _waitCursor : null;
		return new HttpComm(cursor, _serverURL, _sessionId, useGzip);
	}

	/**
	 * Method getImage
	 * 
	 * @param url
	 * @param name
	 * @return
	 */

	public Image getImage(URL url, String name) {

		if (_application) {
			URL imageURL = null;

			try {
				imageURL = new URL(url, name);
				return createImage((java.awt.image.ImageProducer) imageURL
						.getContent());
			} catch (MalformedURLException e) {
				return null;
			} catch (IOException e) {
				return null;
			}
		} else {
			return super.getImage(url, name);
		}
	}

	/**
	 * Method getImportFilterType
	 * 
	 * @return
	 */

	public String getImportFilterType() {
		return _currentFilterType;
	}

	/**
	 * Method getImportProduct
	 * 
	 * @return
	 */

	public String getImportProduct() {
		return _importProduct;
	}

	/**
	 * Method getImportSubsetName
	 * 
	 * @return
	 */

	public String getImportSubsetName() {
		return _currentSubset;
	}

	/**
	 * Method getImportTableName
	 * 
	 * @return
	 */

	public String getImportTableName() {
		return _currentTable;
	}

	/**
	 * Method getImportTarget
	 * 
	 * @return
	 */

	public String getImportTarget() {
		return _importTarget;
	}

	/**
	 * Method getIntRateUpdateWizardParams
	 * 
	 * @return
	 */

	public String getIntRateUpdateWizardParams() {
		return intRateUpdateWizardParams;
	}

	public static List<StructureNode> getStructureNodes(String productPrefix, String planType) {
		String key = productPrefix + planType;
		return structNodeHash.get("CD");
	}

	public static Set<String> getVariations(String productPrefix, String planType, String tableId, String nodeId){
		Set<String> variations = new TreeSet<String>();
		List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
		if ( nodes != null ) {
			for ( StructureNode strNode : nodes ) {
				String stableId = strNode.getTableId();
				String sDropNodeId = strNode.getValidDrop();
			
				if ( stableId.equals(tableId) && sDropNodeId.equals(nodeId) ) {
					String var = strNode.getVariation().trim();
					String translate = ( var.length() == 0 ) ? "Blank" : strNode.getTranslateText().trim();
					variations.add(strNode.getVariation().trim() + " - " + translate);
				}
			}
		}
		return variations;
	}

	/**
	 * Method getPackageName
	 * 
	 * @return
	 */

	public String getPackageName() {
		return _packageName;
	}

	/**
	 * Insert the method's description here. Creation date: (09/05/2001 5:10:16
	 * PM)
	 * 
	 * @return java.lang.String
	 * @param key
	 *            java.lang.String
	 */

	public String getParameter(String key) {

		if (_application) {
			try {
				return System.getProperty(key);
			} catch (Exception ex) {
				return null;
			}
		} else {
			return super.getParameter(key);
		}
	}

	private String getParameter(String key, String defaultValue) {

		String value = getParameter(key);

		if (value == null) {
			value = defaultValue;
		}

		return value;
	}

//	private boolean getParameter(String key, boolean defaultValue) {
//
//		boolean b = defaultValue;
//		String s = getParameter(key);
//
//		if (s != null) {
//			if (s.equalsIgnoreCase("yes") || s.equalsIgnoreCase("y")
//					|| s.equalsIgnoreCase("true") || s.equalsIgnoreCase("on")
//					|| s.equalsIgnoreCase("1")) {
//				b = true;
//			} else {
//				b = false;
//			}
//		}
//
//		return b;
//	}

	/**
	 * Method getParameterInfo
	 * 
	 * @return
	 */

	public String[][] getParameterInfo() {
		return null;
	}

	/**
	 * Method getProjects
	 * 
	 * @param envSchema
	 * @return
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public ArrayList<String> getProjects(String envSchema) throws Exception {

		ArrayList<String> projects = null;
		BufferedReader br = null;
		String s;

		try {
			StringBuffer sb = new StringBuffer(1024);
			HttpComm _httpComm = getHttpComm();
			_httpComm.addFormParameter("environment", envSchema);
			_httpComm.addFormParameter(Actions.ACTION, Actions.ProjectsAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				projects = new ArrayList<String>(8);
				br = new BufferedReader(new StringReader(sb.toString()));

				br.readLine(); // ignore first line,heading

				while ((s = br.readLine()) != null) {
					_log.debug("prj record: " + s);
					projects.add(s);
				}
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		return projects;
	}

	/**
	 * Method getResIntWizardParams
	 * 
	 * @return
	 */

	public String getResIntWizardParams() {
		return resIntWizardParams;
	}

	/**
	 * Method getServerUrl
	 * 
	 * @return
	 */

	public String getServerUrl() {
		return _serverURL;
	}
	
	public void setServerUrl(String url) {
		_serverURL= url;
	}

	/**
	 * Method getToolsFrame
	 * 
	 * @return
	 */

	public ToolsFrame getToolsFrame() {
		return _toolsFrame;
	}

	/**
	 * Method getUser
	 * 
	 * @return
	 */

	public User getUser() {
		return _user;
	}

	/**
	 * Method getSessionId
	 * 
	 * @return
	 */

	// public String getSessionId()
	// {
	// return _sessionId;
	// }
	/**
	 * Method getUser
	 * 
	 * @param userId
	 * @param bSessionUser
	 * @return
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public User getUser(String userId, boolean bSessionUser)
			{

		_log.debug("In get User method userid is " + userId);
		if ((userId == null) || (userId.trim().length() == 0)) {
			return null;
		}

		HttpComm httpComm = getHttpComm();
		StringBuffer sb = new StringBuffer(1024);
		User user = null;

		try {
			if (bSessionUser) {
				httpComm.addFormParameter("pwaction", "GET_LOGGED_IN_USER");
			} else {
				httpComm.addFormParameter("pwaction", "GET_USER");
				httpComm.addFormParameter("userid", userId);

			}
			httpComm.addFormParameter(Actions.ACTION, Actions.SecurityAction);
			int rc = httpComm.postForm(sb, false);

			if (rc == 200) {
				user = new User(sb.toString());
				// rpy
			} else{
				showInitializationError(httpComm.getMessage());
			}
		}
		catch (IOException e) {
			_log.error(e.getMessage(), e);
			showInitializationError(e.getMessage());
		}
		catch (Exception e) {
			_log.error(e.getMessage(), e);
		}
		return user;
		
	}

	/**
	 * Method getUserId
	 * 
	 * @return
	 */

	public String getUserId() {
		return _userId;
	}
	
	public void setUserId(String userId) {
		 _userId = userId;
	}

	/**
	 * Method getViewMode
	 * 
	 * @return
	 */

	public int getViewMode() {
		return _appletViewMode;
	}

	/**
	 * Method getViewMode
	 * 
	 * @param mode
	 * @return
	 */

	public String getViewMode(int mode) {

		switch (mode) {

			case AppletConstants.VIEW_WITH_CHANGES:
				return "with";
			case AppletConstants.VIEW_WITHOUT_CHANGES:
				return "without";
			case AppletConstants.VIEW_CHANGES_ONLY:
				return "only";

			default:
				return null;
		}
	}

	/**
	 * Method getWaitCursor
	 * 
	 * @return
	 */

	public WaitCursor getWaitCursor() {
		return _waitCursor;
	}

	private boolean initialize(){
		ToolTipManager ttm;

		try 
		{
			ttm = ToolTipManager.sharedInstance();
			ttm.setDismissDelay(ttm.getDismissDelay() + ttm.getDismissDelay());
			_waitCursor = new WaitCursor(getGlassPane());
			useGzip = false;//getParameter("gZip", "false").equalsIgnoreCase("true");

			_log.debug("gZIP is " + useGzip);

			if (_application) {
				if (!login())
					return false;
				_user = getUser(_userId, true);
			} else {
				jsObj = JSObject.getWindow(this);
				_documentBase = super.getDocumentBase();
				_serverURL = buildServerUrl(_documentBase, getParameter("context-path", "/pw"));
				_appletContext = getAppletContext();
				_user = getUser(getParameter("user", "SUPERUSR"), true);
				if ( _user != null )
					_userId = _user.getUserId().toUpperCase();
				_log.debug("Username from initialize method is" + _userId);
			}

			_log.debug("_serverURL: '" + _serverURL + "'");
			_contentPane = getContentPane();
			initComponents();
			_clipboard = new Clipboard("ProductWizard");
			_nodeCreator = new NodeCreator(this);
			structNodeHash = _nodeCreator.getStructureNodes();

			if ( _user == null ) {
				showInitializationError("Error creating user");
			} else {
				Vector<EnvironmentElement> envs = getAuthorizedEnvironments();
				if ( envs == null || envs.size() == 0 ) {
					showInitializationError("No authorized environments.");
					setStatus(" No authorized environments.");
				}
			}

			return true;
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			return false;
		}
	}

	// can't use CscModalDialog before applet is showing
	private void showInitializationError(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Initialization Error",
				JOptionPane.ERROR_MESSAGE);
	}
	
	private void configureUI() {
		Options.setDefaultIconSize(new Dimension(16, 16));

		Settings settings = Settings.createDefault(_colorTheme);

		// Set font options
		UIManager.put(Options.USE_SYSTEM_FONTS_APP_KEY, settings
				.isUseSystemFonts());
		//Options.setGlobalFontSizeHints(settings.getFontSizeHints());
		Options.setUseNarrowButtons(settings.isUseNarrowButtons());

		// Global options
		Options.setTabIconsEnabled(settings.isTabIconsEnabled());
		UIManager.put(Options.POPUP_DROP_SHADOW_ENABLED_KEY, settings
				.isPopupDropShadowEnabled());
		
		// CCCV-E552 - Plastic Text UI selects all upon focus.
		// We don't want that in tables, so use Metal for table text
		UIManager.put("CscTableTextField", "javax.swing.plaf.metal.MetalTextFieldUI");

		// Swing Settings
		LookAndFeel selectedLaf = settings.getSelectedLookAndFeel();
		if (selectedLaf instanceof PlasticLookAndFeel) {
			PlasticLookAndFeel.setPlasticTheme(settings.getSelectedTheme());
			PlasticLookAndFeel.setTabStyle(settings.getPlasticTabStyle());
			PlasticLookAndFeel.setHighContrastFocusColorsEnabled(settings
					.isPlasticHighContrastFocusEnabled());
		} else if (selectedLaf.getClass() == MetalLookAndFeel.class) {
			MetalLookAndFeel.setCurrentTheme(new DefaultMetalTheme());
		}

		try {
			UIManager.setLookAndFeel(selectedLaf);
		} catch (Exception e) {
			_log.error("Can't change L&F: " + e);
		}

	}

	/**
	 * Method init
	 */
	public void init() {
		try {
			javax.swing.SwingUtilities.invokeAndWait(new Runnable() {
				public void run() {
					ClientConfig config = ClientConfig.getInstance();
					
					_colorTheme = getParameter("colorTheme", "WMA");
					String _productSystem = getParameter("system", "PPLUS");
					// ENH946 - use constants for fund info defaults
					String maxFund = getParameter("maxFund", Constants.MAX_FUND_NUMBER);
					String maxFundDigit = getParameter("maxFundDigit", Constants.MAX_FUND_DIGITS);
					String defaultFund = getParameter("defaultFund", Constants.DEFAULT_FUND);
					String productName = getParameter("productName", "PPlus Compensation designer");
					String productVersion = getParameter("productVersion", "09.1.0");
					String v1mode = getParameter("v1mode", "false");
								
					config.setProductSystem(_productSystem);
					config.setColorTheme(_colorTheme);
					// ENH946 - correct setMaxFundDigits method name
					config.setMaxFundDigits(maxFundDigit);
					config.setDefaultFund(defaultFund);
					config.setMaxFundNumber(maxFund);
					config.setProductName(productName);
					config.setProductVersion(productVersion);
					config.setV1mode(v1mode.equalsIgnoreCase("true"));
					
					configureUI();
					boolean initialized = initialize();
					if (!initialized){
						System.exit(0);
					}
					
					SwingUtilities.updateComponentTreeUI(ProductWizardApplet.this);
					
				}
			});
		} catch (Exception e) {
			_log.error("initialize() didn't successfully complete", e);
		}
	}

	public void colorThemeChanged() {
		configureUI();
		setTitlebarColor();
		setMenuColor();
		_toolsFrame.setBackgroundColors();
		SwingUtilities.updateComponentTreeUI(ProductWizardApplet.this);
	}

	public String getColorTheme() {
		return _colorTheme;
	}

	public void setColorTheme(String theme) {
		_colorTheme = theme;
		colorThemeChanged();
	}

	public QuickBar getQuickBar() {
		return _quickBar;
	}

	private void initComponents() throws Exception {
		_desktop.setAutoscrolls(true);
		_desktop.setOpaque(true);
		// our own desktop manager is needed to allow iconify to the quickbar
		_desktop.setDesktopManager(_pwDesktopManager);
		_desktop.setDragMode(JDesktopPane.OUTLINE_DRAG_MODE);

		_cbMenuItemToolbar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				_toolsFrame.setVisible(_cbMenuItemToolbar.isSelected());
			}
		});

		_contentPane.add(_desktop, BorderLayout.CENTER);
		_contentPane.add(_status, BorderLayout.SOUTH);
		// _contentPane.add(_quickBar, BorderLayout.WEST);
		_contentPane.add(new ScrollingBar(_quickBar), BorderLayout.WEST);

		_status.setBorder(new EtchedBorder(EtchedBorder.RAISED));

		_status.setText(" ");

		if (!setInstallConfig())
			_log.debug("Could not get installation configuation");

		buildMenu();
		buildToolsFrame();
		setDesktopImage();

		_bcs.addBooleanChangeListener(this);
		_contentPane.setVisible(true);
	}

	/**
	 * Method getInstallConfig
	 * 
	 * @return
	 */

	public InstallConfigBean getInstallConfig() {
		return iConfig;
	}

	private boolean setInstallConfig() {
		StringBuffer sb = new StringBuffer(256);
		boolean success = false;

		try {
			HttpComm _httpComm = getHttpComm();
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.InstallConfigAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc != 200) {
				showInitializationError(_httpComm.getMessage());
				return false;
			}

			iConfig = new InstallConfigBean(sb.toString());
			success = true;

		} catch (Exception exp) {
			showInitializationError("InstallConfigAction failed. Contact your systems administrator");
			_log.error(exp.getMessage(), exp);
		}
		return success;
	}

	/**
	 * Method isApplication
	 * 
	 * @return
	 */

	public boolean isApplication() {
		return _application;
	}

	
	public boolean login(String userid, String passwd,StringBuffer msg) {
		HttpComm httpComm;

		try {
			httpComm = new HttpComm(_waitCursor, _serverURL, useGzip);
			httpComm.addFormParameter("app_login", "true");
			httpComm.addFormParameter(Actions.ACTION, Actions.SessionAction);
			int rc = httpComm.getSession();

			if (rc != 200) {
				System.out.println("Login Failed.Unable to create session "
						+ httpComm.getMessage());
				return false;
			}

			_sessionId = httpComm.getSessionId();

			StringBuffer sb = new StringBuffer(64);
			Dimension screenSize = getToolkit().getScreenSize();
			httpComm = getHttpComm();
			httpComm.addFormParameter("userid", userid);
			httpComm.addFormParameter("passwd", passwd);
			httpComm.addFormParameter("combo", "");
			httpComm.addFormParameter("pwaction", "LOGIN");
			httpComm.addFormParameter("screen_width", String
					.valueOf((int) (screenSize.getWidth())));
			httpComm.addFormParameter("screen_height", String
					.valueOf((int) (screenSize.getHeight())));
			httpComm.addFormParameter("pw", "Application");
			httpComm.addFormParameter(Actions.ACTION, Actions.SecurityAction);
			rc = httpComm.postForm(sb, false);

			if (rc != 200) {
				System.out.println("Login Failed. " + httpComm.getMessage());
				return false;
			}

			String result = sb.substring(0, sb.length() - 1);
			if (result.equalsIgnoreCase("Login Successful")) {
				_log.debug("You are logged in as " + _userId);
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			_log.error("Login Error:" + e);
			msg.append(e.getMessage());
			return false;

		}
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(String[] args) {

		double widthFactor;
		double heightFactor;

		// Determine Product Wizard width and height
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

		if (screenSize.width <= 800) {
			widthFactor = 0.96;
			heightFactor = 0.7;
		} else if ((screenSize.width > 800) && (screenSize.width <= 1024)) {
			widthFactor = 0.96;
			heightFactor = 0.78;
		} else {
			widthFactor = 0.96;
			heightFactor = 0.85;
		}
		Dimension frameSize = new Dimension(
				(int) (widthFactor * screenSize.width),
				(int) (heightFactor * screenSize.height));

		// Create the Product Wizard Applet and set the size
		ProductWizardApplet productWizardApplet = new ProductWizardApplet();

		productWizardApplet.setApplication();
		productWizardApplet.setSize(frameSize);

		// Create a Product Wizard Frame and set the size and Icon
		JFrame productWizardFrame = new JFrame();

		productWizardFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		/* rpy */
		productWizardFrame.setTitle(ClientConfig.getInstance()
				.getProductName());

		/*  */

		// Add the Applet to the Frame
		productWizardFrame.getContentPane().add(productWizardApplet,
				BorderLayout.CENTER);
		productWizardFrame.addWindowListener(productWizardApplet);
		// Initialize the Applet
		productWizardApplet.init();
		productWizardApplet.start();
		// Set the size and position of the frame
		productWizardFrame.setSize(frameSize);
		productWizardFrame.setLocation((screenSize.width - productWizardFrame
				.getSize().width) / 2, (screenSize.height - productWizardFrame
				.getSize().height) / 2);
		// Set the icon for the Frame
		productWizardFrame.setIconImage(ImageLoader.CSC_LOGO.getImage());
		// Make the Product Wizard frame visible
		productWizardFrame.setVisible(true);
	}

	/**
	 * Method removeEnvironmentFrame
	 * 
	 * @param ef
	 */

	public void removeEnvironmentFrame(EnvironmentFrame ef) {

		//_frames.removeElement(ef);
		_desktop.remove(ef);
		_desktop.repaint();
		ef = null;
		System.gc();
	}

	/**
	 * Method setAction
	 * 
	 * @param key
	 * @param action
	 */

	public void setAction(int key, Action action) {
		_actions.set(key, action);
	}

	/**
	 * Method setApplication
	 */

	public void setApplication() {
		_application = true;
	}

	/**
	 * Method setASUData
	 * 
	 * @param ASUData
	 */

	public void setASUData(String ASUData) {
		this.asuData = ASUData;
	}

	/**
	 * Method setAuditFilter
	 * 
	 * @param s
	 */

	public void setAuditFilter(String[] s) {
		auditFilter = s;
	}

	/**
	 * Method setBrowserStatus
	 * 
	 * @param s
	 */

	public void setBrowserStatus(String s) {
		_appletContext.showStatus(s);
	}

	/**
	 * Method setCurrentCompanyCode
	 * 
	 * @param name
	 */

	public void setCurrentCompanyCode(String name) {
		_currentCompanyCode = name;
	}

	/**
	 * Method setCurrentSubsetName
	 * 
	 * @param subsetName
	 */

	public void setCurrentSubsetName(String subsetName) {
		_currentSubset = subsetName;
	}

	/**
	 * Method setCurrentTablename
	 * 
	 * @param tablename
	 */

	public void setCurrentTablename(String tablename) {
		_currentTable = tablename;
	}

	private void setDesktopImage() {
		/*
		 * int iconWidth = ImageLoader.BG_LOGO.getIconWidth(); int iconHeight =
		 * ImageLoader.BG_LOGO.getIconHeight(); Rectangle r = getBounds();
		 * CenteredImage bg = new CenteredImage(ImageLoader.BG_LOGO, _desktop);
		 * int x = (int) ((r.getWidth() - iconWidth) / 2); int y = (int)
		 * ((r.getHeight() - iconHeight) / 2); bg.setBounds(x, y, iconWidth,
		 * iconHeight); _desktop.add(bg, new Integer(Integer.MIN_VALUE));
		 */
	}

	/**
	 * Method setExportSource
	 * 
	 * @param s
	 */

	public void setExportSource(String s) {
		_exportSource = s;
	}

	/**
	 * Method setExportSQL
	 * 
	 * @param s
	 */

	public void setExportSQL(String s) {
		_exportSQL = s;
	}

	/**
	 * Method setImportFilterType
	 * 
	 * @param s
	 */

	public void setImportFilterType(String s) {
		_currentFilterType = s;
	}

	/**
	 * Method setImportProduct
	 * 
	 * @param prefix
	 */

	public void setImportProduct(String prefix) {
		_importProduct = prefix;
	}

	/**
	 * Method setImportTarget
	 * 
	 * @param importTarget
	 */

	public void setImportTarget(String importTarget) {
		_importTarget = importTarget;
	}

	/**
	 * Method setIntRateUpdateWizardParams
	 * 
	 * @param IntRateUpdateWizardParams
	 */

	public void setIntRateUpdateWizardParams(String IntRateUpdateWizardParams) {
		this.intRateUpdateWizardParams = IntRateUpdateWizardParams;
	}

	/**
	 * Method setPackageName
	 * 
	 * @param packageName
	 */

	public void setPackageName(String packageName) {
		_packageName = packageName;
	}

	/**
	 * Method setResIntWizardParams
	 * 
	 * @param ResIntWizardParams
	 */

	public void setResIntWizardParams(String ResIntWizardParams) {
		this.resIntWizardParams = ResIntWizardParams;
	}

	/**
	 * Method setSchema
	 * 
	 * @param s
	 */

//	public void setSchema(String s) {
//		_dbSchema = s;
//	}

	/**
	 * Method setStatus
	 * 
	 * @param s
	 */

	public void setStatus(String s) {
		_status.setText(s);
	}

	/**
	 * Method setViewMode
	 * 
	 * @param mode
	 */

	public void setViewMode(int mode) {
		_appletViewMode = mode;
	}

	/**
	 * Insert the method's description here. Creation date: (09/10/2001 3:46:07
	 * PM)
	 * 
	 * @param v
	 *            javax.swing.JViewport
	 */

	public void setViewportBackingStoreEnabled(JViewport v) {

		// This a helper method to support Java 1.2.2 compliance
		// Once Java 1.2.2 compliance is not required it can be removed and
		// setScrollMode(BACKINGSTORE_SCROLL_MODE) can be used in its place
		try {
			// Set Viewport scroll mode using reflection - First try Java 1.3.0
			// method
			java.lang.reflect.Method m = v.getClass().getMethod(
					"setScrollMode", new Class[] { Integer.TYPE });
			Object[] arguments = { new Integer(v.getClass().getField(
					"BACKINGSTORE_SCROLL_MODE").getInt(null)) };

			m.invoke(v, arguments);
			return;
		} catch (NoSuchMethodException e) {
			// Method not found so try Java 1.2.0 method below
		} catch (Exception e) {
			_log.error("Error calling setScrollMode(BACKINGSTORE_SCROLL_MODE)"
					+ e);
			return;
		}

		try {
			// Set Viewport scroll mode using reflection - Next try Java 1.2.0
			// method (Depricated in
			// 1.3.0)
			java.lang.reflect.Method m = v.getClass().getMethod(
					"setBackingStoreEnabled", new Class[] { Boolean.TYPE });
			Object[] arguments = { new Boolean(true) };

			m.invoke(v, arguments);
			_log
					.debug("*** setBackingStoreEnabled method used to set scroll mode on JViewport");
			return;
		} catch (Exception e) {
			_log.error("Error calling setBackingStoreEnabled(true)" + e);
		}
	}

	/**
	 * Method start
	 */

	public void start() {
		_log.debug("start called");
	}

	/**
	 * Method stop
	 */

	public void stop() {
		_log.debug("stop called");
	}

	/**
	 * Method treeCloneCommonTblSave
	 * 
	 * @param tableId
	 * @param oldCmpyCode
	 * @param envSchema
	 * @param newCmpyCode
	 * @param userId
	 * @param prjtName
	 * @return
	 */

	/**
	 * Method windowActivated
	 * 
	 * @param e
	 */

	public void windowActivated(java.awt.event.WindowEvent e) {
	}

	/**
	 * Method windowClosed
	 * 
	 * @param e
	 */

	public void windowClosed(java.awt.event.WindowEvent e) {
	}

	/**
	 * Method windowClosing
	 * 
	 * @param e
	 */

	public void windowClosing(java.awt.event.WindowEvent e) {

		Window w = e.getWindow();

		w.setVisible(false);
		w.dispose();
		System.exit(0);
	}

	/**
	 * Method getMenuEditTree
	 * 
	 * @return
	 */

	public JMenu getMenuEditTree() {
		return _menuEditTree;
	}

	// WMA TT SPR# 283 - Added method to access Table submenu
	/**
	 * Method getMenuEditTable
	 * 
	 * @return
	 */

	public JMenu getMenuEditTable() {
		return _menuEditTable;
	}

	/**
	 * Method getAppletMenuBar
	 * 
	 * @return
	 */

	public JMenuBar getAppletMenuBar() {
		return _menuBar;
	}

	/**
	 * Method windowDeactivated
	 * 
	 * @param e
	 */

	public void windowDeactivated(java.awt.event.WindowEvent e) {
	}

	/**
	 * Method windowDeiconified
	 * 
	 * @param e
	 */

	public void windowDeiconified(java.awt.event.WindowEvent e) {
	}

	/**
	 * Method windowIconified
	 * 
	 * @param e
	 */

	public void windowIconified(java.awt.event.WindowEvent e) {
	}

	/**
	 * Method windowOpened
	 * 
	 * @param e
	 */

	public void windowOpened(java.awt.event.WindowEvent e) {
	}

	/**
	 * getActiveCompany returns the active companyCode This makes company code
	 * available for servlet calls requiring it
	 * 
	 * @return String activeCompanyCode
	 * @since May 2003 for Wizards by Environment & Company fix
	 */

	// WMABASEIXI-3701 - don't display error here
	public String getActiveCompany() {
		String activeCompany = null;
		EnvironmentFrame ef = getCurrentFrame();
		if (ef != null) {
			activeCompany = ef.getSelectedCompany();
		}
		return activeCompany;
	}

	public void rebuildMenuEditTree() { // WMA TT SPR# 208-214
		_menuEditTree.removeAll();
		/*_menuEditTree.add(getAction(AppletConstants.BPC_COPY_TREE));
		_menuEditTree.add(getAction(AppletConstants.BPC_PASTE_TREE));
		_menuEditTree.addSeparator();
                if (!ClientConfig.getInstance().isCompDesigner())
		    _menuEditTree.add(getAction(AppletConstants.BPC_DISASSOCIATE_SUBSET));
		_menuEditTree.add(getAction(AppletConstants.BPC_CLONE_SUBSET));
		if (!ClientConfig.getInstance().isCompDesigner())
		    _menuEditTree.add(getAction(AppletConstants.BPC_RENAME_SUBSET));
		
		 * SPR 2458 Removed delete subset for now
		 * _menuEditTree.add(getAction(AppletConstants.BPC_DELETE_SUBSET));
		 
		_menuEditTree.addSeparator();
		_menuEditTree.add(getAction(AppletConstants.BPC_WHERE_IS_USED));
		_menuEditTree.add(getAction(AppletConstants.BPC_SHOW_TABLEID_SUBSET));*/
	}

	public void setFrameBounds(Component frame) {
		if (frame instanceof EnvironmentFrame
				&& ((((EnvironmentFrame) frame).isEntireTableView()
						|| getViewMode() == AppletConstants.VIEW_WITH_CHANGES || getViewMode() == AppletConstants.VIEW_WITHOUT_CHANGES))) {
			setFrameBoundsforEnvFrame(frame);
		} else {
			// set width and height small enough so there can be
			// a few cascading frames in a 1024 x 768 browser
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
			int width = (int) (screen.getWidth() / 1.5);
			int height = (int) (screen.getHeight() / 2.0);
			if ( getViewMode() == AppletConstants.VIEW_CHANGES_ONLY )
				width = 770;

			// make sure frame will fit on desktop
			Rectangle bounds = _desktop.getBounds();
			if ((_nextFrameLocation.getX() + width) > (bounds.getX() + bounds
					.getWidth())
					|| (_nextFrameLocation.getY() + height) > (bounds.getY() + bounds
							.getHeight())) {
				// back to the default position
				_nextFrameLocation
						.setLocation(DEFAULT_FRAME_X, DEFAULT_FRAME_Y);
			}

			frame.setBounds((int) _nextFrameLocation.getX(),
					(int) _nextFrameLocation.getY(), width, height);

			// update next location in a cascading manner
			_nextFrameLocation.setLocation(_nextFrameLocation.getX() + 20,
					_nextFrameLocation.getY() + 25);
		}
	}

	/**
	 * Method setFrameBoundsforEnvFrame
	 * 
	 * setFrameBoundsforEnvFrame sets the size of opened Environment frame
	 * specific to Entire Table View , Business rule view (with changes and
	 * without changes.)
	 * 
	 * @param frame
	 */

	private void setFrameBoundsforEnvFrame(Component frame) {
		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

		int width = (int) (screen.getWidth() / 1.5);
		int height = (int) (screen.getHeight() / 2.0);

		// make sure frame will fit on desktop
		Rectangle bounds = _desktop.getBounds();
		if ((_nextFrameLocationeEnv.getX() + width) > (bounds.getX() + bounds
				.getWidth())
				|| (_nextFrameLocationeEnv.getY() + height) > (bounds.getY() + bounds
						.getHeight())) {
			// back to the default position
			_nextFrameLocationeEnv.setLocation(DEFAULT_FRAME_X_ENV,
					DEFAULT_FRAME_Y_ENV);
		}

		frame.setBounds((int) _nextFrameLocationeEnv.getX(),
				(int) _nextFrameLocationeEnv.getY(), width, height);

		// update next location in a cascading manner
		_nextFrameLocationeEnv.setLocation(_nextFrameLocationeEnv.getX() + 20,
				_nextFrameLocationeEnv.getY() + 25);

	}
	
	public void sendtoLogin(){
		sendBrowserRequest("jsp/redirect.jsp", "_self");
	}
	
	public boolean login() {

		// Create frame for login dialog
		JFrame frame = new JFrame() {

			public Dimension getPreferredSize() {
				return new Dimension(200, 100);
			}
		};

		frame.setTitle("Login frame");
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.pack();
		frame.setVisible(false);
		ClassLoader classLoader = getClass().getClassLoader();
		 
		frame.setIconImage(ImageLoader.CSC_LOGO.getImage());

		LoginDialog loginDialog = new LoginDialog(frame, true, this);
		loginDialog.setVisible(true);

		boolean loginStatus = loginDialog.getLoginStatus();

		loginDialog.dispose();
		return loginStatus;
	}
	
	public void showHTMLDocument(URL url){
		_log.info("Request URL "+url);
		 JEditorPane jep = new JEditorPane();
	     jep.setEditable(false);   
	     
	     try {
	       jep.setPage(url);
	     }catch (IOException e) {
	        jep.setText(url.getPath()+" is not found");
	     }
	     
	     JInternalFrame frame = new JInternalFrame(url.getFile(), true, true, true, true);
	     frame.getContentPane().add(new JScrollPane(jep));
	     frame.setVisible(true);
	     setFrameBounds(frame);
		 _desktop.add(frame, new Integer(2));
	     _desktop.moveToFront(frame);
	    // WMABASEIXI-2220 - select frame 
		try {
			frame.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Frame error");
		}
	}
	
	public void showHTMLDocument(String urlSuffix){
		try{
			showHTMLDocument( new URL(getServerUrl()+urlSuffix));
		}catch (Exception e) {
			_log.error(e.getMessage());
		}
	}
	
	// WMABASEIXI-3860 - show help in a browser
	public void showHelpDocument(String urlSuffix){
		try{
			sendBrowserRequest( new URL(getServerUrl()+urlSuffix), "Help" );
		}catch (Exception e) {
			_log.error(e.getMessage());
		}
	}

	/** WMABASEIXI-2572 */
	
	public void sendBrowserRequest(URL url,String target) {
		_log.info("Request URL <"+url+"> target <"+target+">");
		//getAppletContext().showDocument(url, target);
		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		String[] jsArgs = new String[4];
		jsArgs[0] = url.toString();
		jsArgs[1] = ("_self".equals(target)) ? target : "_blank";
		jsArgs[2] = (screen.getWidth() / 1.5)+"";
		jsArgs[3] = (screen.getHeight() / 2.4)+"";
		try {
			jsObj.call("showDocument", jsArgs);
		} catch (Exception e) {
			_log.error("Error creating browser window", e);
			String message = e.getMessage();
			if ( message == null || message.trim().length() == 0 )
				message = "Error creating browser window";
			CscModalDialog.showError(message, "Error creating browser window");
		}
	}
	
	public void sendBrowserRequest(String urlSuffix,String target) {
		try{	
			sendBrowserRequest(new URL(getServerUrl() + urlSuffix), target);
		} catch (MalformedURLException x) {
			_log.error(x.getClass().getName() + ": " + x.getMessage(), x);
		}
	}

	public void addToFrames(EnvironmentFrame ef) {
		_frames.add(ef);
	}
	
	public void removeFromFrames(EnvironmentFrame ef) {
		_frames.remove(ef);
	}

	public void addToWizFrames(JInternalFrame wf) {
		_wizFrames.add(wf);
	}
	
	public void removeFromWizFrames(JInternalFrame wf) {
		_wizFrames.remove(wf);
	}
	
	public int getNumOpenViews() {
		return _frames.size() + _wizFrames.size();
	}
}
