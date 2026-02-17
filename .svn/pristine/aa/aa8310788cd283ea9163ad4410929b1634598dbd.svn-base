package com.csc.fsg.life.xg.ui.translation;

import java.util.*;

import javax.swing.JOptionPane;

import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.WaitCursor;
import com.csc.fsg.life.xg.ui.xgtable.*;

/**
 * @author mchintal
 */
public class DataInterpreter {

	private TranslationFrame frame;
	private XGApplet applet = null;
	private WaitCursor waitCursor = null;

	public DataInterpreter(TranslationFrame frame) throws Exception {
		this.frame = frame;
		this.applet = frame.getApplet();
	}

	public void getData(String functionName, String systemName) throws Exception {

		try {
			waitCursor = applet.getWaitCursor();
			waitCursor.on();

			List<String> list = new ArrayList<String>();
			list.add("LOAD");
			list.add(functionName);
			list.add(systemName);
			List al = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/TranslationServlet", list, true, applet
					.getWaitCursor());
			if (al != null) {
				Object obj = al.get(0);
				if (obj instanceof Primitive) {
					Primitive prim = (Primitive) obj;
					TranslationModel translationModel = prim.getTranslationModel();
					frame.setModel(translationModel);
					frame.setPrimitive(prim);
				} else {
					JOptionPane.showMessageDialog(applet, "Unable to load the Translation function");
				}
			} else {
				JOptionPane.showMessageDialog(applet, "Unable to load the Translation function");
			}
		} finally {
			if (waitCursor != null) {
				waitCursor.off();
			}
		}
	}

	// call this before invoking datapanel
	public Vector<IXgRow> createTableData(TranslationModel model, XGColumn[] cols) throws Exception {
		// Reset the table data as it will be re-built.
		Vector<IXgRow> tableData = frame.getTableData();
		tableData.clear();

		// has to be initial data
		for (TLJets tljets : model.getData()) {
			TransDataRow row = new TransDataRow(cols, tljets);
			tableData.add(row);
		}
		tableData.add(new TransDataRow(cols));
		return tableData;
	}

}
