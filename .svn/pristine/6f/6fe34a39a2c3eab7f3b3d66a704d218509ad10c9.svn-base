
package com.csc.fsg.life.pw.web.config;

import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.web.actions.rcm.beans.ExternalAuditBean;

/* Modifications: T0111, ENH946 */
// ENH946 - remove UL-specific fund handling

public class ProductObject {
	
	private String name = null;
	private String version = null;
	private String colorTheme = "WMA";
	// use constants for fund info defaults
	private String maxFund = Constants.MAX_FUND_NUMBER;
	private String maxFundDigits = Constants.MAX_FUND_DIGITS;
	private String defaultFund = Constants.DEFAULT_FUND;
	
	private InstallConfigBean installBean = null;
	private TableConstraintsBean tableConstraintsBean = null;
	private ExternalAuditBean extAuditBean = null;
	
	public AVMConfigBean getAvmBean() {
		return AppConfig.getAvmBean();
	}
	
	public String getColorTheme() {
		return colorTheme;
	}
	public void setColorTheme(String colorTheme) {
		this.colorTheme = colorTheme;
	}
	public String getDefaultFund() {
		return defaultFund;
	}
	public void setDefaultFund(String defaultFund) {
		this.defaultFund = defaultFund;
	}
	public InstallConfigBean getInstallBean() {
		return installBean;
	}
	public void setInstallBean(InstallConfigBean installBean) {
		this.installBean = installBean;
	}
	public String getMaxFund() {
		return maxFund;
	}
	public void setMaxFund(String maxFund) {
		this.maxFund = maxFund;
	}
	public String getMaxFundDigits() {
		return maxFundDigits;
	}
	public void setMaxFundDigits(String maxFundDigits) {
		this.maxFundDigits = maxFundDigits;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public TableConstraintsBean getTableConstraintsBean() {
		return tableConstraintsBean;
	}
	public void setTableConstraintsBean(
			TableConstraintsBean tableConstraintsBean) {
		this.tableConstraintsBean = tableConstraintsBean;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	
	public ExternalAuditBean getExtAuditBean() {
		return extAuditBean;
	}
	public void setExtAuditBean(ExternalAuditBean extAuditBean) {
		this.extAuditBean = extAuditBean;
	}
}
