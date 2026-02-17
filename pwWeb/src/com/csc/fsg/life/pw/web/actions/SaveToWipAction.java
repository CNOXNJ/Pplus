package com.csc.fsg.life.pw.web.actions;

import java.io.BufferedReader;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.io.WIPRows;

public class SaveToWipAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		BufferedReader br = reqObj.getReader();
		WIPRows wipRows = new WIPRows(br);
		out.print(wipRows.saveToWIP());
		br.close();
	}
}
