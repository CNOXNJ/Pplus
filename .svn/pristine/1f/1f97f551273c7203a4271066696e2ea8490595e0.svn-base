package com.csc.fsg.life.pw.web.actions.tree.cd;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.EntireTableFilterContext;
import com.csc.fsg.life.pw.web.io.Row;
import com.csc.fsg.life.pw.web.io.RowManager;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.TableRowCounter;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;

public class CDSubsetAssistent {

	private Set<String> obs = new HashSet<String>();

	public Set<String> getSubsetTree(String envId, String company,
			boolean withChanges, Connection mfConn, Connection wipConn,
			StringBuffer buffer, String subsetTable, String subsetId, 
			String nodeSubsetGroup, String nodeSubsetGroupId,User user,String nodeId, String subsetGroupNodeId) throws Exception {

		Environment environment = EnvironmentManager.getInstance()
				.getEnvironment(envId);
		TableRowCounter counter = new TableRowCounter(environment);
		
		EntireTableFilterContext.getInstance().put(subsetId, company.equalsIgnoreCase(Constants.MASTER_COMPANY_CODE));
		int rowCount = environment.getAssistent().countRowsForCompany(nodeSubsetGroup, company, mfConn);
		if (withChanges)
			rowCount = rowCount
					+ counter.countRowsFromWIP(company, null, nodeSubsetGroup, null,
							null, wipConn, null);

		if (rowCount > 0) {
			String[] obGroup = { nodeSubsetGroup, nodeSubsetGroupId, subsetTable, subsetId };
			String[] obPointers = getPointerColumns(subsetId, nodeSubsetGroupId, environment); 
			writeSubsetGroup(mfConn, envId, company, buffer, obGroup,
					obPointers,user,nodeId,subsetGroupNodeId);
		}
		
		return obs;
	}

	private String[] getPointerColumns(String subsetId, String nodeSubsetGroupId,
			Environment environment) {
		
		TableDescriptor tableDescriptor = environment.getTableDescMgr().getTableDescriptor(nodeSubsetGroupId);
		ArrayList<String> list = new ArrayList<String>();
		Map<String, ColumnDescriptor> columnDescriptors = tableDescriptor.getColumnDescriptorsTable();
		String[] pointerColumns = new String[1];
		Set<String> keys =columnDescriptors.keySet();
		for (Iterator<String> iterator = keys.iterator(); iterator.hasNext();) {
			String key = iterator.next();
			ColumnDescriptor columnDescriptor = columnDescriptors.get(key);
			if(columnDescriptor.getMetaData().getTableId("")!=null && columnDescriptor.getMetaData().getTableId("").equalsIgnoreCase(subsetId))
				list.add(key);
		}

		pointerColumns = list.toArray(pointerColumns);
		
		return pointerColumns;
	}

	private void writeSubsetGroup(Connection mfConn, String envId,
			String company, StringBuffer buffer, String[] tables,
			String[] pointers,User user,String nodeId, String subsetGroupNodeId) throws Exception {

		
		int tableAuth =  Constants.NODE_ATTR_INQUIRY;
		if (user.isPermitted(envId, company, PolicyConstants.UPDATE))
			tableAuth = Constants.NODE_ATTR_UPDATE;
		
	//	nodeId = "777777";

		buffer.append(subsetGroupNodeId + "\t4\t27\t").append(tableAuth).append("\t");
		buffer.append(AVManager.getTableName(envId, tables[0])).append("\t" + tables[0] + "\tC\t" + tables[1] + "\t" + company + "\n");

		Set<String> set = getSubsetList(mfConn, envId, company, tables[1],pointers);
		obs = set;

		String cdKey = company + "|C|C|CD|CD|CD|1900-01-01|D";
		Iterator<String> iter = set.iterator();

	//	nodeId = "666666";
		String node = null;
		while (iter.hasNext()) {
			buffer.append(nodeId + "\t5\t14\t").append(
					tableAuth).append("\t");
			/* ryoung27 8/11/2008 Base 6668 */
			node = iter.next();
			// buffer.append(AVManager.getTableName(envId,
			// tables[2])).append("\t"+tables[2]+"\t"+tables[3]+"\t\t").append((String)iter.next());
			buffer.append("Subset: " + node).append(
					"\t" + tables[2] + "\t" + tables[3] + "\t\t").append(node);
			/* ryoung27 8/11/2008 Base 6668 */
			buffer.append("\t").append(cdKey)
					.append("\t\n");
		}

	}

	private Set<String> getSubsetList(Connection conn, String envId,
			String company, String tableId, String[] pointers) throws Exception {

		/* ryoung27 8/11/2008 Base 6668 */
		// Set set = new HashSet();
		Set<String> set = new TreeSet<String>();
		/* ryoung27 8/11/2008 Base 6668 */
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(tableId);
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(company);
		wtf.setEnvironment(envId);

		MergedDataAssistent mda = new MergedDataAssistent();
		ArrayList<Row> mergedRows = new ArrayList(mda.getAllMergedRows(null, wtf));

		mergedRows = convertRows(mergedRows, tableId, envId);

		for (int i = 0; i < mergedRows.size(); i++) {
			Row row = mergedRows.get(i);
			for (int p = 0; p < pointers.length; p++)
				set.add(row.getValueOf(pointers[p]).trim());
		}
		set.remove("");
		set.remove("N/A");
		return set;
	}

	private ArrayList<Row> convertRows(ArrayList<Row> mergedRows,
			String tableId, String envId) throws Exception {

		ArrayList<Row> rows = new ArrayList<Row>();
		Row row = null;
		for (int i = 0; i < mergedRows.size(); i++) {
			Object obj = mergedRows.get(i);
			if (obj instanceof CommonWIPRow) {
				CommonWIPRow cWipRow = (CommonWIPRow) obj;
				if (cWipRow.isDeleted())
					continue;
				row = new RowManager(envId).getBlankRow(tableId);
				row
						.setColumns(cWipRow.getNewConcatKey()
								+ cWipRow.getNewData());
			} else {
				row = (Row) obj;
			}
			rows.add(row);
		}
		return rows;
	}

	public void writeOrphanGroup(Connection mfConn, String envId,
			String company, StringBuffer buffer, Map<String, Set<String>> subsetMap,User user) throws Exception {
		
		int tableAuth = Constants.NODE_ATTR_DISABLED;
		if (user.isPermitted(envId, company, PolicyConstants.VIEW)) {
			tableAuth = Constants.NODE_ATTR_INQUIRY;
			if (user.isPermitted(envId, company, PolicyConstants.UPDATE))
				tableAuth = Constants.NODE_ATTR_UPDATE;
		}

		buffer.append("999999\t3\t16\t").append(tableAuth).append("\tOrphan Subsets\t"+company+"\n");

		Set<String> keys = subsetMap.keySet();
		
		for (Iterator<String> iterator = keys.iterator(); iterator.hasNext();) {
			
			String subsetTable = iterator.next();
			String subsetId = subsetTable.substring((subsetTable.length() - 4), (subsetTable.length() - 1));
			
			tableAuth = Constants.NODE_ATTR_DISABLED;
			if (user.isPermitted(envId, company, subsetId,PolicyConstants.VIEW)) {
				tableAuth = Constants.NODE_ATTR_INQUIRY;
				if (user.isPermitted(envId, company, PolicyConstants.UPDATE))
					tableAuth = Constants.NODE_ATTR_UPDATE;
			}
			
			String localCompany = company;
			String[] obPointer = { "TABLE_SUBSET" };
			Set<String> set = getSubsetList(mfConn, envId, localCompany, subsetId,obPointer);
			
			if(set.isEmpty()){
				localCompany = Constants.MASTER_COMPANY_CODE;
				set = getSubsetList(mfConn, envId, localCompany, subsetId,obPointer);
				EntireTableFilterContext.getInstance().put(subsetId, true);
			}else
				EntireTableFilterContext.getInstance().put(subsetId, false);
				
			set.removeAll(subsetMap.get(subsetTable));
			
			buffer.append("999999\t4\t26\t").append(tableAuth).append("\t" + subsetTable + "\t" + localCompany + "\tC\t" + subsetId + "\n");
			
			Iterator<String> iter = set.iterator();
			while (iter.hasNext()) {
				buffer.append("999999\t5\t18\t").append(tableAuth).append("\t");
				buffer.append(AVManager.getTableName(envId, subsetTable)).append("\t" + subsetTable + "\t" + subsetId + "\t\t").append(iter.next());
				buffer.append("\t").append(localCompany).append("\tC\n");
			}
		}
	}
}
