package com.csc.fsg.life.xg.copybook.tree;

import java.io.*;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.tools.copybook.model.*;
import com.csc.fsg.life.xg.copybook.translator.tableaccess.*;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.*;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;

/**
 * CopyBookTree.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class CopyBookTree implements Serializable {
	
	private static final long serialVersionUID = 6280545179857095361L;
	private static final Log log = LogFactory.getLog(CopyBookTree.class);
	// created rootNode with fdeAL, passes FDE to rootNode
	private String copybookName;
    private CopyBookNode rootNode;
    
	public CopyBookTree(CopyBook copyBook, String envKey) {

		List<FieldDefinitionEntry> fdeAL = null;
		try {
			fdeAL = CopyBookInfoGetter.getInstance(envKey).getCopyBookDataFromXML(copyBook);
        } catch (Exception e) {
        	log.error("Error getting copbook data from XML",e);
        }
		FieldDefinitionEntry fde = fdeAL.get(0);
        copybookName = fde.getCopybookName().trim();
        FlyweightFactory fwFactory = new FlyweightFactory();
        rootNode = new RootNode(copybookName, fdeAL, fwFactory);
        // root node can never be an occurs
		rootNode.calculateOffsets();
	}

	 public CopyBookNode getRootNode() {
        return rootNode;
    }

	public String toString() {
		StringBuffer sb = new StringBuffer(1000);
        rootNode.toString(sb);
		return sb.toString();
	}
	
	public String getCopybookName() {
        return copybookName;
    }

    public void setCopybookName(String copy_book_name) {
        copybookName = copy_book_name;
    }
}
