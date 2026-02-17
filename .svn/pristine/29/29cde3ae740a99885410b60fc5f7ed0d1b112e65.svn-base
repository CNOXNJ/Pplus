/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.util.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091 */
// T0103 - IOTokenizer moved to common

/**
 * Represents the cross table constraints of a particular column in a table.
 * TableConstraints class creates objects of this class.
 * 
 * @author Ramgopal Madarapu
 */

public class ColumnConstraint {

	private String originalColumn = null;

	private String dependsOnTable = null;

	private String translationColumn = null;

	private String whereCondition = null;

	private Vector<String> manyToOneColumns = null;

	// rpy
	private boolean applyPlanJoin = false;

	private boolean applyDefaultValue = false;

	private boolean applySubsetFilter = false;

	private boolean applyCompanyFilter = false;
	
	private Vector<String> dependsOnColumns = new Vector<String>();
	
	private boolean removeDefaultValue = false;

	/**
	 * Constructor ColumnConstraint
	 * 
	 * @param originalColumn
	 * @param dependsOnTable
	 * @param dependsOnColumn
	 * @param translationColumn
	 * @param whereCondition
	 */

	public ColumnConstraint(String originalColumn, String dependsOnTable,
	        String dependsOnColumn, String translationColumn,
	        String whereCondition) {

		this.originalColumn = originalColumn;
		this.dependsOnTable = dependsOnTable;
		if (dependsOnColumn!=null && dependsOnColumn.indexOf(",")!=-1){
			IOTokenizer tokenizer = new IOTokenizer(dependsOnColumn,",");
			while (tokenizer.hasMoreTokens())
				dependsOnColumns.add(tokenizer.nextToken().trim());
		}else{
			dependsOnColumns.add(dependsOnColumn);
		}
				
		this.translationColumn = translationColumn;
		this.whereCondition = whereCondition;
	}

	/**
	 * Method setManyToOneColumns
	 * 
	 * @param columnNames
	 */

	public void setManyToOneColumns(Vector<String> columnNames) {
		manyToOneColumns = columnNames;
	}

	/**
	 * Method setDefaultValue
	 * 
	 * @param flag
	 */

	public void setDefaultValue(boolean flag) {
		applyDefaultValue = flag;
	}

	/**
	 * Method setSubsetFilter
	 * 
	 * @param subsetFilter
	 */

	public void setSubsetFilter(boolean subsetFilter) {
		applySubsetFilter = subsetFilter;
	}

	/**
	 * Method setCompanyFilter
	 * 
	 * @param companyFilter
	 */

	public void setCompanyFilter(boolean companyFilter) {
		applyCompanyFilter = companyFilter;
	}

	// rpy

	/**
	 * Method setPlanJoin
	 * 
	 * @param planJoin
	 */

	public void setPlanJoin(boolean planJoin) {
		applyPlanJoin = planJoin;
	}

	/**
	 * Method isManyToOne
	 * 
	 * @return
	 */

	public boolean isManyToOne() {

		if ((manyToOneColumns != null) && (manyToOneColumns.size() > 0)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Method getOriginalColumn
	 * 
	 * @return
	 */

	public String getOriginalColumn() {
		return originalColumn;
	}

	/**
	 * Method getDependsOnTable
	 * 
	 * @return
	 */

	public String getDependsOnTable() {
		return dependsOnTable;
	}

	/**
	 * Method getDependsOnColumn
	 * 
	 * @return
	 */

	public Vector<String> getDependsOnColumns() {
		return dependsOnColumns;
	}

	/**
	 * Method getTranslationColumn
	 * 
	 * @return
	 */

	public String getTranslationColumn() {
		return translationColumn;
	}

	/**
	 * Method getWhereCondition
	 * 
	 * @return
	 */

	public String getWhereCondition() {
		return whereCondition;
	}

	/**
	 * Method getManyToOneColumns
	 * 
	 * @return
	 */

	public Vector<String> getManyToOneColumns() {
		return manyToOneColumns;
	}

	/**
	 * Method applyDefaultValue
	 * 
	 * @return
	 */

	public boolean applyDefaultValue() {
		return applyDefaultValue;
	}

	/**
	 * Method applySubsetFilter
	 * 
	 * @return
	 */

	public boolean applySubsetFilter() {
		return applySubsetFilter;
	}

	/**
	 * Method applyCompanyFilter
	 * 
	 * @return
	 */

	public boolean applyCompanyFilter() {
		return applyCompanyFilter;
	}

	// rpy

	/**
	 * Method applyPlanJoin
	 * 
	 * @return
	 */

	public boolean applyPlanJoin() {
		return applyPlanJoin;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		StringBuffer sb = new StringBuffer();

		if (isManyToOne()) {
			sb.append("Many To One Columns: ").append(manyToOneColumns);
		} else {
			sb.append("Original Column: ").append(originalColumn);
		}
		sb.append(" # Depends On Table: ").append(dependsOnTable);
		sb.append(" # Depends On Column: ");
		for (int i=0;i<dependsOnColumns.size();i++)
			sb.append(dependsOnColumns.get(i)+",");
		sb.append(" # Translation Column: ").append(translationColumn);
		sb.append(" # Where Condition: ").append(whereCondition);

		sb.append(" # Default Value: ");
		if (applyDefaultValue) {
			sb.append("TRUE");
		} else {
			sb.append("FALSE");
		}

		sb.append(" # Subset Column Exists: ");
		if (applySubsetFilter) {
			sb.append("TRUE");
		} else {
			sb.append("FALSE");
		}

		sb.append(" # Company Column Exists: ");
		if (applyCompanyFilter) {
			sb.append("TRUE");
		} else {
			sb.append("FALSE");
		}

		return sb.toString();
	}
	
	public boolean isRemoveDefaultValue() {
		return removeDefaultValue;
	}
	
	public void setRemoveDefaultValue(boolean removeDefaultValue) {
		this.removeDefaultValue = removeDefaultValue;
	}
}
