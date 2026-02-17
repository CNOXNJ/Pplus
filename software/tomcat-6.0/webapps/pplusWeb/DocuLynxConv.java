package com.keller.stmt;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

public class DocuLynxConv {
	public static Map<String, Integer> counts;

	public static void main(String[] args) {
		try {
			counts = new HashMap<String, Integer>();
			String path = ".";
			String indexFile = path + File.separator + args[0];
			FileReader ixFile = new FileReader(indexFile);
			readFile(ixFile, path);
			ixFile.close();

			Iterator<String> companies = counts.keySet().iterator();
			while (companies.hasNext()) {
				String company = companies.next();
				Integer count = counts.get(company);
				System.out.println(company + ":" + count.intValue() + ".");
			}
		}
		catch (Throwable t) {
			System.out.println("Error:" + t.getMessage() + ".");
			t.printStackTrace();
		}
	}

	private static void readFile(FileReader ixFile, String path) throws Throwable {
		int count = 0;
		char cbuf1[] = new char[188];
		char cbuf2[] = new char[1000];
		int j = 0;
		boolean lastRec = false;

		do {
			int chars = ixFile.read(cbuf1);
			if (chars < 188) {
				System.out.println("Last Line Chars" + chars + ".");
				for (int i = 0; i < chars; i++) {
					System.out.print(cbuf1[i]);
				}
				System.out.println("");
				lastRec = true;
			}
			for (int i = 0; i < chars; i++) {
				if ((cbuf1[i] == '\r') || (cbuf1[i] == '\n')) {
					String record = (new String(cbuf2)).trim();
					if (!record.equals("")) {
						count++;
						System.out.println("line #1:" + record + ".");
						parseRecord(record, path);
					}
					cbuf2 = new char[1000];
					for (j = 0; i < chars; i++) {
						if ((cbuf1[i] == '\r') || (cbuf1[i] == '\n')) {
							if (j > 3) {
								count++;
								record = (new String(cbuf2)).trim();
								System.out.println("line #2:" + record + ".");
								parseRecord(record, path);
								cbuf2 = new char[1000];
								j = 0;
							}
						} else {
							cbuf2[j] = cbuf1[i];
							j++;
						}
					}
					System.out.println("leftover chars:" + j + ".");
				} else {
					cbuf2[j] = cbuf1[i];
					j++;
				}
			}
		} while (!lastRec);

		System.out.println("Count:" + count + ".");
	}

	private static void parseRecord(String record, String path) throws Throwable {
		StringTokenizer st = new StringTokenizer(record);

		String fileName = null;
		String reportDate = null;
		String companyCode = null;
		String paidAgent = null;
		String agency = null;
		String creationDate = null;
		String agencySystem = null;

		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			fileName = token;
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			reportDate = token.substring(14, token.length() - 1);
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			companyCode = token.substring(15, token.length() - 1);
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			agency = token.substring(10, token.length() - 1);
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			creationDate = token.substring(16, token.length() - 1);
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			agencySystem = token.substring(16, token.length() - 1);
		}
		if (st.hasMoreTokens()) {
			String token = st.nextToken();
			paidAgent = token.substring(13, token.length() - 1);
		}

		StringBuffer path2 = new StringBuffer(path);
		path2.append(File.separator);
		path2.append(companyCode);
		File file2 = new File(path2.toString());
		if (!file2.exists()) {
			file2.mkdir();
		}
		path2.append(File.separator);
		path2.append(reportDate.substring(6));
		file2 = new File(path2.toString());
		if (!file2.exists()) {
			file2.mkdir();
		}
		path2.append(File.separator);
		path2.append(reportDate.substring(0, 2));
		file2 = new File(path2.toString());
		if (!file2.exists()) {
			file2.mkdir();
		}
		path2.append(File.separator);
		path2.append(reportDate.substring(3, 5));
		file2 = new File(path2.toString());
		if (!file2.exists()) {
			file2.mkdir();
		}

		Integer count = counts.get(companyCode);
		if (count == null) {
			count = new Integer(0);
		}
		count = new Integer(count.intValue() + 1);
		counts.put(companyCode, count);

		System.out.print(companyCode);
		System.out.print(":");
		System.out.print("count:");
		System.out.print(count);
		System.out.print(":");
		System.out.print(fileName);
		System.out.print(":");
		System.out.print(reportDate);
		System.out.print(":");
		System.out.print(paidAgent);
		System.out.print(":");
		System.out.print(agency);
		System.out.print(":");
		System.out.print(creationDate);
		System.out.print(":");
		System.out.print(agencySystem);
		System.out.println(".");

		copyFile(path, path2.toString(), fileName, reportDate.substring(6) + reportDate.substring(0, 2) + reportDate.substring(3, 5) + "_" + paidAgent + ".pdf");
	}

	private static void copyFile(String inDirectory, String outDirectory, String inFileName, String outFileName) throws Throwable {
		FileInputStream inF = new FileInputStream(inDirectory + File.separator + inFileName);
		FileOutputStream outF = new FileOutputStream(outDirectory + File.separator + outFileName);
		FileChannel in = inF.getChannel();
		FileChannel out = outF.getChannel();
		in.transferTo(0, in.size(), out);
		in.close();
		out.close();
		inF.close();
		outF.close();
	}
}
