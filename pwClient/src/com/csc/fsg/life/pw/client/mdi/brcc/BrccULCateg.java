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
 * Class BrccULCateg
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccULCateg extends BrccULCategGUI implements ICategoryInfo {

	ICntyPlanInfo icntyplaninfo;

	ArrayList<String> parentAl;

	ArrayList<String> parentFilterAl;

	/**
	 * Constructor BrccULCateg
	 * 
	 * @param icntyplaninfo
	 */

	public BrccULCateg(ICntyPlanInfo icntyplaninfo) {

		this.icntyplaninfo = icntyplaninfo;
		handleCheckBoxEvents();
	}

	private void handleCheckBoxEvents() {

		ActionListener checkboxListener = new ActionListener() {

			public void actionPerformed(java.awt.event.ActionEvent event) {

				if (event.getSource() == getProjectionCBox()) {
					if (projectionCBox.isSelected()) {
						projsalesCBox.setSelected(true);
						projadminCBox.setSelected(true);
						projsalesCBox.setEnabled(false);
						projadminCBox.setEnabled(false);
					} else {
						projsalesCBox.setSelected(false);
						projadminCBox.setSelected(false);
						projsalesCBox.setEnabled(true);
						projadminCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getULsurrenderCBox()) {
					if (ulsurrenderCBox.isSelected()) {
						ulsurrsalesCBox.setSelected(true);
						ulsurradminCBox.setSelected(true);
						ulsurrsalesCBox.setEnabled(false);
						ulsurradminCBox.setEnabled(false);
					} else {
						ulsurrsalesCBox.setSelected(false);
						ulsurradminCBox.setSelected(false);
						ulsurrsalesCBox.setEnabled(true);
						ulsurradminCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getTargetsCBox()) {
					if (targetsCBox.isSelected()) {
						commissionCBox.setSelected(true);
						minpaymentCBox.setSelected(true);
						paymentloadCBox.setSelected(true);
						surrenderCBox.setSelected(true);
						commissionCBox.setEnabled(false);
						minpaymentCBox.setEnabled(false);
						paymentloadCBox.setEnabled(false);
						surrenderCBox.setEnabled(false);
					} else {
						commissionCBox.setSelected(false);
						minpaymentCBox.setSelected(false);
						paymentloadCBox.setSelected(false);
						surrenderCBox.setSelected(false);
						commissionCBox.setEnabled(true);
						minpaymentCBox.setEnabled(true);
						paymentloadCBox.setEnabled(true);
						surrenderCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getLoadsCBox()) {
					if (loadsCBox.isSelected()) {
						riskCBox.setSelected(true);
						risksalesCBox.setSelected(true);
						riskadminCBox.setSelected(true);
						anniversaryCBox.setSelected(true);
						anniversarysalesCBox.setSelected(true);
						anniversaryadminCBox.setSelected(true);
						increaseCBox.setSelected(true);
						increasesalesCBox.setSelected(true);
						increaseadminCBox.setSelected(true);
						riskCBox.setEnabled(false);
						risksalesCBox.setEnabled(false);
						riskadminCBox.setEnabled(false);
						anniversaryCBox.setEnabled(false);
						anniversarysalesCBox.setEnabled(false);
						anniversaryadminCBox.setEnabled(false);
						increaseCBox.setEnabled(false);
						increasesalesCBox.setEnabled(false);
						increaseadminCBox.setEnabled(false);

					} else {
						riskCBox.setSelected(false);
						risksalesCBox.setSelected(false);
						riskadminCBox.setSelected(false);
						anniversaryCBox.setSelected(false);
						anniversarysalesCBox.setSelected(false);
						anniversaryadminCBox.setSelected(false);
						increaseCBox.setSelected(false);
						increasesalesCBox.setSelected(false);
						increaseadminCBox.setSelected(false);
						riskCBox.setEnabled(true);
						risksalesCBox.setEnabled(true);
						riskadminCBox.setEnabled(true);
						anniversaryCBox.setEnabled(true);
						anniversarysalesCBox.setEnabled(true);
						anniversaryadminCBox.setEnabled(true);
						increaseCBox.setEnabled(true);
						increasesalesCBox.setEnabled(true);
						increaseadminCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getRiskCBox()) {
					if (riskCBox.isSelected()) {
						risksalesCBox.setSelected(true);
						riskadminCBox.setSelected(true);
						risksalesCBox.setEnabled(false);
						riskadminCBox.setEnabled(false);
					} else {
						risksalesCBox.setSelected(false);
						riskadminCBox.setSelected(false);
						risksalesCBox.setEnabled(true);
						riskadminCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getAnniversaryCBox()) {
					if (anniversaryCBox.isSelected()) {
						anniversarysalesCBox.setSelected(true);
						anniversaryadminCBox.setSelected(true);
						anniversarysalesCBox.setEnabled(false);
						anniversaryadminCBox.setEnabled(false);
					} else {
						anniversarysalesCBox.setSelected(false);
						anniversaryadminCBox.setSelected(false);
						anniversarysalesCBox.setEnabled(true);
						anniversaryadminCBox.setEnabled(true);
					}
				}
				if (event.getSource() == getIncreaseCBox()) {
					if (increaseCBox.isSelected()) {
						increasesalesCBox.setSelected(true);
						increaseadminCBox.setSelected(true);
						increasesalesCBox.setEnabled(false);
						increaseadminCBox.setEnabled(false);
					} else {
						increasesalesCBox.setSelected(false);
						increaseadminCBox.setSelected(false);
						increasesalesCBox.setEnabled(true);
						increaseadminCBox.setEnabled(true);
					}
				}

				if (tabGuidelineCBox.isSelected()
				        || projectionCBox.isSelected()
				        || projsalesCBox.isSelected()
				        || projadminCBox.isSelected()
				        || mortalityCBox.isSelected()
				        || ulsurrenderCBox.isSelected()
				        || ulsurrsalesCBox.isSelected()
				        || ulsurradminCBox.isSelected()
				        || targetsCBox.isSelected()
				        || commissionCBox.isSelected()
				        || minpaymentCBox.isSelected()
				        || paymentloadCBox.isSelected()
				        || surrenderCBox.isSelected() || loadsCBox.isSelected()
				        || riskCBox.isSelected() || risksalesCBox.isSelected()
				        || riskadminCBox.isSelected()
				        || anniversaryCBox.isSelected()
				        || anniversarysalesCBox.isSelected()
				        || anniversaryadminCBox.isSelected()
				        || increaseCBox.isSelected()
				        || increasesalesCBox.isSelected()
				        || increaseadminCBox.isSelected()) {
					icntyplaninfo.setNextToggleButton(true);
				} else {
					icntyplaninfo.setNextToggleButton(false);
				}
			}
		};

		getTabGuidelineCBox().addActionListener(checkboxListener);
		getProjectionCBox().addActionListener(checkboxListener);
		getProjsalesCBox().addActionListener(checkboxListener);
		getProjadminCBox().addActionListener(checkboxListener);
		getULsurrenderCBox().addActionListener(checkboxListener);
		getULsurrsalesCBox().addActionListener(checkboxListener);
		getULsurradminCBox().addActionListener(checkboxListener);
		getMortalityCBox().addActionListener(checkboxListener);
		getTargetsCBox().addActionListener(checkboxListener);
		getCommissionCBox().addActionListener(checkboxListener);
		getMinpaymentCBox().addActionListener(checkboxListener);
		getPaymentloadCBox().addActionListener(checkboxListener);
		getSurrenderCBox().addActionListener(checkboxListener);
		getLoadsCBox().addActionListener(checkboxListener);
		getRiskCBox().addActionListener(checkboxListener);
		getRisksalesCBox().addActionListener(checkboxListener);
		getRiskadminCBox().addActionListener(checkboxListener);
		getAnniversaryCBox().addActionListener(checkboxListener);
		getAnniversarysalesCBox().addActionListener(checkboxListener);
		getAnniversaryadminCBox().addActionListener(checkboxListener);
		getIncreaseCBox().addActionListener(checkboxListener);
		getIncreasesalesCBox().addActionListener(checkboxListener);
		getIncreaseadminCBox().addActionListener(checkboxListener);
	}

	/**
	 * Method getSelectedCategory
	 * 
	 * @return
	 */

	public String getSelectedCategory() {
		return BrccConstants.UL;
	}

	/**
	 * Method getSelectedFilters
	 * 
	 * @return
	 */

	public Object[] getSelectedFilters() {

		ArrayList<String> filter = new ArrayList<String>();

		parentFilterAl = getParentFilterNames();

		ArrayList<String> selectedFilters = new java.util.ArrayList<String>();

		if (tabGuidelineCBox.isSelected()) {
			selectedFilters.add(tabGuidelineCBox.getActionCommand());
		}

		if (projectionCBox.isSelected()) {
			selectedFilters.add(projectionCBox.getActionCommand());
		}

		if (projsalesCBox.isSelected()) {
			selectedFilters.add(projsalesCBox.getActionCommand());
		}

		if (projadminCBox.isSelected()) {
			selectedFilters.add(projadminCBox.getActionCommand());
		}

		if (mortalityCBox.isSelected()) {
			selectedFilters.add(mortalityCBox.getActionCommand());
		}

		if (ulsurrenderCBox.isSelected()) {
			selectedFilters.add(ulsurrenderCBox.getActionCommand());
		}

		if (ulsurrsalesCBox.isSelected()) {
			selectedFilters.add(ulsurrsalesCBox.getActionCommand());
		}

		if (ulsurradminCBox.isSelected()) {
			selectedFilters.add(ulsurradminCBox.getActionCommand());
		}

		if (targetsCBox.isSelected()) {
			selectedFilters.add(targetsCBox.getActionCommand());
		}

		if (commissionCBox.isSelected()) {
			selectedFilters.add(commissionCBox.getActionCommand());
		}

		if (minpaymentCBox.isSelected()) {
			selectedFilters.add(minpaymentCBox.getActionCommand());
		}

		if (paymentloadCBox.isSelected()) {
			selectedFilters.add(paymentloadCBox.getActionCommand());
		}

		if (surrenderCBox.isSelected()) {
			selectedFilters.add(surrenderCBox.getActionCommand());
		}

		if (loadsCBox.isSelected()) {
			selectedFilters.add(loadsCBox.getActionCommand());
		}

		if (riskCBox.isSelected()) {
			selectedFilters.add(riskCBox.getActionCommand());
		}

		if (risksalesCBox.isSelected()) {
			selectedFilters.add(risksalesCBox.getActionCommand());
		}

		if (riskadminCBox.isSelected()) {
			selectedFilters.add(riskadminCBox.getActionCommand());
		}

		if (anniversaryCBox.isSelected()) {
			selectedFilters.add(anniversaryCBox.getActionCommand());
		}

		if (anniversarysalesCBox.isSelected()) {
			selectedFilters.add(anniversarysalesCBox.getActionCommand());
		}

		if (anniversaryadminCBox.isSelected()) {
			selectedFilters.add(anniversaryadminCBox.getActionCommand());
		}

		if (increaseCBox.isSelected()) {
			selectedFilters.add(increaseCBox.getActionCommand());
		}

		if (increasesalesCBox.isSelected()) {
			selectedFilters.add(increasesalesCBox.getActionCommand());
		}

		if (increaseadminCBox.isSelected()) {
			selectedFilters.add(increaseadminCBox.getActionCommand());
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
	 * Method getPlanInfo
	 * 
	 * @return
	 */

	public com.csc.fsg.life.pw.common.util.NVPair[] getPlanInfo() {
		return icntyplaninfo.getPlanInfo();
	}

	/**
	 * Method getSelectedFilterNames
	 * 
	 * @return
	 */

	public String[] getSelectedFilterNames() {

		String[] filter;
		ArrayList<String> al = new java.util.ArrayList<String>();

		if (tabGuidelineCBox.isSelected()) {
			al.add(tabGuidelineCBox.getName());
		}

		/*
		 * if (projectionCBox.isSelected()) al.add(projectionCBox.getName());
		 */

		if (projsalesCBox.isSelected()) {
			al.add(projsalesCBox.getName());
		}

		if (projadminCBox.isSelected()) {
			al.add(projadminCBox.getName());
		}

		if (mortalityCBox.isSelected()) {
			al.add(mortalityCBox.getName());
		}

		/*
		 * if (ulsurrenderCBox.isSelected()) al.add(ulsurrenderCBox.getName());
		 */

		if (ulsurrsalesCBox.isSelected()) {
			al.add(ulsurrsalesCBox.getName());
		}

		if (ulsurradminCBox.isSelected()) {
			al.add(ulsurradminCBox.getName());
		}

		/*
		 * if (targetsCBox.isSelected()) al.add(targetsCBox.getName());
		 */

		if (commissionCBox.isSelected()) {
			al.add(commissionCBox.getName());
		}

		if (minpaymentCBox.isSelected()) {
			al.add(minpaymentCBox.getName());
		}

		if (paymentloadCBox.isSelected()) {
			al.add(paymentloadCBox.getName());
		}

		if (surrenderCBox.isSelected()) {
			al.add(surrenderCBox.getName());
		}

		/*
		 * if (loadsCBox.isSelected()) al.add(loadsCBox.getName());
		 */

		/*
		 * if (riskCBox.isSelected()) al.add(riskCBox.getName());
		 */

		if (risksalesCBox.isSelected()) {
			al.add(risksalesCBox.getName());
		}

		if (riskadminCBox.isSelected()) {
			al.add(riskadminCBox.getName());
		}

		/*
		 * if (anniversaryCBox.isSelected()) al.add(anniversaryCBox.getName());
		 */

		if (anniversarysalesCBox.isSelected()) {
			al.add(anniversarysalesCBox.getName());
		}

		if (anniversaryadminCBox.isSelected()) {
			al.add(anniversaryadminCBox.getName());
		}

		/*
		 * if (increaseCBox.isSelected()) al.add(increaseCBox.getName());
		 */

		if (increasesalesCBox.isSelected()) {
			al.add(increasesalesCBox.getName());
		}

		if (increaseadminCBox.isSelected()) {
			al.add(increaseadminCBox.getName());
		}

		filter = new String[al.size()];
		for (int i = 0; i < al.size(); i++) {
			filter[i] = al.get(i);
		}
		return filter;
	}

	/**
	 * Method getParentFilterNames
	 * 
	 * @return
	 */

	public ArrayList<String> getParentFilterNames() {

		parentFilterAl = new java.util.ArrayList<String>();

		parentFilterAl.add(BrccConstants.U_TG_TAMRA);
		parentFilterAl.add(BrccConstants.U_PG_TAMRA);
		parentFilterAl.add(BrccConstants.U_MLTY);
		parentFilterAl.add(BrccConstants.U_SURRDS);
		parentFilterAl.add(BrccConstants.U_TGTS);
		parentFilterAl.add(BrccConstants.U_LOADS);
		parentFilterAl.add(BrccConstants.U_LOADS_RISK);
		parentFilterAl.add(BrccConstants.U_LOADS_ANNY);
		parentFilterAl.add(BrccConstants.U_LOADS_INCREASE);

		return parentFilterAl;

	}

	/**
	 * Method getParentCheckBoxNames
	 * 
	 * @return
	 */

	public ArrayList<String> getParentCheckBoxNames() {

		parentAl = new java.util.ArrayList<String>();

		parentAl.add(BrccConstants.Tabular_Guideline_TAMRA);
		parentAl.add(BrccConstants.Projection_Guideline_TAMRA_MPT);
		parentAl.add(BrccConstants.Mortality);
		parentAl.add(BrccConstants.Surrenders);
		parentAl.add(BrccConstants.Targets);
		parentAl.add(BrccConstants.Loads);
		parentAl.add(BrccConstants.Loads_RISK);
		parentAl.add(BrccConstants.Loads_ANNIVERSARY);
		parentAl.add(BrccConstants.Loads_INCREASE);

		return parentAl;

	}

	/**
	 * Method getCheckboxSelected
	 * 
	 * @return
	 */

	public Object[] getCheckboxSelected() {

		parentAl = getParentCheckBoxNames();

		ArrayList<String> selectedAl = new java.util.ArrayList<String>();

		if (tabGuidelineCBox.isSelected()) {
			selectedAl.add(tabGuidelineCBox.getName());
		}

		if (projectionCBox.isSelected()) {
			selectedAl.add(projectionCBox.getName());
			// projsalesCBox.setSelected(false);
			// projadminCBox.setSelected(false);
		}

		if (projsalesCBox.isSelected()) {
			selectedAl.add(projsalesCBox.getName());
		}

		if (projadminCBox.isSelected()) {
			selectedAl.add(projadminCBox.getName());
		}

		if (mortalityCBox.isSelected()) {
			selectedAl.add(mortalityCBox.getName());
		}

		/*
		 * if (ulsurrenderCBox.isSelected())
		 * selectedAl.add(ulsurrenderCBox.getName());
		 */

		if (ulsurrsalesCBox.isSelected()) {
			selectedAl.add(ulsurrsalesCBox.getName());
		}

		if (ulsurradminCBox.isSelected()) {
			selectedAl.add(ulsurradminCBox.getName());
		}

		/*
		 * if (targetsCBox.isSelected()) selectedAl.add(targetsCBox.getName());
		 */

		if (commissionCBox.isSelected()) {
			selectedAl.add(commissionCBox.getName());
		}

		if (minpaymentCBox.isSelected()) {
			selectedAl.add(minpaymentCBox.getName());
		}

		if (paymentloadCBox.isSelected()) {
			selectedAl.add(paymentloadCBox.getName());
		}

		if (surrenderCBox.isSelected()) {
			selectedAl.add(surrenderCBox.getName());
		}

		/*
		 * if (loadsCBox.isSelected()) selectedAl.add(loadsCBox.getName()); if
		 * (riskCBox.isSelected()) selectedAl.add(riskCBox.getName());
		 */

		if (risksalesCBox.isSelected()) {
			selectedAl.add(risksalesCBox.getName());
		}

		if (riskadminCBox.isSelected()) {
			selectedAl.add(riskadminCBox.getName());
		}

		/*
		 * if (anniversaryCBox.isSelected())
		 * selectedAl.add(anniversaryCBox.getName());
		 */

		if (anniversarysalesCBox.isSelected()) {
			selectedAl.add(anniversarysalesCBox.getName());
		}

		if (anniversaryadminCBox.isSelected()) {
			selectedAl.add(anniversaryadminCBox.getName());
		}

		/*
		 * if (increaseCBox.isSelected())
		 * selectedAl.add(increaseCBox.getName());
		 */

		if (increasesalesCBox.isSelected()) {
			selectedAl.add(increasesalesCBox.getName());
		}

		if (increaseadminCBox.isSelected()) {
			selectedAl.add(increaseadminCBox.getName());
		}

		/*
		 * for(int i=0;i<parentAl.size();i++) { String parent
		 * =(String)parentAl.get(i); if(selectedAl.contains(parent) ) {
		 * filter.add(parent); } } for( int i=0; i < selectedAl.size(); i++ ) {
		 * for(int j=0;j<filter.size();j++) {
		 * if(((String)selectedAl.get(i)).startsWith((String)filter.get(j)) &&
		 * !((String)selectedAl.get(i)).equalsIgnoreCase((String)filter.get(j))) {
		 * selectedAl.remove(i); i=0; break; } } }
		 */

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

		if (tabGuidelineCBox.isSelected()) {
			cbname.add(tabGuidelineCBox.getName());
			mnemonic.add(tabGuidelineCBox.getActionCommand());
		}

		if (projectionCBox.isSelected()) {
			cbname.add(projectionCBox.getName());
			mnemonic.add(projectionCBox.getActionCommand());
			// projsalesCBox.setSelected(false);
			// projadminCBox.setSelected(false);
		}

		if (projsalesCBox.isSelected()) {
			cbname.add(projsalesCBox.getName());
			mnemonic.add(projsalesCBox.getActionCommand());
		}

		if (projadminCBox.isSelected()) {
			cbname.add(projadminCBox.getName());
			mnemonic.add(projadminCBox.getActionCommand());
		}

		if (mortalityCBox.isSelected()) {
			cbname.add(mortalityCBox.getName());
			mnemonic.add(mortalityCBox.getActionCommand());
		}

		/*
		 * if (ulsurrenderCBox.isSelected()) {
		 * cbname.add(ulsurrenderCBox.getName());
		 * mnemonic.add(ulsurrenderCBox.getActionCommand()); }
		 */

		if (ulsurrsalesCBox.isSelected()) {
			cbname.add(ulsurrsalesCBox.getName());
			mnemonic.add(ulsurrsalesCBox.getActionCommand());
		}

		if (ulsurradminCBox.isSelected()) {
			cbname.add(ulsurradminCBox.getName());
			mnemonic.add(ulsurradminCBox.getActionCommand());
		}

		/*
		 * if (targetsCBox.isSelected()) { cbname.add(targetsCBox.getName());
		 * mnemonic.add(targetsCBox.getActionCommand()); }
		 */

		if (commissionCBox.isSelected()) {
			cbname.add(commissionCBox.getName());
			mnemonic.add(commissionCBox.getActionCommand());
		}

		if (minpaymentCBox.isSelected()) {
			cbname.add(minpaymentCBox.getName());
			mnemonic.add(minpaymentCBox.getActionCommand());
		}

		if (paymentloadCBox.isSelected()) {
			cbname.add(paymentloadCBox.getName());
			mnemonic.add(paymentloadCBox.getActionCommand());
		}

		if (surrenderCBox.isSelected()) {
			cbname.add(surrenderCBox.getName());
			mnemonic.add(surrenderCBox.getActionCommand());
		}

		/*
		 * if (loadsCBox.isSelected()) { cbname.add(loadsCBox.getName());
		 * mnemonic.add(loadsCBox.getActionCommand()); } if
		 * (riskCBox.isSelected()) { cbname.add(riskCBox.getName());
		 * mnemonic.add(riskCBox.getActionCommand()); }
		 */

		if (riskCBox.isSelected()) {
			cbname.add(riskCBox.getName());
			mnemonic.add(riskCBox.getActionCommand());
		}

		if (!riskCBox.isSelected()) {
			if (risksalesCBox.isSelected()) {
				cbname.add(risksalesCBox.getName());
				mnemonic.add(risksalesCBox.getActionCommand());
			}

			if (riskadminCBox.isSelected()) {
				cbname.add(riskadminCBox.getName());
				mnemonic.add(riskadminCBox.getActionCommand());
			}
		}

		/*
		 * if (anniversaryCBox.isSelected()) {
		 * cbname.add(anniversaryCBox.getName());
		 * mnemonic.add(anniversaryCBox.getActionCommand()); }
		 */

		if (anniversarysalesCBox.isSelected()) {
			cbname.add(anniversarysalesCBox.getName());
			mnemonic.add(anniversarysalesCBox.getActionCommand());
		}

		if (anniversaryadminCBox.isSelected()) {
			cbname.add(anniversaryadminCBox.getName());
			mnemonic.add(anniversaryadminCBox.getActionCommand());
		}

		/*
		 * if (increaseCBox.isSelected()) { cbname.add(increaseCBox.getName());
		 * mnemonic.add(increaseCBox.getActionCommand()); }
		 */

		if (increasesalesCBox.isSelected()) {
			cbname.add(increasesalesCBox.getName());
			mnemonic.add(increasesalesCBox.getActionCommand());
		}

		if (increaseadminCBox.isSelected()) {
			cbname.add(increaseadminCBox.getName());
			mnemonic.add(increaseadminCBox.getActionCommand());
		}

		/*
		 * ArrayList parentCBNames = getParentCheckBoxNames(); ArrayList
		 * temp=(ArrayList)cbname.clone(); for(int i=0;i<parentCBNames.size();i++) { *
		 * if(cbname.contains(parentCBNames.get(i).toString())) { * for(int
		 * j=0;j<cbname.size();j++) { String key=(String)cbname.get(j); *
		 * if(key.startsWith(parentCBNames.get(i).toString()) &&
		 * !key.equalsIgnoreCase(parentCBNames.get(i).toString())) { * //int
		 * pos=cbname.indexOf(key); cbname.remove(j); mnemonic.remove(j); j--; } } } }
		 */

		mnemonic_cbname.add(mnemonic);
		mnemonic_cbname.add(cbname);

		return mnemonic_cbname;

	}
}
