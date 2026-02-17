package com.csc.fsg.life.pw.client.administration;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103, V-E190, V-E105, T0091, ENH961,T0120, WMABASEIXI-4576 */
// WMABASEIXI-4576 - rewrite to use JGoodies Forms

public class AVVerifyPanel extends JInternalFrame implements ItemListener,
        ActionListener {

	private JComboBox envCmb, compCmb, productsCmb;

	private static Log _log = PWClientLogManager.getLog();

	private ProductWizardApplet applet;

	private EnvironmentElement env;

	private NVPair company;

	private JButton finishBtn, cancelBtn;

	private Vector<Object> envs, companies, products;

	private NVPair[] allCompanyList, authCompanies, allProducts;

	public AVVerifyPanel() {
		super();
		initializeComponents();
	}

	public AVVerifyPanel(ProductWizardApplet applet) {

		super("AV Verify", false, true, false, true);
		this.applet = applet;
		initializeComponents();
	}

	private void initializeComponents() {
		envs = new Vector<Object>(applet.getAuthorizedEnvironments());
		envCmb = getComboBox(envs);
		EnvironmentElement prompt = new EnvironmentElement(0, "Environment",
		        "", "", "", "");
		envCmb.insertItemAt(prompt, 0);
		envCmb.setSelectedIndex(0);
		envCmb.addItemListener(this);

		if (company != null) {
			companies = new Vector<Object>();
			companies.add(company);
		}
		compCmb = getComboBox(companies);
		if (companies == null) {
			compCmb.insertItemAt("Company", 0);
		}
		compCmb.setEnabled(false);

		productsCmb = getComboBox(products);
		productsCmb.insertItemAt("Product Prefix", 0);
		productsCmb.setEnabled(false);

		finishBtn = new JButton("Go");
		finishBtn.setDefaultCapable(true);
		finishBtn.addActionListener(this);
		finishBtn.setEnabled(false);
		cancelBtn = new JButton(new IFrameCloseAction(this, "Cancel", null));

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("environment", envCmb);
		compMap.put("companyCode", compCmb);
		compMap.put("productPrefix", productsCmb);
		compMap.put("finishButton", finishBtn);
		compMap.put("cancelButton", cancelBtn);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("AVVerifyPanel.pls.txt"), compMap);

		getContentPane().add(panel);
		setFrameIcon(ImageLoader.getFrameIcon());

		Dimension parentSize = applet.getDesktopPane().getSize();
		Dimension size = getPreferredSize();
		setBounds((parentSize.width - size.width)/2,
				(parentSize.height - size.height)/2, size.width, size.height);

		setVisible(true);
		
		requestFocusInWindow();
	}

	private JComboBox getComboBox(Vector<Object> values) {
		JComboBox combo = null;
		if (values != null) {
			combo = new JComboBox(values);
		} else
			combo = new JComboBox();
		/*
		if (height == 0) {
			height = (int) combo.getPreferredSize().getHeight();
		}
		dim = new Dimension(200, height);
		combo.setMinimumSize(dim);
		combo.setPreferredSize(dim);
		combo.setMaximumSize(dim);
		*/
		return combo;
	}

	public void itemStateChanged(ItemEvent e) {

		Object source = e.getSource();
		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (source.equals(envCmb)) {
				resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);

				if (envCmb.getSelectedIndex() > 0) {
					compCmb.setEnabled(true);
					env = (EnvironmentElement) envCmb.getSelectedItem();
					allCompanyList = getCodes(applet, env.getSchema(), null);
					if (allCompanyList != null) {
						authCompanies = allCompanyList;
					//	authCompanies = applyCompLvlSecurity(env.getSchema(),
					//	        allCompanyList);
						for (NVPair authCompanie : authCompanies) {
							compCmb.addItem(authCompanie);
						}
						compCmb.addItemListener(this);
					}

				} else {
					env = null;
					compCmb.removeItemListener(this);
					compCmb.setEnabled(false);
				}
			} else if (source.equals(compCmb)) {
				productsCmb.setEnabled(true);
				resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				if (compCmb.getSelectedIndex() > 0) {
					env = (EnvironmentElement) envCmb.getSelectedItem();
					company = (NVPair) compCmb.getSelectedItem();

					allProducts = getCodes(applet, env.getSchema(), company
					        .getName());
					for (NVPair allProduct : allProducts) {
						productsCmb.addItem(allProduct);
					}
					productsCmb.addItemListener(this);

				} else {
					company = null;
					productsCmb.setEnabled(false);
					productsCmb.removeItemListener(this);

				}
			} else if (source.equals(productsCmb)) {
				if (productsCmb.getSelectedIndex() > 0) {
					finishBtn.setEnabled(true);
				} else {
					finishBtn.setEnabled(false);
				}

			}
		}
	}

	private void resetComboBox(int item) {

		switch (item) {

			case PlanClientDO.COMPANY_CODE_INDEX :
				compCmb.removeAllItems();
				compCmb.addItem("Company");
				break;
			case PlanClientDO.PRODUCT_CODE_INDEX :
				productsCmb.removeAllItems();
				productsCmb.addItem("Product Prefix");
				break;
		}
	}

	private URL getURLObject(String serverURL, String urlSuffix, NVPair[] parms)
	        throws MalformedURLException, UnsupportedEncodingException {

		StringBuffer sb = new StringBuffer().append(serverURL)
		        .append(urlSuffix);
		String completeURL = addFormParms(sb, parms);
		URL urlObject = new URL(completeURL);

		return urlObject;
	}

	private String addFormParms(StringBuffer sb, NVPair[] parms)
	        throws UnsupportedEncodingException {

		sb.append("?");

		if (parms != null) {
			for (int i = 0; i < parms.length; i++) {
				String name = parms[i].getName();
				String value = parms[i].getValue();

				sb.append(URLEncoder.encode(name, "UTF-8"));
				sb.append("=");
				sb.append(URLEncoder.encode(value, "UTF-8"));

				if (i != (parms.length - 1))
					sb.append("&");
			}

		}
		return sb.toString();
	}

	public void actionPerformed(ActionEvent ae) {
			String urlSuffix = HttpComm.urlSuffix;
			if (envCmb.getSelectedIndex() < 1 || compCmb.getSelectedIndex() < 1
			        || productsCmb.getSelectedIndex() < 1)
				return;

			EnvironmentElement ee = (EnvironmentElement) envCmb
			        .getSelectedItem();
			NVPair company = (NVPair) compCmb.getSelectedItem();
			NVPair product = (NVPair) productsCmb.getSelectedItem();
			// String product_prefix = (String)productsCmb.getSelectedItem();

			NVPair[] parms = new NVPair[5];
			parms[0] = new NVPair("SCHEMA", ee.getSchema());
			String companyCode = company._name;
			companyCode = companyCode.substring(0,companyCode.indexOf("-"));
			parms[1] = new NVPair("COMPANY", companyCode);
			parms[2] = new NVPair("PRODUCT_PREFIX", (product._name).substring(
			        0, 1));
			parms[3] = new NVPair(Actions.ACTION, Actions.AVVerifyAction);
			parms[4] = new NVPair(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true");
			try {
				applet.sendBrowserRequest(getURLObject(applet.getServerUrl(), urlSuffix, parms), "AVVerify");
			} catch (MalformedURLException e) {
				_log.error(e.getMessage());
			} catch (UnsupportedEncodingException e) {
				_log.error(e.getMessage());
			}
	}

	public static NVPair[] getCodes(ProductWizardApplet applet, String schema,
	        String company) {

		if (ClientConfig.getInstance().isCompDesigner() && schema!=null && company!=null){
			NVPair nvp[] = { new NVPair("C-Non Product Specific","C") };
			return nvp;
		}
		
		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;

		try {
			HttpComm _httpComm = applet.getHttpComm();
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO();
			planCriteria.setEnvironment(schema);
			//WMABASEIXI-4775 
			if (company!=null && company.indexOf("-")!=-1)
				company = company.substring(0,company.indexOf("-"));
						
			planCriteria.setCompanyCode(company);
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			/*
			_httpComm.addFormParameter("environment", schema);
			if (company != null)
				_httpComm.addFormParameter("company", company);
			*/
			_httpComm.addFormParameter(Actions.ACTION,
			        Actions.PlanFilterSpecAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				results = parseData(sb);
				// results = applyCompLvlSecurity(schema, results);
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Error getting companies");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError("Error getting companies", e.getMessage());
		}

		return results;
	}

//	private NVPair[] applyCompLvlSecurity(String envSchema, NVPair[] results) {
//
//		if ((results == null) || (results.length == 0)) {
//			return null;
//		}
//		User user = applet.getUser();
//		ArrayList<NVPair> al = new ArrayList<NVPair>();
//
//		for (NVPair result : results) {
//			// if (user.getAuthority(envSchema, results[i].getValue()) != 0) {
//			// al.add(results[i]);
//			// }
//			if (user.isPermitted(envSchema, result.getValue(),
//			        PolicyConstants.VIEW)) {
//				al.add(result);
//			}
//		}
//		if (al.size() == 0) {
//			return null;
//		}
//		NVPair nvp[] = new NVPair[al.size()];
//
//		for (int i = 0; i < al.size(); i++) {
//			nvp[i] = al.get(i);
//		}
//
//		return nvp;
//	}

	public static NVPair[] parseData(StringBuffer sb) throws IOException {
		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf('\t');

				String name = s.substring(start, end);

				start = ++end;
				String value = s.substring(start);

				al.add(new NVPair(name, value));
			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

}