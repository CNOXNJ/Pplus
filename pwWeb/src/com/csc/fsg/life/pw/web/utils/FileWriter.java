/*
 * Created on Jul 18, 2007
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.csc.fsg.life.pw.web.utils;

import java.io.*;

/**
 * @author smunigun
 *
 * TODO To change the template for this generated type comment go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
public class FileWriter {

	/**
	 * 
	 */
	public FileWriter() {
		super();
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		
//		 Main method
		
			// Stream to write file
			FileOutputStream fout;		

			try
			{
			    // Open an output stream
			    fout = new FileOutputStream ("D:\\T014X-NEW.txt");

			    PrintStream printStream = new PrintStream(fout);
			    printStream.println ("COMPANY_CODE\tSTATUTORY_CODE\tPRODUCT_CODE\tITEM_ID\tPLAN_CODE\tLOB_CODE\tMEMO_CODE\tSOURCE_CODE\tCHECK_REASON\tWITHOLDING_REASON\tDEDUCTION_CODE\tFUND_FAMILY\tFUND_NUMBER\tPOLICY_DUR_START\tPOLICY_DUR_END\tMANAGEMENT_CODE\tOCCUR_NUMBER\tDEBIT_CREDIT_IND\tGEN_LDGR_ACCT_NO\tGEN_LDGR_ACCT_NM\tPRINT_IND");
			    StringBuffer str = new StringBuffer();
			    String alphabet = "A";
			    for (int i=0;i<100000;i++){
			       printStream.println ("NEW\t001\tU2\t"+i+"\t******\t***\t**\t**\t**\t**\t**\t**\t99999999\t1\t99\t**\t1\tC\tSALESLDS\tMA ROLLOVER SALES LOADS\tN");
			    }
			    printStream.flush();
			    printStream.close();
			    fout.close();		
			}
			// Catches any error conditions
			catch (IOException e)
			{
				System.err.println ("Unable to write to file");
				System.exit(-1);
			}
			

	}
}
