/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.action.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Insert the type's description here. Creation date: (03/26/2001 2:40:36 PM)
 * 
 * @author: Muralidhar Reddy
 */

/* Modifications: T0091, CCCV-D506, ENH961, CCCV-E814, WMABASEIXI-3671, WMABASEIXI-3790 ,T0120, WMABASEIXI-4717*/
// CCCV-E814 - applet frame management moved to EnvFrameListener

public class PackageFilter extends PackageFilterGUI implements ActionListener {

	private HttpComm _httpComm;

	private static final String PROMPT_ENVIRONMENT = " ";

	private String _source;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PackageFilter
	 */

	public PackageFilter() {
		super();
	}

	/**
	 * Constructor PackageFilter
	 * 
	 * @param name
	 * @param parent
	 * @param showSourceEnv
	 */

	public PackageFilter(String name, ProductWizardApplet parent,
			boolean showSourceEnv) {

		super(parent, showSourceEnv);

		_httpComm = _parent.getHttpComm();
		if (_showSourceEnv)
			_source = Constants.AUDIT;
		else
			_source = Constants.WIP;

		initComponents(_parent.getAuthorizedEnvironments());
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initComponents(Vector<EnvironmentElement> env) {

		EnvironmentElement prompt = new EnvironmentElement(0,
				PROMPT_ENVIRONMENT, "");
		_targetEnvironments.addItem(prompt);

		for (int i = 0; i < env.size(); i++) {
			_targetEnvironments.addItem(env.elementAt(i));
		}
		_targetEnvironments.setSelectedIndex(0);

		ActionListener al = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// WMA-PH1-SPR 1339 Added a check if the Source of ActionEvent
				// is _sourceEnvironments ComboBox ,then
				// it cleans out all the values in Fileters and also clears out
				// selection made in Target Environment.
				if (e.getSource().equals(_sourceEnvironments)) {
					if (_sourceEnvironments.getSelectedIndex() > 0) {
						resetFormData();
						_targetEnvironments.setSelectedIndex(0);
					}
				}
				if (_targetEnvironments.getSelectedIndex() > 0) {
					// WMA TT SPR# 575 - Must select source env before selecting
					// target env
					if (_showSourceEnv
							&& _sourceEnvironments.getSelectedIndex() == 0) {
						CscModalDialog.showError("Please select a source environment.",
								"Error Message");
						_targetEnvironments.setSelectedIndex(0);
					} else {
						populateFilters();
					}
				} else {
					resetFormData();
					// Reset button will be available only if source Environment
					// is selected
					if (_sourceEnvironments.getSelectedIndex() > 0) {
						_resetButton.setEnabled(true);
					} else {
						_resetButton.setEnabled(false);
					}
					_goButton.setEnabled(false);
				}
			}
		};

		_targetEnvironments.addActionListener(al);
		if (_showSourceEnv) {
			_sourceEnvironments.addActionListener(al);
		}

		_goButton.addActionListener(this);
		_resetButton.addActionListener(this);
	}

	private EnvironmentElement getSelectedTargetEnv() {

		EnvironmentElement env = (EnvironmentElement) _targetEnvironments
				.getSelectedItem();

		return env;
	}

	private EnvironmentElement getSelectedSourceEnv() {

		EnvironmentElement env = (EnvironmentElement) _sourceEnvironments
				.getSelectedItem();

		return env;
	}

	private void resetFormData() {
		_packageList.initLists();
		_projectsList.initLists();
		_packageName.setText("");
	}

	private void populateFilters() {
		resetFormData();
		int rc = -1;
		EnvironmentElement _selectedEnv = null;
		EnvironmentElement _targetEnv = null;
		StringBuffer results = new StringBuffer(1024);
		String resultString = "";

		if (_showSourceEnv) {
			_source = Constants.AUDIT;
			_selectedEnv = getSelectedSourceEnv();
			_targetEnv = getSelectedTargetEnv();
			String _targetSchema = _targetEnv.getSchema();

			if ((_selectedEnv.getSchema()).equalsIgnoreCase(_targetSchema)) {
				CscModalDialog.showError("Source and Target environments cannot be same.",
						"Error");
				_targetEnvironments.setSelectedIndex(0);
				return;
			}
			_httpComm.addFormParameter("targetEnv", _targetSchema);
		} else {
			_source = Constants.WIP;
			_selectedEnv = getSelectedTargetEnv();
		}

		try {
			_httpComm.addFormParameter("Process", Constants.GET_FILTER_INFO);
			_httpComm.addFormParameter("Environment", _selectedEnv.getSchema());
			_httpComm.addFormParameter("Source", _source);
			_httpComm.addFormParameter(Actions.ACTION, Actions.PackageAction);
			rc = _httpComm.postForm(results, false);

			if (rc == 200) {
				resultString = results.toString().trim();
				StringTokenizer st = new StringTokenizer(results.toString(),
						"\t");
				Vector<String> prjVector = new Vector<String>();
				Vector<String> pkgVector = new Vector<String>();

				while (st.hasMoreTokens()) {
					String token = st.nextToken();
					int index = -1;

					if ((index = token.indexOf(RCMClientUtilities.PKG_DELIM)) != -1) {
						pkgVector.addElement((token.substring(index
								+ RCMClientUtilities.DELIM_LENGTH)).trim());
					}

					if ((index = token.indexOf(RCMClientUtilities.PRJ_DELIM)) != -1) {
						prjVector.addElement((token.substring(index
								+ RCMClientUtilities.DELIM_LENGTH)).trim());
					}

				}
				if (!resultString.equals("")) {
					_goButton.setEnabled(true);
				} else {
					if (_showSourceEnv)
						CscModalDialog.showInfo("No audit data found for the source environment.", "Results");
				}
				_resetButton.setEnabled(true);

				// TT wmA SPR 6271 - sort lists
				Collections.sort(pkgVector);
				Collections.sort(prjVector);
				
				_packageList.addListElements(pkgVector);
				_projectsList.addListElements(prjVector);
			} else {

				CscModalDialog.showError(_httpComm.getMessage(), "Error Message");
				_goButton.setEnabled(false);
				_resetButton.setEnabled(false);

			}

		} catch (Exception ex) {
			CscModalDialog.showError(ex.getMessage(), "Error Message");
			_log.error("Error Message in Filterpage : " + ex.getMessage(), ex);
		}
	}

	/**
	 * Method initializeEnvironments
	 */

	public void initializeEnvironments() {
		try {
			StringBuffer results = new StringBuffer(1024);

			Vector<EnvironmentElement> authEnvList = _parent.getAuthorizedEnvironments();
			EnvironmentElement env = authEnvList
					.elementAt(0);

			// we only use response if !_showSourceEnv
			if ( !_showSourceEnv ) {
				_httpComm.addFormParameter("Process", Constants.GET_ENVIRONMENTS);
				_httpComm.addFormParameter("Source", _source);
				_httpComm.addFormParameter("Environment", env.getSchema()); // default
				_httpComm.addFormParameter(Actions.ACTION, Actions.PackageAction);
				int rc = _httpComm.postForm(results, false);
	
				if (rc != 200) {
					CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
				}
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

			// ------------------------------------------------------------------
			// Code to populate dropdowns on FilterPage(FilterPage.java)
			// ------------------------------------------------------------------

			Vector<EnvironmentElement> targetEnvList = new Vector<EnvironmentElement>();
			Vector<EnvironmentElement> sourceEnvList = new Vector<EnvironmentElement>();

			if (_showSourceEnv)
				AuditEnvList.getAuditEnvironments(sourceEnvList, _httpComm,
						_parent);

			for (int i = 0; i < authEnvList.size(); i++) {
				env = authEnvList.elementAt(i);
				// WMABASEIXI-3671 - don't filter out environments based on UPDATE permission.  Allow viewing.
//				boolean appView = _parent.getUser().isPermitted(
//						env.getSchema(), _parent.getCurrentCompanyCode(),
//						PolicyConstants.VIEW);
				if (_showSourceEnv) {
				//	if (appView) {
						targetEnvList.add(env);
						sourceEnvList.add(env);
				//	}
				} else {
					for (int j = 0; j < envVector.size(); j++) {
						String schema = env.getSchema();
						String schemaFromVector = envVector
								.elementAt(j);

						if (schema.equalsIgnoreCase(schemaFromVector)) {
	//						if (appView) {
								targetEnvList.add(env);
	//						}
						}
					}
				}
			}

			if (_showSourceEnv) {
				populateDropDowns(_sourceEnvironments, sourceEnvList);
				populateDropDowns(_targetEnvironments, targetEnvList);
			} else {
				populateDropDowns(_targetEnvironments, targetEnvList);
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private void populateDropDowns(JComboBox dropDown, Vector<EnvironmentElement> env) {
		dropDown.removeAllItems();
		dropDown.addItem("");
		for (int i = 0; i < env.size(); i++) {
			dropDown.addItem(env.elementAt(i));
		}
	}

	public void resetPage() {
		_targetEnvironments.setSelectedIndex(0);
		if(_sourceEnvironments!=null && _sourceEnvironments.getItemCount()>0)
			_sourceEnvironments.setSelectedIndex(0);	
		_resetButton.setEnabled(false);
	}

	// --------------------------------------------------------------------------------------------------
	// Implementation of ActionListener's abstract method
	// --------------------------------------------------------------------------------------------------

	/**
	 * Method actionPerformed
	 * 
	 * @param action
	 */

	public void actionPerformed(ActionEvent action) {
		if (action.getActionCommand().equals("Go")) {
			NVPair[] formparams = new NVPair[1];

			try {
				String pkgList = "", prjList = "";

				if (_packageList.getSelections() != null) {
					pkgList = RCMClientUtilities.getDelimitedString(
							_packageList.getSelections(), "\t");
				}

				if (_projectsList.getSelections() != null) {
					prjList = RCMClientUtilities.getDelimitedString(
							_projectsList.getSelections(), "\t");
				}

				if (_packageList.getSelections() == null
						&& _projectsList.getSelections() == null) {
					prjList = RCMClientUtilities.getDelimitedString(
							_projectsList.getFirstListValues(), "\t");
				}

				String packageName = _packageName.getText();

				if (packageName != null) {
					_httpComm.addFormParameter("Package", packageName);
				}
				formparams[0] = new NVPair("Package", packageName);
				_httpComm.addFormParameter("Packages", pkgList);
				_httpComm.addFormParameter("Projects", prjList);
				_httpComm.addFormParameter("pkgID", _packageName.getText());
				_httpComm.addFormParameter("Source", _source);

				if (_showSourceEnv) {
					EnvironmentElement _srcEnv = getSelectedSourceEnv();
					EnvironmentElement _targetEnv = getSelectedTargetEnv();

					_httpComm.addFormParameter("Environment", _srcEnv
							.getSchema());
					_httpComm.addFormParameter("targetEnv", _targetEnv
							.getSchema());
					addNewEnvironmentFrame("Promotion", _srcEnv, formparams);
				} else {
					EnvironmentElement _env = getSelectedTargetEnv();

					_httpComm.addFormParameter("Environment", _env.getSchema());
					addNewEnvironmentFrame("ApplyChanges", _env, formparams);
				}
			} catch (Exception ex) {
				_log.error(ex.getMessage(), ex);
			}
		} else if (action.getActionCommand().equals("Reset")) {
			if (_showSourceEnv) {
				_targetEnvironments.setSelectedIndex(0);
				_sourceEnvironments.setSelectedIndex(0);
			} else {
				_targetEnvironments.setSelectedIndex(0);
			}
			_resetButton.setEnabled(false);
			_goButton.setEnabled(false);
			resetFormData();
		}
	}

	// --------------------------------------------------------------------------------------------------
	// This method creates an instance of 'EnvironmentFrame' given tree stream
	// --------------------------------------------------------------------------------------------------

	/**
	 * Method addNewEnvironmentFrame
	 * 
	 * @param filterType
	 * @param env
	 * @param parms
	 */

	public void addNewEnvironmentFrame(String filterType,
			EnvironmentElement env, NVPair[] parms) {
		int rc;
		StringBuffer rawTree;
		EnvironmentFrame ef = null;
		String reserveEdit = "";
		String targetSchema = getSelectedTargetEnv().getSchema();
		String targetName = getSelectedTargetEnv().getName();

		try {
			rawTree = new StringBuffer(262144);
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.ApplyFilterAction);
			rc = _httpComm.postForm(rawTree, false);

			// WMA TT SPR# 320 - Display appropriate error message.
			String rawTreeStream = rawTree.toString();

			rawTreeStream = rawTreeStream.substring(rawTreeStream.indexOf("\n")
					+ "\n".length());
			if (rc != 500) {
				reserveEdit = rawTreeStream.substring(0, rawTreeStream
						.indexOf("\n"));
			}

			rawTreeStream = rawTreeStream.substring(rawTreeStream.indexOf("\n")
					+ "\n".length());

			if ((rc == 200) && (rawTreeStream.length() != 0)) {
				String packageId = getPackageIdFromStream(rawTree.toString());
				String packageName = getPackageNameFromStream(rawTree.toString());
				setActions(packageId,packageName, env.getSchema(), targetSchema);
				JDesktopPane desktop = _parent.getDesktopPane();

				ef = new EnvironmentFrame(env, filterType, _parent, desktop,
						parms);
				ef.setPackageName(packageName);
				ef.setPromotionTarget(targetSchema);
				if(filterType.equals(ef.APPLY_CHANGES)){
					ef.setTitle("Apply Changes" + " " + targetName);
				}else{
					ef.setTitle(filterType + " " + targetName);
				}
				desktop.add(ef, new Integer(2));

				StringBuffer treeStream = new StringBuffer();
				treeStream.append(rawTreeStream);

				ef.buildTree(treeStream, Constants.HTAB);
				ef.setVisible(true);
				ef.setSelected(true);

				if (reserveEdit.equalsIgnoreCase("error")
						|| reserveEdit.equalsIgnoreCase("warning")) {
					String reserveEditsMsg = "Updates made to Reserves Assumption table (TW47X) must also be made in \n Reserve Descriptor table (TW53X). One of these is not present in your package. \n";
					CscModalDialog.showWarning(reserveEditsMsg, "Warning");
				}

			} else if ((rc == 200) && (rawTreeStream.length() == 0)) {
				// WMA TT SPR# 320 - Display appropriate error message.
				String errMessage = "No matches found, Please try again...";
				CscModalDialog.showError(errMessage, "Information");
			} else if (rc == 500) {
				String rawTreeString = _httpComm.getMessage();
				rawTreeString = (rawTreeString == null) ? "SERVER ERROR"
						: rawTreeString;
				String error = (rawTreeString.indexOf("SQL0803N") != -1) ? "Attempt to insert duplicate records into WIP"
						: rawTreeString;

				// CCC V-D506 - Handle HTML response
				CscModalDialog.showError(error, "Action Error");
			} else {
				CscModalDialog.showError("Filter failed:\n"+ _httpComm.getMessage(),
										 "Action Error");
				// getApplyFilters().setEnabled(true);
			}
		} catch (Exception e) {
			CscModalDialog.showError(e.getMessage(), "Server Error");
			if (ef != null) {
				_parent.removeEnvironmentFrame(ef);
			}
			handleException(e);
		}
	}

	// --------------------------------------------------------------------------------------------------
	// This method gets Package Id generated in the RCManger from the tree
	// stream
	// --------------------------------------------------------------------------------------------------

	private String getPackageIdFromStream(String data) {

		String rawPackageName = data.substring(0, data.indexOf("\n"));
		String packageId = null;
		int index = rawPackageName.indexOf("-");

		if (index != -1) {
			packageId = rawPackageName.substring(0, index - 1);
		} else {
			packageId = rawPackageName;
		}
		return packageId;
	}
	
	private String getPackageNameFromStream(String data) {

		String rawPackageName = data.substring(0, data.indexOf("\n"));
		String packageName = "";
		int index = rawPackageName.indexOf("-");

		if (index != -1)
			packageName = rawPackageName.substring(index+1);
		
		return packageName;
	}

	// --------------------------------------------------------------------------------------------------
	// This method set's actions to the variables decared in
	// 'ProductWizardApplet.java'
	// --------------------------------------------------------------------------------------------------

	private void setActions(String packageId, String packageName, String srcSchema,
			String targetSchema) {

		if (!_showSourceEnv) {
			_parent.setAction(AppletConstants.BPC_PROMOTE_CHANGES,
					new ActionPromoteChanges("Apply Changes", _parent,
							packageId, packageName,srcSchema));
		} else if (_showSourceEnv) {
			_parent.setAction(AppletConstants.BPC_PROMOTION,
					new ActionPromotion("Promote", _parent, packageId,packageName,
							srcSchema, targetSchema));
		}
	}
}
