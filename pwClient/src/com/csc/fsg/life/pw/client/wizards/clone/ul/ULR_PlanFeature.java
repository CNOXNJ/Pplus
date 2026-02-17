/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.ul;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULR_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULR_PlanFeature extends JPanel implements ItemListener {

	private JCheckBox _premiumTerminationAge = null;

	private JCheckBox _flatExtraPremium = null;

	private JCheckBox _minimumCoverageUnit = null;

	private JCheckBox _femaleSpouseDeathBenefit = null;

	private JCheckBox _coverageTerminationBasis = null;

	private JCheckBox _specialClassPremium = null;

	private JCheckBox _jointTermRider = null;

	private JCheckBox _maximumCoverageUnit = null;

	private JCheckBox _guaranteedInterestRate = null;

	private JCheckBox _coverageTerminationAge = null;

	private JCheckBox _premiumTerminationBasis = null;

	private JCheckBox _ratingFactorPremium = null;

	private JCheckBox _averageJointTermRider = null;

	private JCheckBox _maleSpouseDeathBenefit = null;

	private JCheckBox _riderBenefitType = null;

	private JPanel _mainPanel = null;

	private HyperLinkLabel _riderLbl = null;

	private HyperLinkLabel _cvgTrmLbl = null;

	private HyperLinkLabel _cvgTrmAgeLbl = null;

	private HyperLinkLabel _preTrmBasisLbl = null;

	private HyperLinkLabel _preTrmAge = null;

	private HyperLinkLabel _spcClsPremiumLbl = null;

	private HyperLinkLabel _rtFactorPreLbl = null;

	private HyperLinkLabel _fltExtPreLbl = null;

	private HyperLinkLabel _coiRatesLbl = null;

	private HyperLinkLabel _coiLbl = null;

	private HyperLinkLabel _maxCvgUnitLbl = null;

	private HyperLinkLabel _minCvgUnitLbl = null;

	private HyperLinkLabel _maleSpouseLbl = null;

	private HyperLinkLabel _femaleSpouseLbl = null;

	private HyperLinkLabel _guaranteedInterestRateLbl = null;

	public static final String RIDER_BENEFIT_TABLE_DATA = "T006E";

//	private ArrayList<String> tables;

	private int count = 0;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	private static String helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T006E.htm";

	/**
	 * Constructor ULR_PlanFeature
	 */

	public ULR_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor ULR_PlanFeature
	 *
	 * @param applet
	 */

	public ULR_PlanFeature(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPremiumTerminationAge() {

		if (_premiumTerminationAge == null) {
			try {
				_premiumTerminationAge = new JCheckBox();
				_premiumTerminationAge.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _premiumTerminationAge;
	}

	private JCheckBox getFlatExtraPremium() {

		if (_flatExtraPremium == null) {
			try {
				_flatExtraPremium = new JCheckBox();
				_flatExtraPremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _flatExtraPremium;
	}

	private JCheckBox getMinimumCoverageUnit() {

		if (_minimumCoverageUnit == null) {
			try {
				_minimumCoverageUnit = new JCheckBox();
				_minimumCoverageUnit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _minimumCoverageUnit;
	}

	private JCheckBox getFemaleSpouseDeathBenefit() {

		if (_femaleSpouseDeathBenefit == null) {
			try {
				_femaleSpouseDeathBenefit = new JCheckBox();
				_femaleSpouseDeathBenefit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _femaleSpouseDeathBenefit;
	}

	private JCheckBox getCoverageTerminationBasis() {

		if (_coverageTerminationBasis == null) {
			try {
				_coverageTerminationBasis = new JCheckBox();
				_coverageTerminationBasis.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _coverageTerminationBasis;
	}

	private JCheckBox getSpecialClassPremium() {

		if (_specialClassPremium == null) {
			try {
				_specialClassPremium = new JCheckBox();
				_specialClassPremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _specialClassPremium;
	}

	private JCheckBox getJointTermRider() {

		if (_jointTermRider == null) {
			try {
				_jointTermRider = new JCheckBox();
				_jointTermRider.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _jointTermRider;
	}

	private JCheckBox getMaximumCoverageUnit() {

		if (_maximumCoverageUnit == null) {
			try {
				_maximumCoverageUnit = new JCheckBox();
				_maximumCoverageUnit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _maximumCoverageUnit;
	}

	private JCheckBox getGuaranteedInterestRate() {

		if (_guaranteedInterestRate == null) {
			try {
				_guaranteedInterestRate = new JCheckBox();
				_guaranteedInterestRate.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _guaranteedInterestRate;
	}

	private JCheckBox getCoverageTerminationAge() {

		if (_coverageTerminationAge == null) {
			try {
				_coverageTerminationAge = new JCheckBox();
				_coverageTerminationAge.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _coverageTerminationAge;
	}

	private JCheckBox getPremiumTerminationBasis() {

		if (_premiumTerminationBasis == null) {
			try {
				_premiumTerminationBasis = new JCheckBox();
				_premiumTerminationBasis.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _premiumTerminationBasis;
	}

	private JCheckBox getRatingFactorPremium() {

		if (_ratingFactorPremium == null) {
			try {
				_ratingFactorPremium = new JCheckBox();
				_ratingFactorPremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _ratingFactorPremium;
	}

	private JCheckBox getAverageJointTermRider() {

		if (_averageJointTermRider == null) {
			try {
				_averageJointTermRider = new JCheckBox();
				_averageJointTermRider.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _averageJointTermRider;
	}

	private JCheckBox getMaleSpouseDeathBenefit() {

		if (_maleSpouseDeathBenefit == null) {
			try {
				_maleSpouseDeathBenefit = new JCheckBox();
				_maleSpouseDeathBenefit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _maleSpouseDeathBenefit;
	}

	private JCheckBox getRiderBenefitType() {

		if (_riderBenefitType == null) {
			try {
				_riderBenefitType = new JCheckBox();
				_riderBenefitType.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _riderBenefitType;
	}

	private HyperLinkLabel getRiderLbl() {

		if (_riderLbl == null) {
			try {
				_riderLbl = new HyperLinkLabel("Rider/Benefit Type", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T006E.htm#RIDER_BENE_TYPE");
				_riderLbl.setName("ProcCompLbl1");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderLbl;
	}

	private HyperLinkLabel getCoverageTrmBasis() {

		if (_cvgTrmLbl == null) {
			try {
				_cvgTrmLbl = new HyperLinkLabel("Coverage Termination Basis",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T006E.htm#CVG_TERM_BASIS");
				_cvgTrmLbl.setName("CvgTermLbl1");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cvgTrmLbl;
	}

	private HyperLinkLabel getCoverageTerminationYrs() {

		if (_cvgTrmAgeLbl == null) {
			try {
				_cvgTrmAgeLbl = new HyperLinkLabel(
				        "Coverage Termination Age or Years", _applet,
				        helpPath+"#CVG_TERMINATION");
				_cvgTrmAgeLbl.setName("CvgTermAge");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cvgTrmAgeLbl;
	}

	private HyperLinkLabel getPremiumTerminationBasisLbl() {

		if (_preTrmBasisLbl == null) {
			try {
				_preTrmBasisLbl = new HyperLinkLabel(
				        "Premium Termination Basis", _applet,
				        helpPath+"#PREM_TERM_BASIS");
				_preTrmBasisLbl.setName("preTerminationBasis");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _preTrmBasisLbl;
	}

	private HyperLinkLabel getPremiumTerminationAgeLbl() {

		if (_preTrmAge == null) {
			try {
				_preTrmAge = new HyperLinkLabel(
				        "Premium Termination Age or Year", _applet,
				        helpPath+"#PREM_TERMINATION");
				_preTrmAge.setName("preTerminationAge");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _preTrmAge;
	}

	private HyperLinkLabel getSpecialClassPreLbl() {

		if (_spcClsPremiumLbl == null) {
			try {
				_spcClsPremiumLbl = new HyperLinkLabel(
				        "Special Class Premiums", _applet,
				        helpPath+"#SPCL_CLS_COMM_IND");
				_spcClsPremiumLbl.setName("spcClassPreLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _spcClsPremiumLbl;
	}

	private HyperLinkLabel getRatingFactorLbl() {

		if (_rtFactorPreLbl == null) {
			try {
				_rtFactorPreLbl = new HyperLinkLabel("Rating Factor Premiums",
				        _applet, helpPath+"#RTG_FACT_COMM_IND");
				_rtFactorPreLbl.setName("RatingFactorLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _rtFactorPreLbl;
	}

	private HyperLinkLabel getFlatPremiumLbl() {

		if (_fltExtPreLbl == null) {
			try {
				_fltExtPreLbl = new HyperLinkLabel("Flat Extra Premiums",
				        _applet, helpPath+"#FLAT_X_COMM_IND");
				_fltExtPreLbl.setName("FlatPremiumLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fltExtPreLbl;
	}

	private HyperLinkLabel getCoiRatesLbl() {

		if (_coiRatesLbl == null) {
			try {
				_coiRatesLbl = new HyperLinkLabel("Cost of Insurance Rates",
				        _applet, helpPath+"#COI_METHOD");
				_coiRatesLbl.setName("coiRatesLabel");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _coiRatesLbl;
	}

	private HyperLinkLabel getCoiLbl() {

		if (_coiLbl == null) {
			try {
				_coiLbl = new HyperLinkLabel("Cost of Insurance", _applet,
				        helpPath);
				_coiLbl.setName("coiLabel");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _coiLbl;
	}

	private HyperLinkLabel getMaxCvgUnitLbl() {

		if (_maxCvgUnitLbl == null) {
			try {
				_maxCvgUnitLbl = new HyperLinkLabel("Maximum Coverage Units",
				        _applet, helpPath+"#MAX_CVG_UNITS");
				_maxCvgUnitLbl.setName("MaxCvgUnitLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _maxCvgUnitLbl;
	}

	private HyperLinkLabel getMinCvgUnitLbl() {

		if (_minCvgUnitLbl == null) {
			try {
				_minCvgUnitLbl = new HyperLinkLabel("Minimum Coverage Units",
				        _applet, helpPath);
				_minCvgUnitLbl.setName("MinCvgUnitLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _minCvgUnitLbl;
	}

	private HyperLinkLabel getMaleSpouseLbl() {

		if (_maleSpouseLbl == null) {
			try {
				_maleSpouseLbl = new HyperLinkLabel("Male Spouse", _applet,
				        helpPath+"#M_SPOUSE_AGE_ADJ");
				_maleSpouseLbl.setName("maleSpouseLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _maleSpouseLbl;
	}

	private HyperLinkLabel getFemaleSpouseLbl() {

		if (_femaleSpouseLbl == null) {
			try {
				_femaleSpouseLbl = new HyperLinkLabel("Female Spouse", _applet,
				        helpPath+"#F_SPOUSE_AGE_ADJ");
				_femaleSpouseLbl.setName("femaleSpouseLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _femaleSpouseLbl;
	}

	private HyperLinkLabel getGuaranteedRateIndLbl() {

		if (_guaranteedInterestRateLbl == null) {
			try {
				_guaranteedInterestRateLbl = new HyperLinkLabel(
				        "Guaranteed Interest Rate Indicator", _applet,
				        helpPath+"#GUAR_INT_ADJ_IND");
				_guaranteedInterestRateLbl.setName("giRateLabel");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _guaranteedInterestRateLbl;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("riderChk", getRiderBenefitType());
		compMap.put("riderLink", getRiderLbl());
		compMap.put("cvgTrmChk", getCoverageTerminationBasis());
		compMap.put("cvgTrmBasis", getCoverageTrmBasis());
		compMap.put("cvgTrmYrs", getCoverageTerminationAge());
		compMap.put("cvgTrmAge", getCoverageTerminationYrs());
		compMap.put("prmTrmChk", getPremiumTerminationBasis());
		compMap.put("prmTrmBasis", getPremiumTerminationBasisLbl());
		compMap.put("prmTrmYrs", getPremiumTerminationAge());
		compMap.put("prmTrmAge", getPremiumTerminationAgeLbl());
		compMap.put("spcClsPremChk", getSpecialClassPremium());
		compMap.put("spcClassPre", getSpecialClassPreLbl());
		compMap.put("rateFctrPreChk", getRatingFactorPremium());
		compMap.put("rateFctrPre", getRatingFactorLbl());
		compMap.put("fltExtPreChk", getFlatExtraPremium());
		compMap.put("fltExtPre", getFlatPremiumLbl());
		compMap.put("coiRatesChk", getJointTermRider());
		compMap.put("coiRates", getCoiRatesLbl());
		compMap.put("coiChk", getAverageJointTermRider());
		compMap.put("coi", getCoiLbl());
		compMap.put("minCvgUnitChk", getMinimumCoverageUnit());
		compMap.put("minCvgUnits", getMinCvgUnitLbl());
		compMap.put("maxCvgUnitChk", getMaximumCoverageUnit());
		compMap.put("maxCvgUnits", getMaxCvgUnitLbl());
		compMap.put("maleSpouseChk", getMaleSpouseDeathBenefit());
		compMap.put("maleSpouse", getMaleSpouseLbl());
		compMap.put("femaleSpouseChk", getFemaleSpouseDeathBenefit());
		compMap.put("femaleSpouse", getFemaleSpouseLbl());
		compMap.put("giRateIndChk", getGuaranteedInterestRate());
		compMap.put("giRateInd", getGuaranteedRateIndLbl());

		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULR_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private void initialize() {

		try {
		//	tables = new ArrayList<String>();
			setName("ULR_PlanFeature");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		if (e.getStateChange() == ItemEvent.SELECTED) {
			count++;
		} else if (e.getStateChange() == ItemEvent.DESELECTED) {
			count--;
		}
	}

	/**
	 * Method getTableNames
	 *
	 * @return
	 */

	public String getTableNames() { // WMA TT SPR# 273

		if (count > 0) {
			return (RIDER_BENEFIT_TABLE_DATA + "-1-" + RIDER_BENEFIT_TABLE_DATA + "- -R-U");
		}
		return "";
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getAverageJointTermRider().setSelected(false);
		getCoverageTerminationAge().setSelected(false);
		getCoverageTerminationBasis().setSelected(false);
		getFemaleSpouseDeathBenefit().setSelected(false);
		getFlatExtraPremium().setSelected(false);
		getGuaranteedInterestRate().setSelected(false);
		getJointTermRider().setSelected(false);
		getMaleSpouseDeathBenefit().setSelected(false);
		getMaximumCoverageUnit().setSelected(false);
		getMinimumCoverageUnit().setSelected(false);
		getPremiumTerminationAge().setSelected(false);
		getPremiumTerminationBasis().setSelected(false);
		getRatingFactorPremium().setSelected(false);
		getRiderBenefitType().setSelected(false);
		getSpecialClassPremium().setSelected(false);
		count = 0;
	}

}
