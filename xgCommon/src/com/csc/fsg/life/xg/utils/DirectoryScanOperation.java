package com.csc.fsg.life.xg.utils;

import java.io.File;
import java.util.*;

/**
 * The Class DirectoryScanOperation.
 */
public class DirectoryScanOperation {

	private static final String ALL_FILES = "*";
	private List<String> resultList = new ArrayList<String>();
	private String nameFilter = ALL_FILES;
	private String extFilter = ALL_FILES;

	/**
	 * Scan directory.
	 * 
	 * @param root the root
	 * @param filter the filter
	 * @return the list
	 */
	public List<String> scanDirectory(String root, String filter) {

		resultList = new ArrayList<String>();
		return scanDirectoryAppend(root, filter, resultList);
	}

	/**
	 * Scan directory append.
	 * 
	 * @param root the root
	 * @param filter the filter
	 * @param resultContainer the result container
	 * @return the list
	 */
	public List<String> scanDirectoryAppend(String root, String filter,
			List<String> resultContainer) {

		resultList = resultContainer;
		if (filter.startsWith("*.")) {
			extFilter = filter.substring(filter.lastIndexOf(".") + 1);
		} else {
			nameFilter = filter;
		}
		File dirNode = new File(root);
		visitAllFiles(dirNode);
		return resultList;
	}

	/**
	 * Visit all files.
	 * 
	 * @param dirNode the dir node
	 */
	private void visitAllFiles(File dirNode) {

		if (dirNode.isDirectory()) {
			String[] children = dirNode.list();
			for (int i = 0; i < children.length; i++) {
				visitAllFiles(new File(dirNode, children[i]));
			}
		} else {
			if (fileNameAccepted(dirNode)) {
				String result = dirNode.getName() + "<"
						+ dirNode.getAbsolutePath();
				resultList.add(result);
			}
		}
	}

	/**
	 * File name accepted.
	 * 
	 * @param fileNode the file node
	 * @return true, if file name accepted
	 */
	private boolean fileNameAccepted(File fileNode) {

		if (ALL_FILES.equals(nameFilter) && ALL_FILES.equals(extFilter)) {
			return true;
		}
		String fileName = fileNode.getName();

		if (!ALL_FILES.equals(extFilter)) {
			if (fileName.substring(fileName.lastIndexOf(".") + 1).equalsIgnoreCase(extFilter)) {
				return true;
			}
		}
		if (fileName.startsWith(nameFilter)) {
			return true;
		}
		return false;
	}
}
