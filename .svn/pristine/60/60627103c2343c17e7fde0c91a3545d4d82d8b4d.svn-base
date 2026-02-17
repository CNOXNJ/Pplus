package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.dao.AvapenDAO;
import com.csc.fsg.life.avm.arch.dao.AvprojDAO;
import com.csc.fsg.life.context.UserContext;

// business objects
public class SelectionApplicationEnvironmentServiceImpl 
	extends AvmBusinessService 
	implements SelectionApplicationEnvironmentService 
{
	private AvapenDAO avapenDAO = null;
    private AvprojDAO avprojDAO = null;
    
	public List getEnvironmentsForApplication(UserContext context, AvapenModel model) 
	{
		List environements = avapenDAO.selectEnvironmentsForApplication(model);
		return environements;
	}

	public List getProjectsForApplication(UserContext context, AvprojModel model) 
	{
		List projects = avprojDAO.selectListFromAVPROJ(model);
		return projects;
	}

    public void setAvapenDAO(AvapenDAO avapenDAO)
    {
        this.avapenDAO = avapenDAO;
    }

    public void setAvprojDAO(AvprojDAO avprojDAO)
    {
        this.avprojDAO = avprojDAO;
    }
}