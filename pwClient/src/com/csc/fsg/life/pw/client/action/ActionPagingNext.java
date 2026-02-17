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
public class ActionPagingNext extends ActionPaging {

	/**
	 * Constructor ActionPagingNext
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionPagingNext(String text, ProductWizardApplet applet) {

		super(text, applet);
		setEnabled(false);
	}

	/**
	 * Constructor ActionPagingNext
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionPagingNext(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon, applet);
		setEnabled(false);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {

		ef = _applet.getCurrentFrame();

		if (ef.isVerticalView()) {
			// in vertical view, next page means next row,
			// unless we're on the last row, in which case
			// it means next page
			int row = ef.getVerticalTable().getMainRow();
			if (row < (ef.getTable().getRowCount() - 1)) {
				ef.nextVerticalRow();
			} else {
				getNextPage();
				// TT wmA SPR 6327 - swap to vertical after fetching new page
				ef.swapToVerticalView();
			}
		} else {
			getNextPage();
		}
		ef.getTable().refreshMenus();
	}

	private void getNextPage() {
		// send the parameters to serverside
		String lastPagingMode = ef.getTable().getPagingMode();
		if (lastPagingMode.equalsIgnoreCase("NEXT")
		        || lastPagingMode.equals("null"))
			_httpComm.addFormParameter("CHANGED_MODE", "FALSE");
		else
			_httpComm.addFormParameter("CHANGED_MODE", "TRUE");
		_httpComm.addFormParameter("PAGING_MODE", "NEXT");
		_httpComm.addFormParameter("PAGING_KEY", ef.getTable()
		        .getLastPagingKey());
		_httpComm.addFormParameter("EBCDIC_KEY", ef.getTable().getLastKey());
		ICscTable itable = ef.getTableInterface();
		itable.enablePreviousButton(true);
		getRows();
	}
}
