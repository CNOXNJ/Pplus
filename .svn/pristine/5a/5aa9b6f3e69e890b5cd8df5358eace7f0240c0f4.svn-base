package com.csc.fsg.life.pw.web.actions;

import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.web.config.ProductManager;
import com.csc.fsg.life.pw.web.controller.*;

public class InstallConfigAction extends BaseAction {

	public void process(IRequest req, IResponse res) throws Exception {
		User user = req.getUser();
		InstallConfigBean bean = ProductManager.getInstance().getProduct(user.getProductSelected()).getInstallBean();
		res.print(bean.toString());
	}

}
