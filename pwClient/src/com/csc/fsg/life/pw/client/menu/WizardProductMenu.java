/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.menu;

import javax.swing.*;

import java.util.*;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0091, CCCV-E501, ENH992 */
// CCCV-E501 - v1mode changes

/**
 * Class WizardProductMenu
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WizardProductMenu {

	private JMenu _menuCompanyRules = new JMenu("Company Rules");

	private JMenu _menuAddBillingDates = new JMenu("Add Billing Dates");

	private JMenu _menuPlanRules = new JMenu("Plan Rules");

	private JMenu _menuPlanAccRules = new JMenu("Accumulation Plans");

	private JMenu _menuPlanPayRules = new JMenu("Payout Plans");

	private JMenu _menuRiderBenefitRules = new JMenu("Rider/Benefit Rules");

	/**
	 * Constructor WizardProductMenu
	 * 
	 * @param applet
	 * @param actions
	 */

	public WizardProductMenu(ProductWizardApplet applet, ArrayList<Action> actions) {

		applet._menuWizards.add(_menuCompanyRules);

		_menuCompanyRules
		        .add(applet.getAction(AppletConstants.BPC_ADD_NEW_LOB));
		_menuCompanyRules.add(applet
		        .getAction(AppletConstants.BPC_ADD_NEW_FUND));
		_menuCompanyRules.add(_menuAddBillingDates);
		_menuAddBillingDates.add(applet
		        .getAction(AppletConstants.BPC_BILLDATE_DIRECT));
		_menuAddBillingDates.add(applet
		        .getAction(AppletConstants.BPC_BILLDATE_PAC));
		// ENH992
		_menuCompanyRules.add(applet.getAction(AppletConstants.BPC_UNREG_SUBSETS_WIZ));

		applet._menuWizards.add(_menuPlanRules);
		_menuPlanRules.add(_menuPlanAccRules);
		
		if (!ClientConfig.getInstance().isV1mode())
			_menuPlanRules.add(_menuPlanPayRules);
		// _menuPlanRules.add(applet.getAction(AppletConstants.BPC_EFF_DATES_WIZ));

		_menuPlanAccRules.add(applet.getAction(AppletConstants.BPC_CLONE_PLAN));
		_menuPlanPayRules.add(applet
		        .getAction(AppletConstants.BPC_CLONE_PAYOUT_PLAN));
		if (applet.getInstallConfig() != null) {
			if (applet.getInstallConfig().getAnnuity()
			        || applet.getInstallConfig().getUl()) {
				_menuPlanAccRules.add(applet
				        .getAction(AppletConstants.BPC_UPDATE_INT_RATES));
			}
		}
		if (applet.getInstallConfig().getAnnuity()) {
			_menuPlanAccRules.add(applet
			        .getAction(AppletConstants.BPC_UPDATE_RESERVE_INT_RATES));
		}
		if (applet.getInstallConfig().getUl()) {
			_menuPlanAccRules.add(applet
			        .getAction(AppletConstants.BPC_UPDATE_ANNUAL_STMT_RATES));
		}

		_menuPlanAccRules.add(applet
		        .getAction(AppletConstants.BPC_AVAIL_FUNDS_WIZ));
		_menuPlanPayRules.add(applet
		        .getAction(AppletConstants.BPC_AVAIL_FUNDS_PAYOUT_WIZ));
		
		if (!ClientConfig.getInstance().isV1mode()) {
			_menuPlanAccRules.add(applet
		        .getAction(AppletConstants.BPC_ALLOC_MODEL_WIZ));
		}
		
		_menuPlanPayRules.add(applet
		        .getAction(AppletConstants.BPC_ALLOC_MODEL_PAYOUT_WIZ));

		applet._menuWizards.add(_menuRiderBenefitRules);
		_menuRiderBenefitRules.add(applet
		        .getAction(AppletConstants.BPC_CLONE_RIDER));
	}
}
