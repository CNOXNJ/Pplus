package com.csc.fsg.life.webapp.pplus.session;

import static com.csc.fsg.life.pplus.context.PPlusUserContext.MODE_CASE;
import static com.csc.fsg.life.pplus.context.PPlusUserContext.MODE_OFFICE;
import static com.csc.fsg.life.pplus.context.PPlusUserContext.MODE_POLICY;
import static com.csc.fsg.life.pplus.context.PPlusUserContext.MODE_PRODUCER;
import static com.csc.fsg.life.pplus.context.PPlusUserContext.MODE_TEMPLATE;

import java.io.*;

import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.policy.bo.*;
import com.csc.fsg.life.pplus.producer.bo.*;

/**
 * This class provides a mechanism to temporarily preserve any information
 * necessary to restore page display from Navigation History.
 * <p>
 * In this implementation, variables of reference types are used directly,
 * with no cloning, and thus should be considered shallow copies of 
 * the original.
 */
class NavigationContextImage
	implements Serializable
{
	private static final long serialVersionUID = 956036375974230878L;

	private int contextMode = -1;

	private Producer contextCurrentProducer = null;
	private PolicyCommission contextCurrentPolicyComm = null;
	private Agency contextCurrentAgency = null;
	private AgentTemplate contextCurrentAgentTemplate = null;

	private String contextTypeOfSearch = null;
	private String contextType = null;
	private String contextLicenseStateCode = null;
	private String contextTaxId = null;

	/**
	 * Constructor.
	 */
	NavigationContextImage(PPlusUserContext userContext)
	{
		contextMode = userContext.getMode();

		contextCurrentProducer = userContext.getCurrentProducer();
		contextCurrentPolicyComm = userContext.getCurrentPolicy();
		contextCurrentAgency = userContext.getCurrentAgency();
		contextCurrentAgentTemplate = userContext.getCurrentAgentTemplate();

		contextTypeOfSearch = userContext.getTypeOfSearch();
		contextType = userContext.getType();
		contextLicenseStateCode = userContext.getLicenseStateCode();
		contextTaxId = userContext.getTaxId();
	}

	/**
	 * Use values stored in this instance of Context Image to restore the given
	 * <em>userContext</em> to the state equivalent to that at the time this
	 * Context Image was captured.
	 * 
	 * @return The restored value of <em>mode</em>.
	 */
	int restoreContext(PPlusUserContext userContext)
	{
		userContext.setMode(contextMode);

		userContext.setCurrentProducer(contextCurrentProducer);
		userContext.setCurrentPolicy(contextCurrentPolicyComm);
		userContext.setCurrentAgency(contextCurrentAgency);
		userContext.setCurrentAgentTemplate(contextCurrentAgentTemplate);

		userContext.setTypeOfSearch(contextTypeOfSearch);
		userContext.setType(contextType);
		userContext.setLicenseStateCode(contextLicenseStateCode);
		userContext.setTaxId(contextTaxId);

		return contextMode;
	}

	/**
	 * @return A flag indicating whether the page associated with the user
	 *         context corresponding to this image should be displayed in
	 *         browser's top frame, i.e. with no quick tabs, and only minimal
	 *         information in the summary bar.
	 */
	boolean isRenderedInTopFrame()
	{
		return contextMode != MODE_POLICY 
		    && contextMode != MODE_CASE 
		    && contextMode != MODE_PRODUCER 
		    && contextMode != MODE_OFFICE 
		    && contextMode != MODE_TEMPLATE;
	}
}
