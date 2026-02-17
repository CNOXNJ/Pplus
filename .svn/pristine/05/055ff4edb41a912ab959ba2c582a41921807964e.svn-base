
package com.csc.fsg.life.pw.web.actions;

import java.sql.*;
import java.sql.Connection;
import java.util.HashMap;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/** Modifications:  CCCV-E768, WMABASEIXI-4771, WMABASEIXI-4941 */

public class CreateCompanyAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = getRequestParam(req, "environment");
		String companyCode = getRequestParam(req, "code");
		String companyName = getRequestParam(req, "name");
		String companyAbbr = getRequestParam(req, "abbr");
		//String citizenshipInd = getRequestParam(req, "citiz");
		//String ownerResidentInd = getRequestParam(req, "owner");
		
		String packageId = System.currentTimeMillis()+"";
		String userId = reqObj.getUser().getUserId();
						
		Connection mfConn = null;
		Connection applConn = null;
		PreparedStatement ps = null;
		try{
			
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
			String tableName = "T001X";
			String tableId = "001";
			if (environment.isCompDesigner()){
				tableName = "TOB1O";
				tableId = "OB1";
			}
		    mfConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
		   	
		    mfConn.setAutoCommit(false);
		    
		    TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
		    String sql = td.prepareInsertStmt(environment.getSchema());
		    
		    int i = 1;
		    ps = mfConn.prepareStatement(sql);
		    ps.setString(i++,companyCode);
		    if (environment.isCompDesigner())
		    	ps.setString(i++,"");	
		    ps.setString(i++,companyName);
		    ps.setString(i++,companyAbbr);
			
		//    ps.setString(i++,citizenshipInd);
		 //   ps.setString(i++,ownerResidentInd);
		    boolean b = ps.execute();
		    
		    String key = pad(companyCode,3)+pad(companyName,50)+pad(companyAbbr,20);//+pad(citizenshipInd,1)+pad(ownerResidentInd,1);
		    	    
		    String auditSql = "Insert into " + environment.getApplSchema()
			+ ".AUDIT VALUES('" + environment.getId()
			+ "', '"+tableName+"', '"+tableId+"', '" + companyCode + "', 'C', '', '"
			+ key + "', '" + key + "', 'INSERT','" + key + "','" + key + "', 'CREATE_"
			+ companyCode + "_PROJ', '" + userId + "', '" + userId
			+ "', '" + new java.sql.Timestamp(new java.util.Date().getTime()) + "', '" + packageId + "')";

		    applConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
		    
		    applConn.setAutoCommit(false);
		    Utils.closePreparedStatement(ps);
		    ps = applConn.prepareStatement(auditSql);
		    b = ps.execute();
		    
		    mfConn.commit();
		    applConn.commit();
		    
		    environment.getAssistent().synchronizeCompanies();
		    
		}catch (Exception e) {
			if ( mfConn != null )
				mfConn.rollback();
			if ( applConn != null )
				applConn.rollback();
			// WMABASEIXI-4941 - check for duplicate error
			if ( e.getMessage().contains("Duplicate") ) {
				throw new InfoException("The " + companyCode + " company already exists.");
			} else {
            throw WrapperException.wrap(e);
			}
            
        }finally{
        	Utils.closePreparedStatement(ps);
        	DBConnMgr.getInstance().releaseConnection(applConn);
            DBConnMgr.getInstance().releaseConnection(mfConn);
        }
		out.print(companyCode + " company has been created successfully. The Package ID is "+packageId+".");
	}
	
	private String pad(String s, int len) {
		String padding = "                                                                                                    ";
		return (s + padding).substring(0, len);
	}
}
