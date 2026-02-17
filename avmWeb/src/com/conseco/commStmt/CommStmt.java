package com.conseco.commStmt;

import java.io.File;
import java.io.FileWriter;
import java.util.Calendar;

public class CommStmt {
	public static boolean LOCAL_RUN = false; // true false;
//	private static String serverRootDirectory = "/move/wsphere/pplusfiles";
	private static String serverRootDirectory = "C:\\Abhishek_CNO\\StatementGenration\\StatementGen6";

	/**
	 * Performance Plus and DSS Commission Statement PDF generation main driver class
	 * Written by Steve Keller starting on 9/15/2009
	 * 
	 * Note: this project uses the free iText library for PDF creation
	 */
	public static void main(String[] args) {
		if (CommStmt.LOCAL_RUN) {
			(new CommStmtTimer()).run();
		} else {
			CommStmtTimer.setTimer();
		}
	}

	public static String getInputDirectory() {
		String inputRootDirectory = File.separator + "input";

		String inputDirectory = inputRootDirectory;
		if (!CommStmt.LOCAL_RUN) {
			inputDirectory = CommStmt.serverRootDirectory + inputRootDirectory;
		}

		return inputDirectory;
	}

	public static String getOutputDirectory() {
		String outputRootDirectory = File.separator + "output";

		String outputDirectory = outputRootDirectory;
		if (!CommStmt.LOCAL_RUN) {
			outputDirectory = CommStmt.serverRootDirectory + outputRootDirectory;
		}

		return outputDirectory;
	}

	public static void mainProcess() {
		String inputDirectory = CommStmt.getInputDirectory();
		String outputDirectory = CommStmt.getOutputDirectory();

		try {
			FileHandler.makeDirectory(inputDirectory);
			boolean runOnce = false;
			while (CommStmt.generateStatements(inputDirectory, outputDirectory)) {
				runOnce = true;
			}
			if (runOnce) {
				File file = new File(outputDirectory + File.separator + "run.done");
				if (!file.exists()) {
					file.createNewFile();
				}
			}
		}
		catch (Throwable t) {
			System.err.println("CommStmt: " + t.getMessage());
			t.printStackTrace();
		}
	}

	public static boolean generateStatements(String inputDirectory, String outputDirectory) throws Throwable {
		Calendar startTime = Calendar.getInstance();
		FileHandler fileHandler = new FileHandler();

		// try P+ statements first and then DSS to see if we have any input, if not, get out
		String system = "pps";
		fileHandler.setParameters(system, inputDirectory);
		if (!fileHandler.hasInput(6)) {
			system = "dss";
			fileHandler.setParameters(system, inputDirectory);
			if (!fileHandler.hasInput(6)) {
				system = "dsv";
				fileHandler.setParameters(system, inputDirectory);
				if (!fileHandler.hasInput(6)) {
					System.out.println("CommStmt: No (more) system input found");
					CleanUpStmts.cleanUp(outputDirectory);
					CleanUpStmts.cleanUp(inputDirectory);
					return false;
				}
			}
		}
		System.out.println("CommStmt: " + system + " is starting");

		FileHandler.makeDirectory(outputDirectory);
		String outputPath = outputDirectory + File.separator;

		if (FileHandler.isRunning(outputPath, system)) {
			System.out.println("CommStmt is already running.  Try again later.");
			return false;
		}

		String printDirectory = outputPath + "ITPrint";
		FileHandler.makeDirectory(printDirectory);
		printDirectory += File.separator;
		FileHandler.makeDirectory(printDirectory + "Manual");
		FileHandler.makeDirectory(printDirectory + "Trifold");

		StringBuffer filenetDirectory = new StringBuffer(outputPath); 
		filenetDirectory.append("FileNet");
		FileHandler.makeDirectory(filenetDirectory.toString());
		filenetDirectory.append(File.separator);

		FileHandler.makeDirectory(outputPath + "Bizlink");

		int fileCount = 0;
		int batchNumber = 1;
		String stmtDate = "";
		boolean endOfFile = false;
		StringBuffer bizlinkDirectory = new StringBuffer(outputPath);
		String batchDirectory = null;
		String batchName = null;
		FileWriter writerFileNet = null;
		String batchCompany = null;

		while (!endOfFile) {
			CS01record cs01Rec = fileHandler.readCS01File();
			if (cs01Rec == null) {
				endOfFile = true;
			} else {
				Agent agent = new Agent(cs01Rec, fileHandler);
				AgentStmt agentStmt = new AgentStmt();
				String fileName = agent.getFileName();

				if ((batchName == null) || (!batchCompany.equals(agent.getCompany()))) {
					if (batchName != null) {
						FileHandler.writeBatchEOB(batchName, filenetDirectory.toString(), fileCount, batchNumber, writerFileNet);
						batchNumber = 1;
						fileCount = 0;
					}
					stmtDate = agent.getStatementDate(false);
					batchCompany = agent.getCompany();
					bizlinkDirectory = new StringBuffer(outputPath);

					bizlinkDirectory.append("Bizlink" + File.separator);
					bizlinkDirectory.append(batchCompany);
					FileHandler.makeDirectory(bizlinkDirectory.toString());

					bizlinkDirectory.append(File.separator);
					bizlinkDirectory.append(stmtDate.substring(0, 4));
					FileHandler.makeDirectory(bizlinkDirectory.toString());

					bizlinkDirectory.append(File.separator);
					bizlinkDirectory.append(stmtDate.substring(4, 6));
					FileHandler.makeDirectory(bizlinkDirectory.toString());

					bizlinkDirectory.append(File.separator);
					bizlinkDirectory.append(stmtDate.substring(6));
					FileHandler.makeDirectory(bizlinkDirectory.toString());

					batchName = FileHandler.getBatchName(system, agent.getCompany(), batchNumber);
					batchDirectory = filenetDirectory.toString() + batchName;
					FileHandler.makeDirectory(batchDirectory);
					CleanUpStmts.emptyDirectory(batchDirectory);
					writerFileNet = new FileWriter(batchDirectory + File.separator + "transact.dat");
				}

				int pages = agentStmt.createAgentStmt(bizlinkDirectory.toString() + File.separator + fileName, fileHandler, agent);
				FileHandler.copyFile(bizlinkDirectory.toString(), batchDirectory, fileName);

				// if we need to print this PDF, write out the copy command to the print command file
				if (agent.getStatementIndicator().equals("A")) {
					if (pages > 10) {
						FileHandler.copyFile(bizlinkDirectory.toString(), printDirectory + "Manual", fileName, agent.getCompany() + "_" + fileName);
					} else {
						FileHandler.copyFile(bizlinkDirectory.toString(), printDirectory + "Trifold", fileName, agent.getCompany() + "_" + fileName);
					}
				} else if (agent.getStatementIndicator().equals("M")) {
					FileHandler.copyFile(bizlinkDirectory.toString(), printDirectory + "Manual", fileName, agent.getCompany() + "_" + fileName);
				}

				writerFileNet.write(agent.getFileNetCompanyType() + ":" + agent.getAgentID() + ",STMT," + 
				 agent.getCompany() + "," + agent.getFileNetAgentName() + "," + agent.getTaxID() + "," + 
				 agent.getStatementDate(true) + "," + agent.getAgency() + ",application/pdf;name=\"" + fileName + "\"::" + 
				 fileName + "\r\n");
				fileCount++;
				if (fileCount > 998) {
					batchNumber = FileHandler.writeBatchEOB(batchName, filenetDirectory.toString(), fileCount, batchNumber, writerFileNet);
					fileCount = 0;
					batchName = FileHandler.getBatchName(system, agent.getCompany(), batchNumber);
					batchDirectory = filenetDirectory.toString() + batchName;
					FileHandler.makeDirectory(batchDirectory);
					CleanUpStmts.emptyDirectory(batchDirectory);
					writerFileNet = new FileWriter(batchDirectory + File.separator + "transact.dat");
				}
			}
		}

		FileHandler.writeBatchEOB(batchName, filenetDirectory.toString(), fileCount, batchNumber, writerFileNet);
		FileHandler.notifyBizlink(outputPath, system, stmtDate);
		FileHandler.notifyFileNet(filenetDirectory.toString(), system);

		Calendar endTime = Calendar.getInstance();
		double duration = (endTime.getTimeInMillis() - startTime.getTimeInMillis()) / 1000D;
		System.out.println("CommStmt: " + system + " done successfully - duration=" + duration + " seconds.");
		fileHandler.doneRunning(outputPath);
		return true;
	}
}
