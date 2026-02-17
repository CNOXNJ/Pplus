package com.csc.fsg.life.xg.copybook.install;

import java.io.*;
import java.sql.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.tools.copybook.model.*;
import com.csc.fsg.life.tools.copybook.parser.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.*;

public class CIFtpDriver {

	private static final Log log = LogFactory.getLog(CIFtpDriver.class);
	private File copybookList = null;
	private CopybookFTPer cbFTPer = null;
	private String copybooktempdir = null;
	private String copybookPath = null;
	private Library[] libraries = null;
	private int numOflibs = 0;
	private boolean deleteDirOnExit = false;
	private File copybookTempDir = null;
	private final String envKey;

	public CIFtpDriver(String envKey) {

		this.envKey = envKey;
	}
	public static void main(String args[]) {
		try {
			if (args.length == 0) {
				log.error("System Config File was not supplied");
				System.exit(0);
			}
			if (args.length > 1) {
				log.error("More than one parameter was supplied");
				System.exit(0);
			}
			CIFtpDriver ciDriver = new CIFtpDriver("DB2");
			ciDriver.process();

		} catch (Exception e) {
			log.error("", e);
		}
		System.exit(0);
	}

	private void process() throws Exception {
		try {
			// create the file to access the copybook list to be interpreted

			getConfigValues();

			// verify if the copybook list file can be read
			if (!copybookList.canRead()) {
				log.warn("Can't read the Copybook List File");
			}

			// verify if the copybook list file is actually a File, if it is
			// that means it is a file with a list of copybooks to FTP from the
			// mainframe.
			else if (copybookList.isFile()) {
				cbFTPer = new CopybookFTPer();
				processCopybookList(copybookList);
			}

			// Else, it is a directory so process all copybooks in that
			// directory.
			else {
				// System.out.println("Copybook List File is not a File");
				processCopybookListFromPC(copybookList, copybookList.getName());
				// System.out.println("\n\t********PROCESSED ALL THE
				// COPYBOOKS******\n");
			}
		} catch (NullPointerException npE) {
			log.error("Exception creation of Copybook List File", npE);
		}
	}

	/**
	 * Reads each copybook entry within the Copybook List File and triggers the
	 * creation of the Field Definition Entries which are passed over to the
	 * inserted into the Copybook Interpreter DataBase.
	 *
	 * @param copybookList - (File) A file which contains a list of the
	 *        copybooks to be processed though the copybook interpreter
	 */
	private void processCopybookList(File copybookList) throws Exception {
		
		FileReader cpyListFileReader = null; 
		BufferedReader cpyListBufReader = null;
		
		try {
			// Instantiate a File Reader and Buffer Reader for the copybook list
			cpyListFileReader = new FileReader(copybookList);
			cpyListBufReader = new BufferedReader(cpyListFileReader);

			boolean processCopybook = true;
			// process each copybook until the end of the copybook list is
			// reached

			if (cbFTPer.initialSetupOK()) {
				while (processCopybook) {
					try {
						String copybook = cpyListBufReader.readLine();
						// if the end of the copybook list is reached, end
						// processing
						if (copybook == null) {
							// display copybook list interpretation completed
							processCopybook = false;
						} else {
							// if the path and name of the copybook exist and
							// the first
							// character is not a # symbol, interpret the
							// copybook
							copybook = copybook.trim();
							if ((copybook.length() > 0)
									&& (copybook.charAt(0) != '#')) {
								try {
									// create the Field Definitions for the
									// copybook
									log.info("Processing Copybook: " + copybook);

									boolean copybookfound = false;

									for (int i = 0; i < numOflibs; i++) {

										copybookfound = getCopybook(copybook,
												libraries[i].getName());

										if (copybookfound) {
											FieldDefinitionEntry[] fde = this
													.createFieldDefinitions(copybookPath,libraries[i].getSystem().trim());
											String copybookName = fde[0]
													.getCopybookName();

//											int copybook_ID = storeCopybookDescription(
//													copybookName, libraries[i]);

											// store Field Definition Entries
											// into Copybook Interpreter Table
											storeFieldDefinitions(copybookName,libraries[i].getSystem().trim(),fde);

											log.info("Processed Successfully: " + copybook);
											break;

										}
										log.warn("NOT FOUND " + copybook
												+ " LIBRARY "
												+ libraries[i].getName());
									}

									if (!copybookfound) {
										log.error("Copybook "
												+ copybook
												+ " could not be parsed due to reason = "
												+ cbFTPer.getFailureReason());
										cbFTPer.clearFailureReason();
									}
								} catch (CopybookInterpreterException ciE) {
									log.error("Exception while interpreting copybook: "
											+ copybook, ciE);
								} catch (DataBaseException dbE) {
									log.error("Exception updating Tables for copybook "
											+ copybook, dbE);
								}
							}
						}

					} catch (IOException ioE) {
						log.error("Exception on read of Copybook List File", ioE);
					}
				}

				cbFTPer.quit();

				if (deleteDirOnExit) {
					removeDir();
				}

			}
		} catch (FileNotFoundException fnfE) {
			log.error("Exception on instansiation of File Reader for Copybook List File", fnfE);
		} catch (Exception e) {
			throw e;
		} finally {
			FileUtil.safeClose(cpyListBufReader);
			FileUtil.safeClose(cpyListFileReader); 
		}
	}

	/**
	 * Import all copybooks in the specified directory into XMLGateway.
	 */
	public void processCopybookListFromPC(File copybookList, String systemName)
			throws CopybookInterpreterException {
		File[] allFiles = copybookList.listFiles();
		for (int i = 0; i < allFiles.length; i++) {
			File copybook = allFiles[i];

			if (!copybook.isFile())
				continue;

			processCopybookPC(copybook, systemName, null,true);
		}
	}

	/**
	 * Imports the specified copybook file into XMLGateway.
	 * @param isAdd
	 */
	public void processCopybookPC(File copybook, String systemName, String desc, boolean isAdd)
			throws CopybookInterpreterException {
			// create the Field Definitions for the copybook
			log.info("Processing Copybook: " + copybook.getName());

//            // Store a copy of the Copybook file to the Copybooks directory
//			EnvironmentInitializer envInstance = EnvironmentInitializer.getInstance(envKey);
//            File targetDir = new File(envInstance.getSourceCopybooksDir()+File.separator+systemName);
//			targetDir.mkdirs();
//			String copybookName = FileUtil.getName(copybook.getName());
//			FileUtil.copy(copybook,targetDir+File.separator+copybookName+".CPY");

			String copybookName = FileUtil.getName(copybook.getName());
			// Parse copybook into FieldDefinitionEntry objects.
			FieldDefinitionEntry[] fde = this.createFieldDefinitions(copybook
					.getAbsolutePath(),systemName);

//			Library library = new Library();
//			library.setSystem(systemName);
//			library.setDescription(desc);
//
//			int copybook_ID = storeCopybookDescription(copybookName, library);

			// store Field Definition Entries into Copybook Interpreter Table
			storeFieldDefinitions(copybookName,systemName, fde);

			log.info("Processed Successfully: " + copybook);
//		catch (XGException e) {
//		    System.out.println("Unable to Save a Text version of the copybook");
//		    throw new CopybookInterpreterException(e.getMessage());
//        }
	}

	/**
	 * Create the Field Definition Vector by utilizing the Copybook Interpreter
	 * package.
	 *
	 * @param copybook - (File) A File which contains the copybook to be
	 *        interpreted.
	 * @return (FieldDefintionEntry[]) - A array which contains the Field
	 *         Definition Entries definedin the copybook parameter.
	 */
	private FieldDefinitionEntry[] createFieldDefinitions(String copybook, String systemName)
			throws CopybookInterpreterException {
		File copybookFile = new File(copybook);
		// Verify if Copybook File can be read
		if (!copybookFile.canRead()) {
			log.error("Can't read Copybook File," + copybook);
			return null;
		}
		// verify if Copybook is actually a file
		if (!copybookFile.isFile()) {
			log.error("Copybook File is not a File," + copybook);
			return null;
		}


        // DEFAULT SOURCE PATHS FOR INCLUDED COPYBOOKS...i.e., 'COPY' STATEMENTS
        // INCLUDED COPYBOOKS SHOULD BE STORED IN THE SERVER' XMLG WORK FOLDER/SOURCECOPYBOOKS
        // OR LOAD THE INCLUDED COPYBOOK FIRST
        // THIS IS JUST A WORK-AROUND FOR INCLUDED COPYBOOKS SUPPORT !!!! NEED A PERMANENT FIX !!!
        EnvironmentInitializer envInstance = EnvironmentInitializer.getInstance(envKey);
        File sourceCopyboooksDir = new File(envInstance.getSourceCopybooksDir()+File.separator+systemName);
        sourceCopyboooksDir.mkdirs();

        // instantiate the Copybook Interpreter
        List<File> sourcepathList = new ArrayList<File>();
        sourcepathList.add(sourceCopyboooksDir);

		CopybookInterpreter copybookInterpreter = new CopybookInterpreter(sourcepathList);
		// create the Field Definitions Entries for the copybook
		FieldDefinitionEntry[] fde = copybookInterpreter
				.interpretCopybook(copybookFile);
		// return the Field Defintion Entry Vector
		return fde;
	}

	/**
	 * Deletes all the existing entries of the Field Definition Entries for the
	 * copybook and inserts the new entries into the Copybook Interpreter Table
	 * (CIPTBL).
	 *
	 * @param copybookName - (String) - Name of copybook the Field Definitions
	 *        Entries were created for.
	 * @param fde - (FieldDefinitionEntry[]) - An array of Field Definition
	 *        Entries defined in a copybook to be loaded into CIPTBL.
	 */
	private void storeFieldDefinitions(String copybookName,String systemName, FieldDefinitionEntry[] fde) {

		CIPTBL ciptbl = new CIPTBL(envKey);

		// UNCOMMENT FOLLOWING FOR SAVING TO DATABASE
		// ciptbl.addFieldEntries(copybook_ID, fde);

		// UNCOMMENT FOR XML VERSION
//		 ciptbl.deleteCopybookXML(copybook_ID);
		 ciptbl.saveFieldEntriesToXML(copybookName, systemName, fde);
	}

//	private int storeCopybookDescription(String copybookName, Library library)
//			throws SQLException, DataBaseException {
//
//		CIPDEF cipdef = new CIPDEF(envKey);
//		int dsrcId = cipdef.selectCopybookDescRecord(copybookName, library.getSystem());
//		if (dsrcId == -1)
//			return cipdef.storeCopybookDescription(copybookName, library);
//		return dsrcId;
//	}

	private void getConfigValues() throws Exception {


		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
		Map<String, String> mfLibList = envMgr.getMainframeLibraryList();

		libraries = new Library[numOflibs];

		for (int i = 0; i < numOflibs; i++) {

			libraries[i] = new Library();
			libraries[i].setName(mfLibList.get("name"));
			libraries[i].setSystem(mfLibList.get("SYSTEM"));
			libraries[i].setDescription(mfLibList.get("DESCRIPTION"));

		}

		String copybookListpath = envMgr.getCopybookListFile();

		copybookList = new File(copybookListpath);

		long millisec = System.currentTimeMillis();

		java.util.Date todaysDate = new java.util.Date(millisec);
		Time todaysTime = new Time(millisec);

		copybooktempdir = envMgr.getCopybookTempDir();
		String timeString = todaysTime.toString();
		timeString = timeString.replace(':', '-');

		copybookTempDir = new File(copybooktempdir + File.pathSeparator + "DATE"
				+ todaysDate.toString() + "TIME" + timeString);

		if (copybookTempDir.mkdirs()) {
			log.info("Temp Directory = " + copybookTempDir);
		} else {
			throw new Exception("Unable to create temp directory = "
					+ copybookTempDir);
		}

		deleteDirOnExit = true;
	}

	private boolean getCopybook(String cbkname, String mframeDs) {

		copybookPath = copybookTempDir.toString() + "\\" + cbkname;

		String pds = "'" + mframeDs + "(" + cbkname + ")" + "'";

		return cbFTPer.getCopybook(copybookPath, pds);

	}

	private void removeDir() throws Exception {

		if (delete(copybookTempDir.toString())) {
			log.info("Temp directory " + copybookTempDir
					+ " sucessfully deleted");
		} else {
			log.info("Delete failed for temp directory " + copybookTempDir);
		}
	}

	public boolean delete(String dirname) {
		try {
			File file = new File(dirname);

			if (file.isDirectory()) {
				String[] allfiles = file.list();

				for (int i = 0; i < allfiles.length; i++) {
					String filename = dirname + File.separator + allfiles[i];

					boolean flag = delete(filename);

					if (!flag) {
						return false;
					}
				}

				return file.delete();
			}
			if (file.isFile())
				return file.delete();
			return false;
		} catch (Exception e) {
			log.error("", e);
			return false;
		}
	}
}
