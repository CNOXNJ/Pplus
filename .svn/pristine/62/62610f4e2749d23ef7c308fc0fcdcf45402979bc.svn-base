/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.tree;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.tree.cd.CDSubsetAssistent;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.PWTask;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.io.TableRowCounter;

/* Modifications: T0091, ENH961 ,T0115*/
// ENH961 - set status in task.

/**
 * Class CommonTablesWriterThread
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CommonTablesWriter {
	private String env = null;

	private String company = null;

	private String masterCompany = null;
	
	private String nodeSubsetGroup = null;

	private boolean isWithChanges = true;

	private static Node rootNode = null;

	private HashMap rowCounter = null;

	private String nodeSubsetGroupId = null;
	
	private String subsetGroupNodeId = null;
	
	private User user = null;

	public CommonTablesWriter(String env, String company, boolean withChanges,
	        Connection mfConn, Connection wipConn, PWTask task,User user) throws Exception {
		this.company = company;
		this.env = env;
		this.isWithChanges = withChanges;
		this.user = user;
		rowCounter = new HashMap();

		Environment environment = EnvironmentManager.getInstance().getEnvironment(env);
		String archTablesFile = environment.getProductSystem().toLowerCase()+"ArchTables.xml";
				    
		if (rootNode == null) {
			InputStream	is = CommonTablesWriter.class.getResourceAsStream("/treeStructure/" + archTablesFile);
			DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory
			        .newInstance();
			DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
			Document doc = docBuilder.parse(is);
			rootNode = doc.getElementsByTagName("ARCHITECTURE_TABLES").item(0);
		}
	
		
		initRowCounts(mfConn, wipConn, rootNode, environment, task);
	}

	public String getStream(Connection mfConn, Connection wipConn, boolean includeOrphans,User user) throws Exception {
		StringBuffer ctTree = new StringBuffer();
		Map<String, Set<String>> subsetMap = new TreeMap<String, Set<String>>();
		writeTables(ctTree, rootNode, 2, mfConn, wipConn, subsetMap,user,"1");

		if (includeOrphans)
			new CDSubsetAssistent().writeOrphanGroup(mfConn, env, company, ctTree, subsetMap,user);

		return ctTree.toString();
	}

	private synchronized void writeTables(StringBuffer ctTree, Node node,
	        int level, Connection mfConn, Connection wipConn, Map<String, Set<String>> subsetMap,User user,String parentNodeId) throws Exception {

		NodeList list = node.getChildNodes();
		
		for (int p = 0; p < list.getLength(); p++) 
		{
			Node cnode = list.item(p);
			if (!(cnode instanceof Element))
				continue;
			Element ele = (Element) cnode;

			String tableId = ele.getAttribute("ID");
			String type = ele.getAttribute("TYPE");
		
			String tableName = tableId;
			if (!type.equals("F"))
				tableName = TableDescriptorManager.getInstance(Constants.SYSTEM_PPLUS).getTableDescriptor(tableId).getDDLName();

			int tableAuth = -1;
			
			StructureNode structNode = TreeUtils.getStructureNode("C", "D", tableId, "", level+"", parentNodeId);
			int nodeId = structNode.getNodeId();
			 
			
			if (type.equals("F")) 
			{
				
				tableAuth = Constants.NODE_ATTR_INQUIRY;
				if (user.isPermitted(env, company, PolicyConstants.UPDATE))
					tableAuth = Constants.NODE_ATTR_UPDATE;
				
				ctTree.append(nodeId).append("\t").append(level).append("\t7\t").append(tableAuth).append("\t" + tableName + "\t");
				
				company = masterCompany;
				if(tableName.equalsIgnoreCase("License Rules")){
					masterCompany = company;
					company = Constants.MASTER_COMPANY_CODE;
				}
				ctTree.append(company).append("\n");		
					
			} else if (type.equals("S")) 
			{
				nodeSubsetGroup = tableName;
				nodeSubsetGroupId  = tableId;
				subsetGroupNodeId = nodeId+"";
			}else if(type.equals("C"))
			{
				Set<String> subsetTree = new CDSubsetAssistent().getSubsetTree(env, company,isWithChanges, mfConn, wipConn,ctTree,tableName, 
						tableId, nodeSubsetGroup, nodeSubsetGroupId,user,nodeId+"", subsetGroupNodeId);
				
				if(!subsetMap.containsKey(tableName))
					subsetMap.put(tableName, subsetTree);
				else{
					Set<String> set = subsetMap.get(tableName);
					set.addAll(subsetTree);
					subsetMap.put(tableName, set);
				}
			}else if(type.equals("T")) 
			{
				if (EnvironmentManager.getInstance().getEnvironment(env).getTableDescMgr().getDDLName(tableId) != null) 
				{
					if (rowCounter.get(tableName) != null) 
					{
						
						tableAuth = Constants.NODE_ATTR_INQUIRY;
						if (user.isPermitted(env, company, tableId, PolicyConstants.UPDATE))
							tableAuth = Constants.NODE_ATTR_UPDATE;
						
						ctTree.append(nodeId).append("\t").append(level).append("\t13\t").append(tableAuth).append("\t");
						ctTree.append(AVManager.getTableName(env, tableName)).append("\t");
						ctTree.append(tableName).append("\t");
						ctTree.append(tableId).append("\t");
						ctTree.append(company).append("\n");
					}
				}
			}

			writeTables(ctTree, cnode, level + 1, wipConn, wipConn, subsetMap,user,nodeId+"");
		}
	}

	private void initRowCounts(Connection mfconn, Connection wipConn,
	        Node node, Environment environment, PWTask task) throws Exception {

		NodeList list = node.getChildNodes();

		for (int p = 0; p < list.getLength(); p++) {

			Node cnode = list.item(p);
			if (!(cnode instanceof Element))
				continue;
			Element ele = (Element) cnode;

			String tableId = ele.getAttribute("ID");
			String type = ele.getAttribute("TYPE");
			if (!type.equals("F")) 
			{
				String tableName = TableDescriptorManager.getInstance(Constants.SYSTEM_PPLUS).getTableDescriptor(tableId).getDDLName();
				int rowCount = environment.getAssistent().countRowsForCompany(tableName, company, mfconn);
				
				if (isWithChanges)
				{
					TableRowCounter counter = new TableRowCounter(environment);
					// TT wma SPR 6579 - add null projects arg
					rowCount = rowCount + counter.countRowsFromWIP(company, null, tableName, null, null, wipConn, null);
				}

				if (rowCount > 0) {
					//task.setStatus(0, "  Found Common Table " + tableName);
					rowCounter.put(tableName, rowCount + "");
				}
			}else{
				if(tableId.equalsIgnoreCase("License Rules")){
					masterCompany = company;
					company = Constants.MASTER_COMPANY_CODE;
				}else if(masterCompany != null) 
					company = masterCompany; 
			}
			initRowCounts(mfconn, wipConn, cnode, environment, task);
		}
	}
}
