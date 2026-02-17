/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.awt.event.ActionListener;
import java.util.ArrayList;

import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0091 */

/**
 * Class BrccTLCateg
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccTLCateg extends BrccTLCategGUI implements ICategoryInfo {

	ICntyPlanInfo icntyplaninfo;

	ArrayList<String> parentNameAl;

	ArrayList<String> parentFilterAl;

	/**
	 * Constructor BrccTLCateg
	 * 
	 * @param icntyplaninfo
	 */

	public BrccTLCateg(ICntyPlanInfo icntyplaninfo) {

		this.icntyplaninfo = icntyplaninfo;
		handleCheckBoxEvents();
	}

	private void handleCheckBoxEvents() {

		ActionListener checkboxListener = new ActionListener() {

			public void actionPerformed(java.awt.event.ActionEvent event) {

				if (event.getSource() == getDividendsCBox()) {
					if (dividendsCBox.isSelected()) {
						declaredCBox.setSelected(true);
						paidupaddCBox.setSelected(true);
						paiduptermCBox.setSelected(true);
						separateloanCBox.setSelected(true);
						terminalCBox.setSelected(true);
						declaredCBox.setEnabled(false);
						paidupaddCBox.setEnabled(false);
						paiduptermCBox.setEnabled(false);
						separateloanCBox.setEnabled(false);
						terminalCBox.setEnabled(false);

					} else {
						declaredCBox.setSelected(false);
						paidupaddCBox.setSelected(false);
						paiduptermCBox.setSelected(false);
						separateloanCBox.setSelected(false);
						terminalCBox.setSelected(false);
						declaredCBox.setEnabled(true);
						paidupaddCBox.setEnabled(true);
						paiduptermCBox.setEnabled(true);
						separateloanCBox.setEnabled(true);
						terminalCBox.setEnabled(true);
					}
				}
				if (cashvalueCBox.isSelected() || dividendsCBox.isSelected()
				        || declaredCBox.isSelected()
				        || paidupaddCBox.isSelected()
				        || paiduptermCBox.isSelected()
				        || separateloanCBox.isSelected()
				        || terminalCBox.isSelected()
				        || premiumsCBox.isSelected()) {
					icntyplaninfo.setNextToggleButton(true);
				} else {
					icntyplaninfo.setNextToggleButton(false);
				}
			}
		};

		getCashValueCBox().addActionListener(checkboxListener);
		getDividendsCBox().addActionListener(checkboxListener);
		getDeclaredCBox().addActionListener(checkboxListener);
		getPaidupaddCBox().addActionListener(checkboxListener);
		getPaiduptermCBox().addActionListener(checkboxListener);
		getSeparateloanCBox().addActionListener(checkboxListener);
		getTerminalCBox().addActionListener(checkboxListener);
		getPremiumsCBox().addActionListener(checkboxListener);
	}

	/**
	 * Method getSelectedCategory
	 * 
	 * @return
	 */

	public String getSelectedCategory() {
		return BrccConstants.TRAD;
	}

	/**
	 * Method getSelectedFilters
	 * 
	 * @return
	 */

	public Object[] getSelectedFilters() {

		ArrayList<String> filter = new ArrayList<String>();

		parentFilterAl = getParentCheckBoxNames();

		ArrayList<String> selectedFilters = new java.util.ArrayList<String>();

		if (cashvalueCBox.isSelected()) {
			selectedFilters.add(cashvalueCBox.getActionCommand());
		}

		if (dividendsCBox.isSelected()) {
			selectedFilters.add(dividendsCBox.getActionCommand());
		}

		if (declaredCBox.isSelected()) {
			selectedFilters.add(declaredCBox.getActionCommand());
		}

		if (paidupaddCBox.isSelected()) {
			selectedFilters.add(paidupaddCBox.getActionCommand());
		}

		if (paiduptermCBox.isSelected()) {
			selectedFilters.add(paiduptermCBox.getActionCommand());
		}

		if (separateloanCBox.isSelected()) {
			selectedFilters.add(separateloanCBox.getActionCommand());
		}

		if (terminalCBox.isSelected()) {
			selectedFilters.add(terminalCBox.getActionCommand());
		}

		if (premiumsCBox.isSelected()) {
			selectedFilters.add(premiumsCBox.getActionCommand());
		}

		for (int i = 0; i < parentFilterAl.size(); i++) {
			String parent = parentFilterAl.get(i);

			if (selectedFilters.contains(parent)) {
				filter.add(parent);
			}

		}

		for (int i = 0; i < selectedFilters.size(); i++) {
			for (int j = 0; j < filter.size(); j++) {
				if (selectedFilters.get(i)
				        .startsWith(filter.get(j))
				        && !selectedFilters.get(i)
				                .equalsIgnoreCase(filter.get(j))) {
					selectedFilters.remove(i);
					i = 0;
					break;
				}
			}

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

		if (cashvalueCBox.isSelected()) {
			al.add(cashvalueCBox.getName());
		}

		if (dividendsCBox.isSelected()) {
			al.add(dividendsCBox.getName());
		}

		if (declaredCBox.isSelected()) {
			al.add(declaredCBox.getName());
		}

		if (paidupaddCBox.isSelected()) {
			al.add(paidupaddCBox.getName());
		}

		if (paiduptermCBox.isSelected()) {
			al.add(paiduptermCBox.getName());
		}

		if (separateloanCBox.isSelected()) {
			al.add(separateloanCBox.getName());
		}

		if (terminalCBox.isSelected()) {
			al.add(terminalCBox.getName());
		}

		if (premiumsCBox.isSelected()) {
			al.add(premiumsCBox.getName());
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

	public NVPair[] getPlanInfo() {
		return icntyplaninfo.getPlanInfo();
	}

	/**
	 * Method getParentFilterNames
	 * 
	 * @return
	 */

	public ArrayList<String> getParentFilterNames() {

		parentFilterAl = new java.util.ArrayList<String>();

		parentFilterAl.add(BrccConstants.T_CSH_VAL);
		parentFilterAl.add(BrccConstants.T_DVNDS);
		parentFilterAl.add(BrccConstants.T_PRM);

		return parentFilterAl;

	}

	/**
	 * Method getParentCheckBoxNames
	 * 
	 * @return
	 */

	public ArrayList<String> getParentCheckBoxNames() {

		parentNameAl = new java.util.ArrayList<String>();

		parentNameAl.add(BrccConstants.CashValue);
		parentNameAl.add(BrccConstants.Dividends);
		parentNameAl.add(BrccConstants.Premiums);

		return parentNameAl;

	}

	/**
	 * Method getCheckboxSelected
	 * 
	 * @return
	 */

	public Object[] getCheckboxSelected() {

		parentNameAl = getParentCheckBoxNames();

		ArrayList<String> selectedAl = new java.util.ArrayList<String>();

		if (cashvalueCBox.isSelected()) {
			selectedAl.add(cashvalueCBox.getName());
		}

		// if (dividendsCBox.isSelected())
		// selectedAl.add(dividendsCBox.getName());

		if (declaredCBox.isSelected()) {
			selectedAl.add(declaredCBox.getName());
		}

		if (paidupaddCBox.isSelected()) {
			selectedAl.add(paidupaddCBox.getName());
		}

		if (paiduptermCBox.isSelected()) {
			selectedAl.add(paiduptermCBox.getName());
		}

		if (separateloanCBox.isSelected()) {
			selectedAl.add(separateloanCBox.getName());
		}

		if (terminalCBox.isSelected()) {
			selectedAl.add(terminalCBox.getName());
		}

		if (premiumsCBox.isSelected()) {
			selectedAl.add(premiumsCBox.getName());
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

		if (cashvalueCBox.isSelected()) {
			cbname.add(cashvalueCBox.getName());
			mnemonic.add(cashvalueCBox.getActionCommand());
		}

		if (declaredCBox.isSelected()) {
			cbname.add(declaredCBox.getName());
			mnemonic.add(declaredCBox.getActionCommand());
		}

		if (paidupaddCBox.isSelected()) {
			cbname.add(paidupaddCBox.getName());
			mnemonic.add(paidupaddCBox.getActionCommand());
		}

		if (paiduptermCBox.isSelected()) {
			cbname.add(paiduptermCBox.getName());
			mnemonic.add(paiduptermCBox.getActionCommand());
		}

		if (separateloanCBox.isSelected()) {
			cbname.add(separateloanCBox.getName());
			mnemonic.add(separateloanCBox.getActionCommand());
		}

		if (terminalCBox.isSelected()) {
			cbname.add(terminalCBox.getName());
			mnemonic.add(terminalCBox.getActionCommand());
		}

		if (premiumsCBox.isSelected()) {
			cbname.add(premiumsCBox.getName());
			mnemonic.add(premiumsCBox.getActionCommand());
		}

		mnemonic_cbname.add(mnemonic);
		mnemonic_cbname.add(cbname);

		return mnemonic_cbname;

	}

}
