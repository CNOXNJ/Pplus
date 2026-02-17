package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;

public interface SelectionApplicationEnvironmentService extends Service {
	
	public List getEnvironmentsForApplication(UserContext context,AvapenModel model);
	
	public List getProjectsForApplication(UserContext context,AvprojModel model);
}
