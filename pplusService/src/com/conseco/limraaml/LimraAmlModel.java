package com.conseco.limraaml;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
   Data transfer interface that represents data in the LIMRAAML table.
**/
public interface LimraAmlModel extends UserContextAware {
	public void setTaxAgentId(String value);
	@MetaData (size=10)	
	public String getTaxAgentId();

	public void setCourseNumber(String value);
	@MetaData (size=20)	
	public String getCourseNumber();

	public void setLastChangeDate(Date value);
	@MetaData (size=10)	
	public Date getLastChangeDate();
}
