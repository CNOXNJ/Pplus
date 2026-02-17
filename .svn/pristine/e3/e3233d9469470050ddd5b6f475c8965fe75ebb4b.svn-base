
package com.csc.fsg.life.pw.web.config;

import java.util.*;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.web.actions.rcm.beans.ExternalAuditBean;

/* Modification: CONFIGENH, ENH946 */

public class ProductManager {
	
	private Map<String, ProductObject> products = new TreeMap<String, ProductObject>();		
	
    private static ProductManager productMgr = null;
            
    private ProductManager()   {
    	products.put("PPLUS", getPPLUSProductObject());
    }
    
    public static ProductManager getInstance() {
    	if (productMgr==null){
    		productMgr = new ProductManager();
     	}
        return productMgr;
    }

	private ProductObject getPPLUSProductObject() {
		ProductObject po= new ProductObject();
		po.setColorTheme("WMA");
		// ENH946 - use constants for fund info defaults
		po.setDefaultFund(Constants.DEFAULT_FUND);
		po.setMaxFund(Constants.MAX_FUND_NUMBER);
		po.setMaxFundDigits(Constants.MAX_FUND_DIGITS);
		po.setName("Performance Plus - Compensation Designer");
		po.setVersion("09.1.0");
		//po.setTableConstraintsBean(TableConstraintsBean.getInstance());
		po.setInstallBean(InstallConfigBean.getInstance());
		po.setExtAuditBean(ExternalAuditBean.getInstance());
		return po;
	}
    
	public Map<String, ProductObject> getProducts() {
		return products;
	}

	public void setProducts(Map<String, ProductObject> products) {
		this.products = products;
	}
	
	public ProductObject getProduct(String key){
		if (key!=null)
			return products.get(key.trim());
		return null;
	}	
}
