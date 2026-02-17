
package com.csc.fsg.life.pw.web.actions.rcm.service;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: T0103, T0091, T0113 */

public class RemoteService {

    private static Log _log = PWServerLogManager.getLog(RemoteService.class.getPackage().getName());

	//public static final String FUNC_COMPANY_VALIDATE = "COMPVAL";
	//public static final String FUNC_PLAN_VALIDATE = "PLANVAL";
	//public static final String FUNC_REBUILD_INDEX_SUBSET = "RBLDIDX";
	//public static final String FUNC_DELETE_PLAN = "DELPLAN";
	public static final String FUNC_REGEN_COMMUTATION = "REGNCOMM";
	public static final String FUNC_REGEN_RESERVERS = "REGNRSRV";
	
	private Environment environment = null;
	private String _packageId = null;
	private String _userId = null;
	
	public RemoteService(Environment environment, String packageId,String userId) {
		this.environment = environment;
		_packageId = packageId;
		_userId = userId;
	}

//	public boolean validatePlan(Connection mfcon, String planKey,
//	        StringBuffer errors) throws Exception{
//		boolean ret = false;
//
//	
//			String concatPlanKey = PlanKey.getUndelimPlanKey(planKey, environment.getId(),
//			        Constants.SPIPE);
//			ResponseParser rsp = call(mfcon,concatPlanKey, "",
//			        FUNC_PLAN_VALIDATE);
//			ret = rsp.isSuccessful();
//			if (!ret) {
//				if (rsp.getSqlCode() != 0) {
//					errors.append("ServiceManager call abnormally terminated. SQLCODE="
//					        + rsp.getSqlCode() + ".");
//				} else {
//					ArrayList<ValidationLogRow> valRows = getValidationLogRecords(mfcon);
//					if (valRows.size() > 0) {
//						Iterator<ValidationLogRow> it = valRows.iterator();
//						while (it.hasNext()) {
//							ValidationLogRow row = it.next();
//							errors.append(row.getValidationMessage() + "\n");
//						}
//					} else {
//						errors.append("ServiceManager call failed.");
//					}
//				}
//			}
//	
//		return ret;
//	}
//
//	public boolean validateCompany(Connection mfcon, String company,
//	        StringBuffer errors) throws Exception{
//		boolean ret = false;
//
//		
//
//		    ResponseParser rsp = call(mfcon,"", company, FUNC_COMPANY_VALIDATE);
//			ret = rsp.isSuccessful();
//			if (!ret) {
//				if (rsp.getSqlCode() != 0) {
//					errors.append("ServiceManager call abnormally terminated. SQLCODE="
//					        + rsp.getSqlCode() + ".");
//				} else {
//					ArrayList<ValidationLogRow> valRows = getValidationLogRecords(mfcon);
//					if (valRows.size() > 0) {
//						Iterator<ValidationLogRow> it = valRows.iterator();
//						while (it.hasNext()) {
//							ValidationLogRow row = it.next();
//							errors.append(row.getValidationMessage() + "\n");
//						}
//					} else {
//						errors.append("Service Manager call failed.");
//					}
//				}
//			}
//		
//		return ret;
//	}
//
//	public boolean deletePlan(Connection mfcon, String planKey,
//	        StringBuffer errors) throws Exception {
//		boolean ret = false;
//
//		
//			String concatPlanKey = PlanKey.getUndelimPlanKey(planKey, environment.getId(),
//			        Constants.SPIPE);
//			ResponseParser rsp = call(mfcon, concatPlanKey, "", FUNC_DELETE_PLAN);
//			ret = rsp.isSuccessful();
//			if (!ret) {
//				errors.append("ServiceManager call abnormally terminated. SQLCODE="
//				        + rsp.getSqlCode() + ".");
//			}
//	
//		return ret;
//	}

	public boolean regenerateReservers(Connection mfcon, String company,
	        StringBuffer errors) throws Exception{
		boolean ret = false;

	
		    ResponseParser rsp = call(mfcon,"", company, FUNC_REGEN_RESERVERS);
			ret = rsp.isSuccessful();
			if (!ret) {
				if (rsp.getSqlCode() != 0) {
					errors.append("ServiceManager call abnormally terminated. SQLCODE="
					        + rsp.getSqlCode() + ".");
				} else {
					errors.append("Reserve generation has failed." );
				}
			}
	
		return ret;
	}
	

//	public boolean regenerate_T000XA( Connection mfcon, String company,StringBuffer errors) throws Exception{
//		boolean ret = false;
//
//	    ResponseParser rsp = call(mfcon,"", "", FUNC_REBUILD_INDEX_SUBSET);
//		ret = rsp.isSuccessful();
//		if (!ret) {
//			if (rsp.getSqlCode() != 0) {
//				errors.append("ServiceManager call abnormally terminated. SQLCODE="
//				        + rsp.getSqlCode() + ".");
//			} else {
//				ArrayList<ValidationLogRow> valRows = getValidationLogRecords(mfcon);
//				if (valRows.size() > 0) {
//					Iterator<ValidationLogRow> it = valRows.iterator();
//					while (it.hasNext()) {
//						ValidationLogRow row = it.next();
//						errors.append(row.getValidationMessage() + "\n");
//					}
//				} else {
//					errors.append("ServiceManager call failed.");
//				}
//			}
//		}
//	
//		return ret;
//	}
	
	public boolean regenerateCommutation(Connection mfcon, String company,
	        StringBuffer errors) throws Exception{
		boolean ret = false;
	    ResponseParser rsp = call(mfcon,"", company, FUNC_REGEN_COMMUTATION);
		ret = rsp.isSuccessful();
		if (!ret) {
			if (rsp.getSqlCode() != 0) {
				errors.append("ServiceManager call abnormally terminated. SQLCODE="
				        + rsp.getSqlCode() + ".");
			} else {
				errors.append("Guideline generation has failed" );
			}
		}
		
		return ret;
	}
	
	private ResponseParser callSM(String planKey, String company,
			String func) throws CopyObjectException,ServiceManagerException,
			BusinessServiceException,Exception {
		
		UserContext uc = new UserContext();
		ApplicationEnvironmentBean appenv = CommonApplicationConfigBean.getInstance().getEnvironment(environment.getId());
		ApplicationEnvironmentBean.setEnvironment(appenv);
		uc.setApplicationEnvironmentBean(appenv);
		uc.setUserId(_userId);
		uc.setPasswordE("password");
			
		ServiceParam param = new ServiceParam();
		param.setUserContext(uc);

		PWEventCopyObject pwCopy = new PWEventCopyObject();
		pwCopy.setRequestPackageId(_packageId);
		pwCopy.setRequestEnvironment(environment.getId());
		pwCopy.setRequestPlanKey(HighValueHandler.convertAsteriskToHV(planKey, environment.getId()));
		pwCopy.setRequestCompany(company);
		pwCopy.setRequestFunction(func);

		List<Object> inputObjects = new ArrayList<Object>();
		inputObjects.add(pwCopy);

		ServiceManagerInput smi = new ServiceManagerInput(param, "W501", null);
		smi.setEventName("WMA-PW Event");
		smi.setInputObjects(inputObjects);
		
		if (_log.isInfoEnabled()) {
			_log.info("Calling ServiceManager- EventId W501 and SystemId WMA");
			_log.info("Requested Function: " + func);
			_log.info("Package ID: " + _packageId);
			_log.info("Schema: " + environment.getId());
			_log.info("Plan Key: " + HighValueHandler.convertAsteriskToHV(planKey, environment.getId()));
			_log.info("Company: " + company);
		}

		long stime = System.currentTimeMillis();
		ServiceManagerResult smr = uc.getApplicationEnvironment().getServiceManager().invoke(smi);
		List returnObj = smr.getReturnObjects();
		ResponseParser ret = new ResponseParser((PWEventCopyObject) returnObj.get(0));

		if (_log.isInfoEnabled())
			_log.info("Execution Status: " + ret.getResult());

		if (!ret.isSuccessful()) {
			_log.warn("Request Function " + func + " error(s):");
			_log.warn("SQLCODE: " + ret.getSqlCode());
			ArrayList errors = ret.getErrors();
			_log.warn("Total number of errors: " + ret.get_numErrors());
			for (int i = 0; i < errors.size(); i++) {
				_log.warn(errors.get(i));
			}
		}

		if (_log.isInfoEnabled())
			_log.info("Service Manager Call for " + func + " Done in "+(System.currentTimeMillis()-stime)+" ms");

		return ret;

	}

//	private ResponseParser callSP(Connection con, String planKey, String company,
//	        String func) throws Exception {
//	    
//		CallableStatement callStmt = null;
//		StringBuffer outParam = new StringBuffer(50);
//
//		//String _procName = AppConfig.getPWConfigBean().getStoredProcedureName();
//		String _procName = environment.getStoredProcedureName();
//		String _spSchema = environment.getSpSchema();
//		
//		try {
//			callStmt = con.prepareCall(" CALL " + _spSchema + "." + _procName
//			        + "(?,?,?,?,?) ");
//
//			callStmt.setString(1, _packageId);
//			callStmt.setString(2, HighValueHandler.convertAsteriskToHV(planKey,
//					environment.getId()));
//			callStmt.registerOutParameter(3, java.sql.Types.CHAR);
//			callStmt.setString(3, outParam.toString());
//			callStmt.setString(4, company);
//			callStmt.setString(5, func);
//
//			if (_log.isInfoEnabled()) {
//				_log.info("Executing Stored Procedure " + _procName);
//				_log.info("Requested Function: " + func);
//				_log.info("Package ID: " + _packageId);
//				_log.info("Plan Key: " + planKey);
//				_log.info("Company: " + company);
//			}
//
//			SqlPW.exec(SqlPW.SQL_RCM_SP_EXEC, callStmt);
//
//			String output = callStmt.getString(3);
//			ResponseParser ret = new ResponseParser(output);
//
//			if (_log.isInfoEnabled())
//				_log.info("Response from Stored Procedure " + output);
//			_log.info("Execution Status: " + ret.getResult());
//
//			if (!ret.isSuccessful()) {
//				_log.warn("Stored Procedure " + _procName + " error(s):");
//				_log.warn("SQLCODE: " + ret.getSqlCode());
//				ArrayList errors = ret.getErrors();
//				_log.warn("Number of Errors: " + errors.size());
//				for (int i = 0; i < errors.size(); i++) {
//					_log.warn(errors.get(i));
//				}
//			}
//
//			if (_log.isInfoEnabled())
//				_log.info("Stored Procedure " + _procName + " Done");
//
//			return ret;
//		} finally {
//			Utils.closeCallableStatement(callStmt);
//		}
//	}


//	private ArrayList<ValidationLogRow> getValidationLogRecords(Connection con) throws Exception {
//
//		ValidationLogRow tempRow = null;
//		String tempPkgId = null;
//		String tempMesg = null;
//		Connection planNameConn = null;
//		ArrayList<ValidationLogRow> valRecords = new ArrayList<ValidationLogRow>();
//		Statement stmt = null;
//		ResultSet rs = null;
//		//int maxRecords = environment.getProps().getMaxValidateErrors();
//
//		try {
//			planNameConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
//
//			stmt = con.createStatement();
//			rs = stmt.executeQuery("SELECT * FROM " + environment.getSchema()
//			        + ".TPWVL WHERE PACKAGE_ID LIKE '%" + _packageId + "%'");
//
//			int numRecords = 0;
//			while (rs.next()) {
//				tempRow = new ValidationLogRow();
//				tempPkgId = rs.getString(1);
//				tempMesg = formatValidationMessage(planNameConn, rs
//				        .getString(2), rs.getString(3), rs.getString(4));
//				tempRow.setPackageId(tempPkgId);
//				tempRow.setValidationMessage(tempMesg);
//				// logValidationRecords(tempPkgId, tempMesg);
//				valRecords.add(tempRow);
//				numRecords++;
//				if (numRecords >= 100)
//					break;
//			}
//			return valRecords;
//		} finally {
//			Utils.closeResultSet(rs);
//			Utils.closeStatement(stmt);
//			DBConnMgr.getInstance().releaseConnection(planNameConn);
//		}
//	}

//	private String formatValidationMessage(Connection planNameConn, String msg,
//	        String plankey, String idNSubset) {
//
//		msg = msg.trim();
//		if (!msg.startsWith("TABLE/SUBSET DOES NOT EXIST")) {
//			return msg + ":" + plankey + ":" + idNSubset;
//		}
//		if (idNSubset.trim().length() < 3) {
//			return msg + ":" + plankey + ":" + idNSubset;
//		}
//		String retMsg = null;
//
//		String planName = getPlanName(planNameConn, plankey);
//
//		retMsg = "THE " + planName + " PLAN CONTAINS POINTERS TO SUBSET "
//		        + idNSubset.substring(3).trim() + " BUT THE SUBSET "
//		        + idNSubset.substring(3).trim() + " DOES NOT EXIST IN "
//		        + idNSubset.substring(0, 3);
//
//		return retMsg;
//	}

//	private String getPlanName(Connection planConn, String plankey) {
//
//		String planName = null;
//
//		try {
//			// refactor plan key.
//			PlanTO plan = new PlanTO();
//			plan.setEnvironment(environment.getId());
//			plan.setCompanyCode(plankey.substring(0, 3));
//			plan.setProductPrefix(plankey.substring(3, 4));
//			plan.setProductSuffix(plankey.substring(4, 5));
//			plan.setPlanCode(plankey.substring(5, 11));
//			plan.setIssueState(plankey.substring(11, 14));
//			plan.setLineOfBusiness(plankey.substring(14, 17));
//			plan.setEffectiveDate(plankey.substring(17, 27));
//			plan.setPlanType(plankey.substring(27, 28));
//			/*
//			pnc = new PlanObject();
//
//			String company = (plankey.substring(0, 3));
//			String product_code = (plankey.substring(3, 5));
//			String plan_code = (plankey.substring(5, 11));
//			String issue_state = (plankey.substring(11, 14));
//			String lob = (plankey.substring(14, 17));
//			String effective_date = (plankey.substring(17, 27));
//			String plan_type = (plankey.substring(27, 28));
//
//			pnc.setEnvironment(environment.getId());
//			pnc.setCompany(company);
//			pnc.setProductCode(product_code);
//			pnc.setPlanCode(plan_code);
//			pnc.setIssueState(issue_state);
//			pnc.setLOB(lob);
//			pnc.setEffectiveDate(effective_date);
//			pnc.setPlanType(plan_type);
//			*/
//			planName = PlanNameAssistent.getPlanName(plan,planConn);
//			String delimitedKey = plan.getPlanKey(" ");
//			delimitedKey = HighValueHandler.convertHVToAsterisk(delimitedKey,
//					environment.getId());
//
//			if (planName == null) {
//				planName = "(" + delimitedKey + ")";
//			} else {
//				planName = planName + "(" + delimitedKey + ")";
//			}
//		} catch (Throwable e) {
//			e.printStackTrace();
//			planName = plankey;
//			planName = HighValueHandler.convertHVToAsterisk(planName, environment.getId());
//		}
//		return planName;
//	}

//	private String getPlanKeyWithDelims(String delim, String plankey) {
//
//		String company = (plankey.substring(0, 3));
//		String product_code = (plankey.substring(3, 5));
//		String plan_code = (plankey.substring(5, 11));
//		String issue_state = (plankey.substring(11, 14));
//		String lob = (plankey.substring(14, 17));
//		String effective_date = (plankey.substring(17, 27));
//		String plan_type = (plankey.substring(27, 28));
//
//		StringBuffer plan = new StringBuffer();
//
//		plan.append(company).append(delim);
//		plan.append(product_code).append(delim);
//		plan.append(plan_code).append(delim);
//		plan.append(issue_state).append(delim);
//		plan.append(lob).append(delim);
//		plan.append(effective_date).append(delim);
//		plan.append(plan_type);
//
//		return plan.toString();
//	}

		
	private ResponseParser call(Connection con, String planKey, String company,
	        String func) throws Exception{
	//	if ( environment.isStoredProcedureCall() )
	 //       return callSP(con,planKey,company,func);
	 //   else
	       return callSM(planKey,company,func);
	}
}
