/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.util;

import java.util.*;
import java.io.*;

/* Modifications: T0091 */

/**
 * Class UniqueNumberGenerator
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class UniqueNumberGenerator {

	public static Random randomNumber = new Random(System.currentTimeMillis());

	/**
	 * Method getUniqueNumber
	 * 
	 * @param companyCode
	 * @return
	 */

	public static String getUniqueNumber(String companyCode) {
		return companyCode + getUniqueNumber();
	}

	/**
	 * Method getUniqueNumber
	 * 
	 * @param wipId
	 * @return
	 */

	public static Long getUniqueNumber(int wipId) {

		Integer iWipId = new Integer(wipId);
		StringBuffer sb = new StringBuffer(iWipId.toString());

		sb.append(getUniqueNumber());
		return new Long(sb.toString());
	}

	/**
	 * Method getUniqueNumber
	 * 
	 * @return
	 */

	public static int getUniqueNumber() {
		return Math.abs(randomNumber.nextInt());
	}

	/**
	 * Method main
	 * 
	 * @param s
	 */

	public static void main(String[] s) {

		try {
			RandomAccessFile f = new RandomAccessFile("Unique.txt", "rw");

			for (int i = 0; i < 100; i++) {
				int value = getUniqueNumber();

				f.seek(f.length());
				f.writeInt(value);
			}
			Vector<Integer> v = new Vector<Integer>();

			f.seek(0);
			int in = f.readInt();

			while (in > 0) {
				v.addElement(new Integer(in));
				if (!(f.getFilePointer() == f.length())) {
					// _log.debug("value : "+(in=f.readInt()));
				} else {
					in = -1;
				}
			}
			RandomAccessFile fo = new RandomAccessFile("results.txt", "rw");
			Object[] val = v.toArray();

			for (int i = 0; i < val.length; i++) {
				int val1 = ((Integer) val[i]).intValue();

				for (int j = i + 1; j < val.length; j++) {
					int val2 = ((Integer) val[j]).intValue();

					if (val1 == val2) {
						fo
						        .writeBytes(("Failure " + val1 + " : " + val2 + "\n"));
					} else {
						fo
						        .writeBytes(("Success " + val1 + " : " + val2 + "\n"));
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
