/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.avm.DataNameData;
import com.csc.fsg.life.pw.web.environment.Environment;

import com.csc.fsg.life.pw.common.util.*;

/* Modifications: T0091, CCCV-E768 */

/**
 * Class T032EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T032EBrccNode extends MidLevelNode {

	public T032EBrccNode() {
		super();
	}

	public ArrayList<String> getTblPtrs(TableDescriptor td) throws Exception {

		ArrayList<String> allowDataName = new ArrayList<String>();

//		Connection conn = null;
//		ResultSet rs = null;
//		PreparedStatement stmt = null;
//		Environment environment = iBrccUnit.getEnvironment();
//		try {
			
			Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
			
			for (ColumnDescriptor cd : cds) {

				HashMap<String, DataNameData> datanameRecords = cd.getMetaData().getDataNameNProdPrefix();

				for (Map.Entry<String, DataNameData> entry : datanameRecords.entrySet()) {
					
					String pp = entry.getKey();
					if (pp.equals(iBrccUnit.getProductPrefix()) || pp.equals("")) {
						
						String tableId = entry.getValue().getTableId();
						String tableVar = entry.getValue().getTableZeroVariation();

						if (tableId != null && tableId.equals(this.nextTblID)) {
			
							boolean varMatch = false;
							if (iBrccUnit.getVariance().trim().equals(""))
								varMatch = true;
							else if (tableVar != null && tableVar.equals(iBrccUnit.getVariance().trim()))
								varMatch = true;
											
							if (varMatch )
								allowDataName.add(cd.getDbColumnName());
						}

					}
				}
			}

//			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
//
//			String envId = environment.getId();
//			String query = "SELECT ENVIRONMENT FROM " + environment.getApplSchema()
//			        + ".DATANAME WHERE SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' fetch first row only";
//			stmt = conn.prepareStatement(query);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
//			rs = stmt.executeQuery();
//			if (!rs.next())
//				envId = "BASE";
//			Utils.closeResultSet(rs);
//			Utils.closeStatement(stmt);
//			String query1 = " Select PRODUCT_PREFIX,DDLNAME from "
//			        + environment.getApplSchema() + ".DATANAME "
//			        + " Where SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' AND STPTABLE= '" + td.getDDLName() + "' "
//			        + " and TABLEID = '" + this.nextTblID + "'";
//
//			stmt = conn.prepareStatement(query1);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query1);
//			rs = stmt.executeQuery();
//
//			String prodPrefix = null;
//			String ddlName = null;
//
//			while (rs.next()) {
//
//				if (rs.getString("PRODUCT_PREFIX") != null) {
//					prodPrefix = rs.getString("PRODUCT_PREFIX").trim();
//				} else {
//					prodPrefix = "";
//				}
//				if (rs.getString("DDLNAME") != null) {
//					ddlName = rs.getString("DDLNAME").trim();
//				}
//				if (prodPrefix.equals("")
//				        || prodPrefix.equals(iBrccUnit.getProductPrefix())) {
//					allowDataName.add(ddlName);
//				}
//			}
//		
//		} finally {
//
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			DBConnMgr.getInstance().releaseConnection(conn);
//		}

		return allowDataName;

	}
}
