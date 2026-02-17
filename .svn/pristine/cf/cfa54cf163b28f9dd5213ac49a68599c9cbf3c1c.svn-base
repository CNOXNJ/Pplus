/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T021X;

/*
 * Program : To create fund edits Written By : Tushar Gadhave Date : 07/20/01
 * Description : Use this class if you decide to change any logic in
 * FUND_NUMBER_XXX class. so no need to go to every class and make modification
 */

import java.io.*;

import com.csc.fsg.life.exceptions.WrapperException;

/**
 * Class CreateEdits
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CreateEdits {

	/**
	 * Constructor CreateEdits
	 */

	CreateEdits() {

		FileOutputStream file = null;
		String[] fileNames = { "OFFER_AGE_DUR_", "MAX_OFFER_PCT_",
		        "MINIMUM_AMT_" };

		for (int i = 1; i <= 50; i++) {
			String strId = "" + i;

			if (strId.length() == 1) {
				strId = "0" + strId;
			}

			for (int j = 0; j < 3; j++) {
				String FileName = fileNames[j] + strId;

				try {
					file = new FileOutputStream(FileName + ".java");
					StringBuffer fileToSend = new StringBuffer(2000);

					fileToSend
					        .append("package com.csc.fsg.life.pw.common.rules.T021X;   \n ");
					fileToSend.append("/**    \n ");
					fileToSend.append(" * @author Tushar Gadhave    \n ");
					fileToSend.append(" * @07/31/2001    \n ");
					fileToSend
					        .append(" * Generated using class CreateEdits.java    \n ");
					fileToSend.append(" */    \n ");
					fileToSend.append("   \n ");
					fileToSend
					        .append("import com.csc.fsg.life.pw.common.rules.*;   \n ");
					fileToSend.append("   \n ");
					fileToSend.append("public class ");
					fileToSend.append(FileName);
					fileToSend.append(" extends DoubleRule {   \n ");
					fileToSend.append("   \n ");
					fileToSend.append(" private String table;   \n ");
					fileToSend.append(" private String column;   \n ");
					fileToSend.append("   \n ");
					fileToSend.append(" public ");
					fileToSend.append(FileName);
					fileToSend
					        .append(" ( String table, String column ) { super( table, column ); this.table=table; this.column=column; }   \n ");
					fileToSend.append("   \n ");
					fileToSend
					        .append(" public boolean check( int row, IDataAccess da ) throws Exception {   \n ");
					fileToSend.append("     super.check( row, da );   \n ");
					fileToSend
					        .append("     CHECK_EDITS chkCol = new CHECK_EDITS(table, column);   \n ");
					fileToSend
					        .append("     return chkCol.check( row, da, _column);   \n ");
					fileToSend.append(" }   \n ");
					fileToSend.append("}   \n ");

					file.write(fileToSend.toString().getBytes());
				} catch (Exception e) {
					throw WrapperException.wrap(e);
				}
			} // for
		}
		file = null;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(String args[]) {
		// CreateEdits f = new CreateEdits();
	}
}
