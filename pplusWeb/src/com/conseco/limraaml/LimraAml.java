package com.conseco.limraaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

/**
 * Performance Plus and DSS LIMRA AML file processing main driver class
 * Written by Steve Keller starting on 5/21/2012
 */
public class LimraAml {
	public static boolean LOCAL_RUN = true; // true; 
	//private static String serverRootDirectory = "/move/wsphere/pplusfiles";
	private static String serverRootDirectory = "C:\\Abhishek_CNO\\limra";
	
	public static String getInputDirectory() {
		String inputRootDirectory = File.separator + "input";

		String inputDirectory = inputRootDirectory;
		if (!LimraAml.LOCAL_RUN) {
			inputDirectory = LimraAml.serverRootDirectory + inputRootDirectory;
		}

		inputDirectory = "C:\\Abhishek_CNO\\limra\\input";
		return inputDirectory;
	}

	public static void mainProcess() {
		// make sure the input directory exists
		String inputDirectory = LimraAml.getInputDirectory();
		File file = new File(inputDirectory);
		if (!file.exists()) {
			try {
				file.mkdir();
			}
			catch (Throwable t) {
				System.out.println("LimraAml: unable to create input directory:" + inputDirectory + ":" + t.getMessage() + "."); 
			}
		}

		// only allow this to run one process at a time
		try {
			if (LimraAml.isRunning()) {
				return;
			}
		}
		catch (Throwable t) {
			System.out.println("LimraAml: unable to check running process:" + t.getMessage() + "."); 
			return;
		}

		// look for files
		LimraAml.findFile(inputDirectory);

		// this process is done, so allow another to run on the next scheduled time
		LimraAml.clearRunning();
	}

	private static void clearRunning() {
		String inputDirectory = LimraAml.getInputDirectory();
		File file = new File(inputDirectory + File.separator + "amlrunning.txt");
		if (file.exists()) {
			file.delete();
		}
	}
	private static boolean isRunning() throws Throwable {
		String inputDirectory = LimraAml.getInputDirectory();
		File file = new File(inputDirectory + File.separator + "amlrunning.txt");
		if (file.exists()) {
			return true;
		}

		// if this is not already running, say this run is starting
		file.createNewFile();
		return false;
	}

	public static void findFile(String path) {
		try {
			System.out.println("LimraAml: look for a file.");

			List<String> fileList = new ArrayList<String>();
			fileList.add(path);

			while (!fileList.isEmpty()) {
				String fileName = (String) fileList.get(0);
				fileList.remove(0);
				File file = new File(fileName);

				if (file.exists()) {
					if (file.isFile()) {
						String suffix = fileName.substring(fileName.length() - 4);
						if (suffix.equalsIgnoreCase(".csv")) {
							System.out.println("LimraAml: file found:" + fileName + ".");

							ReadLimraAmlFile readFile = new ReadLimraAmlFile();
							readFile.readExcelFile(fileName, path);
							String destinationName = fileName.substring(0, fileName.length() - 4) + ".aml";

							// copy the old file to the new file
							FileChannel in = new FileInputStream(fileName).getChannel();
							FileChannel out = new FileOutputStream(destinationName).getChannel();
							in.transferTo(0, in.size(), out);
							in.close();
							out.close();

							// then delete the old file
							file.delete();

							System.out.println("LimraAml: file done:" + destinationName + ".");
						}
					} else {
						String[] list = file.list();
						for (int i = 0; i < list.length; i++) {
							fileList.add(fileName + File.separator + list[i]);
						}
					}
				}
			}
		}
		catch (Throwable t) {
			System.out.println("LimraAml: error:" + t.getMessage() + ".");
		}
	}
}
