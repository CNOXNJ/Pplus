package com.csc.fsg.life.xg.copybook.output.include.tree;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.translator.tree.template.TemplateNodeTree;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;

/**
 * IncludeTreeManager.java
 * 
 * @author Raghu G. Created on February 28, 2002
 */

public class IncludeTreeManager {

	private Hashtable<String, IncludeTree> includeTrees;
	private String envKey;
	// static IncludeTreeManager _itm;
	private static Map<String, IncludeTreeManager> itms = new HashMap<String, IncludeTreeManager>();

	// Logger
	protected final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	/**
	 * @return this method returns an IncludeTreeManager object.
	 */
	public static IncludeTreeManager getIncludeTreeManager(String envKey) {

		IncludeTreeManager itm = itms.get(envKey);
		if (itm == null) {
			itm = new IncludeTreeManager(envKey);
			itms.put(envKey, itm);
		}
		return itm;
	}

	/**
	 * @param envKey
	 */
	public IncludeTreeManager(String envKey) {
		this.envKey = envKey;
		includeTrees = new Hashtable<String, IncludeTree>();
	}

	public synchronized IncludeTree getIncludeTree(CopyBook copybook) {
		String hashKey = copybook.getName() + "-" + copybook.getSystem();
		if (!includeTrees.containsKey(hashKey)) {
			IncludeTree it = new IncludeTree(copybook, envKey);
			includeTrees.put(hashKey, it);
		}
		return includeTrees.get(hashKey);
	}

	/**
	 * This method return a TemplateNodeTree object.
	 */
	public TemplateNodeTree getTemplateTree(CopyBook copybook) {
		TemplateNodeTree tnTree = null;
		IncludeTree inTree = null;
		inTree = getIncludeTree(copybook);
		tnTree = new TemplateNodeTree(inTree, copybook);
		return tnTree;
	}
}
