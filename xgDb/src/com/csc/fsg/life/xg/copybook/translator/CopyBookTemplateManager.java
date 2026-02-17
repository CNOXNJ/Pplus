package com.csc.fsg.life.xg.copybook.translator;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import com.csc.fsg.life.xg.copybook.tree.CopyBookTree;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;

public final class CopyBookTemplateManager {

	private static Map<String, CopyBookTemplateManager> cbtmplManager = new HashMap<String, CopyBookTemplateManager>();
	// Key:CopybookName Value:CBT
	private Hashtable<String, CopyBookTree> copybookTreeHash = new Hashtable<String, CopyBookTree>();
	private String envKey;

	private CopyBookTemplateManager(String envKey) {
		this.envKey = envKey;
	}

	public synchronized CopyBookTree getCopyBookTree(CopyBook copybook) {

		CopyBookTree cbTree = copybookTreeHash.get(copybook.getIdentifier());
		if (cbTree == null) {
			cbTree = new CopyBookTree(copybook, envKey);
			cbTree.setCopybookName(copybook.getName());
			copybookTreeHash.put(copybook.getIdentifier(), cbTree);
		}
		return cbTree;
	}

	public synchronized static CopyBookTemplateManager getInstance(String envKey) {

		CopyBookTemplateManager cbtm = cbtmplManager.get(envKey);
		if (cbtm == null) {
			cbtm = new CopyBookTemplateManager(envKey);
			cbtmplManager.put(envKey, cbtm);
		}
		return cbtm;
	}
}
