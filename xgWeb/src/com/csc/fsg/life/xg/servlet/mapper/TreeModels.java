package com.csc.fsg.life.xg.servlet.mapper;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.managers.*;

public class TreeModels {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private IModelManager manager;
	private String treeType;
	private String envKey;

	public TreeModels(String type, String envKey) {
		super();
		try {
			this.envKey = envKey;
			treeType = type;
			initializeManagers();
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public List<String> getRootList(String fileName,String system) throws Exception {
		
		if ((manager != null) && (manager instanceof SchemaModelManager)) 
	 		return ((SchemaModelManager)manager).getRootList(fileName,system);
		return null;
	}

	public Object getModel(Object source) throws Exception {
		
		if (manager != null)
			return manager.getModel(source);
		return null;
	}

	public List getNames(String system) throws Exception {
		
		if (manager != null)
			return manager.getNames(system);
		return null;
	}

	private void initializeManagers() throws Exception {
		
		// log.info("Tree type to initialize managers "+treeType);
		
		if (treeType == null)
			return;

		if (treeType.equals("XML")) {
			manager = SchemaModelManager.getInstance(envKey);
		} else if (treeType.equals("COPYBOOK")) {
			manager = CopyBookModelManager.getInstance(envKey);
		}
	}
}
