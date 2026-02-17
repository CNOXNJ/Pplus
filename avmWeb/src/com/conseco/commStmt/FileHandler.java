package com.conseco.commStmt;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.channels.FileChannel;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class FileHandler {
	private static NumberFormat batchNumberFormat = new DecimalFormat("0000");

	private String system = "";
	private String inputDirectory = "";

	private FileReader readerCS01;
	private FileReader readerCS10;
	private FileReader readerCS50;
	private FileReader readerCS99LOB;
	private FileReader readerCS99SA;
	private FileReader readerCS99TOT;

	private boolean savedCS10rec = false;
	private boolean savedCS50rec = false;
	private boolean savedCS99LOBrec = false;
	private boolean savedCS99SArec = false;
	private boolean savedCS99TOTrec = false;

	// CS10 records are all processed as they are read, so one record will suffice
	private CS10record cs10rec = new CS10record();
	// CS50 records are stored for each agent, so one record will NOT suffice
	private CS50record cs50rec;
	// CS99LOB records are stored for each agent, so one record will NOT suffice
	private CS99LOBrecord cs99LOBrec;
	// CS99SA records are stored for each agent, so one record will NOT suffice
	private CS99SArecord cs99SArec;
	// CS99TOT records are stored for each agent, so one record will NOT suffice
	private CS99TOTrecord cs99TOTrec;

	private long cs01count = 0;
	private long cs10count = 0;
	private long cs50count = 0;
	private long cs99LOBcount = 0;
	private long cs99SAcount = 0;
	private long cs99TOTcount = 0;


	public void setParameters(String system, String inputDirectory) {
		this.system = system;
		this.inputDirectory = inputDirectory + File.separator;
	}

	public CS01record readCS01File() throws Throwable {
		if (readerCS01 == null) {
			readerCS01 = new FileReader(this.inputDirectory + this.system + ".cs01.txt");
		}

		char cbuf[] = new char[428];
		int chars = readerCS01.read(cbuf);
		if (chars >= 428) {
			CS01record cs01Rec = new CS01record();
			cs01Rec.parseRec(new String(cbuf));
			cs01count++;
			return cs01Rec;
		}

		return null;
	}

	public CS10record readCS10File(Agent agent, boolean newRecord) throws Throwable {
		// for misc section, allow for a second cs10 record to be kept in memory
		if (newRecord) {
			cs10rec = new CS10record();
		}

		if (readerCS10 == null) {
			File tmpFile = new File(this.inputDirectory + this.system + ".cs10.txt");
			if (!tmpFile.exists()) {
				return null;
			}
			readerCS10 = new FileReader(this.inputDirectory + this.system + ".cs10.txt");
		}

		// read a new record because there is no saved one (at lease not one worth keeping)
		if (!savedCS10rec) {
			char cbuf[] = new char[499];
			int chars = readerCS10.read(cbuf);
			if (chars >= 499) {
				cs10rec.parseRec(new String(cbuf));
				cs10count++;
				savedCS10rec = true;
			} else {
				// end of file is no record saved or returned
				savedCS10rec = false;
				return null;
			}
		}

		// if this record is for same agent, return it and set saved flag to no
		if (cs10rec.getCompanyCode().trim().equals(agent.getCompany())
		 && cs10rec.getAgencyID().trim().equals(agent.getAgency())
		 && cs10rec.getAgentID().trim().equals(agent.getAgentID())) {
			savedCS10rec = false;
			return cs10rec;
		}

		// by default, we have no record to return
		return null;
	}

	public CS50record readCS50File(String company, String agency, String agentID) throws Throwable {
		if (readerCS50 == null) {
			File tmpFile = new File(this.inputDirectory + this.system + ".cs50.txt");
			if (!tmpFile.exists()) {
				return null;
			}
			readerCS50 = new FileReader(this.inputDirectory + this.system + ".cs50.txt");
		}

		// read a new record because there is no saved one (at lease not one worth keeping)
		if (!savedCS50rec) {
			char cbuf[] = new char[110];
			int chars = readerCS50.read(cbuf);
			if (chars >= 110) {
				cs50rec = new CS50record();
				cs50rec.parseRec(new String(cbuf));
				cs50count++;
				savedCS50rec = true;
			} else {
				// end of file is no record saved or returned
				savedCS50rec = false;
				return null;
			}
		}

		// if this record is for same agent, return it and set saved flag to no
		if (cs50rec.getCompanyCode().equals(company)
		 && cs50rec.getAgencyID().equals(agency)
		 && cs50rec.getAgentID().equals(agentID)) {
			savedCS50rec = false;
			return cs50rec;
		}

		// by default, we have no record to return
		return null;
	}

	public CS99LOBrecord readCS99LOBFile(String company, String agency, String agentID) throws Throwable {
		if (readerCS99LOB == null) {
			File tmpFile = new File(this.inputDirectory + this.system + ".cs99bc.txt");
			if (!tmpFile.exists()) {
				return null;
			}
			readerCS99LOB = new FileReader(this.inputDirectory + this.system + ".cs99bc.txt");
		}

		// read a new record because there is no saved one (at lease not one worth keeping)
		if (!savedCS99LOBrec) {
			char cbuf[] = new char[199];
			int chars = readerCS99LOB.read(cbuf);
			if (chars >= 199) {
				cs99LOBrec = new CS99LOBrecord();
				cs99LOBrec.parseRec(new String(cbuf));
				cs99LOBcount++;
				savedCS99LOBrec = true;
			} else {
				// end of file is no record saved or returned
				savedCS99LOBrec = false;
				return null;
			}
		}

		// if this record is for same agent, return it and set saved flag to no
		if (cs99LOBrec.getCompanyCode().equals(company)
		 && cs99LOBrec.getAgencyID().equals(agency)
		 && cs99LOBrec.getAgentID().equals(agentID)) {
			savedCS99LOBrec = false;
			return cs99LOBrec;
		}

		// by default, we have no record to return
		return null;
	}

	public CS99SArecord readCS99SAFile(String company, String agency, String agentID) throws Throwable {
		if (readerCS99SA == null) {
			File tmpFile = new File(this.inputDirectory + this.system + ".cs99sa.txt");
			if (!tmpFile.exists()) {
				return null;
			}
			readerCS99SA = new FileReader(this.inputDirectory + this.system + ".cs99sa.txt");
		}

		// read a new record because there is no saved one (at lease not one worth keeping)
		if (!savedCS99SArec) {
			char cbuf[] = new char[153];
			int chars = readerCS99SA.read(cbuf);
			if (chars >= 153) {
				cs99SArec = new CS99SArecord();
				cs99SArec.parseRec(new String(cbuf));
				cs99SAcount++;
				savedCS99SArec = true;
			} else {
				// end of file is no record saved or returned
				savedCS99SArec = false;
				return null;
			}
		}

		// if this record is for same agent, return it and set saved flag to no
		if (cs99SArec.getCompanyCode().equals(company)
		 && cs99SArec.getAgencyID().equals(agency)
		 && cs99SArec.getAgentID().equals(agentID)) {
			savedCS99SArec = false;
			return cs99SArec;
		}

		// by default, we have no record to return
		return null;
	}

	public CS99TOTrecord readCS99TOTFile(String company, String agency, String agentID) throws Throwable {
		if (readerCS99TOT == null) {
			File tmpFile = new File(this.inputDirectory + this.system + ".cs99pe.txt");
			if (!tmpFile.exists()) {
				return null;
			}
			readerCS99TOT = new FileReader(this.inputDirectory + this.system + ".cs99pe.txt");
		}

		// read a new record because there is no saved one (at lease not one worth keeping)
		if (!savedCS99TOTrec) {
			char cbuf[] = new char[312];
			int chars = readerCS99TOT.read(cbuf);
			if (chars >= 312) {
				cs99TOTrec = new CS99TOTrecord();
				cs99TOTrec.parseRec(new String(cbuf));
				cs99TOTcount++;
				savedCS99TOTrec = true;
			} else {
				// end of file is no record saved or returned
				savedCS99TOTrec = false;
				return null;
			}
		}

		// if this record is for same agent, return it and set saved flag to no
		if (cs99TOTrec.getCompanyCode().equals(company)
		 && cs99TOTrec.getAgencyID().equals(agency)
		 && cs99TOTrec.getAgentID().equals(agentID)) {
			savedCS99TOTrec = false;
			return cs99TOTrec;
		}

		// by default, we have no record to return
		return null;
	}

	public void printCounts() {
		System.out.println("CS01 count     : " + cs01count);
		System.out.println("CS10 count     : " + cs10count);
		System.out.println("CS50 count     : " + cs50count);
		System.out.println("CS99LOB count  : " + cs99LOBcount);
		System.out.println("CS99SA count   : " + cs99SAcount);
		System.out.println("CS99TOT count  : " + cs99TOTcount);
	}

	public static void makeDirectory(String directory) {
		File dir = new File(directory);
		if (!dir.mkdir()) {
			System.out.println("create directory error: " + directory + ".");
		}
	}

	public static void copyFile(String inDirectory, String outDirectory, String fileName) throws Throwable {
		FileHandler.copyFile(inDirectory, outDirectory, fileName, fileName);
	}

	public static void copyFile(String inDirectory, String outDirectory, String inFileName, String outFileName) throws Throwable {
		FileChannel in = new FileInputStream(inDirectory + File.separator + inFileName).getChannel();
		FileChannel out = new FileOutputStream(outDirectory + File.separator + outFileName).getChannel();
		in.transferTo(0, in.size(), out);
		in.close();
		out.close();
	}

	public static boolean renameFile(String directory, String inFileName, String outFileName) throws Throwable {
		FileHandler.copyFile(directory, directory, inFileName, outFileName);
		return FileHandler.deleteFile(directory, inFileName);
	}

	public static boolean deleteFile(String directory, String fileName) throws Throwable {
		File file = new File(directory + File.separator + fileName);
		if (file.exists()) {
			return file.delete();
		}
		return true;
	}

	public static int writeBatchEOB(String batchName, String outputPath, int fileCount, int batchNumber, FileWriter writerFileNet1) throws Throwable {
		writerFileNet1.close();

		FileWriter writerFileNet = new FileWriter(outputPath + batchName + ".eob");
		writerFileNet.write(batchName + " " + fileCount + " " + fileCount + "\r\n");
		writerFileNet.close();

		return batchNumber + 1;
	}

	public static void notifyBizlink(String outputPath, String system, String statementDate) throws Throwable {
		FileWriter writerBizlink = new FileWriter(outputPath + "Bizlink" + File.separator + system + "_" + statementDate + ".eob");
		writerBizlink.write(system + " commission statements done for date " + statementDate + "\r\n");
		writerBizlink.close();
	}

	public static void notifyFileNet(String outputPath, String system) throws Throwable {
		FileWriter writerFileNet = new FileWriter(outputPath + system + ".filenet.done");
		writerFileNet.write(system + " commission statements done for this batch\r\n");
		writerFileNet.close();
	}

	public static String getBatchName(String system, String company, int batchNumber) {
		StringBuffer sb = new StringBuffer();
		if(system.equalsIgnoreCase("pps")) {
			sb.append("PPlus");
		} else if(system.equalsIgnoreCase("dsv")) {
			sb.append("DSV");
		} else {
			sb.append("DSS");
		}
		sb.append(company);
		sb.append("B");
		sb.append(batchNumberFormat.format(batchNumber));
		return sb.toString();
	}

	public static boolean isRunning(String outputPath, String system) throws Throwable {
		// check to see if the process is already running
		String fileName = outputPath + "running.txt";
		File file = new File(fileName);
		if (!file.createNewFile()) {
			return true;
		}

		// check to see if the PDF moving process is running
		fileName = outputPath + "moving.txt";
		file = new File(fileName);
		if (file.createNewFile()) {
			FileHandler.deleteFile(outputPath, "moving.txt");
		} else {
			return true;
		}

		// if nothing is running, we are ready to go
		return false;
	}

	public void doneRunning(String outputPath) throws Throwable {
		// print file read counts
		this.printCounts();

		// create done file to avoid program loop
		File file1 = new File(this.inputDirectory + this.system + ".done.txt");
		file1.createNewFile();

		// delete the "running" file so the process can run again for other system
		File file2 = new File(outputPath + "running.txt");
		if (file2.exists()) {
			file2.delete();
		}

		this.closeFiles();
	}

	public boolean hasInput(int expectedCount) throws Throwable {
		File file1 = new File(this.inputDirectory + this.system + ".done.txt");
		if (file1.exists()) {
			return false;
		}

		int fileCount = 0;
		File file2 = new File(this.inputDirectory + this.system + ".cs01.txt");
		if (file2.exists()) {
			fileCount++;
		}
		file2 = new File(this.inputDirectory + this.system + ".cs10.txt");
		if (file2.exists()) {
			fileCount++;
		}
		file2 = new File(this.inputDirectory + this.system + ".cs50.txt");
		if (file2.exists()) {
			fileCount++;
		}
		file2 = new File(this.inputDirectory + this.system + ".cs99bc.txt");
		if (file2.exists()) {
			fileCount++;
		}
		file2 = new File(this.inputDirectory + this.system + ".cs99pe.txt");
		if (file2.exists()) {
			fileCount++;
		}
		file2 = new File(this.inputDirectory + this.system + ".cs99sa.txt");
		if (file2.exists()) {
			fileCount++;
		}
		if (fileCount == expectedCount) {
			return true;
		}

		return false;
	}

	private void closeFiles() throws Throwable {
		if (readerCS01 != null) {
			readerCS01.close();
		}
		if (readerCS10 != null) {
			readerCS10.close();
		}
		if (readerCS50 != null) {
			readerCS50.close();
		}
		if (readerCS99LOB != null) {
			readerCS99LOB.close();
		}
		if (readerCS99SA != null) {
			readerCS99SA.close();
		}
		if (readerCS99TOT != null) {
			readerCS99TOT.close();
		}
	}
}
