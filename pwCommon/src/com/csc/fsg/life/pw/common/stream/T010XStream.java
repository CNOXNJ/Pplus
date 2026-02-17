package com.csc.fsg.life.pw.common.stream;

import java.util.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091 */
// T0103 - change to use IOTokenizer

/**
 * Communication Stream wrapper for a T010X table. Serializes/De-serializes a
 * list of Table010XRow.
 */
public class T010XStream implements IPWStream {

	private static final String LISTDELIM = "\n";

	private static final String DELIM = "\t";

	private ArrayList<Table010XRow> _list = new ArrayList<Table010XRow>();

	public T010XStream() {

	}

	public List<Table010XRow> getRows() {
		return _list;
	}

	public void addRow(Table010XRow row) {
		_list.add(row);
	}

	public String toStream() {
		StringBuffer stream = new StringBuffer();
		Iterator<Table010XRow> it = _list.iterator();
		while (it.hasNext()) {
			Table010XRow row = it.next();
			stream.append(row.getCompanyCode()).append(DELIM);
			stream.append(row.getProductPrefix()).append(DELIM);
			stream.append(row.getTableSubset()).append(DELIM);
			stream.append(row.getStatutoryCode()).append(DELIM);
			stream.append(row.getStateCode()).append(DELIM);
			stream.append(row.getLob()).append(DELIM);
			stream.append(row.getEffectiveDate()).append(DELIM);
			stream.append(row.getMemoCode()).append(DELIM);
			stream.append(row.getFundNumber()).append(DELIM);
			stream.append(row.getTerminationDate()).append(DELIM);
			if (it.hasNext())
				stream.append(LISTDELIM);
		}
		return stream.toString();
	}

	public void fromStream(String stream) {
		_list.clear();
		IOTokenizer rows = new IOTokenizer(stream, LISTDELIM);
		while (rows.hasMoreTokens()) {
			String srow = rows.nextToken();
			IOTokenizer cols = new IOTokenizer(srow, DELIM);
			Table010XRow row = new Table010XRow();
			row.setCompanyCode(cols.nextToken());
			row.setProductPrefix(cols.nextToken());
			row.setTableSubset(cols.nextToken());
			row.setStatutoryCode(cols.nextToken());
			row.setStateCode(cols.nextToken());
			row.setLob(cols.nextToken());
			row.setEffectiveDate(cols.nextToken());
			row.setMemoCode(cols.nextToken());
			row.setFundNumber(cols.nextToken());
			row.setTerminationDate(cols.nextToken());
			addRow(row);
		}
	}

}
