/**
 * Created on Nov 7, 2002
 *
 * To change this generated comment edit the template variable "filecomment":
 * Window>Preferences>Java>Templates.
 * To enable and disable the creation of file comments go to
 * Window>Preferences>Java>Code Generation.
 */
package com.csc.fsg.life.xg.servlet.translation;

import java.sql.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.ConnUtils;
import com.csc.fsg.life.xg.tablemodels.translation.*;

/**
 *
 * Start Here
 * 
 * @author mchintal
 */
public class DataSaveHelper extends TableHelper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private TranslationTableModel tableModel = null;
	
	public DataSaveHelper(TranslationTableModel tableModel, String envKey) {
		super(envKey);
		this.tableModel = tableModel;

	}
	public String save() throws SQLException {

		Connection conn = null;
		Statement stmt = null;
		String successMessage = null;
		try {
			conn = getConnection();
			stmt = conn.createStatement();
			
			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < tableModel.getRowCount(); i++) {
				DataRow dataRow = tableModel.getDataRow(i);
				if (dataRow.isDirty()) {
					sb.append("Insert Into ").append(env.getDbSchema());
					sb.append(".").append(tableModel.getTableName());
					sb.append("(");
					sb.append(dataRow.getCommaSeperatedColumns());
					sb.append(")");
					sb.append(" values (");
					sb.append(dataRow.getCommaSeperatedValues());
					sb.append(")");
					log.debug(sb.toString());
					stmt.addBatch(sb.toString());
				}
			}
			stmt.executeBatch();
			successMessage = "success";
		}catch (Exception e){
			log.error("", e);
		}
		finally{
		    if( stmt!= null ) stmt.close();
			ConnUtils.releaseConnection(conn);
		}
		if(successMessage == null)
			successMessage = "failure";
		return successMessage;
	}
}
