package com.csc.fsg.life.webapp.avm.iconbar;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.iconbar.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * This class supports the rendering of the icon bar.
 */
public class AvmIconBarBackingBean extends IconBarBackingBean implements LifeInitBean {
	// utility for retrieving error messages
	private FacesErrorUtil errorUtil = null;

	public AvmIconBarBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.common");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 */
	public void init() throws BusinessException {
		// setIconState();
	}

	// /**
	// * Update the state of the icons based on the given context.
	// */
	// private void setIconState()
	// {
	// AvmUserContext context = (AvmUserContext)getUserContext();
	// PolicySummary policy = context.getPolicySummary();
	// ClientModel client = context.getClientModel();
	//		        
	// if ((policy == null) && (client == null)) {
	// portfolioComponent.setImage(buildDisabledImage(portfolioComponent));
	// portfolioComponent.setDisabled(true);
	// } else {
	// portfolioComponent.setDisabled(false);
	//            
	// if (policy != null) {
	// if (policy.getPremSuspenseInd().equals("Y")) {
	// suspenseComponent.setImage(buildBlinkImage(suspenseComponent));
	// suspenseComponent.setTitle(errorUtil.getMessage("suspense_pending"));
	// }
	// }
	// }
	// }

	/**
	 * Invalidate the current session and forward to login.
	 */
	public String logout() {
		FacesUtils.getSession().invalidate();

		return "INVALID_SESSION";
	}

}