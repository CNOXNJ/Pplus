/*
 * Created on Oct 31, 2007
 */
package com.csc.fsg.life.xg.ws;

import java.util.*;

import com.csc.fsg.life.xg.copybook.output.*;

public class CICSServiceManagerWebService extends ServiceManagerWebService {

	protected List buildMapInput(Object returnObject) {
		if (returnObject == null)
			return null;
		if (returnObject instanceof List)
			return ((List) returnObject);

		List<CopybookData> copybookList = new ArrayList<CopybookData>();
		CopybookData reData = (CopybookData) returnObject;
		copybookList.add(reData);
		return copybookList;
	}
}
