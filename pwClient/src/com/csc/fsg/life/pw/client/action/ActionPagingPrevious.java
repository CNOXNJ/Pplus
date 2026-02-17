package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.Icon;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.*;

/**
 * @author mchintal To change this generated comment edit the template variable
 *         "typecomment": Window>Preferences>Java>Templates. To enable and
 *         disable the creation of type comments go to
 *         Window>Preferences>Java>Code Generation.
 */
/* Modifications: WMABASEIXI-2580 */
public class ActionPagingPrevious extends ActionPaging {

	/**
	 * Constructor ActionPagingPrevious
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionPagingPrevious(String text, ProductWizardApplet applet) {

		super(text, applet);
		setEnabled(false);
	}

	/**
	 * Constructor ActionPagingPrevious
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionPagingPrevious(String text, Icon icon,
	        ProductWizardApplet applet) {

		super(text, icon, applet);
		setEnabled(false);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	/**
	 * @see java.awt.event.ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {
		ef = _applet.getCurrentFrame();

		if (ef.isVerticalView()) {
			// in vertical view, previous page means previous row,
			// unless we're on the first row, in which case
			// it means previous page
			int row = ef.getVerticalTable().getMainRow();
			if (row > 0) {
				ef.previousVerticalRow();
			} else {
				getPreviousPage();
				// TT wmA SPR 6327 - swap to vertical after fetching new page
				ef.swapToVerticalView();
				row = ef.getTable().getRowCount() - 1;
				// let "nextVerticalRow" take care of enabling buttons
				row--;
				ef.getTable().setRowSelectionInterval(row, row);
				ef.getVerticalTable().setMainRow(row);
				ef.nextVerticalRow();
			}
		} else {
			getPreviousPage();
		}
		ef.getTable().refreshMenus();
	}

	private void getPreviousPage() {
		// send the parameters to serverside
		String lastPagingMode = ef.getTable().getPagingMode();
		if (!lastPagingMode.equalsIgnoreCase("PREVIOUS"))
			_httpComm.addFormParameter("CHANGED_MODE", "TRUE");
		else
			_httpComm.addFormParameter("CHANGED_MODE", "FALSE");
		_httpComm.addFormParameter("PAGING_MODE", "PREVIOUS");
		_httpComm.addFormParameter("PAGING_KEY", ef.getTable()
		        .getFirstPagingKey());
		_httpComm.addFormParameter("EBCDIC_KEY", ef.getTable().getFirstKey());
		ICscTable itable = ef.getTableInterface();
		itable.enableNextButton(true);
		getRows();
	}
}
