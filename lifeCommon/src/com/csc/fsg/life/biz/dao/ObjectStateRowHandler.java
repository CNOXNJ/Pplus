package com.csc.fsg.life.biz.dao;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.tools.xml.simple.SimpleXMLEncoder;
import com.ibatis.sqlmap.engine.mapping.statement.DefaultRowHandler;

public class ObjectStateRowHandler extends DefaultRowHandler
{
    public void handleRow(Object obj)
    {
        super.handleRow(obj);
        
        if (obj instanceof BaseBusinessObject) {
            BaseBusinessObject bo = (BaseBusinessObject)obj;
            
            // set object's initial state
            SimpleXMLEncoder encoder = new SimpleXMLEncoder();
            String state = encoder.buildXML(bo);
            bo.setInitialState(state);
        }
    }
}