package com.csc.fsg.life.tools;

import java.io.*;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 *
 * Copyright (c) 1994 - 2003 Computer Sciences Corporation,
 * all rights reserved.
 *
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the
 * voiding of applicable warranties and support services.
 */

/**
   Utility to create a manifest for a directory.  Usefull when a 
   directory fill of configuration files must be read at runtime in a
   web application.
**/
public class PackageManifestGenerator {

	/** Constant for the mainfest file name. **/
	public static final String manifestName = "PackageManifest";

	/**
	   Generates the mainfest.
	   @param packageDirectory
	   @param isRecursive
	   @exception IOException
	 */
	private void generate(String packageDirectory, boolean isRecursive) throws IOException {
		File dir = new File(packageDirectory);
		if (!dir.exists() || !dir.isDirectory())
			throw new RuntimeException("Invalid input directory: " + packageDirectory);

		File[] fileList = dir.listFiles();

		if (isRecursive) {
			// Generate manifest in all subpackages
			for (int i = 0; i < fileList.length; i++) {
				if (fileList[i].isDirectory())
					generate(fileList[i].getCanonicalPath(), true);
			}
		}

		// Generate manifest in the current package
		BufferedWriter out = new BufferedWriter(new FileWriter(dir.getCanonicalFile() + File.separator + manifestName, false));
		for (int i = 0; i < fileList.length; i++) {
			if (!fileList[i].isDirectory() && !fileList[i].getName().equals(manifestName))
				out.write(fileList[i].getName() + "\n");
		}
		out.close();
	}

	/**
	   Main entry point.  Pass -d= for the directory and -r for recurisive.
	   @param args
	 */
	public static void main(String[] args) {
		if (args.length < 1 || args.length > 2) {
			printInstructions();
			return;
		}

		String switch0 = args[0].replace('\\', File.separatorChar);
		String switch1 = null;
		if (args.length > 1)
			switch1 = args[1];

		if (!switch0.startsWith("-d=")) {
			printInstructions();
			return;
		}
		if (switch1 != null && !switch1.equals("-r")) {
			printInstructions();
			return;
		}

		try {
			PackageManifestGenerator gen = new PackageManifestGenerator();
			gen.generate(switch0.substring(3), switch1 != null);
		}
		catch (IOException e) {
			System.err.println("I/O Error building manifest: " + e.getMessage());
		}
	}

	/**
	   Display usage instructions.
	 */
	private static void printInstructions() {
		System.err.println("Execution failed.\nPlease use command-line switches: -d=DirectoryName [-r]");
	}
}
