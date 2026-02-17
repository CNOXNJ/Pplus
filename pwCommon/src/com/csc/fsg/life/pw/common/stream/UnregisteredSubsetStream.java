package com.csc.fsg.life.pw.common.stream;

import java.util.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: ENH992 */
// ENH992 - added class

/**
 * Communication Stream wrapper for a list of unregistered subsets.
 * Serializes/De-serializes a list of UnregisteredSubsetBean.
 */
public class UnregisteredSubsetStream implements IPWStream {

	private static final String LISTDELIM = "\n";
	private static final String DELIM = "\t";

	private List<UnregisteredSubsetBean> _list = new ArrayList<UnregisteredSubsetBean>();

	public UnregisteredSubsetStream() {
	}

	public List<UnregisteredSubsetBean> getSubsets() {
		return _list;
	}

	public void addSubset(UnregisteredSubsetBean subset) {
		_list.add(subset);
	}

	public void addSubsets(List<UnregisteredSubsetBean> subsets) {
		_list.addAll(subsets);
	}

	public String toStream() {
		StringBuffer stream = new StringBuffer();
		Iterator<UnregisteredSubsetBean> it = _list.iterator();
		while (it.hasNext()) {
			UnregisteredSubsetBean subset = it.next();
			stream.append(subset.getTableDDLName()).append(DELIM);
			stream.append(subset.getTableName()).append(DELIM);
			stream.append(subset.getTableSubset()).append(DELIM);
			stream.append(Boolean.toString(subset.getHasChildren()));
			
			if (it.hasNext())
				stream.append(LISTDELIM);
		}
		return stream.toString();
	}

	public void fromStream(String stream) {
		_list.clear();
		if ( stream.trim().length() == 0 )
			return;
		IOTokenizer subsets = new IOTokenizer(stream, LISTDELIM);
		while (subsets.hasMoreTokens()) {
			String sSubset = subsets.nextToken();
			IOTokenizer fields = new IOTokenizer(sSubset, DELIM);
			UnregisteredSubsetBean subset = new UnregisteredSubsetBean();
			subset.setTableDDLName(fields.nextToken());
			subset.setTableName(fields.nextToken());
			subset.setTableSubset(fields.nextToken());
			subset.setHasChildren(Boolean.valueOf(fields.nextToken()).booleanValue());
			addSubset(subset);
		}
	}

}
