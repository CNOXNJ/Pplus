// $HEADER$

package com.csc.fsg.life.tools.xgen2.model;


/**
 **/
public class ZipcodeFieldSpec
	extends TextFieldSpec
{
	/**
	 **/
    public ZipcodeFieldSpec(String name, String label)
    {
        super(name,label);
    }

    /**
     **/
    protected ZipcodeFieldSpec(String name, String label, int dataType)
    {
        super(name,label,dataType);
    }

    /**
     **/
    protected ZipcodeFieldSpec(String name, String label, int dataType, int controlType)
    {
        super(name, label, dataType, controlType);
    }
}