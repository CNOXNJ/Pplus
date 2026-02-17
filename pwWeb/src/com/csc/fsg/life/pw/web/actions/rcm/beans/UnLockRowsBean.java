package com.csc.fsg.life.pw.web.actions.rcm.beans;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;

public class UnLockRowsBean extends RCMObject {

	public UnLockRowsBean(Environment sourceEnvironment, Environment targetEnvironment, WIPTableFilter filter) {
		super(sourceEnvironment, targetEnvironment, filter);
	}

	public void unLockRows() throws Exception {
		int lockedRows = getLockedRowsCount();

		if (lockedRows <= 0)
			return;

		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(getPromotionEnvironment().getId());
		filter.setLocked(true);

		if (isPromotion())
			WIPRows.deleteRows(filter);
		else
			WIPRows.unlockRows(filter);

	}
}
