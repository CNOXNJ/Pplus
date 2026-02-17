package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.event.*;

import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.action.ActionWhereUsed;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;

/* Modifications: ENH885, ENH961 */

/**
 * Class TablePopupMenuListener
 * 
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

class TablePopupMenuListener implements PopupMenuListener {

	private JTable table;
	private JPopupMenu menu;

	public TablePopupMenuListener(JTable table, JPopupMenu menu) {
		this.table = table;
		this.menu = menu;
	}

	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
		JTable table;
		if(this.table instanceof CscTable){
			table = this.table;
		} else {
			table = ((VerticalTable)this.table).getMainTable();
		}
		buildMenus(table, menu);
	}
	
	public void buildMenus(JTable passedTable, JPopupMenu m){
		boolean cscTablePassed = (passedTable instanceof CscTable);
		CscTable table;
		if(cscTablePassed){
			table = (CscTable)passedTable;
		}
		else{
			table = ((VerticalTable)passedTable).getMainTable();
		}
		
		if (!table.isReadOnly()) {
			table.enableEditing();
		} else {
			table.disableEditing();
		}
		
		// ENH885 - add whereUsedMenuItem
		if (table.getItable() instanceof EnvironmentFrame) {
			EnvironmentFrame ef = (EnvironmentFrame) table.getItable();
				if ( ef.isEntireTableView()) {
					if(SpecialHandling.getInstance().isPlanRelatedSubsetTable(table.getName()) || SpecialHandling.getCDSubsetTables().contains(table.getName())){
				int rows[] = table.getSelectedRows();
				if ((rows != null) && (rows.length == 1)) {
					CscTableModel model = (CscTableModel) table.getModel();
					Row row = model.getRow(rows[0]);
					int colnum = table.getColumn(Constants.TABLE_SUBSET);
					if ( colnum != -1 ) {
						String subset = row.getColumn(colnum).toString();
						m.addSeparator();
						ActionWhereUsed whereUsedAction = new ActionWhereUsed("Where "
								+ subset + " is used",
								table.getItable().getTree().getAppletParent(),
								table.getItable().getTree());
						JMenuItem item = m.add(whereUsedAction);
						item.setEnabled(true);	
					}
				}
			}
		  }
		}
	}

	public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
		cleanup((JPopupMenu)e.getSource());
	}

	public void popupMenuCanceled(PopupMenuEvent e) {
		cleanup((JPopupMenu)e.getSource());
	}

	// ENH885 - remove whereUsedMenuItem
	public static void cleanup(JPopupMenu m) {
		int index = m.getComponentCount();
		if ( index > 0 ) {
			if( ((JMenuItem)m.getComponent(index-1)).getText().startsWith("Where") ){
				m.remove(index-1);
				m.remove(index-2); // this for the separator.
			}				
		}
	}
}
