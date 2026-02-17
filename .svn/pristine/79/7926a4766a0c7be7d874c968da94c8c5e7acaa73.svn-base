package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.Enumeration;
import java.util.zip.*;

import org.apache.commons.logging.*;

/**
 * This class provides zip uitility methods like zipping and unzipping up a
 * direcory or file.
 * 
 * Create the zip file , add entries and finally close the archive file. eg:
 * ZipUtils zu = new ZipUtils(); zu.createArchive(); zu.add(); zu.closeArchive();
 * 
 * @author mchintal
 */
public class ZipUtils {

	private static Log log = LogFactory.getLog(ZipUtils.class);
	/**
	 * Initial buffer.
	 */
	private static final int BUFFER = 1048576;
	private ZipOutputStream outStream;
	private FileOutputStream fos;

	/**
	 * Opens an archive file to add files. Make sure you close the opened zip by
	 * calling closeArchive().
	 * 
	 * @param target
	 * @throws FileNotFoundException
	 */
	public void createArchive(String target) throws FileNotFoundException {

		File file = new File(target);
		FileUtil.createDirs(target);
		fos = new FileOutputStream(file);
		outStream = new ZipOutputStream(new BufferedOutputStream(fos));
		outStream.setMethod(ZipOutputStream.DEFLATED);
		outStream.setLevel(Deflater.BEST_COMPRESSION);
	}

	/**
	 * Adds the file to the zip.
	 * 
	 * @param file the file to be added to the Zip file
	 * @param pathInArchive path in the archive, send null if you want to use
	 *            the path of the actual file
	 * @throws IOException
	 */
	public boolean addEntry(String file, String pathInArchive) throws IOException {

		File input = new File(file);
		if (!input.exists()) {
			//log.info("File/Directory Does not exist, skipping adding : " + file);
			return false;
		}

		add(file, null, pathInArchive, outStream);
		return true;
	}

	/**
	 * Adds the file to the zip.
	 * 
	 * @param fileName the file to be added to the Zip file
	 * @param contents contents of the file to be added to the zip
	 * @param pathInArchive path in the archive, send null if you want to use
	 *            the path of the actual file
	 * @throws IOException
	 */
	public void addEntry(String fileName, String contents, String pathInArchive)
			throws IOException {

		if (contents != null) {
			add(fileName, contents, pathInArchive, outStream);
			return;
		}
	}

	/**
	 * Closes the zip file, make sure you call openZip() before calling this
	 * method.
	 * 
	 * @throws IOException
	 */
	public void closeArchive() throws IOException {

		if (outStream != null) {
			outStream.flush();
			outStream.close();
		}
		if (fos != null) {
			fos.flush();
			fos.close();
		}
	}

	/**
	 * @param source contents to be archived, either a file or directory
	 * @param archiveFile archive file complete path eg:- C:/output/result.zip
	 * @throws IOException
	 */
	public static void archive(String source, String archiveFile)
			throws IOException {

		ZipOutputStream zos = null;
		try {
			FileOutputStream fos = new FileOutputStream(archiveFile);
			zos = new ZipOutputStream(new BufferedOutputStream(fos));
			zos.setMethod(ZipOutputStream.DEFLATED);
			zos.setLevel(Deflater.BEST_COMPRESSION);

			File input = new File(source);
			// ZipUtils.parentPath = input.getPath();
			if (!input.exists()) {
				throw new IOException("File/Directory Does not exist : " + source);
			}

			// get a list of files from source directory
			File files[] = input.listFiles();
			for (int i = 0; i < files.length; i++) {
				add(files[i], null, null, zos);
			}
			zos.flush();
		} finally {
			if (zos != null) {
				zos.close();
			}
		}
	}

	/**
	 * Checks if the File is a Directory or a normal File. If File is directory
	 * then the method is called recursively, if not file will be added to the
	 * zip file.
	 * 
	 * @param file the file to be added to the Zip file
	 * @param contents contents of the file to be added to the zip
	 * @param pathInArchive path in the archive, send null if you want to use
	 *            the path of the actual file
	 * @param zos the ZipOutputStream
	 * @throws IOException
	 */
	private static void add(String file, String contents, String pathInArchive,
			ZipOutputStream zos) throws IOException {

		add(new File(file), contents, pathInArchive, zos);
	}

	/**
	 * Checks if the File is a Directory or a normal File. If File is directory
	 * then the method is called recursively, if not file will be added to the
	 * zip file.
	 * 
	 * @param file the file to be added to the Zip file
	 * @param contents contents of the file to be added to the zip
	 * @param pathInArchive path in the archive, send null if you want to use
	 *            the path of the actual file
	 * @param zos the ZipOutputStream
	 * @throws IOException
	 */
	private static void add(File file, String contents, String pathInArchive,
			ZipOutputStream zos) throws IOException {

		if (file.isDirectory()) {
			File files[] = file.listFiles();
			for (int i = 0; i < files.length; i++) {
				File file2 = files[i];
				add(file2, contents, pathInArchive, zos);
			}
		} else {

			ZipEntry entry = new ZipEntry(getRelativePath(file, pathInArchive));
			zos.putNextEntry(entry);

			// write the contents to the zip file
			if (contents != null && contents.length() > 0) {
				zos.write(contents.getBytes(), 0, contents.length());
				// Close the current entry
				zos.closeEntry();
				return;
			}
			// Transfer bytes from the file to the ZIP file
			BufferedInputStream origin = null;
			try {
				FileInputStream fis = new FileInputStream(file);
				origin = new BufferedInputStream(fis, ZipUtils.BUFFER);
				byte data[] = new byte[ZipUtils.BUFFER];
				int count;
				while ((count = origin.read(data, 0, ZipUtils.BUFFER)) != -1) {
					zos.write(data, 0, count);
				}
				// Close the current entry
				zos.closeEntry();
			} finally  {
				FileUtil.safeClose(origin);
			}
		}
	}

	/**
	 * Gets the relative path to parentPath.
	 * 
	 * @param file the file to be added to the Zip file
	 * @param pathInArchive path in the archive, send null if you want to use
	 *            the path of the actual file
	 * @return the relative path of the file with respect to the Archive file.
	 */
	private static String getRelativePath(File file, String pathInArchive) {

		if (pathInArchive == null) {
			return file.getAbsolutePath();
		}
		StringBuffer sb = new StringBuffer(file.getPath());
		String relativePath = sb.replace(0, file.getPath().length(), pathInArchive).toString() + File.separator + file.getName();
		log.debug("Adding : " + relativePath);
		return relativePath;
	}

	/**
	 * @param archivedFille archived file.
	 * @param extractLoc the path where the archived file to be extracted
	 * @throws IOException
	 */
	public static void extract(String archivedFille, String extractLoc)
			throws IOException {

		ZipFile zipfile = null;
		try {
			FileUtil.createDirs(extractLoc);
			zipfile = new ZipFile(archivedFille);
			Enumeration<? extends ZipEntry> e = zipfile.entries();

			ZipEntry entry = null;
			File file = null;

			while (e.hasMoreElements()) {
				entry = e.nextElement();
				BufferedInputStream bis = null;
				try {
					// log.info("Extracting: " + entry);
					bis = new BufferedInputStream(zipfile.getInputStream(entry));
					int count;
					byte data[] = new byte[ZipUtils.BUFFER];

					// check whether the entry is directory or not,
					// if directory create the directory structure
					file = new File(extractLoc + File.separatorChar + entry.getName());
					if (entry.isDirectory()) {
						if (!file.exists()) {
							file.mkdirs();
						}
					} else {
						File parentFile = file.getParentFile();
						if (parentFile != null) {
							parentFile.mkdirs();
						}
						BufferedOutputStream bos = null;
						FileOutputStream fos = null;
						try {
							fos = new FileOutputStream(file);
							bos = new BufferedOutputStream(fos, ZipUtils.BUFFER);
							while ((count = bis.read(data, 0, ZipUtils.BUFFER)) != -1) {
								bos.write(data, 0, count);
							}
							bos.flush();
						} finally {
							FileUtil.safeClose(fos);
							FileUtil.safeClose(bos);
						}
					}
				} finally {
					FileUtil.safeClose(bis);
				}
			}
		} finally {
			zipfile.close();
			log.info(archivedFille + " is extracted to " + extractLoc);
		}
	}

	public static void main(String[] args) {

		try {
			ZipUtils zipUtils = new ZipUtils();
			zipUtils.createArchive("d:/xgexport/manosh.zip");
			zipUtils.addEntry("D:/XMLG/TST/Map", "map");
			zipUtils.addEntry("D:/XMLG/TST/RulesNFunctions/BuildDescription2.class", "RulesNFunctions");
			zipUtils.closeArchive();
			log.info("Done.");
		} catch (IOException e) {
			log.error("", e);
		}
	}
	
	public static void setLog(Log log) {
		ZipUtils.log = log;
	}
}
