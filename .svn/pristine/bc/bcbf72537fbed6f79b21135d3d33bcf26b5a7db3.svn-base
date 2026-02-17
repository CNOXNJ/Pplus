/*
 * Created on Nov 5, 2004 To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.csc.fsg.life.pw.web.controller;

import java.io.Serializable;

import javax.servlet.http.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.actions.rcm.beans.UnLockRowsBean;
import com.csc.fsg.life.pw.web.environment.*;

/**
 * @author mgandham To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class HttpSessionListener implements HttpSessionBindingListener,
        Serializable {

	private static Log _log = PWServerLogManager
	        .getLog(HttpSessionListener.class.getPackage().getName());

	private String userId = null;

	private boolean applyPromoteFlag = false;

	private boolean unLockRequest = false;

	private String clientIP = null;

	public HttpSessionListener(String userId, String ip) {
		this.userId = userId;
		this.clientIP = ip;
	}

	/**
	 * Method valueBound
	 * 
	 * @param e
	 */

	public void valueBound(HttpSessionBindingEvent e) {

		String environments = e.getName();
		_log.debug("************BOUND*****************");
		_log
		        .debug("Session Started for " + environments + "....IP:"
		                + clientIP);
	}

	/**
	 * Method valueUnbound
	 * 
	 * @param e
	 */

	public void valueUnbound(HttpSessionBindingEvent e) {

		String environments = e.getName();
		if (_log.isDebugEnabled())
			_log
			        .debug("Session unbound." + environments + "....IP:"
			                + clientIP);

		if ((environments != null) && (environments.trim().length() != 0)) {

			if (applyPromoteFlag) {
				if (_log.isDebugEnabled())
					_log.debug("Apply/Promotion is still in progress for:"
					        + environments + ", not unlocking rows.");

			} else {
				if (unLockRequest) {
					// DO NOTHING
					// AFTER MANUALLY CLOSING THE APPLY/PROMOTE WINDOW THE ROWS
					// ARE UNLOCKED AND THE SESSION LISTENER IS UPDATED WITH A
					// FLAG.
					// FOR NEXT SESSION BOUND THE PREVIOUS LISTENER WILL BE
					// FORCED
					// OUT OF THE SESSION...IN THIS SCENARIO JUST DO NOTHING AS
					// ALREADY THE
					// ROWS ARE UNLOCKED.
				} else {
					if (_log.isDebugEnabled())
						_log
						        .debug("!! Unlocking the locked( if any ) rows for "
						                + environments + "....IP:" + clientIP);

					int index = environments.indexOf("-");
					String sourceEnvId = null;
					String targetEnvId = null;

					if (index != -1) {
						sourceEnvId = environments.substring(0, index - 1);
						targetEnvId = environments.substring(index + 2);
					} else {
						sourceEnvId = environments;
					}

					Environment sourceEnvironment = EnvironmentManager.getInstance().getEnvironment(sourceEnvId);
					Environment targetEnvironment = EnvironmentManager.getInstance().getEnvironment(targetEnvId);
					
					UnLockRowsBean unlockRowsHelper = new UnLockRowsBean(
							sourceEnvironment, targetEnvironment, null);
					unlockRowsHelper.setCurrentUser(userId);
					try {
						unlockRowsHelper.unLockRows();
					} catch (Exception ex) {
						_log.error("Error While unlocking the rows ", ex);
					}

				}
			}
		}
	}

	public void setApplyPromoteFlag(boolean flag) {
		applyPromoteFlag = flag;
	}

	public void setUnLockRequest(boolean b) {
		unLockRequest = b;
	}

	public boolean isApplyPromoteFlagSet() {
		return applyPromoteFlag;
	}

	public boolean isUnLockRequest() {
		return unLockRequest;
	}

}
