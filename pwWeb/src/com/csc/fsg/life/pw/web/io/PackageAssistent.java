package com.csc.fsg.life.pw.web.io;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.rcm.AuditEnvironmentsAction;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

import java.sql.*;

public class PackageAssistent {

	private PackageAssistent() {
	}


	public static String getPackageName(Connection connection , Environment env,
	        String packageId) {

		String packageName = null;

		StringBuffer sb = new StringBuffer();
		sb.append("SELECT PACKAGE_NAME FROM ");
		sb.append(env.getApplSchema()).append(".PACKAGE_NAME ");
		sb.append("WHERE ENVIRONMENT = ? AND PACKAGE_ID = ?");

		PreparedStatement selectPreparedStmt = null;
		ResultSet rs = null;

		try {
			selectPreparedStmt = connection.prepareStatement(sb.toString());

			String envId = env.getId();
			if (env.isExtAuditEnv())
				envId = envId.substring(AuditEnvironmentsAction.EXT_AUDIT_PREFIX.length());
			
			selectPreparedStmt.setString(1, envId);
			selectPreparedStmt.setString(2, packageId);

			rs = selectPreparedStmt.executeQuery();

			if (rs.next())
				packageName = rs.getString(1);

		} catch (Exception e) {
			return packageId;
			// IGNORE
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(selectPreparedStmt);
		}

		return packageName;
	}

}
