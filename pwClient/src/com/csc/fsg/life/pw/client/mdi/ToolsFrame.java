/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.io.IOException;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.brcc.CntyCheckMainImpl;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.ImageLoader;

import com.jgoodies.looks.plastic.PlasticLookAndFeel;
import com.jgoodies.looks.plastic.PlasticTheme;
import com.csc.fsg.life.pw.client.plaf.IPWTheme;

/* Modifications: T0111, ENH961, WMABASEIXI-2525, WMABASEIXI-3671 */
// WMABASEIXI-3671 - remove enable/disable tabs
/**
 * Class ToolsFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ToolsFrame extends JInternalFrame {

	public static final String TITLE_ENTIRE_TABLE = "Entire Table";

	public static final String TITLE_SUMMARY = "Summary";

	public static final String TITLE_CONTINUITY_CHECK = "Continuity Check";

	public static final String TITLE_PROMOTE = "Promote";

	public static final String TITLE_APPLY_CHANGES = "Apply Changes";

	public static final String TITLE_AUDIT_ERROR = "Audit/Error";

	public static final String TITLE_BUS_RULE_SEARCH = "Business Rule Search";

	public static final String TITLE_CHANGES_ONLY = "Changes Only";

	int _previousIndex = 0;

	private PackageFilter pf;

	private PackageFilter acf;

	private AuditErrorFilter af;

	private PlanFilter planFilter;

	private EntireTableFilter entireTabFilter;

	private SummaryFilter summaryFilter;

	private CntyCheckMainImpl brccFilter;

	private ChangesOnly cog;

	/**
	 * Class TabChangeListener
	 * 
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class TabChangeListener implements ChangeListener {

		/**
		 * Method stateChanged
		 * 
		 * @param e
		 */

		public void stateChanged(ChangeEvent e) {

			int i = _tabs.getSelectedIndex();

			// _tabs.setForegroundAt(i, Color.red);
			// _tabs.setForegroundAt(_previousIndex, Color.white);

			setBackgroundColors();

			String oldTitle = _tabs.getTitleAt(_previousIndex);
			_previousIndex = i;

			try {
				if (oldTitle.equalsIgnoreCase(TITLE_BUS_RULE_SEARCH)
						&& !planFilter._saveCBox.isSelected())
					planFilter.resetFilters();
				if (oldTitle.equalsIgnoreCase(TITLE_ENTIRE_TABLE)
						&& !entireTabFilter._saveCBox.isSelected())
					entireTabFilter.resetFilters();
				if (!ClientConfig.getInstance().isCompDesigner()){
 				        if (oldTitle.equalsIgnoreCase(TITLE_SUMMARY) && !summaryFilter.saveCBox.isSelected())
					     summaryFilter.resetFilters();
				        if (oldTitle.equalsIgnoreCase(TITLE_CONTINUITY_CHECK) && !brccFilter.saveCBox.isSelected())
					     brccFilter.resetFilters();
                                }
				if(oldTitle.equalsIgnoreCase(TITLE_PROMOTE))
					pf.resetPage();

				String title = _tabs.getTitleAt(i);

				if (title.equalsIgnoreCase(TITLE_PROMOTE)) {
					pf.initializeEnvironments();
				}

				if (title.equalsIgnoreCase(TITLE_CHANGES_ONLY)) {
					cog.initializeEnvironments();
				}
				if (title.equalsIgnoreCase(TITLE_APPLY_CHANGES)) {
					acf.initializeEnvironments();
				}
				if (title.equalsIgnoreCase(TITLE_AUDIT_ERROR)) {
					af.initializeEnvironments();
					af.resetFormData(true); // WMA TT SPR# 571 - Reset
					// Audit/Error Filters
				}
			} catch (Exception x) {
			}
		}
	}

	private JTabbedPane _tabs;

	private ProductWizardApplet _parent;

	private Container _contentPane;

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	/**
	 * Constructor ToolsFrame
	 * 
	 * @param parent
	 * @param desktop
	 * @throws Exception
	 * @throws IOException
	 */

	public ToolsFrame(ProductWizardApplet parent, JDesktopPane desktop)
			throws IOException, Exception {
		super("", true, false, true, false);

		_parent = parent;
		_httpComm = _parent.getHttpComm();

		initComponents();
		// Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

		pack();
		setVisible(true);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		_log.debug(e.getActionCommand() + " was pressed");
	}

	/**
	 * Method enableTab
	 * 
	 * @param title
	 * @param b
	 */

	/*
	public void enableTab(String title, boolean b) {
		_tabs.setEnabledAt(_tabs.indexOfTab(title), b);
	}
	*/

	private void initComponents() throws Exception {

		_contentPane = getContentPane();
		setFrameIcon(ImageLoader.getFrameIcon());

		Color selBg = Color.WHITE;
		Color unselBg = Color.GRAY;
		PlasticTheme theme = PlasticLookAndFeel.getPlasticTheme();
		if (theme instanceof IPWTheme) {
			IPWTheme pwTheme = (IPWTheme) theme;
			selBg = pwTheme.getTabSelectedBackground();
			unselBg = pwTheme.getTabUnselectedBackground();
		}

		_tabs = new JTabbedPane(SwingConstants.TOP);
		UIManager.put(_tabs.getUIClassID(),
				"com.csc.fsg.life.pw.client.plaf.PlasticTabbedPaneUI");
		_tabs.setBackground(unselBg);

		_tabs.addTab(TITLE_BUS_RULE_SEARCH, null, buildPlanFilter(),
				"Business Rule Search");
		_tabs.addTab(TITLE_ENTIRE_TABLE, null, buildTableFilter(),
				"Entire Table");
		_tabs.addTab(TITLE_CHANGES_ONLY, null, buildChangesOnlyFilter(),
				"Changes Only");
		_tabs.addTab(TITLE_APPLY_CHANGES, null, buildChangesFilter(),
				"Apply Changes");
		_tabs.addTab(TITLE_AUDIT_ERROR, null, buildAuditFilter(),
				"View Audit/Error Log");
		_tabs.addTab(TITLE_PROMOTE, null, buildPromotionFilter(), "Promotion");
		if (!ClientConfig.getInstance().isCompDesigner()){
		      _tabs.addTab(TITLE_SUMMARY, null, buildReportsFilter(), "Plan Summary");
		      _tabs.addTab(TITLE_CONTINUITY_CHECK, null, brccFilter(),
				"Continuity Check");		
		}

		_tabs.setBackgroundAt(0, selBg);
		for (int j = 1; j < _tabs.getTabCount(); j++) {
			_tabs.setBackgroundAt(j, unselBg);
		}

		_tabs.addChangeListener(new TabChangeListener());
		_contentPane.add(_tabs, BorderLayout.CENTER);
	}


	/**
	 * Method resetFilterPage
	 * 
	 * @param isPromotion
	 */

	public void resetFilterPage(boolean isPromotion) {

		if (isPromotion) {
			pf.resetPage();
		} else {
			acf.resetPage();
		}
	}
	
	public void resetAuditFilterPage(){
		af.resetFormData(true);
	}
	
	// WMABASEIXI-2525
	public void resetChangesOnly() {
		cog.initializeEnvironments();
	}

	private Component buildPlanFilter() {

		planFilter = new PlanFilter(_parent, _httpComm);

		return planFilter.getComponent();
	}

	private Component buildAuditFilter() {
		af = new AuditErrorFilter(_parent, _httpComm);
		return af.getAuditErrorPanel();
	}

	private Component buildReportsFilter()  {

		summaryFilter = new SummaryFilter(_parent, _httpComm);

		return summaryFilter.getComponent();
	}

	private Component brccFilter()  {

		brccFilter = new CntyCheckMainImpl(_parent, _httpComm);

		return brccFilter.getComponent();
	}

	private Component buildPromotionFilter() {
		pf = new PackageFilter("Promotion", _parent, true);
		return pf.getPackageFilterPanel();
	}

	private Component buildChangesFilter() {
		acf = new PackageFilter("ApplyChanges", _parent, false);
		return acf.getPackageFilterPanel();
	}

	private Component buildTableFilter()  {

		entireTabFilter = new EntireTableFilter(_parent, _httpComm);

		return entireTabFilter.getComponent();
	}

	private Component buildChangesOnlyFilter() {
		cog = new ChangesOnly(_parent, _httpComm);

		return cog.getChangesOnlyPanel();
	}

	public void selectTab(int i) {
		_tabs.setSelectedIndex(i);
	}

	public PlanFilter getPlanFilter() {
		return planFilter;
	}

	public EntireTableFilter getEntireTableFilter() {
		return entireTabFilter;
	}

	public SummaryFilter getSummaryFilter() {
		return summaryFilter;
	}

	public CntyCheckMainImpl getBRCCFilter() {
		return brccFilter;
	}

	public void setBackgroundColors() {
		int i = _tabs.getSelectedIndex();

		Color selBg = Color.WHITE;
		Color unselBg = Color.GRAY;
		PlasticTheme theme = PlasticLookAndFeel.getPlasticTheme();
		if (theme instanceof IPWTheme) {
			IPWTheme pwTheme = (IPWTheme) theme;
			selBg = pwTheme.getTabSelectedBackground();
			unselBg = pwTheme.getTabUnselectedBackground();
		}

		for (int j = 0; j < _tabs.getTabCount(); j++) {
			if (j == i)
				_tabs.setBackgroundAt(j, selBg);
			else
				_tabs.setBackgroundAt(j, unselBg);
		}
	}

}
