package com.csc.fsg.life.pw.web.io;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;

public class CDParentPointerValidation {
	
	public void validatePointers(WIPRows wipRows, StringBuffer sb)throws Exception{
		
		if (wipRows.isEmpty())
			return;
	
		WIPRow wipRow = (WIPRow)wipRows.get(0);
		String tableId = wipRow.getTableId();
		String envId = wipRow.getEnvironment();
		String company = wipRow.getCompanyCode();
				
		Set<String> set = null;
		
		if (tableId.equals("OBA")){
			String[] pointers = {"TABLE_SUBSET"};
			set = validateList(getSubsetList(envId, tableId, pointers, wipRows),envId, company,"OBB");
		}else if (tableId.equals("OBC")){
			String[] pointers = {"COMM_RATE_TBL1","COMM_RATE_TBL2"};
			set = validateList(getSubsetList(envId, tableId, pointers, wipRows),envId, company,"OB3");
		}else if (tableId.equals("OB2")){
			String[] pointers = {"COMM_RATE_TBL1","COMM_RATE_TBL2","COMM_RATE_TBL3"};
			set = validateList(getSubsetList(envId, tableId, pointers, wipRows),envId, company,"OB3");
		}
	
		if (set!=null && !set.isEmpty()){
			sb.append("-3" + Constants.STAB +" The following subsets are invalid "+Constants.SEOL);
			Iterator<String> iter = set.iterator();
			while (iter.hasNext())
				sb.append(iter.next()+"\t");
			sb.append(Constants.SEOL);
		}
	}
	
	private Set<String> validateList(Set set,String envId,String company, String tableId) throws Exception{
		
		Set<String> invalidList = new HashSet<String>();
		
		WIPTableFilter wtf = new WIPTableFilter();
		
		Vector tableIds = new Vector();
		tableIds.addElement(tableId);
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(company);
		wtf.setEnvironment(envId);
		wtf.setProductPrefix("C");
		
		MergedDataAssistent mda = new MergedDataAssistent();
		
		Iterator iter = set.iterator();
		while (iter.hasNext()){
			String subset = (String)iter.next();
			wtf.setSubsetName(subset);
			Collection coll = mda.getAllMergedRows(wtf);
			if (coll.size()==0)
				invalidList.add(subset);
		}
		return invalidList;
	}
	
	private Set getSubsetList(String envId, String tableId, String[] pointers,WIPRows wipRows) throws Exception{
		
		Set set = new HashSet();
		Row row = null;
		for (int i = 0; i < wipRows.size(); i++){
			CommonWIPRow cWipRow = (CommonWIPRow)wipRows.get(i);
			
			if ((cWipRow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE) != 0) 
				continue;
				
			if (cWipRow.isDeleted())
				continue;
				
			row = new RowManager(envId).getBlankRow(tableId);
			row.setColumns(cWipRow.getNewConcatKey()+ cWipRow.getNewData());
			for (int p=0;p<pointers.length;p++)
				set.add(row.getValueOf(pointers[p]));
		}
		set.remove("N/A");
		return set;
	}
	
	
		

}
