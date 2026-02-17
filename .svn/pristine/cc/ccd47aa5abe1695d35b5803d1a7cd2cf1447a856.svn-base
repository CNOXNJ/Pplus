package com.csc.fsg.life.pw.client.administration;

import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;

/* Modifications: T0091, ENH961, CCCV-E526,T0120 */
// CCCV-E526 - rewritten to use PanelBuilderFactory and to check update authority.

public class CreateCompanyPanel extends JInternalFrame implements ActionListener {

	private HyperLinkLabel helpLink;
	private JTextField code, name, abbr;
	private JComboBox envCmb, citiz, owner;
	private int height, labelLength;
	private Dimension dim, dim1;
	private static Log _log = PWClientLogManager.getLog();
	private ProductWizardApplet applet;
	private JButton finishBtn, cancelBtn;
	private Vector envs;

	public CreateCompanyPanel(ProductWizardApplet applet) {

		super("Create Company", false, true, false, true);
		this.applet = applet;
		initializeComponents();
	}

	private void initializeComponents() {

		helpLink = new HyperLinkLabel("Create Company Help", applet,ClientConfig.getInstance().getHelpPathURL()+"CreateCompany.htm");

		envs = new Vector<EnvironmentElement>(applet.getUser().getEnvMap().get(User.UPDATE));
		envCmb = getComboBox(envs);
		EnvironmentElement prompt = new EnvironmentElement(0, "Environment",
		        "", "", "", "");
		envCmb.insertItemAt(prompt, 0);
		envCmb.setSelectedIndex(0);
		ActionListener al = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				boolean enable = false;
//				if ( envCmb.getSelectedIndex() > 0 ) {
//					EnvironmentElement ee = (EnvironmentElement) envCmb.getSelectedItem();
//					if ( applet.getUser().isPermitted(ee.getSchema(), null, PolicyConstants.UPDATE) ) {
//						enable = true;
//					} else {
//						CscModalDialog.showError("You do not have update authority for the selected environment.", "Create Company Error");
//					}
//				}
				finishBtn.setEnabled(true);
			}
		};
		envCmb.addActionListener(al);
		
		code = getTextField(3);
		name = getTextField(50);
		abbr = getTextField(20);
		
		Vector<String> dropDownValues = new Vector<String>();
		dropDownValues.add("N");
		dropDownValues.add("Y");

		citiz = getComboBox(dropDownValues);
		owner = getComboBox(dropDownValues);

		finishBtn = new JButton("Save & Apply");
		finishBtn.setDefaultCapable(true);
		finishBtn.addActionListener(this);
		finishBtn.setEnabled(false);
		cancelBtn = new JButton(new IFrameCloseAction(this, "Cancel", null));

		// use PanelBuilderFactory to construct panel
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("helpLink", helpLink);
		compMap.put("environment", envCmb);
		compMap.put("companyCode", code);
		compMap.put("companyName", name);
		compMap.put("companyNameAbbr", abbr);
	//	compMap.put("citizenshipInfoInd", citiz);
//		compMap.put("ownerResidentInfoInd", owner);
		compMap.put("finishButton", finishBtn);
		compMap.put("cancelButton", cancelBtn);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("CreateCompanyPanel.pls.txt"), compMap);

		getContentPane().add(panel);
		setFrameIcon(ImageLoader.getFrameIcon());

		Dimension parentSize = applet.getDesktopPane().getSize();
		Dimension size = getPreferredSize();
		setBounds((parentSize.width - size.width)/2,
				(parentSize.height - size.height)/2, size.width, size.height);

		setVisible(true);
		
		requestFocusInWindow();
	}
	
	private JTextField getTextField(int len) {
		JTextField tf = new JTextField();
		
		WizardCustomDocument doc = new WizardCustomDocument(
				WizardCustomDocument.ALPHANUMERIC_DATA, len);
		tf.setDocument(doc);
		return tf;
	}

	private JComboBox getComboBox(Vector values) {
		JComboBox combo = null;
		if (values != null) {
			combo = new JComboBox(values);
		} else
			combo = new JComboBox();
		return combo;
	}

	public void actionPerformed(ActionEvent ae) {
			
		if (envCmb.getSelectedIndex() > 0 && code.getText().trim().length()>0 && name.getText().trim().length()>0 
					&& abbr.getText().trim().length()>0){
	
			EnvironmentElement ee = (EnvironmentElement) envCmb.getSelectedItem();
			String environment = ee.getSchema();
			HttpComm httpComm = applet.getHttpComm();
			try {
				httpComm.addFormParameter("environment", environment);
				httpComm.addFormParameter("code", code.getText());
				httpComm.addFormParameter("name", name.getText());
				httpComm.addFormParameter("abbr", abbr.getText());
			//	httpComm.addFormParameter("citiz", (String)citiz.getSelectedItem());
			//	httpComm.addFormParameter("owner", (String)owner.getSelectedItem());
				
				StringBuffer results = new StringBuffer();
				httpComm.addFormParameter(Actions.ACTION, Actions.CreateCompanyAction);
				int rc = httpComm.postForm(results, false);

				if (rc == 200 && results.length() != 0) {
					CscDialog cscdialog = new CscDialog("Create Company", applet,   true);
					//cscdialog.setBounds(400,200,400,150);
					cscdialog.addInformation(results.toString());
					cscdialog.show();
					this.dispose();
				} else{
					CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
				}
			} catch (Exception ex) {
				_log.error(ex.getMessage(), ex);
			}
		}else{
			CscModalDialog.showError( "Input required for all fields", "Create Company");
		}
	}

	

}