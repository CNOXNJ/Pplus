package com.csc.fsg.life.tools.xml;

import java.io.*;

/**
 * The Class XMLByteCounter.
 */
public class XMLByteCounter {

	private static String lineEnd = System.getProperty("line.separator");

	/**
	 * The main method.
	 * 
	 * @param args the arguments
	 * @throws Exception the exception
	 */
	public static void main(String[] args) throws Exception {

		if (args[0] == null) {
			System.out.println("File Name must be specified.");
			return;
		}
		BufferedReader br = new BufferedReader(new FileReader(args[0]));
		BufferedWriter bw = new BufferedWriter(new FileWriter(args[0]
				+ ".out.txt"));

		int counter = 1;
		String lineIn = br.readLine();
		while (lineIn != null) {
			String count = padToSeven(counter);
			bw.write(count + ": " + lineIn + lineEnd);
			counter = counter + lineIn.trim().length();
			lineIn = br.readLine();
		}

		bw.flush();
		bw.close();
	}

	/**
	 * Pad to seven.
	 * 
	 * @param val the value
	 * @return the string
	 */
	private static String padToSeven(int val) {

		StringBuffer sb = new StringBuffer("00000000");
		String s = String.valueOf(val);
		int start = 8 - s.length();
		sb.replace(start, 8, s);
		return sb.toString();
	}
}
