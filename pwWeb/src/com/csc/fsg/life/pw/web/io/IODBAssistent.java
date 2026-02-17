package com.csc.fsg.life.pw.web.io;

import java.io.IOException;
import java.sql.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

public abstract class IODBAssistent {

	
	private Connection connection = null;

	private DBConnMgr dbConnMgr = null;

	public static int refCount = 0;

	public abstract void closeStatements();

	
	public void initializeConnection(String envId) throws Exception {
		dbConnMgr = DBConnMgr.getInstance();
		connection = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
		if (connection == null) {
			throw new SQLException(
			        "FATAL ERROR!!!...Could not get connection for "
			                + envId);
		}
		connection.setAutoCommit(false);
		refCount++;
	}

	public Connection getConnection(String envId) throws SQLException, IOException,
	        Exception {

		if (connection == null) {
			initializeConnection(envId);
		}
		return connection;
	}

	public boolean commit() throws PWIOException {
		boolean bSuccess = true;
		try {
			connection.commit();
		} catch (Exception e) {
			bSuccess = false;
			throw new PWIOException(e.getMessage());
		}
		return bSuccess;
	}

	public boolean rollback() throws PWIOException {

		boolean bSuccess = true;

		try {
			connection.rollback();
		} catch (Exception e) {
			bSuccess = false;
			throw new PWIOException(e.getMessage());
		}
		return bSuccess;
	}

	public boolean commitAndClose() throws PWIOException {

		boolean bSuccess = true;

		try {
			connection.commit();
			dbConnMgr.releaseConnection(connection);
			connection = null;
			printRefCount();
		} catch (Exception e) {
			bSuccess = false;
			connection = null;
			throw WrapperException.wrap(e);
		}
		return bSuccess;
	}

	public boolean rollbackAndClose() throws PWIOException {

		boolean bSuccess = true;

		try {
			connection.rollback();
			dbConnMgr.releaseConnection(connection);
			connection = null;
			printRefCount();
		} catch (Exception e) {
			bSuccess = false;
			connection = null;
			throw new PWIOException(e.getMessage());
		}

		return bSuccess;
	}

	private void printRefCount() {
		refCount--;
	}
}
