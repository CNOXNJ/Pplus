/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.mapper;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.SpringLayout;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.remapper.RemapResults;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.ActionAutoRemap;
import com.csc.fsg.life.xg.ui.actions.ActionViewInvalid;
import com.csc.fsg.life.xg.ui.actions.ActionViewRemapReport;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.clientutils.MenuBuilder;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.manage.MapsManagerFrame;
import com.csc.fsg.life.xg.ui.remapper.ReMapsManagerFrame;
import com.csc.fsg.life.xg.ui.remapper.RemapHelper;

public class DNDFrame extends JInternalFrame implements ChangeListener {

	private static final long serialVersionUID = -5006789209623578319L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private Vector<String> searchWordsCache = new Vector<String>();
	private XGApplet parentFrame;
	private JPanel menuPanel;
	private JPanel statusPanel;
	private JPanel mainCenterPanel;
	private JLabel statusLabel;

	// 'TRUE', WHEN USING A MAP AND 'FALSE' FOR REMAPPING.
	private int currentMode = 0;
	private static final int MAPS_LIST_MODE = 0;
	private static final int MAP_OPENED_MODE = 1;
	private static final int REMAPS_LIST_MODE = 2;
	private static final int REMAP_OPENED_MODE = 3;

	// RECHECK
	private JToolBar menuButtonsBar;
	private JMenuBar mainMenuBar;
	private RoundedButton autoRemapButton;

	// COMPONENTS USED TO BUILD MAIN DISPLAY AREA
	private JSplitPane splitPane;
	private JTabbedPane rightTabbedPane;
	private JTabbedPane leftTabbedPane;

	// Selection panel used to add data sources.
	private SelectionPanel selectionPanel;

	// Trees for source and target.
	private XGSrcTree srcTree = null;
	private XGTrgTree trgTree = null;

	private String srcMapType = null; // XML,COPYBOOK,JBO
	private String trgMapType = null;

	// Data Source object (Schema or Copybook) for source and target
	private Object remapSource = null;
	private Object remapTarget = null;
	private RemapResults remapResults;

	// Used by trees for drag and drop.
	private String draggedLabel = null;
	private TreePath draggedPath = null;
	private Object dNodeUserObject = null;

	// search words cache for one instance

	private DNDFrameMapManager dndManager = null;

	private JTable leftDSourcesTable;
	private JTable rightDSourcesTable;

	private List<RemapUsedPath> remapInvalidPaths;

	public DNDFrame(XGApplet parentFrame) {
		super("", true, false, true, true);

		this.parentFrame = parentFrame;
		this.currentMode = MAPS_LIST_MODE;
		setFrameIcon(parentFrame.getCscIcon());
		setMaximizable(false);
		setIconifiable(false);
		initComponents();
		setVisible(true);
	}

	private void initComponents() {
		resetInstanceVariables();
		log.info("Available Memory:"+(Runtime.getRuntime().freeMemory())/(1024*1024)+"MB");
		log.info("Total Memory:"+(Runtime.getRuntime().totalMemory())/(1024*1024)+"MB");
		this.dndManager = new DNDFrameMapManager(this);

		buildCenterPanel();
		// SET MENU & STATUS PANELS IN THE APPLET
		setMenuPanel();
		setStatusPanel();		
	}

	private void buildCenterPanel() {
		if (currentMode == MAPS_LIST_MODE){
			mainCenterPanel = new MapsManagerFrame(this);			
			setTitle("Designer: List of Maps");
		}
		else if (currentMode == REMAPS_LIST_MODE){
			mainCenterPanel = new ReMapsManagerFrame(this);
			remapResults = null;
			setTitle("Designer: List of ReMaps");
		}
		else{
			initSplitFrame();
			if (currentMode == REMAP_OPENED_MODE){
				setTitle("ReMap");
			}
		}
		add(mainCenterPanel, BorderLayout.CENTER);
	}

	private void resetInstanceVariables() {
		getContentPane().removeAll();
		getContentPane().setLayout(new BorderLayout());
		selectionPanel = null;
		srcTree = null;
		trgTree = null;		
		splitPane = null;
		leftTabbedPane = null;
		rightTabbedPane = null;
		leftDSourcesTable = null;
		rightDSourcesTable = null;

		draggedLabel = null;
		draggedPath = null;
		dNodeUserObject = null;

		if (currentMode == REMAPS_LIST_MODE){
			remapInvalidPaths = null;
			remapSource = null;
			remapTarget = null;
			remapResults = null;
		}
	}

	private void setMenuPanel() {
		try {
			Container appletContentPane = parentFrame.getContentPane();
			if (menuPanel != null)
				appletContentPane.remove(menuPanel);
			boolean mapMode = currentMode == MAP_OPENED_MODE || currentMode == MAPS_LIST_MODE;
			MenuBuilder menuBuilder = new MenuBuilder(this, mapMode);
			mainMenuBar = menuBuilder.getMenuBar();
			if (mainMenuBar == null)
				return;

			JLabel env = new JLabel();
			StringBuilder loginInfo = new StringBuilder();
			loginInfo.append("     	User :  ");
			loginInfo.append(parentFrame.getUser());
			loginInfo.append(", Environment :  ");
			loginInfo.append(parentFrame.getEnvironment());
			env.setText(loginInfo.toString());

			env.setFocusable(false);
			env.setFont(new Font("Dialog", Font.BOLD, 12));
			mainMenuBar.add(env);

			menuPanel = new JPanel(new BorderLayout());
			menuPanel.add(mainMenuBar, BorderLayout.CENTER);
			menuButtonsBar = menuBuilder.getMenuToolBar();
			menuPanel.add(menuButtonsBar, BorderLayout.EAST);
			//menuPanel.setBorder(BorderFactory.createRaisedBevelBorder());
			menuPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
			add(menuPanel, BorderLayout.NORTH);
			// appletContentPane.add(menuPanel, BorderLayout.NORTH);
			if( mapMode ){
				MenuHelper.setOpenMapMenuItemsEnabled(this, currentMode == MAP_OPENED_MODE);
				MenuHelper.setSaveMenuItemsEnabled(this, currentMode == MAP_OPENED_MODE);
			}
			else MenuHelper.setOpenRemapMenuItemsEnabled(this, currentMode == REMAP_OPENED_MODE);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	private void setStatusPanel() {
		Container appletContentPane = parentFrame.getContentPane();
		if (statusPanel != null)
			appletContentPane.remove(statusPanel);

		statusPanel = new JPanel(new BorderLayout());
		
		statusLabel = new JLabel(" ");
		statusPanel.add(statusLabel, BorderLayout.WEST);
		// if (currentMode != REMAP_OPENED_MODE) {
		//		final MemUsage mu = new MemUsage(false);
		//		statusPanel.add(mu, BorderLayout.EAST);
		// } else 
		if (currentMode == REMAP_OPENED_MODE) {
			RoundedButton applyRemapButton = new RoundedButton("Execute");
			applyRemapButton.setEnabled(parentFrame.hasUpdateAuthority());
			applyRemapButton.setIcon(Images.getInstance().applyRemap);
			// applyRemapButton.setBorder(BorderFactory.createEmptyBorder());
			applyRemapButton.setToolTipText("Apply Remap");
			applyRemapButton.addActionListener(new ActionListener() {

				public void actionPerformed(ActionEvent e) {
					remapApply();
				}

			});
			JPanel buttonPanel = new JPanel();
			autoRemapButton = new RoundedButton("Auto");
			autoRemapButton.setAction(new ActionAutoRemap("Auto", this));
			
			RoundedButton reportButton = new RoundedButton("Conflict Report");
			reportButton.addActionListener(new ActionViewRemapReport(parentFrame));
			buttonPanel.add(autoRemapButton);
			buttonPanel.add(reportButton);
			buttonPanel.add(applyRemapButton);
			statusPanel.add(buttonPanel, BorderLayout.EAST);
		}
		// appletContentPane.add(statusPanel, BorderLayout.SOUTH);
		statusPanel.setBorder(BorderFactory.createLoweredBevelBorder());
		add(statusPanel, BorderLayout.SOUTH);
	}

	public JMenuBar getMainMenuBar() {
		return mainMenuBar;
	}

	public JToolBar getMenuButtonsBar() {
		return menuButtonsBar;
	}

	public void setStatusText(String label) {
		statusLabel.setText(label);
	}

	private void initSplitFrame() {
		XGTreeNode srcRoot = new XGTreeNode("Source");
		srcTree = new XGSrcTree(new XGTreeModel(srcRoot), this);
		srcTree.setRootVisible(true);

		XGTreeNode trgRoot = new XGTreeNode("Destination");
		trgTree = new XGTrgTree(new XGTreeModel(trgRoot), this);
		trgTree.setRootVisible(true);

		splitPane = getSplitPane(srcTree, trgTree);
		if (mainCenterPanel != null)
			remove(mainCenterPanel);
		mainCenterPanel = new JPanel(new BorderLayout());
		mainCenterPanel.add(splitPane, BorderLayout.CENTER);
		add(mainCenterPanel, BorderLayout.CENTER);
	}

	public void reloadMapsManager() {
		if (mainCenterPanel != null) {
			mainCenterPanel = null;
			currentMode = MAPS_LIST_MODE;
			initComponents();
		}
	}
	public void reloadReMapsManager() {
		if (mainCenterPanel != null) {
			mainCenterPanel = null;
			currentMode = REMAPS_LIST_MODE;
			initComponents();
		}
	}

	private JSplitPane getSplitPane(XGSrcTree srcTreeParam,
			XGTrgTree trgTreeParam) {

		if (splitPane != null)
			mainCenterPanel.remove(splitPane);

		splitPane = new JSplitPane();
		splitPane.setDividerSize(5);

		leftTabbedPane = Utils.createTabbedPane(JTabbedPane.BOTTOM);
		rightTabbedPane = Utils.createTabbedPane(JTabbedPane.BOTTOM);
		leftTabbedPane.addChangeListener(this);
		rightTabbedPane.addChangeListener(this);
		JPanel leftScrollPanel = new JPanel(new BorderLayout());
		leftScrollPanel.setMinimumSize(new Dimension(getParentFrame()
				.getWidth() / 2 - 25, getParentFrame().getHeight()));

		JPanel rightScrollPanel = new JPanel(new BorderLayout());
		rightScrollPanel.setMinimumSize(new Dimension(getParentFrame()
				.getWidth() / 2 - 25, getParentFrame().getHeight()));

		JPanel srcTreeScrollPanel = new JPanel(new BorderLayout());
		JPanel trgTreeScrollPanel = new JPanel(new BorderLayout());
		srcTreeScrollPanel.add(srcTreeParam, BorderLayout.CENTER);
		trgTreeScrollPanel.add(trgTreeParam, BorderLayout.CENTER);

		JScrollPane sourceViewScroll = new JScrollPane();
		JScrollPane targetViewScroll = new JScrollPane();

		sourceViewScroll.getVerticalScrollBar().setUnitIncrement(50);
		sourceViewScroll.getHorizontalScrollBar().setUnitIncrement(50);
		targetViewScroll.getVerticalScrollBar().setUnitIncrement(50);
		targetViewScroll.getHorizontalScrollBar().setUnitIncrement(50);

		sourceViewScroll.getVerticalScrollBar().setBlockIncrement(100);
		targetViewScroll.getVerticalScrollBar().setBlockIncrement(100);
		sourceViewScroll.getHorizontalScrollBar().setBlockIncrement(100);
		targetViewScroll.getHorizontalScrollBar().setBlockIncrement(100);

		sourceViewScroll.setViewportView(srcTreeScrollPanel);
		targetViewScroll.setViewportView(trgTreeScrollPanel);

		leftTabbedPane.addTab("Source Info", new JPanel(new BorderLayout()));
		rightTabbedPane.addTab("Target Info", new JPanel(new BorderLayout()));
		leftTabbedPane.addTab("Source Tree", leftScrollPanel);
		rightTabbedPane.addTab("Target Tree", rightScrollPanel);

		leftScrollPanel.add(sourceViewScroll, BorderLayout.CENTER);
		rightScrollPanel.add(targetViewScroll, BorderLayout.CENTER);

		splitPane.setLeftComponent(leftTabbedPane);
		splitPane.setRightComponent(rightTabbedPane);

		return splitPane;
	}

	public void stateChanged(ChangeEvent e) {
		if (leftTabbedPane == null || rightTabbedPane == null)
			return;
		if (leftTabbedPane.getTabCount() != rightTabbedPane.getTabCount())
			return;
		JTabbedPane source = (JTabbedPane) e.getSource();
		if (source.equals(leftTabbedPane))
			rightTabbedPane.setSelectedIndex(leftTabbedPane.getSelectedIndex());
		else
			leftTabbedPane.setSelectedIndex(rightTabbedPane.getSelectedIndex());
	}

	public boolean isUsingMap() {
		return currentMode == MAP_OPENED_MODE || currentMode == MAPS_LIST_MODE;
	}

	private void addSelectionPanels(boolean isNew) {
		if( selectionPanel == null) selectionPanel = new SelectionPanel(this);

		JPanel sourceInfoTab = (JPanel) leftTabbedPane.getComponentAt(0);
		sourceInfoTab.add(selectionPanel.getSourceInfoPanel(getSrcTreeType()),
				BorderLayout.NORTH);
		if (!isNew)
			sourceInfoTab.add(getUsedDatasourcesPanel(true),
					BorderLayout.CENTER);
		sourceInfoTab.setBackground(Color.WHITE);

		JPanel targetInfoTab = (JPanel) rightTabbedPane.getComponentAt(0);
		targetInfoTab.add(selectionPanel.getTargetInfoPanel(getTrgTreeType()),
				BorderLayout.NORTH);
		if (!isNew)
			targetInfoTab.add(getUsedDatasourcesPanel(false),
					BorderLayout.CENTER);
		targetInfoTab.setBackground(Color.WHITE);

		XGMap xgmap = dndManager.getMap();
		if (isNew)
			xgmap.setLockStatus(XGMap.RW_NEW);

		if (isNew)
			leftTabbedPane.setSelectedIndex(0);
		else
			leftTabbedPane.setSelectedIndex(1);

		if (currentMode == REMAP_OPENED_MODE) {
			leftTabbedPane.setSelectedIndex(1);
			refreshUsedDatasourcesModel(true);
			refreshUsedDatasourcesModel(false);
		}
	}

	private DefaultTableModel getUsedDatasourcesModel(boolean src) {
		List<DataSource> dataSources = null;
		if (currentMode == REMAP_OPENED_MODE) {
			dataSources = new ArrayList<DataSource>();
			DataSource d = new DataSource();
			ITreeModelUserObject remapObj = (ITreeModelUserObject) (src ? remapSource
					: remapTarget);
			d.setSystem(remapObj.getSystem());
			d.setDataSource(remapObj.getName());
			dataSources.add(d);
		} else {
			dataSources = src ? selectionPanel.getSrcDataList() : selectionPanel.getTrgDataList();
		}
		DefaultTableModel model = new DefaultTableModel(new String[] { "No.",
				"System", "Datasource" }, dataSources.size());

		int i = 0;
		for (DataSource dataSource : dataSources) {
			model.setValueAt(i, i, 0);
			model.setValueAt(dataSource.getSystem(), i, 1);
			model.setValueAt(dataSource.getDataSource(), i, 2);
			i++;
		}

		return model;
	}

	public void refreshUsedDatasourcesModel(boolean src) {

		if (src && (leftDSourcesTable == null)) {
			JPanel sourceInfoTab = (JPanel) leftTabbedPane.getComponentAt(0);
			sourceInfoTab.add(getUsedDatasourcesPanel(true),
					BorderLayout.CENTER);
			return;
		} else if (!src && (rightDSourcesTable == null)) {
			JPanel targetInfoTab = (JPanel) rightTabbedPane.getComponentAt(0);
			targetInfoTab.add(getUsedDatasourcesPanel(false),
					BorderLayout.CENTER);
			return;
		}

		List<DataSource> dataSources = src ? selectionPanel.getSrcDataList() : selectionPanel
				.getTrgDataList();
		DefaultTableModel model = getUsedDatasourcesModel(src);
		if (src && (leftDSourcesTable != null)) {
			leftDSourcesTable.setModel(model);
			SwingUtilities.updateComponentTreeUI(leftDSourcesTable);
		} else if (!src && (rightDSourcesTable != null)) {
			rightDSourcesTable.setModel(model);
			SwingUtilities.updateComponentTreeUI(rightDSourcesTable);
		}
	}

	private JPanel getUsedDatasourcesPanel(boolean src) {
		JPanel dsPanel = new JPanel(new SpringLayout());

		JTable table = null;
		if (src) {
			leftDSourcesTable = new JTable(getUsedDatasourcesModel(src)) {
				private static final long serialVersionUID = -1088616060400785803L;

				@Override
				public boolean isCellEditable(int row, int column) {
					return false;
				}
			};
			table = leftDSourcesTable;
		} else {
			rightDSourcesTable = new JTable(getUsedDatasourcesModel(src)) {
				private static final long serialVersionUID = 116642092029062240L;

				@Override
				public boolean isCellEditable(int row, int column) {
					return false;
				}
			};
			table = rightDSourcesTable;
		}
		configureTable(table);
		JScrollPane tableScroll = new JScrollPane(table);
		tableScroll.getViewport().setBackground(Color.WHITE);
		dsPanel.add(tableScroll);
		dsPanel.setBackground(Color.WHITE);
		SpringUtilities.makeCompactGrid(dsPanel, 1, 1, // rows, cols
				30, 35, // initX, initY
				28, 8); // xPad, yPad

		TitledBorder panelBorder = BorderFactory
				.createTitledBorder("USED DATA SOURCE(s)");
		Font font = panelBorder.getTitleFont().deriveFont(Font.ITALIC, 12);
		panelBorder.setTitleFont(font);
		panelBorder.setTitleColor(Color.BLACK);
		dsPanel.setBorder(panelBorder);

		return dsPanel;
	}

	private void configureTable(JTable table) {
		// table.setRowHeight(22);
		table.setGridColor(Color.GRAY);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getTableHeader().setReorderingAllowed(false);
	}

	public SelectionPanel getSelectionPanel() {
		return selectionPanel;
	}

	public XGApplet getParentFrame() {
		return parentFrame;
	}

	public XGSrcTree getSourceTree() {
		return srcTree;
	}

	public XGTrgTree getTargetTree() {
		return trgTree;
	}

	public void setDragImage(BufferedImage image, Point pt) {
		if (trgTree != null)
			trgTree.setDragImage(image, pt);
	}

	public String getSrcTreeType() {
		return srcMapType;
	}

	public void setSrcTreeType(String type) {
		srcMapType = type;
	}

	public String getTrgTreeType() {
		return trgMapType;
	}

	public void setTrgTreeType(String type) {
		trgMapType = type;
	}

	public void setSplitPaneLocation() {
		splitPane.setDividerLocation(0.50);
	}

	public String getDraggedLabel() {
		return draggedLabel;
	}

	public void setDraggedLabel(String draggedLabel) {
		this.draggedLabel = draggedLabel;
	}

	public TreePath getDraggedPath() {
		return draggedPath;
	}

	public void setDraggedPath(TreePath draggedPath) {
		this.draggedPath = draggedPath;
	}

	public Object getDNodeUserObject() {
		return dNodeUserObject;
	}

	public void setDNodeUserObject(Object dNodeUserObject) {
		this.dNodeUserObject = dNodeUserObject;
	}

	public XGTreeNode getSrcRoot() {
		return (XGTreeNode) srcTree.getModel().getRoot();
	}

	public XGTreeNode getTrgRoot() {
		return (XGTreeNode) trgTree.getModel().getRoot();
	}

	public boolean hasInvalidMappings() {
		if (getMap() == null)
			return false;
		if (getMap().getInvalidMapElems().isEmpty())
			return false;
		return true;
	}

	public void actionSave() {
		if (currentMode == MAP_OPENED_MODE) {
			if (hasInvalidMappings()) {
				int option = JOptionPane
						.showConfirmDialog(this,
								"This map has invalid mappings(s). Do you wish to fix them ?");
				if (option == JOptionPane.YES_OPTION) {
					showInvalidMapElements();
					return;
				} else if (option == JOptionPane.CANCEL_OPTION)
					return;
			}
			dndManager.save();
		} else if (currentMode == REMAP_OPENED_MODE) {
			remapSave();
		}
	}

	/**
	 * Prompts to save the map if open and necessary. If they want to save,
	 * returns false. Otherwise returns true.
	 */
	public int frameCancel(String op) {
		if (trgTree != null) {
			if (hasInvalidMappings()) {
				int option = JOptionPane.showConfirmDialog(this,
						"This map has invalid mappings(s)"
								+ ". Do you wish to fix them ?");
				if (option == JOptionPane.YES_OPTION) {
					showInvalidMapElements();
					return JOptionPane.CANCEL_OPTION;
				}
			}
			if (mapHasChanges()) {
				int option = JOptionPane.showConfirmDialog(this,
						"You have chosen to " + op + " this "
								+ (currentMode == MAP_OPENED_MODE ? "map" : "remapping")
								+ ". Do you wish to save your changes?");
				return option;
			}
		}
		return JOptionPane.NO_OPTION;
	}
	
	public boolean mapHasChanges(){
		if (trgTree != null) {
			XGTreeModel targetModel = (XGTreeModel) trgTree.getModel();
			XGTreeNode rootNode = (XGTreeNode) targetModel.getRoot();
			return rootNode.isDirty();
		}
		return false;
	}

	// Source/Target tree expansion Functions

	/**
	 * Used to expand all mapped nodes in both the source and target trees.
	 */
	public void expandSrcNTrgMappedNodes(XGTreeModel srcModel,
			XGTreeModel trgModel) {
		expandMappedSourceNodes(srcModel);
		expandMappedNodes(trgModel);
		getTargetTree().updateUI();
		getSourceTree().updateUI();
	}

	/**
	 * Used to expand all mapped to nodes in the target tree.
	 */
	private void expandMappedNodes(XGTreeModel targetTree) {
		List<TreePath> al = targetTree.getMappedPaths();
		for (int i = 0; i < al.size(); i++) {
			TreeNode node = (XGTreeNode) al.get(i).getLastPathComponent();
			expandUptheHierarchy(node);
		}
	}

	/**
	 * Used to expan all mapped to nodes in the source tree.
	 */
	private void expandMappedSourceNodes(XGTreeModel sourceTree) {
		List<TreePath> al = sourceTree.getMappedSourcePaths();
		for (int i = 0; i < al.size(); i++) {
			TreeNode node = (XGTreeNode) al.get(i).getLastPathComponent();
			expandUptheSrcHierarchy(node);
		}
	}

	private void expandUptheHierarchy(TreeNode node) {
		TreeNode tTreeNode = node.getParent();
		TreePath tTreePath = new TreePath(((XGTreeNode) node).getPath());
		if (tTreeNode != null) {
			if (!(getTargetTree().isExpanded(tTreePath)))
				expandUptheHierarchy(tTreeNode);
		}
		getTargetTree().expandPath(tTreePath);
	}

	private void expandUptheSrcHierarchy(TreeNode node) {
		if (node.getParent() != null)
			expandUptheSrcHierarchy(node.getParent());

		getSourceTree().expandPath(new TreePath(((XGTreeNode) node).getPath()));
	}

	private void expandSourceConflictNodes(XGTreeNode node) {
		// 1. is used in a map AND
		// 2. has a path conflict AND
		// 3. has not been remapped yet AND
		// 4. has not been marked for removal
		if (node.getUsedInMap()
				&& (node.getConflict() == XGTreeNode.PATH_CONFLICT)
				&& (node.isDragged() == false)
				&& (node.getRemoveRemapping() == false)) {
			TreePath treePath = new TreePath(((XGTreeNode) node).getPath());
			getSourceTree().scrollPathToVisible(treePath);
			getSourceTree().expandPath(treePath);
		}

		// Count all children.
		int count = node.getChildCount();
		for (int i = 0; i < count; i++) {
			XGTreeNode nextNode = (XGTreeNode) node.getChildAt(i);
			expandSourceConflictNodes(nextNode);
		}
	}

	public DNDFrameMapManager getMapManager() {
		return dndManager;
	}

	/**
	 * Iimplement in derived classes
	 */
	public boolean isOpenMap() {
		return dndManager.isOpenMap();
	}

	public String getMapName() {
		return dndManager.getMapName();
	}

	public XGMap getMap() {
		return dndManager.getMap();
	}

	/**
	 * Build a new map.
	 */
	public void newMap(String mapName, String srcType, String trgType) {
		currentMode = MAP_OPENED_MODE;
		initComponents();
		dndManager.setMapName(mapName);
		
		setSrcTreeType(srcType);
		setTrgTreeType(trgType);

		addSelectionPanels(true);
		rightTabbedPane.updateUI();
		leftTabbedPane.updateUI();		
		dndManager.setIsOpenMap(false);
		MenuHelper.setNewMapMenuItemsEnabled(this, true);
	}

	/**
	 * package protected b/c only called from OpenMapHelper
	 */
	void openMap(XGMap map, XGTreeModel sourceTree, XGTreeModel targetTree) {
		currentMode = MAP_OPENED_MODE;
		initComponents();
		dndManager.setIsOpenMap(true);
		parseMapInfo(map);
		addSelectionPanels(false);
		

		TreeAddHelper.addSrcTrees(this, sourceTree);
		TreeAddHelper.addTrgTrees(this, targetTree);

		expandMappedNodes(targetTree);
		expandMappedSourceNodes(sourceTree);

		getTargetTree().updateUI();
		getSourceTree().updateUI();
		rightTabbedPane.updateUI();
		leftTabbedPane.updateUI();

		if (hasInvalidMappings()) {
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
					showInvalidMapElements();
				}
			});
		}
	}

	/**
	 * Save the map with a new name.
	 */
	private char UNDER_SCORE = '_';
	private char HYPHEN = '-';
	private String remapKey;

	public void saveMapAs() {
		XGMap map = dndManager.getMap();

		if (map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK)) {
			JOptionPane.showMessageDialog(parentFrame,
					"Save Rejected as all maps are globally locked!");
			return;
		}
		saveMapAs(null);
	}

	private void saveMapAs(String msg) {
		if (msg == null)
			msg = "Enter Map Name";
		JTextField saveAsTxt = new JTextField();

		JTextFieldFilter filter = new JTextFieldFilter(
				JTextFieldFilter.ALPHA_NUMERIC + UNDER_SCORE + HYPHEN);
		filter.setMaximunLength(25);
		saveAsTxt.setDocument(filter);
		saveAsTxt.setText(dndManager.getMapName());
		int op = JOptionPane.showConfirmDialog(parentFrame, saveAsTxt, msg,
				JOptionPane.OK_CANCEL_OPTION);
		if (op == JOptionPane.OK_OPTION)
			validateSaveAsString(saveAsTxt.getText());
	}

	private void validateSaveAsString(String str) {
		String oldName = dndManager.getMapName();

		dndManager.setUnlockMap(dndManager.getMapName());
		if (str != null && !str.trim().equals("") && !str.equals(oldName)) {
			dndManager.setMapName(str);
			String msg = dndManager.saveMap(true);
			if (msg != null) {
				JOptionPane.showMessageDialog(parentFrame, msg);
				repaint();
			}
		} else {
			if (str.equals(oldName))
				saveMapAs("Enter a new name!");
			else
				saveMapAs("Enter a Valid Name!");
		}
	}

	private void parseMapInfo(XGMap map) {

		dndManager.setMap(map);

		selectionPanel = new SelectionPanel(this);
		selectionPanel.setSrcDataList(map.getSrcDataSources());
		selectionPanel.setTrgDataList(map.getTrgDataSources());

		dndManager.setMapName(map.getLabel());
		dndManager.setVirtualRoot(map.getVirtualRoot());

		// Setup the source tree.
		List<DataSource> srcList = map.getSrcDataSources();
		DataSource src = srcList.get(0);
		String type = src.getType();
		if (type.equals(DataSource.XML_DOC))
			setSrcTreeType("XML");
		else if (type.equals(DataSource.COPYBOOK))
			setSrcTreeType("COPYBOOK");
		else
			setSrcTreeType("JBO");

		// Setup the target tree
		List<DataSource> trgList = map.getTrgDataSources();
		DataSource trg = trgList.get(0);
		String trgType = trg.getType();
		if (trgType.equals(DataSource.XML_DOC))
			setTrgTreeType("XML");
		else if (trgType.equals(DataSource.COPYBOOK))
			setTrgTreeType("COPYBOOK");
		else
			setTrgTreeType("JBO");

		// set schema root (only one schemaroot is expected)
		if (src.getType().equals(DataSource.XML_DOC)) {
			dndManager.setSchemaRoot(src.getSchemaRoot());
		} else if (trg.getType().equals(DataSource.XML_DOC)) {
			dndManager.setSchemaRoot(trg.getSchemaRoot());
		}
	}

	public void actionClose(String op) throws Exception {
		// Display the warning message if the map/remap is dirty.
		int option = frameCancel(op);

		// If the user wants to cancel then bail.
		if (option == JOptionPane.CANCEL_OPTION)
			return;

		// If the user wants to save then save.
		if (option == JOptionPane.YES_OPTION)
			actionSave();

		// If using a map, just close the map
		XGMap map = dndManager.getMap();

		// release the lock on a map in write mode
		if (map.getLockStatus().equals(XGMap.RW_LOCK)) {
			List<String> sendList = new ArrayList<String>();

			sendList.add("MAP-UNLOCK");
			sendList.add(map.getLabel());

			HttpObjectComm.postObject(parentFrame.getServerURL()
					+ "servlet/MapAuthenticationServlet", sendList, false);
		}

		if (currentMode == MAP_OPENED_MODE) {
			closeMap();
		} else if(currentMode == REMAP_OPENED_MODE){
			closeRemap();
		}
	}

	public void closeMap() {
		// UPDATE currentMode TO DISPLAY LIST OF MAPS
		currentMode = MAPS_LIST_MODE;
		initComponents();	
	}
	
	public void showInvalidMapElements() {
		ActionViewInvalid avi = new ActionViewInvalid(this);
		if (currentMode == MAP_OPENED_MODE) {
			if (!hasInvalidMappings()) {
				JOptionPane.showMessageDialog(this, "Map has no invalid mappings");
				return;
			}
			avi.show();
		} else if(currentMode == REMAP_OPENED_MODE ){
			if (getMissingRemapPaths().isEmpty()) {
				JOptionPane.showMessageDialog(this,
								"None of the maps using this Remapper source has broken paths");
				return;
			}
			avi.showMissingPaths();
		}
	}

	// Re-Map Related Functions

	public void remap(XGTreeModel sourceTree, XGTreeModel targetTree) {
		currentMode = REMAP_OPENED_MODE;
		initComponents();
		dndManager.setIsOpenMap(true);

		TreeNode dsrcSrcRoot = ((XGTreeNode) sourceTree.getRoot()).getChildAt(0);
		TreeNode dsrcTrgRoot = ((XGTreeNode) targetTree.getRoot()).getChildAt(0);
		String srcType = dsrcSrcRoot instanceof CopyBookTreeNode ? Constants.COPYBOOK
				: Constants.SCHEMA;
		String trgType = dsrcTrgRoot instanceof CopyBookTreeNode ? Constants.COPYBOOK
				: Constants.SCHEMA;
		setSrcTreeType(srcType);
		setTrgTreeType(trgType);

		addSelectionPanels(true);

		TreeAddHelper.addSrcTrees(this, sourceTree);
		TreeAddHelper.addTrgTrees(this, targetTree);

		// EXPAND CONFLICTS, IF NOTHING IS MAPPED
		if (sourceTree.getMappedSourcePaths() == null
				|| sourceTree.getMappedSourcePaths().isEmpty()) {
			expandTargetRemapTree(2);
			expandSourceConflictNodes(getSrcRoot());
			getSourceTree().scrollRowToVisible(0);
		} else {
			// EXPAND MAPPED NODES, IF ALREADY MAPPED
			expandMappedNodes(targetTree);
			expandMappedSourceNodes(sourceTree);
			getSourceTree().updateUI();
			getTargetTree().updateUI();
		}

		if (getMissingRemapPaths() != null && !getMissingRemapPaths().isEmpty()) {
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
					showInvalidMapElements();
				}
			});
		}

		rightTabbedPane.updateUI();
		leftTabbedPane.updateUI();
		updateRemappingCount();
	}

	private void expandTargetRemapTree(int level) {
		XGTreeNode currentNode = getTrgRoot();
		do {
			if (currentNode.getLevel() == level)
				getTargetTree().expandPath(new TreePath(currentNode.getPath()));
			currentNode = (XGTreeNode) currentNode.getNextNode();
		} while (currentNode != null);
		getTargetTree().updateUI();
	}

	public void remapSave() {
		RemapHelper helper = new RemapHelper(this,null);
		helper.save();
	}

	private void remapApply() {
		Thread backgroundThread = new Thread() {
			public void run() {
				remapApplyInThread();
			}
		};
		backgroundThread.start();
	}

	private void remapApplyInThread() {
		Thread backgroundThread = new Thread() {
			public void run() {
				ProgressBarFrame progressBarFrame = new ProgressBarFrame(DNDFrame.this,"Preparing request.");
				progressBarFrame.showProgress(true);
				try {
					RemapHelper helper = new RemapHelper(DNDFrame.this,progressBarFrame);
					helper.apply();
				} finally {
					progressBarFrame.dispose();
				}
			}
		};
		backgroundThread.start();
	}

	public void updateRemappingCount() {
		// Bail if in mapping mode.
		if (currentMode != REMAP_OPENED_MODE)
			return;

		// Get the root node of the source tree.
		XGTreeNode root = (XGTreeNode) ((XGTreeModel) getSourceTree()
				.getModel()).getRoot();

		// Update the label.
		int conflictCount = RemapHelper.countMissing(root,this);
		setTitle("Remap ( Conflicts: "+conflictCount+" )");
		autoRemapButton.setEnabled(conflictCount > 0 ? true : false);
	}

	public void setRemapKey(String remapKey) {
		this.remapKey = remapKey;
	}

	public void addMissingRemapPaths(RemapUsedPath path) {
		if( remapInvalidPaths == null )
			remapInvalidPaths = new ArrayList<RemapUsedPath>();
		remapInvalidPaths.add(path);
	}

	public List<RemapUsedPath> getMissingRemapPaths() {
		return remapInvalidPaths;
	}

	public String getRemapKey() {
		return remapKey;
	}

	public Vector<String> getSearchWordsCache() {
		return searchWordsCache;
	}

	public void setMapDirty() {
		XGTrgTree tree = getTargetTree();
		if (tree != null) {
			XGTreeNode rootNode = (XGTreeNode) ((XGTreeModel) tree.getModel())
					.getRoot();
			rootNode.setDirty(true);
		}
	}

	public void addRemapSources(Object remapSource, Object remapTarget) {
		this.remapSource = remapSource;
		this.remapTarget = remapTarget;
	}

	public void closeRemap() {
		// CHANGE currentMode TO DISPLAY LIST OF REMAPS
		currentMode = REMAPS_LIST_MODE;
		initComponents();
	}

	public void openRemapper() {
		if( currentMode == MAP_OPENED_MODE ){
			JOptionPane.showMessageDialog(this, "Please close the map and Try again.","Action Not taken", JOptionPane.ERROR_MESSAGE);
			return;
		}
		currentMode = REMAPS_LIST_MODE;
		initComponents();
	}

	/**
	 * @return the remapResults
	 */
	public RemapResults getRemapResults() {
		return remapResults;
	}

	/**
	 * @param remapResults the remapResults to set
	 */
	public void setRemapResults(RemapResults remapResults) {
		this.remapResults = remapResults;
	}
}
