package com.csc.fsg.life.xg.serverutils;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public final class Utils {

	private static final Log log = LogFactory.getLog(Utils.class);

	public static String formatFilePathToURI(String filePath) throws Exception {

		filePath = filePath.replace('\\', '/');
		filePath = "file://" + filePath;

		return filePath;

	}

	public static void locate(String className) {

		if (!className.startsWith("/")) {
			className = "/" + className;
		}
		className = className.replace('.', '/');
		className = className + ".class";

		java.net.URL classUrl = new Utils().getClass().getResource(className);

		if (classUrl != null) {
			log.info("Class '" + className + "' found in '"
					+ classUrl.getFile() + "'");
		} else {
			log.info("Class '" + className + "' not found in '"
					+ System.getProperty("java.class.path") + "'");
		}
	}

	public static String getFullPath(XGTreeNode currentNode) {

		StringBuffer sb = new StringBuffer();
		TreeNode[] allNodes = currentNode.getPath();

		for (int i = 0; i < allNodes.length; i++) {
			sb.append(allNodes[i].toString());

			if (i != allNodes.length - 1) {
				sb.append("/");
			}
		}

		return new String(sb);
	}

	public static void printHashtable(Hashtable<String, ?> hashtable) {

		if (hashtable == null)
			return;

		Enumeration<String> keys = hashtable.keys();

		for (; keys.hasMoreElements();) {
			String key = keys.nextElement();
			log.info(key + " : " + hashtable.get(key));
		}
	}
}