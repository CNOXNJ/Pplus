/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;
import java.util.Collections;

import javax.swing.JDesktopPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.action.ActionExit;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.NVPair;

/**
 * Class ChangesOnly
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0091, ENH961, WMABASEIXI-2525, CCCV-E814,T0120, WMABASEIXI-4539 */
// WMABASEIXI-2525 - get environment list from server (only those with changes)
// CCCV-E814 - frame management moved to EnvFrameListener

public class ChangesOnly extends ChangesOnlyGUI {
	public static final String FILTER_TYPE = "plan";

	private static final String PROMPT_ENVIRONMENT = "";

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	private ProductWizardApplet _parent;

	private String _schema;

	/**
	 * Constructor ChangesOnly
	 * 
	 * @param pApp
	 * @param httpComm
	 */

	public ChangesOnly(ProductWizardApplet pApp, HttpComm httpComm) {
		super(pApp);
		_parent = pApp;
		_httpComm = httpComm;
		initComponents();
	}

	private void initComponents() {

		// WMABASEIXI-4539 - don't fetch environments at startup
		
		ActionListener al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (_environments.getSelectedIndex() > 0) {

					EnvironmentElement env = (EnvironmentElement) _environments
					        .getSelectedItem();

					_schema = env.getSchema();
					clearLists();
					try{
					boolean isFilled = fillLists(_schema);
					if (isFilled) {
						_openButton.setEnabled(true);
						_resetButton.setEnabled(true);
						_parent.setViewMode(AppletConstants.VIEW_CHANGES_ONLY);
					} else {
						CscModalDialog.showInfo("WIP data not found for the selected environment.",
						                "No Data");
						_environments.setSelectedIndex(0);
						_openButton.setEnabled(false);
						_resetButton.setEnabled(false);
					}
					}
					 catch (Exception ex) {
							_log.error(ex.getMessage(), ex);
						}
				} else {
					clearLists();
					_openButton.setEnabled(false);
					_resetButton.setEnabled(false);
				}
			}

		};

		_environments.addActionListener(al);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (_environments.getSelectedIndex() > 0) {
					ViewChangesOnly();
				}
				initializeEnvironments();
				_openButton.setEnabled(false);
				_resetButton.setEnabled(false);

			}
		};

		_openButton.addActionListener(al);
		// _openButton.setEnabled(false);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				initializeEnvironments();
			}
		};

		_resetButton.addActionListener(al);
	}
	
	// WMABASEIXI-4539 - restore version that asks server for envs
	public void fetchEnvironments() {
		_environments.removeAllItems();
		EnvironmentElement prompt = new EnvironmentElement(0, PROMPT_ENVIRONMENT, "");
		_environments.addItem(prompt);
		_environments.setSelectedIndex(0);
		
		try {
			StringBuffer results = new StringBuffer(1024);

			Vector<EnvironmentElement> authEnvList = _parent.getAuthorizedEnvironments();
			if (authEnvList.isEmpty())	return;
			EnvironmentElement env = authEnvList.elementAt(0);

			_httpComm.addFormParameter("Process", Constants.GET_ENVIRONMENTS);
			_httpComm.addFormParameter("Source", Constants.WIP);
			_httpComm.addFormParameter("Environment", env.getSchema()); // default
			_httpComm.addFormParameter(Actions.ACTION, Actions.PackageAction);
			int rc = _httpComm.postForm(results, false);

			if (rc != 200) {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
			
			Vector<String> envVector = new Vector<String>();

			if (results.length() != 0) {
				StringTokenizer st = new StringTokenizer(results.toString(),
						"\t");

				while (st.hasMoreTokens()) {
					String token = st.nextToken();
					envVector.addElement(token.trim());
				}
			}

			for (int i = 0; i < authEnvList.size(); i++) {
				env = authEnvList.elementAt(i);
//				boolean appView = _parent.getUser().isPermitted(
//						env.getSchema(), _parent.getCurrentCompanyCode(),
//						PolicyConstants.VIEW);
				for (int j = 0; j < envVector.size(); j++) {
					String schema = env.getSchema();
					String schemaFromVector = envVector.elementAt(j);
					if (schema.equalsIgnoreCase(schemaFromVector)) {
//						if (appView) {
							_environments.addItem(env);
//						}
					}
				}
			}
		} catch (java.lang.Throwable ex) {
			_log.error(ex.getMessage(), ex);
			CscModalDialog.showError(ex.getMessage(), "Error getting Environments");
		}
	}

	private boolean fillLists(String _envSchema) throws Exception {

		int rc = -1;
		StringBuffer results = new StringBuffer(1024);
		Vector<String> projects = null;

		clearLists();

		try {
			_httpComm.addFormParameter("Process", Constants.GET_FILTER_INFO);
			_httpComm.addFormParameter("Environment", _envSchema);
			_httpComm.addFormParameter("Source", Constants.WIP);
			_httpComm.addFormParameter("ChangesOnly", "ChangesOnly");
			_httpComm.addFormParameter(Actions.ACTION, Actions.PackageAction);
			rc = _httpComm.postForm(results, false);
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}

		if ( rc == 200 ) {
			if (results.length() == 0)
				return false;

			StringTokenizer st = new StringTokenizer(results.toString(), "\t");

			projects = new Vector<String>();
			Vector<String> rules = new Vector<String>();
			Vector<String> userIds = new Vector<String>();

			while (st.hasMoreTokens()) {
				String token = st.nextToken();
				int index = -1;

				if ((index = token.indexOf(RCMClientUtilities.PRJ_DELIM)) != -1) {
					projects.add((token.substring(index
					        + RCMClientUtilities.DELIM_LENGTH)).trim());
				}

				if ((index = token.indexOf(RCMClientUtilities.TAB_DELIM)) != -1) {
					rules.add((token.substring(index
					        + RCMClientUtilities.DELIM_LENGTH)).trim());
				}

				if ((index = token.indexOf(RCMClientUtilities.USR_DELIM)) != -1) {
					userIds.add((token.substring(index
					        + RCMClientUtilities.DELIM_LENGTH)).trim());
				}
			}

			// TT wmA SPR 6271 - sort lists
			Collections.sort(projects);
			Collections.sort(rules);
			Collections.sort(userIds);
			
			projectsList.addListElements(projects);
			busRulesList.addListElements(rules);
			userIdList.addListElements(userIds);

		}
		// rpy
		else{
			CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
		}

		if (projects == null) {
			return false;
		}

		return true;

	}

	private void ViewChangesOnly() {
		try {
			String prjList = "", tables = "", users = "";

			if (projectsList.getSelections() != null) {
				prjList = makeStrDelimited(projectsList.getSelections(), "\t");
			}

			if (busRulesList.getSelections() != null) {
				tables = makeStrDelimited(busRulesList.getSelections(), "\t");
			}

			if (userIdList.getSelections() != null) {
				users = makeStrDelimited(userIdList.getSelections(), "\t");
			}

			// WMA PHI SPR# 1194
			if (projectsList.getSelections() == null
			        && busRulesList.getSelections() == null
			        && userIdList.getSelections() == null) {
				prjList = makeStrDelimited(projectsList.getFirstListValues(),
				        "\t");
				tables = makeStrDelimited(busRulesList.getFirstListValues(),
				        "\t");
				users = makeStrDelimited(userIdList.getFirstListValues(), "\t");
			}

			_httpComm.addFormParameter("changes", "only");
			_httpComm.addFormParameter("Projects", prjList);
			_httpComm.addFormParameter("Tables", tables);
			_httpComm.addFormParameter("Users", users);

			_httpComm.addFormParameter("pkgID", "xxx");
			_httpComm.addFormParameter("Source", Constants.WIP);
			EnvironmentElement env = (EnvironmentElement) _environments
			        .getSelectedItem();

			_httpComm.addFormParameter("Environment", env.getSchema());
			addEnvironmentFrame("ApplyChanges", env, getParameters());

		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
	}

	private void addEnvironmentFrame(String filterType, EnvironmentElement env,
	        NVPair[] parms) {

		int rc;
		StringBuffer rawTree;
		EnvironmentFrame ef = null;
		String schema = env.getSchema();

		try {
			rawTree = new StringBuffer(262144);
			_httpComm.addFormParameter(Actions.ACTION,
			        Actions.ApplyFilterAction);
			rc = _httpComm.postForm(rawTree, false);

			// WMA TT SPR# 320 - Display appropriate error message.
			String rawTreeStream = rawTree.toString();

			rawTreeStream = rawTreeStream.substring(rawTreeStream.indexOf("\n")
			        + "\n".length());

			if ((rc == 200) && (rawTreeStream.length() != 0)) {
				// String packageName =
				// getPackageIdFromStream(rawTree.toString());
				String packageName = "";
				// setActions( packageName,env.getSchema(),targetSchema);

				JDesktopPane desktop = _parent.getDesktopPane();

				ef = new EnvironmentFrame(env, filterType, _parent, desktop,
				        parms);
				ef.setProject(null);
				ef.setPackageName(packageName);
				ef.setPromotionTarget(schema);
				// ef.setTitle(filterType);
				
				for (NVPair parm : parms) {
					if (parm.getName().equals("changes")
					        && parm.getValue().toString().equals("only")) {
						ef.setViewMode(AppletConstants.VIEW_CHANGES_ONLY);
						break;
					}
				}

				desktop.add(ef, new Integer(2));

				StringBuffer treeStream = new StringBuffer();
				treeStream.append(rawTreeStream);

				ef.buildTree(treeStream, Constants.HTAB);
				ef.setVisible(true);
			} else if ((rc == 200) && (rawTreeStream.length() == 0)) {
				// WMA TT SPR# 320 - Display appropriate error message.
				String errMessage = "No matches found, Please try again...";
				CscModalDialog.showError(errMessage, "Information");
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			CscModalDialog.showError(e.getMessage(), "Server Error");
			if (ef != null) {
				_parent.removeEnvironmentFrame(ef);

			}
			_log.error(e.getMessage(), e);
		}
	}

	private NVPair[] getParameters() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		al.add(new NVPair("filter", FILTER_TYPE));
		al.add(new NVPair("changes", "only"));
		al.add(new NVPair("Projects", obArrayToString(projectsList
		        .getSelections())));
		al.add(new NVPair("Tables", obArrayToString(busRulesList
		        .getSelections())));
		al.add(new NVPair("UserIds",
		        obArrayToString(userIdList.getSelections())));

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	private String obArrayToString(Object[] ob) {

		if ((ob == null) || (ob.length <= 0)) {
			return "None";
		}

		StringBuffer sb = new StringBuffer();

		for (int i = 0; i < ob.length; i++) {
			if (!ob[i].toString().trim().equals("All Projects")) {
				sb.append(ob[i] + "\t");
			}
		}
		return sb.toString();
	}

	private String makeStrDelimited(Object[] objArr, String delim) {

		StringBuffer delimitedSb = new StringBuffer();

		for (Object element : objArr) {
			delimitedSb.append((String) element);
			delimitedSb.append(delim);
		}
		return delimitedSb.toString();
	}

	private void clearLists() {

		projectsList.initLists();
		busRulesList.initLists();
		userIdList.initLists();

	}
	
	public void initializeEnvironments(){
		clearLists();
		fetchEnvironments();
		
	}
}
