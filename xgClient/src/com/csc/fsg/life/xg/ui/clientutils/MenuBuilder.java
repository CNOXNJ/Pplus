/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.dbtable.TranslationModel;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.ActionColorChooser;
import com.csc.fsg.life.xg.ui.actions.ActionFindRemapping;
import com.csc.fsg.life.xg.ui.actions.ActionFontChooser;
import com.csc.fsg.life.xg.ui.actions.ActionGenerateXML;
import com.csc.fsg.life.xg.ui.actions.ActionPrint;
import com.csc.fsg.life.xg.ui.actions.ActionSearch;
import com.csc.fsg.life.xg.ui.actions.MenuActions;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.remapper.RemapperFrame;
import com.csc.fsg.life.xg.ui.translation.MaintainTranslationDialog;

public class MenuBuilder {

    private JMenuBar menuBar = null;
    private JToolBar menuToolBar = null;
    private XGApplet applet;
    private Images imgs;
    private boolean mapping = false;

    public static final String NEW = "New...";
    public static final int MAP_MENU = 0;
    public static final String MAP = "Map";
    public static final String NEW_MAP = "New Map";
    public static final int MAP_MENU_NEW = 0;
    // Menu seperator = 1
    public static final String SAVE_MAP = "Save";
    public static final int MAP_MENU_SAVE = 2;
    public static final String SAVEAS_MAP = "Save As...";
    public static final int MAP_MENU_SAVEAS = 3;
    // Menu seperator = 4
    public static final String CLOSE_MAP = "Close Map";
    public static final int MAP_MENU_CLOSE = 5;
    public static final String PRINT_MAP = "Print...";
    public static final int MAP_MENU_PRINT = 6;
    // Menu seperator = 7
    public static final String EXIT_MAP = "Exit";
    public static final int MAP_MENU_EXIT = 8;

    public static final int REMAP_MENU = 0;
    public static final String REMAP = "Remap";
    public static final String REMAP_SAVE = "Save";
    // REMAP NEW MENU = 0
    public static final int REMAP_MENU_SAVE = 1;
    public static final String REMAP_CLOSE = "Close";
    public static final int REMAP_MENU_CLOSE = 2;

    public static final int VIEW_MENU = 1;
    public static final String VIEW = "View";
    public static final String VIEW_ALL = "All elements";
    public static final int VIEW_ALL_MENU = 0;
    public static final String VIEW_MAPPED = "Only mapped elements";
    public static final String VIEW_CONFLICTS_AND_MAPPED = "Conflicts & Mapped Only";
    public static final int VIEW_ONLY_MENU = 1;

    public static int SEARCH_MENU = 2;
    public static final String SEARCH = "Search";
    public static final String FIND = "Find...";
    public static final int SEARCH_MENU_FIND = 0;
    public static final String FIND_FIRST = "Find First";
    public static final String FIND_ALL = "Find All";
    public static final String FIND_PREVIOUS_REMAPPING = "Find Previous Remapping";
    public static final int PREV_REMAPPING = 1;
    public static final String FIND_NEXT_REMAPPING = "Find Next Remapping";
    public static final int NEXT_REMAPPING = 2;

    public static final String VIEW_EXISTING = "View Existing...";
    public final static int RULE_MENU = 3;
    public static final String RULE = "Rule";

    public static final String NEW_RULE = "New";
    public static final String VIEW_EXISTING_RULES = "View Existing Rules";
    public static final String VIEW_RULE_NAME = "ViewRule";

    public static final String CUSTOM_RULE = "Custom Rule";
    //public static final String CREATE_CUSTOM_RULE = "Create";
    //public static final String VIEW_CUSTOM_RULE = "View";

    public static final String ERROR_RULE = "Error Rule";
    // Menu seperator = 1
    public static final int ERROR_RULE_MENU = 2;
    public static final String CREATE_ERROR_RULE = "Create...";
    public static final int ERROR_RULE_CREATE = 0;
    public static final String VIEW_ERROR_RULE = "Show";
    public static final int ERROR_RULE_VIEW = 1;
    public static final String DELETE_ERROR_RULE = "Delete";
    public static final int ERROR_RULE_DELETE = 2;
    
    public static final String CREATE_SERVICE_RULE = "Build Service Rule";
    public static final int SERVICE_RULE_MENU = 3;

    public final static int FUNCTION_MENU = 4;
    public static final String FUNCTION = "Function";
    public static final String VIEW_EXISTING_FUNCTIONS = "View Existing Functions";
    public static final String TRANSALTION = "Translation";
    public static final String TRANSALTION_NEW = "New Translation";
    public static final String TRANSALTION_MAINTAIN = "Maintain...";
    public static final String TRANSALTION_EXTERNAL = "External Translation";
    public static final String TRANSFORMATION = "Transformation";
    public static final String TRANSFORMATION_NEW = "New Transformation";
    public static final String TRANSFORMATION_VIEW = "View...";

    //public final static int STYLE_MENU = 5;
    public static final String STYLE = "Style";
    public static final String WINDOWS_STYLE = "Windows";
    public static final String MOTIF_STYLE = "Motif";
    public static final String METAL_STYLE = "Metal";
    public static final String COLORS = "Choose Colors";
    public static final String FONTS = "Choose Fonts";

	public final static int MANAGE_MENU = 5;
	public static final String MANAGE = "Manage";
	public static final String DATA_SOURCE = "Data Sources...";
	public static final String REMAPPER = "ReMapper...";
	public static final String EXPORT = "Export Map(s)...";
	public static final String IMPORT = "Import Map(s)...";
	public static final String USER = "User(s)...";

    public final static int HELP_MENU = 6;
    public static final String HELP = "Help";
    public static final String ABOUT_HELP = "About";
    public static final String DOCUMENTATION = "Documentation";
    public static final String ICONS = "Icons";
    public static final String GEN_XML = "Generate test XML";
    //public final static int MENU_GEN_XML = 5;
    public final static int MENU_GEN_XML = 4;
    
    public final static int TOOLBAR = 7;
    public final static int TOOLBAR_NEW = 0;
    public final static int TOOLBAR_PREV = 0;
    // Menu seperator = 1    
    public final static int TOOLBAR_NEXT = 1;
    public final static int TOOLBAR_REFRESH = 2;
    public final static int TOOLBAR_SAVE = 3;
    public final static int TOOLBAR_CLOSE = 4;
    // Menu seperator = 5    
    public final static int TOOLBAR_FIND = 6;
    public final static int TOOLBAR_BLINK = 8;
    public static final String REFRESH = "Refresh";
    public static final String SHOW_INVALID = "SHOW_INVALID";
	private final DNDFrame dndFrame;

    public MenuBuilder(DNDFrame dndFrame, boolean mapping)
    {
        this.dndFrame = dndFrame;
		this.applet = dndFrame.getParentFrame();
        imgs = Images.getInstance();
        this.mapping = mapping;
        buildMenu();
        buildMenuToolBar();
    }

    public JMenuBar getMenuBar()
    {
        return menuBar;
    }

    private void buildMenu()
    {
        menuBar = new JMenuBar();

        if (mapping)
        {
            JMenu map = buildMapItem();
            menuBar.add(map);
        }
        else
        {
            JMenu remap = buildRemapItem();
            menuBar.add(remap);
        }

        JMenu view = buildViewItem();
		menuBar.add(view);
		JMenu search = buildSearchItem();
		menuBar.add(search);

        if (mapping)
        {
            JMenu rule = buildRuleItem();
            menuBar.add(rule);

            JMenu function = buildFunctionItem();
            menuBar.add(function);
            
            JMenu manageItem = buildManageItem();
			menuBar.add(manageItem);
        }

		// JMenu lf = buildStyleItem();
		// menuBar.add(lf);

        JMenu help = buildHelpItem();
        menuBar.add(help);

		// JToolBar jtb = getMenuToolBar();
		// menuBar.add(jtb);
    }

    public JToolBar getMenuToolBar() {
        return menuToolBar;
    }
    private JToolBar buildMenuToolBar() {

        menuToolBar = new JToolBar();
        
        if( !mapping ){
        	JButton prevButton = new JButton(imgs.prevConflict);        
        	prevButton.setMargin(new Insets(0,2,0,2));
        	prevButton.setToolTipText("Previous Conflict");
        	prevButton.addActionListener(new ActionFindRemapping(applet, false));

        	JButton nextButton = new JButton(imgs.nextConflict);        
            nextButton.setMargin(new Insets(0,2,0,2));
            nextButton.setToolTipText("Next Conflict");
            nextButton.addActionListener(new ActionFindRemapping(applet, true));

            menuToolBar.add(prevButton);
            menuToolBar.add(nextButton);
        	menuToolBar.addSeparator();
        }
        else{
	        JButton newButton = new JButton(imgs.newMapIcon);        
	        newButton.setMargin(new Insets(0,2,0,2));
	        newButton.setToolTipText("Create a new Map");
	        newButton.setActionCommand(MenuBuilder.NEW_MAP);
	        newButton.addActionListener(new MenuActions(applet));
	        newButton.setEnabled(applet.hasUpdateAuthority());
	        
	        JButton refreshButton = new JButton(imgs.refreshIcon);
	        refreshButton.setMargin(new Insets(0,2,0,2));
	        refreshButton.setToolTipText("Refresh Maps");
	        refreshButton.setActionCommand(MenuBuilder.REFRESH);
	        refreshButton.addActionListener(new MenuActions(applet));

	        menuToolBar.add(newButton);
	        menuToolBar.addSeparator();
	        menuToolBar.add(refreshButton);	        
        }
        
        JButton saveButton = new JButton(imgs.saveMapIcon);
        saveButton.setEnabled(false);
        saveButton.setMargin(new Insets(0,2,0,2));
        saveButton.setToolTipText("Save the current Map");
        saveButton.setActionCommand(MenuBuilder.SAVE_MAP);
        saveButton.addActionListener(new MenuActions(applet));
        
        JButton closeButton = new JButton(imgs.closeMapIcon);
        closeButton.setEnabled(false);
        closeButton.setMargin(new Insets(0,2,0,2));
        closeButton.setToolTipText("Close the current Map");
        closeButton.setActionCommand(MenuBuilder.CLOSE_MAP);
        closeButton.addActionListener(new MenuActions(applet));
        
        JButton findButton = new JButton(imgs.findIcon);
        findButton.setEnabled(false);
        findButton.setMargin(new Insets(-3,-1,-3,-1));
        findButton.setToolTipText("Find a node in the tree");
        findButton.addActionListener(new ActionSearch(dndFrame));
        
        menuToolBar.add(saveButton);
        menuToolBar.add(closeButton);
        menuToolBar.addSeparator();
        menuToolBar.add(findButton);
        menuToolBar.setFloatable(false);
        
        // if( mapping ){
		JButton blinkButton = new JButton(Images.getInstance().blinkInvalid);
		// Insets noInsets=new Insets(0,0,0,0);
		// blinkButton.setMargin(noInsets);
		blinkButton.setMargin(new Insets(0, 2, 0, 2));
		blinkButton.setActionCommand(SHOW_INVALID);
		// blinkButton.setBorder(BorderFactory.createEmptyBorder());
		blinkButton.setContentAreaFilled(false);
		blinkButton.setToolTipText("Check for invalid Mappings");
		blinkButton.setEnabled(false);
		blinkButton.addActionListener(new MenuActions(applet));
		menuToolBar.addSeparator();
		menuToolBar.add(blinkButton);
		// }
        
        return menuToolBar;
    }

    private JMenu buildHelpItem() {
        JMenu help = new JMenu(HELP);
        help.setMnemonic(KeyEvent.VK_H);

        JMenuItem about = new JMenuItem(ABOUT_HELP);
        about.setName(ABOUT_HELP);
        about.addActionListener(new MenuActions(applet));
        about.setMnemonic(KeyEvent.VK_A);

		// JMenuItem index = new JMenuItem(DOCUMENTATION);
		// index.setName(DOCUMENTATION);
		// index.addActionListener(new MenuActions(applet));
		// index.setMnemonic(KeyEvent.VK_I);

        JMenuItem icons = new JMenuItem(ICONS);
        icons.addActionListener(new MenuActions(applet));
        icons.setMnemonic(KeyEvent.VK_K);


        help.add(about);
        help.addSeparator();
        help.add(icons);
        //help.add(index);
		if (mapping) {
			help.addSeparator();
			JMenuItem genXML = new JMenuItem(GEN_XML);
			genXML.setEnabled(false);
			genXML.addActionListener(new ActionGenerateXML(applet));
			help.add(genXML);
		}
        return help;
    }

    private JMenu buildStyleItem() {
        JMenu lf = new JMenu(STYLE);
        lf.setMnemonic(KeyEvent.VK_Y);

        JMenuItem windows = new JMenuItem(WINDOWS_STYLE);
        windows.addActionListener(new MenuActions(applet));
        windows.setMnemonic(KeyEvent.VK_W);

        JMenuItem motif = new JMenuItem(MOTIF_STYLE);
        motif.addActionListener(new MenuActions(applet));
        motif.setMnemonic(KeyEvent.VK_F);

        JMenuItem metal = new JMenuItem(METAL_STYLE);
        metal.addActionListener(new MenuActions(applet));
        metal.setMnemonic(KeyEvent.VK_M);

        JMenuItem colors = new JMenuItem(COLORS);
        colors.addActionListener(new ActionColorChooser(applet));

        JMenuItem fonts = new JMenuItem(FONTS);
        fonts.addActionListener(new ActionFontChooser(applet));

        lf.add(metal);
        lf.add(motif);
        lf.add(windows);
        lf.add(colors);
        lf.add(fonts);
        return lf;
    }

	private JMenu buildManageItem() {

		JMenu manage = new JMenu(MANAGE);
		manage.setMnemonic(KeyEvent.VK_A);
		
		JMenuItem imprt = new JMenuItem(IMPORT, imgs.importIcon);
		imprt.addActionListener(new MenuActions(applet));
		imprt.setMnemonic(KeyEvent.VK_I);
		imprt.setEnabled(applet.hasUpdateAuthority());
		manage.add(imprt);

		JMenuItem export = new JMenuItem(EXPORT, imgs.exportIcon);
		export.addActionListener(new MenuActions(applet));
		export.setMnemonic(KeyEvent.VK_E);
		export.setEnabled(applet.hasUpdateAuthority());
		manage.add(export);
		manage.addSeparator();

		JMenuItem dataSource = new JMenuItem(DATA_SOURCE, imgs.dataSourceIcon);
		dataSource.addActionListener(new MenuActions(applet));
		dataSource.setMnemonic(KeyEvent.VK_D);
		manage.add(dataSource);

		JMenuItem remapper = new JMenuItem(REMAPPER, imgs.dataSourceIcon);
		remapper.addActionListener(new MenuActions(applet));
		manage.add(remapper);

		return manage;
	}
	
    private JMenu buildFunctionItem() {
        JMenu function = new JMenu(FUNCTION);
        function.setMnemonic(KeyEvent.VK_N);

        JMenuItem viewFunctions = new JMenuItem(VIEW_EXISTING, imgs.getDfltTargetNodeFunc());
        viewFunctions.setActionCommand(VIEW_EXISTING_FUNCTIONS);
        viewFunctions.addActionListener(new MenuActions(applet));

        JMenu transl = new JMenu(TRANSALTION);
        transl.setIcon(Images.getInstance().translations);
        JMenuItem newTransl = new JMenuItem(NEW);
        newTransl.setActionCommand(TRANSALTION_NEW);
        newTransl.setEnabled(applet.hasUpdateAuthority());
        JMenuItem maintainTransl = new JMenuItem(TRANSALTION_MAINTAIN);
        transl.add(newTransl);
        transl.add(maintainTransl);
        
        MaintainTranslationDialog maintainTranslations = new MaintainTranslationDialog(this.dndFrame);
        Object[] allSystems = maintainTranslations.getAllSystemNames();
        for (int i = 0; i < allSystems.length; i++) {
            String system = allSystems[i].toString().trim();
            if( system.equals(TranslationModel.NATIVE_SYSTEM) )
                continue;
            JMenuItem newTempTransl = new JMenuItem("New "+system+" Translation");
            newTempTransl.setActionCommand(TRANSALTION_EXTERNAL);
            newTempTransl.setName(system);
            transl.add(newTempTransl);
            newTempTransl.addActionListener(new MenuActions(applet));
        }       
        
        newTransl.addActionListener(new MenuActions(applet));
        maintainTransl.addActionListener(new MenuActions(applet));
        newTransl.setMnemonic(KeyEvent.VK_T);

		JMenu transf = new JMenu(TRANSFORMATION);
        transf.setIcon(Images.getInstance().transformations);
        
		JMenuItem newTransf = new JMenuItem(NEW);
		newTransf.setActionCommand(TRANSFORMATION_NEW);
        newTransf.addActionListener(new MenuActions(applet));
        newTransf.setMnemonic(KeyEvent.VK_N);
        newTransf.setEnabled(applet.hasUpdateAuthority());
		
		JMenuItem viewTransf = new JMenuItem(TRANSFORMATION_VIEW);
        viewTransf.addActionListener(new MenuActions(applet));
        
		transf.add(newTransf);
        transf.add(viewTransf);
		
        function.add(viewFunctions);
        function.addSeparator();
        function.add(transf);
        function.add(transl);
        return function;
    }

    private JMenu buildRuleItem() {
        JMenu rule = new JMenu(RULE);
        rule.setMnemonic(KeyEvent.VK_R);

        // JMenuItem newRule = new JMenuItem(NEW_RULE);
		// newRule.addActionListener(new MenuActions(applet));

        JMenuItem viewRule = new JMenuItem(VIEW_EXISTING, imgs.getDfltTargetNodeRule());
        viewRule.setActionCommand(VIEW_EXISTING_RULES);
        viewRule.addActionListener(new MenuActions(applet));

        // JMenuItem customRule = new JMenuItem(CUSTOM_RULE);
		// customRule.addActionListener(new MenuActions(applet));
		// JMenuItem createCustomRule = new JMenuItem(CREATE_CUSTOM_RULE);
		// JMenuItem viewCustomRule = new JMenuItem(VIEW_CUSTOM_RULE);
		// customRule.add(createCustomRule);
		// customRule.add(viewCustomRule);
		//
		// createCustomRule.addActionListener(new MenuActions(applet));
		// viewCustomRule.addActionListener(new MenuActions(applet));

        JMenuItem newServiceRule = new JMenuItem(CREATE_SERVICE_RULE,imgs.blankIcon);
        newServiceRule.addActionListener(new MenuActions(applet));
        newServiceRule.setEnabled(false);

        JMenu errorRule = new JMenu(ERROR_RULE);
        errorRule.setIcon(imgs.blankIcon);
        JMenuItem createErrorRule = new JMenuItem(CREATE_ERROR_RULE);
        createErrorRule.setEnabled(false);
        createErrorRule.addActionListener(new MenuActions(applet));
        
        JMenuItem viewErrorRule = new JMenuItem(VIEW_ERROR_RULE);
        // enable when the map is opened.
        viewErrorRule.setEnabled(false);
        viewErrorRule.addActionListener(new MenuActions(applet));

        JMenuItem deleteErrorRule = new JMenuItem(DELETE_ERROR_RULE);
        deleteErrorRule.setEnabled(false);
        deleteErrorRule.addActionListener(new MenuActions(applet));
        
        errorRule.add(createErrorRule);
        errorRule.add(viewErrorRule);
        errorRule.add(deleteErrorRule);

        rule.add(viewRule);
        // rule.add(customRule);
        rule.addSeparator();
        rule.add(errorRule);
        rule.add(newServiceRule);
        return rule;
    }

    private JMenu buildSearchItem()
    {
        JMenu search = new JMenu(SEARCH);
        search.setMnemonic(KeyEvent.VK_S);

        JMenuItem find = new JMenuItem(FIND,imgs.findIcon);
        find.setMnemonic(KeyEvent.VK_F);
        find.addActionListener(new ActionSearch(dndFrame));
        find.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_MASK, false));
        find.setEnabled(false);
        search.add(find);

        if(!mapping ){
	        JMenuItem findPrevious = new JMenuItem(FIND_PREVIOUS_REMAPPING,imgs.blankIcon);
	        findPrevious.setMnemonic(KeyEvent.VK_N);
	        findPrevious.addActionListener(new ActionFindRemapping(applet, false));
	        findPrevious.setAccelerator(
	            KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_MASK, false));
	        findPrevious.setEnabled(true);
	        search.add(findPrevious);
	
	        JMenuItem findNext = new JMenuItem(FIND_NEXT_REMAPPING,imgs.blankIcon);
	        findNext.setMnemonic(KeyEvent.VK_N);
	        findNext.addActionListener(new ActionFindRemapping(applet, true));
	        findNext.setAccelerator(
	            KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_MASK, false));
	        findNext.setEnabled(true);
	        search.add(findNext);
        }

        return search;
    }

    private JMenu buildViewItem() {
        JMenu view = new JMenu(VIEW);
        view.setMnemonic(KeyEvent.VK_V);
        JRadioButtonMenuItem vAll = new JRadioButtonMenuItem(VIEW_ALL);
        ButtonGroup group = new ButtonGroup();
        group.add(vAll);
    	JRadioButtonMenuItem vMapped = null;
        if(mapping){
        	vAll.setEnabled(false);
        	vMapped = new JRadioButtonMenuItem(VIEW_MAPPED);
        	vMapped.setEnabled(false);
        }
        else{
        	vMapped = new JRadioButtonMenuItem(VIEW_CONFLICTS_AND_MAPPED);
        	vMapped.setActionCommand(VIEW_MAPPED);
        	vMapped.setEnabled(true);
        }
        group.add(vMapped);
        view.add(vMapped);
        vAll.setSelected(true);
        
        view.add(vAll);
        vAll.addActionListener(new MenuActions(applet));
        vMapped.addActionListener(new MenuActions(applet));
        return view;
    }

    private JMenu buildMapItem() {
        JMenu map = new JMenu(MAP);
        map.setMnemonic(KeyEvent.VK_M);

        JMenuItem newMap = new JMenuItem(NEW,imgs.newMapIcon);
        newMap.setActionCommand(NEW_MAP);
        newMap.addActionListener(new MenuActions(applet));
        newMap.setMnemonic(KeyEvent.VK_N);
        newMap.setEnabled(applet.hasUpdateAuthority());

        JMenuItem saveMap = new JMenuItem(SAVE_MAP,imgs.saveMapIcon);
        saveMap.addActionListener(new MenuActions(applet));
        saveMap.setMnemonic(KeyEvent.VK_S);
        saveMap.setAccelerator(
			KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_MASK, false));
        saveMap.setEnabled(false);

        JMenuItem saveMapAs = new JMenuItem(SAVEAS_MAP,imgs.saveAsMapIcon);
        saveMapAs.addActionListener(new MenuActions(applet));
        saveMapAs.setEnabled(false);

        JMenuItem closeMap = new JMenuItem(CLOSE_MAP,imgs.closeMapIcon);
        closeMap.addActionListener(new MenuActions(applet));
        closeMap.setMnemonic(KeyEvent.VK_C);
        closeMap.setEnabled(false);

        JMenuItem exit = new JMenuItem(EXIT_MAP,imgs.exitIcon);
        exit.addActionListener(new MenuActions(applet));
        exit.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_MASK, true));
        exit.setMnemonic(KeyEvent.VK_X);

        JMenuItem print = new JMenuItem(PRINT_MAP,imgs.printerIcon);
        print.addActionListener(new ActionPrint(applet));
        
        map.add(newMap);
        map.addSeparator();
        map.add(saveMap);
        map.add(saveMapAs);
        map.addSeparator();
        map.add(closeMap);
        map.add(print);
        map.addSeparator();
        map.add(exit);
        return map;
    }

    private JMenu buildRemapItem()
    {
        JMenu remap = new JMenu(REMAP);
        remap.setMnemonic(KeyEvent.VK_R);

        JMenuItem newReMap = new JMenuItem(NEW,imgs.newMapIcon);
        newReMap.setActionCommand(NEW_MAP);
        newReMap.setMnemonic(KeyEvent.VK_N);
        newReMap.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				new RemapperFrame(dndFrame);
			}
        });
        remap.add(newReMap);

        JMenuItem save = new JMenuItem(REMAP_SAVE,imgs.saveMapIcon);
        save.addActionListener(new MenuActions(applet));
        save.setMnemonic(KeyEvent.VK_S);
        save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_MASK, false));
        remap.add(save);

        JMenuItem close = new JMenuItem(REMAP_CLOSE,imgs.closeMapIcon);
        close.addActionListener(new MenuActions(applet));
        close.setMnemonic(KeyEvent.VK_C);
        close.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_MASK, false));
        remap.add(close);

        return remap;
    }
}
