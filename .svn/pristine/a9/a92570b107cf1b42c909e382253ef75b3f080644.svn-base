package com.csc.fsg.life.pw.common.stream;

import java.util.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091 */
// T0103 - change to use IOTokenizer

/**
 * Communication Stream wrapper for a fund list. Serializes/De-serializes a list
 * of FundBean.
 */
public class FundStream implements IPWStream {

	private static final String LISTDELIM = "\n";

	private static final String DELIM = "\t";

	private ArrayList<FundBean> _list = new ArrayList<FundBean>();

	public FundStream() {

	}

	public List<FundBean> getFunds() {
		return _list;
	}

	public void addFund(FundBean fund) {
		_list.add(fund);
	}

	public String toStream() {
		StringBuffer stream = new StringBuffer();
		Iterator<FundBean> it = _list.iterator();
		while (it.hasNext()) {
			FundBean fund = it.next();
			stream.append(fund.getNumber()).append(DELIM);
			stream.append(fund.getName()).append(DELIM);
			stream.append(fund.getEffDate()).append(DELIM);
			if (it.hasNext())
				stream.append(LISTDELIM);
		}
		return stream.toString();
	}

	public void fromStream(String stream) {
		_list.clear();
		IOTokenizer funds = new IOTokenizer(stream, LISTDELIM);
		while (funds.hasMoreTokens()) {
			String sfund = funds.nextToken();
			IOTokenizer fields = new IOTokenizer(sfund, DELIM);
			FundBean fund = new FundBean();
			fund.setNumber(fields.nextToken());
			fund.setName(fields.nextToken());
			fund.setEffDate(fields.nextToken());
			addFund(fund);
		}
	}

}
