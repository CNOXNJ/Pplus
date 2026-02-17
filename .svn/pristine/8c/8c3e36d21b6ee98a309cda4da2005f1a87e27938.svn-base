/*******************************************************************************
 * FileUtil class has few static methods like copy,getName etc.. the method copy *
 * copies a file from one location * * Creation date: (08/06/02 11:32:00 AM) *
 *
 * @author: Muralidhar R Gandham *
 * @version: 1.0 *
 ******************************************************************************/

package com.csc.fsg.life.xg.serverutils;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.exceptions.XGException;

public class FileUtil {

	private static final Log log = LogFactory.getLog(FileUtil.class);

	public static void main(String args[]) {

		// if (args.length < 2)
		// System.out.println("File I/O error!!!");
		// else {
		// System.out.println("Coping file, Please Wait...");
		// try {
		// copy(args[0], args[1]);
		// } catch (Exception e) {
		// e.printStackTrace();
		// }
		// }
		try {
			// createDirs("d:/xgexport/manosh.zip");
			// createDirs("d:\\xgexport1\\manosh.zip");
			// createDirs("d:\\xgexport2");
			// createDirs("D:/workspace");
			log.info(getName("1manosh.xml"));
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Copies contents of source file to target file.
	 * 
	 * @param sourceFile
	 * @param targetPath
	 * @throws XGException
	 */
	public static void copy(File sourceFile, String targetPath)
			throws XGException {

		File output = new File(targetPath);
		copy(sourceFile, output);
	}

	/**
	 * Copies contents of source file to target file.
	 * 
	 * @param sourceFile
	 * @param targetFile
	 * @throws XGException
	 */
	public static void copy(String sourceFile, String targetFile)
			throws XGException {

		File input = new File(sourceFile);
		File output = new File(targetFile);
		createDirs(targetFile);
		copy(input, output);
	}

	/**
	 * Copies the source file to target file.
	 * 
	 * @param sourceFile
	 * @param targetFile
	 */
	public static void copy(File sourceFile, File targetFile)
			throws XGException {

		FileInputStream infile = null;
		FileOutputStream outfile = null;

		try {
			if (!sourceFile.exists()) {
				throw new FileNotFoundException(sourceFile + " does not exist.");
			}
			infile = new FileInputStream(sourceFile);
			outfile = new FileOutputStream(targetFile);
			byte[] buffer = new byte[4096];
			int bytes_read;
			log.debug("Copying the file '" + sourceFile + "'....");
			while ((bytes_read = infile.read(buffer)) != -1) {
				outfile.write(buffer, 0, bytes_read);
			}
			// log.debug("Copying the file '"+sourceFile+"' is done.");
		} catch (Throwable e) {
			throw new XGException(e);
		} finally {
			try {
				safeClose(infile);
			} catch (IOException e) {
				log.error("Error while closing the Input file", e);
			}
			try {
				safeClose(outfile);
			} catch (IOException e) {
				log.error("Error while closing the Output File", e);
			}
		}
	}

	/**
	 * Copies the source file to target directory with source file name.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void copyTo(String sourceFile, String targetDir)
			throws XGException {

		File inputFile = new File(sourceFile);
		File outDir = new File(targetDir);

		if (!outDir.exists()) {
			outDir.mkdirs();
		}

		File outputFile = new File(outDir, inputFile.getName());
		copy(inputFile, outputFile);

	}

	/**
	 * Copies the source file to target directory with source file name.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void copyTo(File sourceFile, String targetDir)
			throws XGException {

		File outDir = new File(targetDir);

		if (!outDir.exists()) {
			outDir.mkdirs();
		}

		File outputFile = new File(outDir, sourceFile.getName());
		copy(sourceFile, outputFile);
	}

	/**
	 * Copies the source file to target directory.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void copyTo(File sourceFile, File targetDir)
			throws XGException {

		if (!targetDir.exists()) {
			targetDir.mkdirs();
		}

		File outputFile = new File(targetDir, sourceFile.getName());
		copy(sourceFile, outputFile);

	}

	/**
	 * Copies the source directory contents to target directory.
	 * 
	 * @param sourceDir
	 * @param targetDir
	 * @throws XGException
	 */
	public static void copyDir(File sourceDir, File targetDir)
			throws XGException {

		if (!targetDir.exists()) {
			targetDir.mkdirs();
		}
		if (log.isDebugEnabled()) {
			log.debug("Copying the Dir '" + sourceDir + "' to '" + targetDir
					+ "' please wait..");
		}
		File[] files = sourceDir.listFiles();
		File tempFile = null;
		for (int i = 0; i < files.length; i++) {
			tempFile = files[i];
			if (tempFile.isDirectory()) {
				copyDir(tempFile, new File(targetDir, tempFile.getName()));
			} else {
				copyTo(tempFile, targetDir);
			}
		}
		if (log.isDebugEnabled()) {
			log.debug("Copying the Dir '" + sourceDir + "' to '" + targetDir
					+ "' is done.");
		}
	}

	/**
	 * Copies the source directory contents to target directory.
	 * 
	 * @param sourceFile
	 * @param target
	 * @throws XGException
	 */
	public static void copyDir(String sourceFile, String target)
			throws XGException {

		File inputDir = new File(sourceFile);
		File outDir = new File(target);
		copyDir(inputDir, outDir);
	}

	/**
	 * Moves the file to the destination folder.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void moveTo(String sourceFile, String targetDir)
			throws XGException {

		File inputFile = new File(sourceFile);
		moveTo(inputFile, targetDir);
	}

	/**
	 * Moves the file to the destination folder.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void moveTo(File sourceFile, String targetDir)
			throws XGException {

		FileUtil.createDirs(targetDir);
		File outFile = new File(targetDir, sourceFile.getName());

		// Move file to new directory
		boolean success = sourceFile.renameTo(outFile);
		if (!success) {
			throw new XGException("Moving file failed: "
					+ sourceFile.getAbsolutePath() + " to "
					+ outFile.getAbsolutePath());
		}
	}

	/**
	 * Moves the file to the destination folder.
	 * 
	 * @param sourceFile
	 * @param targetDir
	 * @throws XGException
	 */
	public static void moveTo(File sourceFile, File targetDir)
			throws XGException {

		if (!targetDir.exists()) {
			targetDir.mkdirs();
		}
		File outFile = new File(targetDir, sourceFile.getName());
		// Move file to new directory
		boolean success = sourceFile.renameTo(outFile);
		if (!success) {
			throw new XGException("Moving file failed: "
					+ sourceFile.getAbsolutePath() + " to "
					+ outFile.getAbsolutePath());
		}
	}

	/**
	 * Gets the name of the file with out extension.
	 * 
	 * @param nameWithExt
	 * @return
	 */
	public static String getName(String pathWithExt) {

		if (pathWithExt == null) {
			return pathWithExt;
		}

		File fileWithExt = new File(pathWithExt);
		String nameWithExt = fileWithExt.getName();
		// windows path on unix
		int winSepIndex = nameWithExt.lastIndexOf("\\");
		if (winSepIndex != -1) {
			nameWithExt = nameWithExt.substring(winSepIndex + 1);
		}
		int index = nameWithExt.lastIndexOf(".");
		if (index == -1) {
			return nameWithExt;
		}
		return nameWithExt.substring(0, index);
	}

	/**
	 * Gets the extension of a the file.
	 * 
	 * @param nameWithExt
	 * @return
	 */
	public static String getExtension(String nameWithExt) {

		if (nameWithExt == null) {
			return null;
		}
		int index = nameWithExt.lastIndexOf(".");
		if (index == -1) {
			return "";
		}
		return nameWithExt.substring(index + 1);
	}

	/**
	 * Creates path directories if not exist.
	 * 
	 * @param dirName
	 * @throws Exception
	 */
	public static void createDirs(String dirName) {

		dirName = dirName.replace('/', File.separatorChar);
		dirName = dirName.replace('\\', File.separatorChar);
		File file = new File(dirName);
		if (!file.exists()) {
			// if no '.' in the path, it is a directory else a file
			if (dirName.indexOf('.') == -1) {
				file.mkdirs();
			} else {
				// create dirs to last index of File.seperator
				// String dir = dirName.substring(0,
				// dirName.lastIndexOf(File.separatorChar));
				String dir = file.getParent();
				file = new File(dir);
				file.mkdirs();
			}
		}
	}

	/**
	 * Method to be called for deleting a directory and all its childern in its
	 * heirarchy
	 * 
	 * @param dir
	 * @return
	 */
	public static boolean deleteDir(File dir) {

		if (dir.isDirectory()) {
			String[] children = dir.list();
			for (int i = 0; i < children.length; i++) {
				boolean success = deleteDir(new File(dir, children[i]));
				if (!success) {
					return false;
				}
			}
		}
		// The directory is now empty so it can be delete.
		return dir.delete();
	}

	/**
	 * Method to be called for deleting a directory and all its childern in its
	 * heirarchy
	 * 
	 * @param dir
	 * @return
	 */
	public static boolean deleteDir(String dirName) {

		File dir = new File(dirName);
		return deleteDir(dir);
	}

	public static String readFileAsString(String filePath)
			throws java.io.IOException {

		StringBuffer fileData = new StringBuffer(1000);
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(filePath));
			char[] buf = new char[1024];
			int numRead = 0;
			while ((numRead = reader.read(buf)) != -1) {
				String readData = String.valueOf(buf, 0, numRead);
				fileData.append(readData);
				buf = new char[1024];
			}
		} finally {
			safeClose(reader);
		}
		return fileData.toString();
	}

	public static void writeFile(File outFile, String content, boolean append)
			throws IOException {
		FileWriter fw = null;
		try {
			fw = new FileWriter(outFile, append);
			fw.write(content);
			fw.flush();
		} finally {
			safeClose(fw);
		}
	}
	
	public static void safeClose(Closeable ioStream) throws IOException{
		if (ioStream != null){
			ioStream.close();
		}
	}
}
