package com.csc.fsg.life.xg.tablemodels.translation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Hashtable;
import java.util.List;

/**
 * @author mchintal
 */
public class TablesNFunctions implements Serializable {

	private static final long serialVersionUID = 7212333830660776459L;
	private Hashtable<String, List<String>> tables = null;

	public TablesNFunctions(Hashtable<String, List<String>> tables) {
		this.tables = tables;
	}

	public List<String> getTableNames() {
		return new ArrayList<String>(tables.keySet());
	}

	public List<String> getFunctionNames() {

		List<String> functionNames = new ArrayList<String>();
		Collection<List<String>> values = tables.values();
		for (List<String> list : values) {
			functionNames.addAll(list);
		}
		return functionNames;
	}

	public List<String> getFunctionNames(String tablename) {
		return tables.get(tablename);
	}
}
