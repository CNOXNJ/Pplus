package com.csc.fsg.life.pw.web.avm.avverify;

import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.*;

/** Modifications V-E190, V-E105*/
public class AVLinkAction extends BaseAction {

	public AVLinkAction() {
		super();
	}

	
	public void process(IRequest req, IResponse res) throws Exception {
		res.print(AVManager.getAVURL(req.getUser().getProductSelected()));
	}

}
