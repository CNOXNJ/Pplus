package com.conseco.commStmt;

import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

// delete any files in the directory tree that are over 5 days old
public class CleanUpStmts {
	public static void cleanUp(String path) throws Throwable {
		Calendar delDate = Calendar.getInstance();
		delDate.add(Calendar.DAY_OF_MONTH, -5);
		//System.out.println("CommStmt delete files older than: " + (delDate.get(Calendar.MONTH) + 1) + "-" + delDate.get(Calendar.DAY_OF_MONTH) + "-" + delDate.get(Calendar.YEAR) + ".");
		long delTime = delDate.getTimeInMillis();

		List<String> fileList = new ArrayList<String>();
		fileList.add(path);

		while (!fileList.isEmpty()) {
			String fileName = (String) fileList.get(0);
			fileList.remove(0);
			File file = new File(fileName);

			if (file.exists()) {
				if (file.isFile()) {
					long lastMod = file.lastModified();
					if (lastMod < delTime) {
						//System.out.println("CommStmt delete file: " + fileName + ".");
						file.delete();
					}
				} else {
					String[] list = file.list();
					for (int i = 0; i < list.length; i++) {
						fileList.add(fileName + File.separator + list[i]);
					}
				}
			}
		}

		CleanUpStmts.cleanUpDirectories(path, delTime);
		//System.out.println("CommStmt delete files done.");
	}

	public static void cleanUpDirectories(String path, long delTime) throws Throwable {
		boolean anyDone = false;
		List<String> fileList = new ArrayList<String>();

		do {
			fileList.add(path);
			anyDone = false;

			while (!fileList.isEmpty()) {
				String fileName = (String) fileList.get(0);
				fileList.remove(0);
				File file = new File(fileName);
	
				if (file.exists() && (!file.isFile())) {
					String[] list = file.list();
					if (list.length == 0) {
						long lastMod = file.lastModified();
						if (lastMod < delTime) {
							//System.out.println("CommStmt delete directory: " + fileName + ".");
							file.delete();
							anyDone = true;
						}
					} else {
						for (int i = 0; i < list.length; i++) {
							fileList.add(fileName + File.separator + list[i]);
						}
					}
				}
			}
		} while (anyDone);
	}

	public static void emptyDirectory(String path) throws Throwable {
		List<String> fileList = new ArrayList<String>();
		fileList.add(path);

		while (!fileList.isEmpty()) {
			String fileName = (String) fileList.get(0);
			fileList.remove(0);
			File file = new File(fileName);

			if (file.isFile()) {
				//System.out.println("CommStmt emptyDirectory: delete file: " + fileName + ".");
				file.delete();
			} else {
				String[] list = file.list();
				for (int i = 0; i < list.length; i++) {
					fileList.add(fileName + File.separator + list[i]);
				}
			}
		}
	}
}
