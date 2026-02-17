/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.mapper;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.utils.Converter;

public class TreeCommHelper {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private HttpStreamComm httpComm;
	private XGApplet applet;

	public TreeCommHelper(XGApplet applet) {
		super();
		this.applet = applet;
		this.httpComm = applet.getHttpStreamComm();
	}

	public List<String> getRootList(DataSource dataSource) {
		try {
			StringBuffer sb = new StringBuffer();
			httpComm.addFormParameter("TREETYPE", "XML");
			httpComm.addFormParameter("FILENAME", dataSource.getDataSource().trim());
			httpComm.addFormParameter("TODO", "GETROOTS");
			httpComm.addFormParameter("SYSTEMNAME", dataSource.getSystem().trim());
			httpComm.postForm("servlet/DragNDropBase", sb, false);
			return Converter.strBuffer2List(sb, Constants.TAB);

		} catch (Exception e) {
			log.error("", e);
		}
		return null;
	}

	public XGTreeModel getModel(Object obj, String treeType, String serverURL)
			throws XGException, XgHttpCommException {
		Object model = null;

		long startTime = System.currentTimeMillis();

		StringBuffer sb = new StringBuffer(serverURL);
		sb.append("servlet/TreeModelServlet");

		List list = new ArrayList();
		list.add(obj);
		list.add(treeType);
		model = HttpObjectComm.postObject(sb.toString(), list, false, applet.getWaitCursor());

		// Build the tree model for schema's
		if (treeType.equals("XML")) {
			ValueMutableTreeNode rootValueNode = ((RootTypeNode) model).getValueNode(null);
			SchemaTreeModel schemaTreeModel = new SchemaTreeModel(rootValueNode);
			schemaTreeModel.setUserObject(obj);
			model = schemaTreeModel;
		}

		long endTime = System.currentTimeMillis();
		log.info("Total tree fetch time: " + (endTime - startTime) / 1000.0);

		if (model != null) {
			return (XGTreeModel) model;
		}
		throw new XGException("Error::Could not load tree model");
	}
}
