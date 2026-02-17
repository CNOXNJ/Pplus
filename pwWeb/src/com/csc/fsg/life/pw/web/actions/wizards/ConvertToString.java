/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;


import com.csc.fsg.life.pw.common.util.Constants;

import java.util.*;
import java.io.*;

/* Modifications: T0091, WMABASEIXI-3501, T0120 */

/**
 * Class ConvertToString
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ConvertToString {

	/**
	 * Constructor ConvertToString
	 */

	public ConvertToString() {
	}

	/**
	 * Method hashToString
	 * 
	 * @param ht
	 * @return
	 * @throws EmptyDataException
	 */

	public String hashToString(Hashtable<String, String> ht) throws EmptyDataException {

		if ( ht == null )
			throw new EmptyDataException("No Data From Tables");
		// T0120 - return empty string if hash is empty
		if ( ht.isEmpty() )
			return new String();

		/** to sort */
		TreeMap<String, String> map = new TreeMap<String, String>(ht);

		StringBuffer toSend = new StringBuffer();

		Iterator hashKeys = map.keySet().iterator();

		try {

			while (hashKeys.hasNext()) {
				String key = (String) hashKeys.next();
				String value = map.get(key);

				if(!(key.trim().equalsIgnoreCase(""))){
					toSend = toSend.append(key + "-" + value + "\t");					
				}

			}

		} catch (java.lang.Throwable ivjExc) {
			throw new EmptyDataException("Improper Data from Tables");
		}

		return toSend.toString();

	}

	/**
	 * Method alToString
	 * 
	 * @param al
	 * @return
	 * @throws EmptyDataException
	 */

	public String alToString(ArrayList al) throws EmptyDataException {

		StringBuffer toSend = new StringBuffer("");

		try {

			if (al.isEmpty()) {
				toSend.toString();
			}
			// throw new EmptyDataException("NO Data from Tables");

			int size = al.size();

			for (int alIndex = 0; alIndex < size; alIndex++) {
				toSend.append(al.get(alIndex).toString() + "\t");
			}

		} catch (java.lang.Throwable ivjExc) {
			throw new EmptyDataException("No/Improper Data from Tables");
		}

		return toSend.toString();

	}

	/**
	 * Method vectorToString
	 * 
	 * @param v
	 * @return
	 * @throws EmptyDataException
	 */

	public String vectorToString(Vector<String> v) throws EmptyDataException {

		StringBuffer toSend = new StringBuffer("");

		try {

			if (v.isEmpty()) {
				toSend.toString();
			}
			// throw new EmptyDataException("NO Data from Tables");

			for (int vecIndex = 0; vecIndex < v.size(); vecIndex++) {
				toSend.append(v.elementAt(vecIndex).toString() + "\t");
			}

		} catch (java.lang.Throwable ivjExc) {
			throw new EmptyDataException("No/Improper Data from Tables");
		}

		return toSend.toString();

	}

	/**
	 * Method parseResults
	 * 
	 * @param res
	 * @param errorMsg
	 * @param isError
	 */

	// WMABASEIXI-3501 - improve error handling (handle -3)
	public boolean parseResults(String res, StringBuffer errorMsg)  throws Exception{

		boolean isError = false;
		BufferedReader br = null;
		String line = null;
		int tabIndex = 0;

	
		br = new BufferedReader(new StringReader(res));
		line = br.readLine();
		tabIndex = line.indexOf(Constants.HTAB);
		int errorCount = Integer.parseInt(line.substring(0, tabIndex));
		
		if ( errorCount == -1 ) {
			errorMsg.append(line.substring(tabIndex + 1));
			isError = true;
		} else if ( errorCount == -3 ) {
			errorMsg.append(res.substring(tabIndex + 1));
			isError = true;
		} else if ( errorCount > 0 ) {
			isError = true;
			int count = 0;

			while ((line = br.readLine()) != null) {
				count++;
				tabIndex = line.indexOf(Constants.HTAB);
				String erInd = line.substring(0, tabIndex).trim();

				if (!erInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE)) {
					errorMsg.append(line.substring(tabIndex + 1)+"\n");
				}
				if (count == errorCount) {
					break;
				}
			}
		}
		
		br.close();
		return isError;
	}

}
