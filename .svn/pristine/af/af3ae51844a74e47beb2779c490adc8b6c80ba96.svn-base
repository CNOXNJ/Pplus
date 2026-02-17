
package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.Connection;
import java.sql.Statement;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: ENH874, T0113 */

// ENH874 - new class to support audit purge
public class AuditPurgeBean {
	private static Log _log = PWServerLogManager.getLog(AuditPurgeBean.class
	        .getPackage().getName());

	private WIPTableFilter wipFilter = null;

	public AuditPurgeBean(WIPTableFilter filter) {
		wipFilter = filter;
	}

	public int purge() throws Exception {
		WIPRows rows = null;

		AuditTableFilter filter = (AuditTableFilter) wipFilter;
		Connection conn = null;
		Statement stmt = null;
		int numRows = 0;

		String envId = filter.getEnvironment();
		try {
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		//	if (environment.isRemoteAudit())
			//	conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.BUSINESS_RULES);
			//else
				conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			
			stmt = conn.createStatement();
			String sql = AuditRow.buildDeleteSQL(environment, filter);
			_log.info("Purging from audit: sql=<" + sql + ">");
			numRows = stmt.executeUpdate(sql);
			_log.info("Purging from audit finished: " + numRows + " rows");
		} catch (Exception ex) {
			throw ex;
		} finally {
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		return numRows;
	}
}
