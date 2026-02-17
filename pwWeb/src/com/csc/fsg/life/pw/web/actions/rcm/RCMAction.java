package com.csc.fsg.life.pw.web.actions.rcm;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.stream.ListStream;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.SqlPW;

/* Modifications: T0091, ENH961, ENH959 */
// ENH961 - rewritten to start a task and set status in task.
// ENH961 - throw and catch InfoException

/** CCCV-D988 (3) - to add generation message.*/
public class RCMAction extends BaseAction {

    private static Log _log = PWServerLogManager.getLog(RCMAction.class
	        .getPackage().getName());
    private PWTask task = null;

	public RCMAction() {
		super();
	}
	/** CCCV-D988 (3) - to add generation message.*/
	int glvSubsetsValidated = 0;
	int prvSubsetsValidated = 0;

	public void process(IRequest reqObj, IResponse out) throws Exception {
		task = new PWTask(out);
		HttpSessionListener sessionListener = null;
		try {
			HashMap req = reqObj.getRequest();

			String pkgID = getRequestParam(req, "packageId");
			String pkgName = getRequestParam(req, "packageName");
			if (pkgID == null)
				throw new Exception("Package ID is null");

			String user = getRequestParam(req, "User");
			String sourceEnvId = getRequestParam(req, "Environment");
			String targetEnvId = getRequestParam(req, "TargetEnv");

			String ctrl_compValidation = getRequestParam(req, "forceCompValidation");
			String shift_glv = getRequestParam(req,"byPassGLV");
			String m_bypassMinPlanStrut = getRequestParam(req,"byPassMinPlanStructValidation");
			String u_bypassULCommGen = getRequestParam(req,"byPassULGuideLinesGen");
			String r_bypassResGen = getRequestParam(req,"byPassReservesGen");
			
			boolean forceCompValidation = ctrl_compValidation!=null && ctrl_compValidation.equals("YES");
			boolean byPassGLV =  shift_glv!=null && shift_glv.equals("YES");
			boolean byPassMpsv =  m_bypassMinPlanStrut!=null && m_bypassMinPlanStrut.equals("YES");
			boolean bypassULCommGen =  u_bypassULCommGen!=null && u_bypassULCommGen.equals("YES");
			boolean bypassResGen =  r_bypassResGen!=null && r_bypassResGen.equals("YES");
			boolean isPromotion = (targetEnvId != null);
			
			String operation = (isPromotion) ? "Promotion" : "Apply";
			String adjective = (isPromotion) ? "promoted" : "applied";
			String verb = (isPromotion) ? "Promote" : "Apply";
			
			_log.info(operation + " from user " + user + ", packageId=" + pkgID);
			
			String envCombination = null;
			if (isPromotion)
				envCombination = sourceEnvId + " - " + targetEnvId;
			else
				envCombination = sourceEnvId;

			String promotionEnvId = (isPromotion) ? targetEnvId : sourceEnvId;
			
			EnvironmentManager envMgr = EnvironmentManager.getInstance();
			
			Environment promotionEnvironment = envMgr.getEnvironment(promotionEnvId);
			RCMValidation validator = new RCMValidation(promotionEnvironment);

			WIPTableFilter filter = new WIPTableFilter();
			filter.setEnvironment(promotionEnvironment.getId());
			filter.setLocked(true);
			
			StringBuffer sb = new StringBuffer();
			
			if (!promotionEnvironment.isCompDesigner() && isPromotion && validator.duplicatePlanCheck(filter,sb)){
				task.failed("Promotion Environment already contains  "+sb.toString()+" Plan");
				return;
			}
			
			sb.setLength(0);
			
			task.setStatus(1, "Starting Validation");
			if (!promotionEnvironment.isCompDesigner() && !byPassGLV){
				/** CCCV-D988 (3) - to add generation message.*/
				_log.info(operation + ": starting Guideline Validation");
				glvSubsetsValidated = doGuidelineValidation(promotionEnvId, validator, sb, task);
				if ( sb.length() > 0 ) {
						task.failed("Guideline validation failed for your package\n" + sb.toString());
						return;
					}
				_log.info(operation + ": finished Guideline Validation");
			}else{
				_log.info("** Guideline Validation bypassed **");
			}
			
			sb.setLength(0);
			if (!promotionEnvironment.isCompDesigner() && !bypassResGen){
				_log.info(operation + ": starting Payout Reserves Validation");
				prvSubsetsValidated = doReservesValidation(promotionEnvId, validator, sb, task);
				if ( sb.length() > 0 ) {
				        task.failed("Payout Reserves validation failed for your package\n" + sb.toString());
				        return;
				    }
				_log.info(operation + ": finished Payout Reserves Validation");
			}else{
			    _log.info("** Payout Reserves Validation bypassed **");
			}

			sb.setLength(0);

			if (!promotionEnvironment.isCompDesigner() && !byPassMpsv){
			    _log.info(operation + ": starting Minimum Plan Structure Validation");
				boolean isMinPlanStrValid = validator
						.doMinPlanStrValidationForAllPlans(sb, filter, task);

				if (!isMinPlanStrValid) {
					task.failed(operation + " aborted: Minimum Plan Structure Validation failed for one or more plans"
									+ " of the package.\n"
									+ sb.toString());
					return;
				}
			    _log.info(operation + ": finished Minimum Plan Structure Validation");
			}else{
			    _log.info("** Minimum Plan Structure Validation bypassed **");
			}

			sessionListener = (HttpSessionListener) reqObj.getAttribute(
					envCombination, IRequest.SCOPE_SESSION);
			if (sessionListener == null)
				throw new InfoException(operation + " session not found");

			sessionListener.setApplyPromoteFlag(true);
		
			PromoterBean promotionHelper = new PromoterBean(envMgr.getEnvironment(sourceEnvId),
					envMgr.getEnvironment(targetEnvId), null);
			promotionHelper.setCurrentUser(user);
			promotionHelper.setUser(reqObj.getUser());
			promotionHelper.setPackageId(pkgID);
			promotionHelper.setPackageName(pkgName);

			task.setStatus(5, "Counting rows to " + verb);
			int noOfLockedRows = promotionHelper.getLockedRowsCount();
			if ((noOfLockedRows == -1) || (noOfLockedRows == 0)) {
				task.failed("No records exist to " + verb);
				sessionListener.setApplyPromoteFlag(false);
				return;
			}

			task.setStatus(10, "Starting to " + verb + " " + noOfLockedRows + " row(s)");
			StringBuffer errors = new StringBuffer();
			int status = promotionHelper.promote(errors,forceCompValidation,bypassResGen,
					bypassULCommGen,task, noOfLockedRows);
			boolean isError = errors.length()>0;
			if ((status & ApplyHelper.STATUS_APPLIED) > 0) {
				
				String msg = null;
				if (isError){
					msg = "The package was " + adjective + " with the following errors:\n"+ errors.toString();
				}else
				{
					msg = "The package was " + adjective + " successfully.";
//					if ((status & ApplyHelper.STATUS_RESERVERS_REGENERATED) > 0)
//						msg += " TW70X was regenerated.";
//					if ((status & ApplyHelper.STATUS_REGEN_RESERVERS_BYPASSED) > 0)
//						msg += " TW70X regeneration was bypassed.";
					if (byPassGLV)
					    msg += "\nGuideline Validation bypassed.";
					/** CCCV-D988 (3) - to add generation message.*/
					if ( glvSubsetsValidated > 0 )
						msg += "\nGuideline Validation done.";
					if (bypassResGen)
					    msg += "\nReserves Validation bypassed.";
					if ( prvSubsetsValidated > 0 )
						msg += "\nReserves Validation done.";
					if (forceCompValidation)
					    msg += "\nCompany Validation done.";
					if (byPassMpsv)
					    msg += "\nMinimum Plan Structure Validation bypassed.";
					if (bypassULCommGen)
					    msg += "\nUL GuideLines Generation bypassed.";
					
					// ENH959 - report statistics
					msg += "\n";
					RCMStatistics stats = promotionHelper.getStatistics();
					if ( stats.totalInserted > 0 )
						msg += "\nInserted " + stats.totalInserted + " row(s)";
					if ( stats.totalDeleted > 0 )
						msg += "\nDeleted " + stats.totalDeleted + " row(s)";
					if ( stats.totalUpdated > 0 )
						msg += "\nUpdated " + stats.totalUpdated + " row(s)";

					if (targetEnvId == null) {
						reqObj.setAttribute("pwUser", promotionHelper.getUser(),IRequest.SCOPE_SESSION);
						reqObj.removeAttribute(sourceEnvId,IRequest.SCOPE_SESSION);
					}
					
				}
					task.succeeded(msg);
			} else {
				if (errors.length() > 0) {
					task.failed(operation+" failed for the selected package:\n"
							+ errors.toString());
				} else {
					task.failed(operation+" failed for the selected package. Errors are written to the Error Log.");
				}
				if (targetEnvId != null) {
					UnLockRowsBean unlockRowsHelper = new UnLockRowsBean(envMgr.getEnvironment(targetEnvId), null, null);
					unlockRowsHelper.setCurrentUser(user);
					unlockRowsHelper.unLockRows();
				}
			}
			_log.info(operation + " from user " + user + " finished, packageId=" + pkgID);
		} catch (InfoException e) {
			_log.error(e.getMessage());
			task.failed(e.getMessage());
		} catch (Exception e) {
			_log.error("", e);
			task.failed(e);
		} finally {
			if (sessionListener != null)
				sessionListener.setApplyPromoteFlag(false);
		}
	}
	
	private int doGuidelineValidation(String envId, RCMValidation validator,
			StringBuffer results, PWTask task) throws Exception {
		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(envId);
		filter.setTableIds(SpecialHandling.getInstance().getGLVVector());
		filter.setLocked(true);
		String orderby = " ORDER BY DDLNAME, COMPANY_CODE, SUBSET_NAME";

		Connection localConn = null;
		Statement stmt = null;
		ResultSet rs = null;

		int ret = 0;
		try {
			localConn = DBConnMgr.getInstance().getConnection(envId, DBConnMgr.APPL);
			stmt = localConn.createStatement();

			HashMap<Integer, String> sqls = WIPRow.getSelectSQL(filter, orderby);
			String sql = sqls.get(Constants.COMMON_WIP);
			rs = SqlPW.query(SqlPW.SQL_WIP_ROWS, stmt, sql.trim());
			ret = validator.doGuideLineValidation(results, rs, task);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(localConn);
		}
		return ret;
	}
	
	private int doReservesValidation(String envId, RCMValidation validator,
			StringBuffer results, PWTask task) throws Exception {
		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(envId);
		filter.setTableIds(SpecialHandling.getInstance().getPRVVector());
		filter.setLocked(true);
		String orderby = " ORDER BY DDLNAME, COMPANY_CODE, SUBSET_NAME";

		Connection localConn = null;
		Statement stmt = null;
		ResultSet rs = null;

		int ret = 0;
		try {
			localConn = DBConnMgr.getInstance().getConnection(envId, DBConnMgr.APPL);
			stmt = localConn.createStatement();

			HashMap<Integer, String> sqls = WIPRow.getSelectSQL(filter, orderby);
			String sql = sqls.get(Constants.COMMON_WIP);
			rs = SqlPW.query(SqlPW.SQL_WIP_ROWS, stmt, sql.trim());
			ret = validator.doPayoutReservesValidation(results, rs, task);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(localConn);
		}
		return ret;
	}

}
