package com.csc.fsg.life.pplus.biz.audit;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.dao.model.DAOModel;

public class PPlusBaseBusinessObject extends BaseBusinessObject{
	
	public PPlusBaseBusinessObject()
	{
		super();
	}
	
	public  String requiredFieldsToString(){return "";}
	public  String primaryKeysToString(){return "";}
	public  String recordAreaToString(){return "";}
	
	public String getTableName() {
		return null;
	}
	
	public PPlusBaseBusinessObject getOldCopy()
    {
    	return null;
    }
}
