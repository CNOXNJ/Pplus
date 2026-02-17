
package com.csc.fsg.life.pw.web.io;

import java.util.Hashtable;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.web.config.ProductManager;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB1ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB2ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB3ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB4ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB5ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB6ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB7ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB8ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB9ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBAODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBBODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBCODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBDODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBEODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBQODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBRODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBVRDescriptor;


public class PPLUSTableDescriptorManager extends TableDescriptorManager {

    public void initialize() {
		super.initialize();
		tableDescriptors = new Hashtable<String, TableDescriptor>();
		initializeTableDescriptors();
	}

	public void initializeTableDescriptors() {

		InstallConfigBean bean = ProductManager.getInstance().getProduct(Constants.SYSTEM_PPLUS).getInstallBean();
		initializeCommonDescriptors();
	}

	private void initializeCommonDescriptors() {
		addTableDescriptor(new TOB1ODescriptor());
		addTableDescriptor(new TOB2ODescriptor());
		addTableDescriptor(new TOB3ODescriptor());
		addTableDescriptor(new TOB4ODescriptor());
		addTableDescriptor(new TOB5ODescriptor());
		addTableDescriptor(new TOB6ODescriptor());
		addTableDescriptor(new TOB7ODescriptor());
		addTableDescriptor(new TOB8ODescriptor());
		addTableDescriptor(new TOB9ODescriptor());
		addTableDescriptor(new TOBAODescriptor());
		addTableDescriptor(new TOBBODescriptor());
		addTableDescriptor(new TOBCODescriptor());
		addTableDescriptor(new TOBDODescriptor());
		addTableDescriptor(new TOBEODescriptor());
		addTableDescriptor(new TOBQODescriptor());
		addTableDescriptor(new TOBRODescriptor());
		addTableDescriptor(new TOBVRDescriptor());
	}
}
