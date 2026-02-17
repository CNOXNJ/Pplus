/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.mapper;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JToolBar;

import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.ui.clientutils.MenuBuilder;

public class MenuHelper {

	public static void toggleInvalidIndicatorButton(DNDFrame frame, boolean enable) {

		JToolBar toolbar = frame.getMenuButtonsBar();
		if (frame.isUsingMap()) {
			toolbar.getComponent(MenuBuilder.TOOLBAR_BLINK).setEnabled(enable);
		}
	}

	public static void setSaveMenuItemsEnabled(DNDFrame frame, boolean b) {

		boolean enable = b & frame.getParentFrame().hasUpdateAuthority();
		JMenuBar menu = frame.getMainMenuBar();
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVE).setEnabled(enable);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVEAS).setEnabled(enable);

		JToolBar toolbar = frame.getMenuButtonsBar();
		toolbar.getComponent(MenuBuilder.TOOLBAR_SAVE).setEnabled(enable);
	}

	public static void setOpenMapMenuItemsEnabled(DNDFrame frame, boolean enable) {
		XGMap xgmap = frame.getMap();
		boolean enableSave = enable;
		if (xgmap.getLockStatus().equals(XGMap.RO_LOCK))
			enableSave = false;

		JMenuBar menu = frame.getMainMenuBar();
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_NEW).setEnabled(!enable & frame.getParentFrame().hasUpdateAuthority());
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVE).setEnabled(enableSave);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVEAS).setEnabled(enableSave);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_CLOSE).setEnabled(enable);

		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ALL_MENU).setEnabled(enable);
		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ONLY_MENU).setEnabled(enable);

		menu.getMenu(MenuBuilder.SEARCH_MENU).getMenuComponent(MenuBuilder.SEARCH_MENU_FIND).setEnabled(enable);

		JMenu errorRuleMenu = (JMenu) menu.getMenu(MenuBuilder.RULE_MENU).getMenuComponent(MenuBuilder.ERROR_RULE_MENU);
		errorRuleMenu.getMenuComponent(MenuBuilder.ERROR_RULE_VIEW).setEnabled(enable);
		errorRuleMenu.getMenuComponent(MenuBuilder.ERROR_RULE_DELETE).setEnabled(enable & frame.getParentFrame().hasUpdateAuthority());
		errorRuleMenu.getMenuComponent(MenuBuilder.ERROR_RULE_CREATE).setEnabled(enable & frame.getParentFrame().hasUpdateAuthority());

		menu.getMenu(MenuBuilder.RULE_MENU).getMenuComponent(MenuBuilder.SERVICE_RULE_MENU).setEnabled(enable & frame.getParentFrame().hasUpdateAuthority());

		JToolBar toolbar = frame.getMenuButtonsBar();
		toolbar.getComponent(MenuBuilder.TOOLBAR_NEW).setEnabled(!enable	& frame.getParentFrame().hasUpdateAuthority());
		toolbar.getComponent(MenuBuilder.TOOLBAR_REFRESH).setEnabled(!enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_SAVE).setEnabled(enableSave);
		toolbar.getComponent(MenuBuilder.TOOLBAR_CLOSE).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_FIND).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_BLINK).setEnabled(enable);
	}

	public static void setNewMapMenuItemsEnabled(DNDFrame frame, boolean enable) {
	
		JMenuBar menu = frame.getMainMenuBar();
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_NEW).setEnabled(!enable);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVE).setEnabled(enable);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_SAVEAS).setEnabled(enable);
		menu.getMenu(MenuBuilder.MAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_CLOSE).setEnabled(enable);

		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ALL_MENU).setEnabled(enable);
		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ONLY_MENU).setEnabled(enable);

		menu.getMenu(MenuBuilder.SEARCH_MENU).getMenuComponent(MenuBuilder.SEARCH_MENU_FIND).setEnabled(enable);

		JToolBar toolbar = frame.getMenuButtonsBar();
		toolbar.getComponent(MenuBuilder.TOOLBAR_NEW).setEnabled(!enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_REFRESH).setEnabled(!enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_SAVE).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_CLOSE).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_FIND).setEnabled(enable);
	}

	public static void setOpenRemapMenuItemsEnabled(DNDFrame frame, boolean enable) {
		JMenuBar menu = frame.getMainMenuBar();
        menu.getMenu(MenuBuilder.REMAP_MENU).getMenuComponent(MenuBuilder.MAP_MENU_NEW).setEnabled(!enable & frame.getParentFrame().hasUpdateAuthority());
		menu.getMenu(MenuBuilder.REMAP_MENU).getMenuComponent(MenuBuilder.REMAP_MENU_SAVE).setEnabled(enable & frame.getParentFrame().hasUpdateAuthority());
		menu.getMenu(MenuBuilder.REMAP_MENU).getMenuComponent(MenuBuilder.REMAP_MENU_CLOSE).setEnabled(enable);

		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ALL_MENU).setEnabled(enable);
		menu.getMenu(MenuBuilder.VIEW_MENU).getMenuComponent(MenuBuilder.VIEW_ONLY_MENU).setEnabled(enable);

		menu.getMenu(MenuBuilder.SEARCH_MENU).getMenuComponent(MenuBuilder.SEARCH_MENU_FIND).setEnabled(enable);
		menu.getMenu(MenuBuilder.SEARCH_MENU).getMenuComponent(MenuBuilder.PREV_REMAPPING).setEnabled(enable);
		menu.getMenu(MenuBuilder.SEARCH_MENU).getMenuComponent(MenuBuilder.NEXT_REMAPPING).setEnabled(enable);

		JToolBar toolbar = frame.getMenuButtonsBar();
		toolbar.getComponent(MenuBuilder.TOOLBAR_PREV).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_NEXT).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_SAVE).setEnabled(enable & frame.getParentFrame().hasUpdateAuthority());
		toolbar.getComponent(MenuBuilder.TOOLBAR_CLOSE).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_FIND).setEnabled(enable);
		toolbar.getComponent(MenuBuilder.TOOLBAR_BLINK).setEnabled(enable);
	}
}
