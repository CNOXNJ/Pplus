package com.csc.fsg.life.om.dao.dataaccessor;

import java.sql.*;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.dbutils.ConnMgrException;
import com.csc.fsg.life.om.OMConfigBean;
import com.csc.fsg.life.om.dao.model.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;

public class XMINDXDAO {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	
	/**
	 * Gets all fields from XMMAIN and XMINDX.
	 * 
	 * @param al
	 * @param schema
	 * @return
	 * @throws ConnMgrException
	 * @throws SQLException
	 */
	public DAOModelCollection getList(IXmIndex iXmIndex) throws SQLException {

		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		OMConfigBean omConfigBean = OMConfigBean.getBean();
		EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());

		Connection conn = envBean.getJndiDataSource().getConnection();
		ResultSet rs = null;
		DAOModelCollection list = new DAOModelCollection(new XMINDXModel().getModelName());

		PreparedStatement prepStmt = conn.prepareStatement(getSQL(iXmIndex));
		try {
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				XMINDXModel model = new XMINDXModel();
				model.setModelState(DAOModel.READ_FROM_DB);
				model.setCompanyCode(DAOUtils.getString(rs.getString("COMPANY_CODE")));
				model.setMasterId(DAOUtils.getString(rs.getString("MASTER_ID")));
				model.setProductCode(DAOUtils.getString(rs.getString("PRODUCT_CODE")));
				model.setStatCompany(DAOUtils.getString(rs.getString("STAT_COMPANY")));
				model.setPlanCode(DAOUtils.getString(rs.getString("PLAN_CODE")));
				model.setTransactionCode(DAOUtils.getString(rs.getString("TRANSACTION_CODE")));
				model.setFileCode(DAOUtils.getString(rs.getString("FILE_CODE")));
				model.setTimeStamp(rs.getTimestamp("TIME_STAMP"));
				model.setXmlProcessSw(DAOUtils.getString(rs.getString("XML_PROCESS_SW")));
				model.setTrxErrorInd(DAOUtils.getString(rs.getString("TRX_ERROR_IND")));
				list.add(model);
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
			ConnUtils.releaseConnection(conn);
		}
		return list;
	}

	/**
	 * Prepares SQL join on XMINDX and XMMAIN.
	 * 
	 * @param ctrlrBean
	 * @return
	 */
	private String getSQL(IXmIndex iXmIndex) {

		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		OMConfigBean omConfigBean = OMConfigBean.getBean();
		EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());
		String connSchema = envBean.getDbSchema();

		StringBuffer sql = new StringBuffer();
		sql.append("SELECT COMPANY_CODE, MASTER_ID, PRODUCT_CODE,");
		sql.append("STAT_COMPANY, PLAN_CODE, TRANSACTION_CODE, ");
		sql.append("FILE_CODE, TRX_ERROR_IND, XML_PROCESS_SW, TIME_STAMP FROM ");
		sql.append(connSchema).append(".XMINDX ");
		sql.append("WHERE ");
		addWhereClause(sql, iXmIndex);
		System.out.println(sql);
		return sql.toString();

	}

	/**
	 * Appends where clause to SQL.
	 * 
	 * @param sql
	 * @param iXmIndex
	 */
	private void addWhereClause(StringBuffer sql, IXmIndex iXmIndex) {

		Timestamp ts = iXmIndex.getTimeStamp();
		String temp = null;
		if (ts != null)
			temp = ts.toString();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("TIME_STAMP ='").append(temp).append("' AND ");
		}
		temp = iXmIndex.getCompanyCode();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("COMPANY_CODE ='").append(temp).append("' AND ");
		}
		temp = iXmIndex.getMasterId();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("LTRIM(RTRIM(MASTER_ID)) ='");
			sql.append(temp).append("' AND ");
		}
		temp = iXmIndex.getProductCode();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("PRODUCT_CODE ='").append(temp).append("' AND ");
		}
		temp = iXmIndex.getStatCompany();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("STAT_COMPANY ='").append(temp).append("' AND ");
		}
		temp = iXmIndex.getPlanCode();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("PLAN_CODE ='").append(temp).append("' AND ");
		}
		temp = iXmIndex.getTransactionCode();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			temp = temp.replaceAll(",", "','");
			//sql.append("TRANSACTION_CODE ='").append(temp).append("' AND ");
			sql.append("TRANSACTION_CODE in ('").append(temp).append("') AND ");
		}
		temp = iXmIndex.getXmlProcessSw();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append("XML_PROCESS_SW ='").append(temp).append("'");
		} else {
			sql.append("XML_PROCESS_SW in ('R','E')");
		}
	}

	public int[] updateProcessInd(Connection conn, Object[] models,
			String schema, String status) throws SQLException {

		int[] updateCounts = null;
		Statement stmt = null;
		try {
			stmt = conn.createStatement();

			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < models.length; i++) {
				IXmIndex model = (IXmIndex) models[i];
				sb.append("update ").append(schema);
				sb.append(".XMINDX ");
				sb.append("set XML_PROCESS_SW='");
				sb.append(status);
				sb.append("' where TIME_STAMP ='");
				sb.append(model.getTimeStamp());
				sb.append("'");
				if(log.isDebugEnabled())
					log.debug(sb.toString());
				stmt.addBatch(sb.toString());
				sb.setLength(0);
			}
			updateCounts = stmt.executeBatch();
			// TODO - comment out this for loop, for debugging only.
			for (int i = 0; i < updateCounts.length; i++) {

				int result = updateCounts[i];
				System.out.println(result);
			}
			conn.commit();
		} catch (BatchUpdateException b) {

			updateCounts = b.getUpdateCounts();
			handleBatchException(stmt, b, updateCounts);
			// TODO - Commit or rollback????
			conn.rollback();

		} finally {
			ConnUtils.closeStatement(stmt);
		}
		return updateCounts;
	}

	/**
	 * @param stmt
	 * @param bue
	 * @return
	 * @throws SQLException
	 */
	private void handleBatchException(Statement stmt, BatchUpdateException bue,
			int[] updateCounts) {

		bue.printStackTrace();
		SQLException nextException = bue;
		for (int i = 0; i < updateCounts.length; i++) {

			int result = updateCounts[i];
			if (result == Statement.EXECUTE_FAILED) {
				log.error(" " + result + "   " + nextException);
				nextException = nextException.getNextException();
			} else {
				log.error(result);
			}
		}
	}

	public int[] updateProcessInd(Object[] xmIndxModels, String schema,
			String status) throws SQLException {

		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		OMConfigBean omConfigBean = OMConfigBean.getBean();
		EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());
		Connection aConnection = envBean.getJndiDataSource().getConnection();
		try {
			return updateProcessInd(aConnection, xmIndxModels, schema, status);
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int updateProcessInd(Timestamp key, String schema, String status)
			throws SQLException {

		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		OMConfigBean omConfigBean = OMConfigBean.getBean();
		EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());

		Connection aConnection = envBean.getJndiDataSource().getConnection();
		try {
			return updateProcessInd(aConnection, key, schema, status);
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int updateProcessInd(Connection conn, Timestamp key, String schema,
			String status) throws SQLException {

		int updateCount = 0;
		PreparedStatement pstmt = null;

		StringBuffer sb = new StringBuffer();
		sb.append("update ").append(schema);
		sb.append(".XMINDX set XML_PROCESS_SW = ? where TIME_STAMP = ? ");
		if(log.isDebugEnabled())
			log.debug(sb.toString());

		pstmt = conn.prepareStatement(sb.toString());
		pstmt.setString(1, status);
		pstmt.setTimestamp(2, key);

		updateCount = pstmt.executeUpdate(sb.toString());
		conn.commit();

		return updateCount;
	}

	public int updateProcessInd1(Connection conn, Timestamp key, String schema,
			String status) throws SQLException {

		int updateCount = 0;
		Statement stmt = null;

		StringBuffer sb = new StringBuffer();
		sb.append("update ").append(schema);
		sb.append(".XMINDX ");
		sb.append("set XML_PROCESS_SW='");
		sb.append(status);
		sb.append("' where TIME_STAMP ='");
		sb.append(key);
		sb.append("'");
		if(log.isDebugEnabled())
			log.debug(sb.toString());
		stmt = conn.createStatement();
		updateCount = stmt.executeUpdate(sb.toString());
		conn.commit();

		return updateCount;
	}

	public int updateProcessInd(IXmIndex xmIndex, EnvironmentBean envBean,
			String status) throws SQLException {

		Connection aConnection = envBean.getJndiDataSource().getConnection();
		try {
			return updateProcessInd(aConnection, xmIndex.getTimeStamp(), envBean.getDbSchema(), status);
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int updateProcessInd(List<IXmIndex> cbModels, EnvironmentBean envBean,
			String status) throws SQLException {

		for (IXmIndex xmIndex : cbModels) {
			
			updateProcessInd(xmIndex, envBean ,status);
		}
		return 0;
	}
}
