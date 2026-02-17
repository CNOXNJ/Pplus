package com.csc.fsg.life.pw.web.utils;

import java.io.BufferedWriter;
import java.sql.*;
import java.util.*;



public class SubsetCheck {
	
	//41
	static final  String[] common =
	{
		"T001X", "T001X1", "T002X", "T008X", "T009X", "T014X", 
		"T015X", "T016X", "T018X", "T045X", "T047X", "T049X", "T049X1", 
		"T051X", "T051X1", "T055X", "T055X1", "T057X", "T080X", "T090X", 
		"T105X", "T107X", "T108X", "T109X", "T110X", "T112X", "T113X", 
		"T114X", "T115X", "T116X", "TW06X", "TW08X", "TW09X", "TW10X", 
		"TW67X", "TW68X", "TW68X1", "TW69X", "TW69X1", "TW70X", "TW70X1"
	};
	
	//40
	static final  String[] combined = // Product Prefix = 'A','U' or 'T'
	{	"T007X", "T010X", "T011X", "T012X","T021X", "T022X", "T023X", "T024X", "T025X", "T026X", "T036X",
		 "T038X", "T039X", "T040X","T058X", "T060X", "T066X", "T071X", "T085X", "T088X","T097X","T120X",
		"TXW1X", "TW04X", "TW05X", "TW24X", "TW30X","TW54X", "TW56X", "TW57X",	"TW58X", "TW64X","TW66X",
		"T0C3X", "T0C5X", "T0C6X", "T0C7X", "T0C8X", "T0D4X", "T0D5X"};
	
	//22
	static final  String[] annuity =
	{	"TA04F", "TA19F", "TA22F", "TA33F", "TA59F", "TA61F", "TA62F", 
		"TAB1F", "TAB2F", "TAB3F", "TAB6F", "TAB7F", "TAB8F", "TAC1F", 
		"TAC2F", "TAD1F", "TAD2F", "TAD3F", "TAE1F", "TAE2F", "TAE3F", "TAE4F" };
	
	//25
	static final  String[] trad =
	{	"TT04T", "TT06T", "TT15T", "TT19T",
		"TT24T", "TT33T", "TT67T", "TT72T", "TT73T", "TT74T", "TT76T",
		"TT78T", "TT79T", "TT81T", "TT82T", "TT84T", "TTB1T", "TTB3T",
		"TTB4T", "TTB5T", "TTB6T", "TTB7T", "TTC1T", "TTC7T", "TTD1T" };
	
	//28
	static final  String[] ul = 
	{ "T004E", "T005E", "T006E",  "T013E", "T019E", "T020E",  "T027E", "T028E", "T029E",
		"T030E", "T031E", "T032E", "T033E", "T034E", "T035E","T037E",  "T041E", "T042E", "T043E",
		"T046E", "T048E",  "T052E",	"T053E", "T054E", "T056E",   "T064E", "T065E",  "T089E" };
	
	//7
	static final  String[] hcc =
	{	"TH01H", "TH11H", "TH12H", "TH13H",	"TH21H", "TH22H", "TH23H" }; 

	//7
	static final  String[] pdf = 
	{"T204B", "T205B",	"T210B", "T211B", "T222B", "T224B", "T225B"};
	
	//4
	static final String[] nbu =
	{ "TE04Z", "TEC4Z", "TEC5Z", "TED7Z" };
	
	
	static final String schema = "VCSTST93";
	
	static final String company = "VCS";
	
	static final String delSubsetsFileName = "D:\\DeleteSubsetSql";
	
	static final String disassociateSubsetsFileName = "D:\\DisSubsetList";
	
	public static void main(String[] args) {

		Connection conn = null;

		try {

			Class.forName("mf.jdbc.DFDriver");
			conn = DriverManager.getConnection("jdbc:mf://20.17.52.138:8851@XDB0910?timeout=-1","VCSTST93", "");
			System.out.println("Created Connection ");
			
			checkSubsetsForProduct(conn, annuity, "A");
			checkSubsetsForProduct(conn, ul, "U");
			//checkSubsetsForProduct(conn, trad, "T");
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {

				if (conn != null)
					conn.close();

				System.out.println("Connection Closed");
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}
	
	private static void checkSubsetsForProduct(Connection conn,String[] list, String productPrefix) throws Exception{
		
		Map<String, Set<String>> subsetsOnTable= getDistinctSubsetsFromTables(conn,list,productPrefix);
		Map<String, Set<String>> subsetsonXnXA = getDistinctSubsetsFromXandXA(conn,list,productPrefix);
					
		printUnRegisteredSubsets(subsetsOnTable,subsetsonXnXA,productPrefix);
		printFictitiousSubsets(subsetsOnTable,subsetsonXnXA,productPrefix);
	}
	
	private static void printUnRegisteredSubsets(Map<String, Set<String>> subsetsOnTable, 
			Map<String, Set<String>> subsetsonXnXA,String productPrefix) throws Exception{
		
        BufferedWriter out = new BufferedWriter(new java.io.FileWriter(delSubsetsFileName+"_"+productPrefix+".txt"));

		Set<String> tables = subsetsOnTable.keySet();
		
		for (String table : tables) {
			
			Set<String> subsets = subsetsOnTable.get(table);
			Set<String> xNXaSubsets = subsetsonXnXA.get(table);
			
			for (String subset : subsets) {
				if (!xNXaSubsets.contains(subset)){
					
				//	System.out.println("Subset "+subset+" on table "+table+" is not in X and XA.");
					
				    out.write("DELETE FROM "+schema+"."+table+" WHERE COMPANY_CODE = '"+company+"'" );
				    if (isCombined(table))
				    	out.write(" AND  PRODUCT_PREFIX  = '"+productPrefix+"'");
				    out.write(" AND  TABLE_SUBSET  = '"+subset.trim()+"'; \n");
				}
			}
		}
		 out.close();
	}
	
	private static void printFictitiousSubsets(Map<String, Set<String>> subsetsOnTable,
			Map<String, Set<String>> subsetsonXnXA,String productPrefix) throws Exception{
		
	    BufferedWriter out = new BufferedWriter(new java.io.FileWriter(disassociateSubsetsFileName+"_"+productPrefix+".txt"));
		
	    StringBuffer xSql = new StringBuffer("Select * from "+schema+".T000X WHERE COMPANY_CODE = '"+company+"' " +
	    		" AND PRODUCT_PREFIX = '"+productPrefix+"' AND TABLE_PTR_SUBSET IN ( ");
	    
	    StringBuffer xaSql = new StringBuffer("Select * from "+schema+".T000XA WHERE COMPANY_CODE = '"+company+"' " +
	    		" AND PRODUCT_PREFIX = '"+productPrefix+"' AND SECNDRY_PTR_SUBSET IN ( ");
	    
		Set<String> tables = subsetsonXnXA.keySet();
		
		StringBuffer list = new StringBuffer();
		
		for (String table : tables) {
			
			Set<String> subsets = subsetsOnTable.get(table);
			Set<String> xNXaSubsets = subsetsonXnXA.get(table);
			
			for (String subset : xNXaSubsets) {
				if (!subsets.contains(subset))
				//	System.out.println("Subset "+subset+" does not exist on table "+table+" but is on X and XA.");
					list.append(" '"+subset.trim()+"', ");
				}
		}
		 String substring = list.toString().substring(0, list.toString().trim().length());
		 xSql.append(substring+" ) ORDER BY TABLE_PTR_SUBSET; ");
		 xaSql.append(substring+" ) ORDER BY SECNDRY_PTR_SUBSET; ");
		 
		 out.write(xSql.toString()+"\n\n");
		 out.write(xaSql.toString());
		 out.close();
	}
	
	

	private static Map<String, Set<String>> getDistinctSubsetsFromTables(Connection conn,String[] tables,String productPrefix) throws Exception{

		
		Map<String, Set<String>> hash = new TreeMap<String, Set<String>>();
		
		Statement stmt = null;
		ResultSet rs = null;

		
		try {
			
			stmt = conn.createStatement();
		
			for (int i = 0; i < tables.length; i++) {
				
				String sql = " SELECT DISTINCT(TABLE_SUBSET) FROM "+schema+"."+ tables[i] + " WHERE COMPANY_CODE = '"+company+"' ";
				System.out.println(tables[i] );
				
				Set<String> set = new HashSet<String>();
				rs = stmt.executeQuery(sql);
				while (rs.next())
					set.add(rs.getString(1));
				rs.close();
				
				//System.out.println("\tCount "+set.size());
				
				hash.put(tables[i], set);
				
			}
			
			for (int i = 0; i < combined.length; i++) {
				
				String sql = " SELECT DISTINCT(TABLE_SUBSET) FROM "+schema+"."+ combined[i] + " WHERE COMPANY_CODE =  '"+company+"' " +
						"and PRODUCT_PREFIX= '"+productPrefix+"' ";
				
				System.out.println(combined[i]);
				
				Set<String> set = new HashSet<String>();
				rs = stmt.executeQuery(sql);
				while (rs.next())
					set.add(rs.getString(1));
				rs.close();
				
				//System.out.println("\tCount "+set.size());
				
				hash.put(combined[i], set);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
		}
		
		return hash;
	}

	private static Map<String, Set<String>> getDistinctSubsetsFromXandXA(Connection conn,String[] tables,String productPrefix) throws Exception{

		Map<String, Set<String>> hash = new TreeMap<String, Set<String>>();
		
		Statement stmt = null;
		ResultSet rs = null;
		
		
		try {
		
			stmt = conn.createStatement();
			
			
			for (int count = 0; count < 2; count++) {
				if (count==1)
					tables = combined;
				
				for (int i = 0; i < tables.length; i++) {
					
					Set<String> set = new HashSet<String>();
					
					String tableId = tables[i].substring(tables[i].length() - 4, tables[i].length() - 1);
					
					String sql = " SELECT DISTINCT(TABLE_PTR_SUBSET) FROM "+schema+".T000X WHERE COMPANY_CODE =  '"+company+"' " +
							"and PRODUCT_PREFIX = '"+productPrefix+"' and TABLE_PTR_ID = '"+tableId+"' ";
					
					System.out.println(tables[i]);
					
					rs = stmt.executeQuery(sql);
					while (rs.next())
						set.add(rs.getString(1));

					rs.close();
									
					sql = " SELECT  DISTINCT(SECNDRY_PTR_SUBSET) FROM "+schema+".T000XA  WHERE COMPANY_CODE =  '"+company+"' " +
							" and PRODUCT_PREFIX = '"+productPrefix+"' and SECONDARY_TABLE_ID = '"+tableId+"' ";
					
					System.out.println(tables[i]);
					
					rs = stmt.executeQuery(sql);
					while (rs.next())
						set.add(rs.getString(1));
					
					rs.close();
					
					//System.out.println("Count "+set.size());
					
					hash.put(tables[i],set);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
		}
		
		return hash;
	}

	static boolean isCombined(String table){
		for (int i = 0; i < combined.length; i++) {
			if (table.equals(combined[i]))
					return true;
		}
		return false;
	}
	
	
}
