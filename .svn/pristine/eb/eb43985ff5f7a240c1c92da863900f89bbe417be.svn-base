package com.csc.fsg.life.pw.common.stream;

import java.util.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: ENH761, T0103, T0091 */
// T0103 - change to use IOTokenizer

/**
 * Communication Stream wrapper for a plan row list. Serializes/De-serializes a list
 * of FundPlan.
 */
public class WhereUsedStream implements IPWStream {

	private static final String LISTDELIM = "\n";
	private static final String DELIM = "\t";
	private static final String INNERLISTDELIM = "~";
	private static final String INNERDELIM = "^";

	public static final String ORPHAN_PLAN = "_ORPHAN";

	private ArrayList<WhereUsedBean> _list = new ArrayList<WhereUsedBean>();

	public WhereUsedStream() {

	}

	public List<WhereUsedBean> getPlans() {
		return _list;
	}

	public void addPlan(WhereUsedBean plan) {
		_list.add(plan);
	}

	public String toStream() {
		StringBuffer stream = new StringBuffer();
		Iterator<WhereUsedBean> it = _list.iterator();
		while (it.hasNext()) {
			WhereUsedBean plan = it.next();
			stream.append(plan.getPlanCode()).append(DELIM);
			stream.append(plan.getProductPrefix()).append(DELIM);
			stream.append(plan.getProductSuffix()).append(DELIM);
			stream.append(plan.getIssueState()).append(DELIM);
			stream.append(plan.getLineOfBusiness()).append(DELIM);
			stream.append(plan.getEffectiveDate()).append(DELIM);
			stream.append(plan.getPlanType()).append(DELIM);
			
			List<TablePtrBean> hierarchy = plan.getHierarchy();
			Iterator<TablePtrBean> hit = hierarchy.iterator();
			while ( hit.hasNext() ) {
				TablePtrBean ptr = hit.next(); 
				stream.append(ptr.getTablePtrId()).append(INNERDELIM);
				stream.append(ptr.getTablePtrSubset()).append(INNERDELIM);
				stream.append(ptr.getTablePtrVar()).append(INNERDELIM);
				stream.append(ptr.getTableName()).append(INNERDELIM);
				if (hit.hasNext())
					stream.append(INNERLISTDELIM);
			}
			stream.append(DELIM);
			
			if (it.hasNext())
				stream.append(LISTDELIM);
		}
		return stream.toString();
	}

	public String toCDStream() {
		StringBuffer stream = new StringBuffer();
		Iterator<WhereUsedBean> it = _list.iterator();
		while (it.hasNext()) {
			WhereUsedBean plan = it.next();
			stream.append(plan.getPlanCode()).append(DELIM);
			
			List<TablePtrBean> hierarchy = plan.getHierarchy();
			Iterator<TablePtrBean> hit = hierarchy.iterator();
			while ( hit.hasNext() ) {
				TablePtrBean ptr = hit.next(); 
				stream.append(ptr.getTablePtrId()).append(INNERDELIM);
				stream.append(ptr.getTablePtrSubset()).append(INNERDELIM);
				stream.append(ptr.getTableName()).append(INNERDELIM);
				if (hit.hasNext())
					stream.append(INNERLISTDELIM);
			}
			stream.append(DELIM);
			
			if (it.hasNext())
				stream.append(LISTDELIM);
		}
		return stream.toString();
	}

	public void fromStream(String stream) {
		_list.clear();
		IOTokenizer plans = new IOTokenizer(stream, LISTDELIM);
		while (plans.hasMoreTokens()) {
			String splan = plans.nextToken();
			IOTokenizer fields = new IOTokenizer(splan, DELIM);
			WhereUsedBean plan = new WhereUsedBean();
			plan.setPlanCode(fields.nextToken());
			plan.setProductPrefix(fields.nextToken());
			plan.setProductSuffix(fields.nextToken());
			plan.setIssueState(fields.nextToken());
			plan.setLineOfBusiness(fields.nextToken());
			plan.setEffectiveDate(fields.nextToken());
			plan.setPlanType(fields.nextToken());
			
			String sHierarchies = fields.nextToken();
			IOTokenizer hierarchies = new IOTokenizer(sHierarchies, INNERLISTDELIM);
			while ( hierarchies.hasMoreTokens() ) {
				String sHierarchy = hierarchies.nextToken();
				IOTokenizer ptrFields = new IOTokenizer(sHierarchy, INNERDELIM);
				TablePtrBean ptr = new TablePtrBean();
				ptr.setTablePtrId(ptrFields.nextToken());
				ptr.setTablePtrSubset(ptrFields.nextToken());
				ptr.setTablePtrVar(ptrFields.nextToken());
				ptr.setTableName(ptrFields.nextToken());
				plan.addTablePtr(ptr);
			}
			
			addPlan(plan);
		}
	}

	public void fromCDStream(String stream) {
		_list.clear();
		IOTokenizer plans = new IOTokenizer(stream, LISTDELIM);
		while (plans.hasMoreTokens()) {
			String splan = plans.nextToken();
			IOTokenizer fields = new IOTokenizer(splan, DELIM);
			WhereUsedBean plan = new WhereUsedBean();
			plan.setPlanCode(fields.nextToken());
			
			String sHierarchies = fields.nextToken();
			IOTokenizer hierarchies = new IOTokenizer(sHierarchies, INNERLISTDELIM);
			while ( hierarchies.hasMoreTokens() ) {
				String sHierarchy = hierarchies.nextToken();
				IOTokenizer ptrFields = new IOTokenizer(sHierarchy, INNERDELIM);
				TablePtrBean ptr = new TablePtrBean();
				ptr.setTablePtrId(ptrFields.nextToken());
				ptr.setTablePtrSubset(ptrFields.nextToken());
				ptr.setTableName(ptrFields.nextToken());
				plan.addTablePtr(ptr);
			}
			
			addPlan(plan);
		}
	}

}
