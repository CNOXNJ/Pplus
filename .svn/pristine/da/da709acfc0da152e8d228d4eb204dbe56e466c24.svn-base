package com.csc.fsg.life.xg.copybook.output.include.tree;

import java.io.Serializable;

import com.csc.fsg.life.xg.copybook.translator.CopyBookTemplateManager;
import com.csc.fsg.life.xg.copybook.tree.CopyBookTree;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;

/**
 * IncludeTree.java
 * 
 * @author Raghu G. Created on February 28, 2002
 */
public class IncludeTree implements Serializable {

	private static final long serialVersionUID = 8213327377882850387L;
	private String cpyName;
	private IncludeNode rootIncludeNode;
	private CopyBook copyBook = null;

	public IncludeTree(CopyBook copybook, String envKey) {

		CopyBookTemplateManager cbtm = CopyBookTemplateManager.getInstance(envKey);
		CopyBookTree cbTree = cbtm.getCopyBookTree(copybook);
		this.cpyName = cbTree.getCopybookName();
		this.copyBook = copybook;
		this.rootIncludeNode = new IncludeNode(cbTree.getRootNode());
	}

	public String getCopybookName() {
		return cpyName;
	}

	public IncludeNode getRootIncludeNode() {
		return rootIncludeNode;
	}

	public CopyBook getCopyBook() {
		return copyBook;
	}
}