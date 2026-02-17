/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.awt.event.ActionListener;
import java.util.ArrayList;

import com.csc.fsg.life.pw.common.util.BrccConstants;

/* Modifications: T0091 */

/**
 * Class BrccAnnCateg
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccAnnCateg extends BrccAnnCategGUI implements ICategoryInfo {

	ICntyPlanInfo icntyplaninfo;

	ArrayList<String> parentNameAl;

	/**
	 * Constructor BrccAnnCateg
	 * 
	 * @param icntyplaninfo
	 */

	public BrccAnnCateg(ICntyPlanInfo icntyplaninfo) {
		super();
		this.icntyplaninfo = icntyplaninfo;
		handleCheckBoxEvents();
	}

	private void handleCheckBoxEvents() {

		ActionListener checkboxListener = new ActionListener() {

			public void actionPerformed(java.awt.event.ActionEvent event) {

				if (annuitysurrCBox.isSelected()) {
					icntyplaninfo.setNextToggleButton(true);
				} else {
					icntyplaninfo.setNextToggleButton(false);
				}
			}
		};

		getAnnuitysurrCBox().addActionListener(checkboxListener);
	}

	/**
	 * Method getSelectedCategory
	 * 
	 * @return
	 */

	public String getSelectedCategory() {
		return BrccConstants.ANNUITY;
	}

	/**
	 * Method getSelectedFilters
	 * 
	 * @return
	 */

	public Object[] getSelectedFilters() {

		ArrayList<String> selectedFilters = new ArrayList<String>();

		if (annuitysurrCBox.isSelected()) {
			selectedFilters.add(annuitysurrCBox.getActionCommand());
		}

		return selectedFilters.toArray();
	}

	/**
	 * Method getSelectedFilterNames
	 * 
	 * @return
	 */

	public String[] getSelectedFilterNames() {

		String[] filter;
		ArrayList<String> al = new java.util.ArrayList<String>();

		if (annuitysurrCBox.isSelected()) {
			al.add(annuitysurrCBox.getName());
		}

		filter = new String[al.size()];
		for (int i = 0; i < al.size(); i++) {
			filter[i] = al.get(i);
		}
		return filter;
	}

	/**
	 * Method getPlanInfo
	 * 
	 * @return
	 */

	public com.csc.fsg.life.pw.common.util.NVPair[] getPlanInfo() {
		return icntyplaninfo.getPlanInfo();
	}

	/**
	 * Method getCheckboxSelected
	 * 
	 * @return
	 */

	public Object[] getCheckboxSelected() {

		ArrayList<String> selectedAl = new java.util.ArrayList<String>();

		if (annuitysurrCBox.isSelected()) {
			selectedAl.add(annuitysurrCBox.getName());
		}

		return selectedAl.toArray();
	}

	/**
	 * Method getMnemonicCBName
	 * 
	 * @return
	 */

	public ArrayList<ArrayList<String>> getMnemonicCBName() {

		ArrayList<ArrayList<String>> mnemonic_cbname = new ArrayList<ArrayList<String>>();
		ArrayList<String> mnemonic = new ArrayList<String>();
		ArrayList<String> cbname = new ArrayList<String>();

		if (annuitysurrCBox.isSelected()) {
			cbname.add(annuitysurrCBox.getName());
			mnemonic.add(annuitysurrCBox.getActionCommand());
		}

		mnemonic_cbname.add(mnemonic);
		mnemonic_cbname.add(cbname);

		return mnemonic_cbname;

	}

	/**
	 * Method getParentCheckBoxNames
	 * 
	 * @return
	 */

	public ArrayList<String> getParentCheckBoxNames() {

		parentNameAl = new java.util.ArrayList<String>();

		parentNameAl.add(BrccConstants.ANNUITY);

		return parentNameAl;

	}
}
