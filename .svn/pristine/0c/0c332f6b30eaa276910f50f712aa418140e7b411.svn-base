/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.remapper.RemapReportData;
import com.csc.fsg.life.xg.remapper.RemapResults;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.remapper.RemapHelper;
import com.csc.fsg.life.xg.ui.remapper.ReportFrame;

public class ActionViewRemapReport extends AbstractAction {

	private XGApplet parentFrame;

	public ActionViewRemapReport(XGApplet parentFrame) {
		this.parentFrame = parentFrame;
	}

	public void actionPerformed(ActionEvent event) {
		try {
			List<Object> requestParamsList = new ArrayList<Object>();
			DNDFrame frame = parentFrame.getDNDFrame();
			RemapHelper remapHelper = new RemapHelper(frame,null);
			RemapResults remapResults = frame.getRemapResults();
			remapResults.setRemappings(remapHelper.buildRemappings());
			requestParamsList.add("SAVE-REPORT");
			requestParamsList.add(RemapReportData.getInstance(remapResults));
			// Request Map from server.
			List<Object> list = (List<Object>) HttpObjectComm.postObject(parentFrame.getServerURL() + "servlet/RemapServlet",
					requestParamsList, true, parentFrame.getWaitCursor());
			// Bail if server has a failure.
			if (list == null || list.isEmpty())
				throw new Exception("Server Exception: No Response");
			StringBuffer report = (StringBuffer) list.get(0);
			ReportFrame rf = new ReportFrame(parentFrame, report);
			rf.show();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}
}
