package com.csc.fsg.life.pw.client;

import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: CCCV-E501, ENH946 */
// CCCV-E501 - replace disablePayout with v1mode
// ENH946 - remove UL-specific fund handling

/**
 * ClientConfig: A singleton to hold run-time configurables. Members are set by
 * ProductWizardApplet based on run-time parameters.
 */
public class ClientConfig {
	private static ClientConfig _config = null;

	private String _productSystem = Constants.SYSTEM_WMA;
	private String colorTheme = null;
	private String maxFundNumber = null;
	private String  maxFundDigits= null;
	private String  defaultFund = null;
	private String  productName = null;
	private String  productVersion = null;
	private boolean v1mode = false;
	
	private ClientConfig() {
	}

	public static synchronized ClientConfig getInstance() {
		if (_config == null)
			_config = new ClientConfig();
		return _config;
	}
	
	public String getHelpPathURL() {
	    return "help/"+getProductSystem()+"/";
	}
	
	public  String getRCMHelpFileURL() {
	    return getHelpPathURL()+"rcmhelp.htm";
	}
	
	public  String getChangesOnlyHelpFileURL() {
	    return getHelpPathURL()+"changesOnlyHelp.htm";
	}
	
	public  String getWizardsHelpFileURL() {
	    return getHelpPathURL()+"wizardIndex.html";
	}
	
	public  String getHelpIndexFileURL() {
	    return getHelpPathURL()+"helpIndex.html";
	}
			
	public  String getBusinessRulesHelpPathURL() {
	    return getHelpPathURL()+"businessrules/";
	}
	
	public  String getWizardsHelpPathURL() {
	    return getHelpPathURL()+"wizards/";
	}
	
	public void setProductSystem(String system) {
		_productSystem = system;
	}
	
	public void setColorTheme(String colorTheme) {
		this.colorTheme = colorTheme;
	}
	
	public void setDefaultFund(String defaultFund) {
		this.defaultFund = defaultFund;
	}
	
	public void setMaxFundDigits(String maxFundDigits) {
		this.maxFundDigits = maxFundDigits;
	}
	
	public void setMaxFundNumber(String maxFundNumber) {
		this.maxFundNumber = maxFundNumber;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public void setProductVersion(String productVersion) {
		this.productVersion = productVersion;
	}
	
	public String getProductSystem() {
		return _productSystem;
	}
	
	public int getMaxFundDigits() {
		return Integer.parseInt(maxFundDigits);
	}
	public int getMaxFundNumber() {
		return Integer.parseInt(maxFundNumber);
	}

	public int getDefaultFund() {
		return Integer.parseInt(defaultFund);
	}
	
	public String getProductName() {
		return productName;
	}

	public String getProductVersion() {
		return productVersion;
	}
	
	public String getColorTheme() {
		return colorTheme;
	}
	

	public boolean isV1mode() {
		return v1mode;
	}

	public void setV1mode(boolean v1mode) {
		this.v1mode = v1mode;
	}
	
	public boolean isCompDesigner(){
		return _productSystem.equals(Constants.SYSTEM_PPLUS);
	}
	
}
