/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import java.util.*;

/* Modifications: T0091 */

/**
 * Insert the type's description here. Creation date: (05/15/2001 12:52:31 PM)
 * 
 * @author: Administrator
 */

public class AnualStatementHelper extends WizObject {

	private Environment environment;

	public AnualStatementHelper(Environment environment) {
		super();
		this.environment = environment;
	}

	
	public Vector<Row> getRowsFromT026X(String companyCode, String productPrefix,
	        String subset) throws Exception {

		Vector<Row> retVal = new Vector<Row>();

		TableFilter tableFilter = new TableFilter();
		tableFilter.setTableName("T026X");
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setProductPrefix(productPrefix);
		tableFilter.setTableSubset(subset);
		
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("026").getTableRows(environment,tableFilter);


		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			boolean prefixMatch = false;

			if (productPrefix == null) {
				prefixMatch = true;
			} else {
				if (productPrefix.trim().equals("*")) {
					prefixMatch = true;
				} else {
					if (productPrefix.trim().equals(
					        row.getProductPrefix().trim())) {
						prefixMatch = true;
					} else {
						prefixMatch = false;
					}
				}
			}

			if (prefixMatch) {
				retVal.addElement(row);
			}

		}

		return retVal;
	}

	
	public Vector<Row> getRowsFromT065E(String companyCode, String subset)
	        throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(subset);
		return environment.getTableDescMgr().getTableDescriptor("065").getTableRows(environment,tableFilter);
		
	}
}
