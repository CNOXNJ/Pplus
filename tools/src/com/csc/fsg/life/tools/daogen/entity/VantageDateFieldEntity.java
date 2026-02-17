package com.csc.fsg.life.tools.daogen.entity;

import java.util.*;

/**
   Special class to deal with Vantage/RPS dates that are stored as
   8 character text fields.
**/
public class VantageDateFieldEntity
	extends FieldEntity
{

	/**
	 **/
    public VantageDateFieldEntity(String fieldName,
								  String fieldType,
								  boolean isGetSet) 
	{
		super(fieldName, fieldType, isGetSet);
	}


    protected void createAccessMethods() 
    {
        if (this.isGetSet == false)
            return;

        String dateType = "Date";
		
        //getMethod for date object.
        String getMethodName = createGetterMethodName(name);
		methodEntities.add( buildGetterOrSetter(getMethodName,
												dateType,
												"return DateHelper.parseDate(" + this.name + ");",
												true) );
        
        //setMethod
        String setMethodName = createSetterMethodName(name);
		methodEntities.add(buildGetterOrSetter(setMethodName,
											   dateType,
											   "this." + this.name +
											   " = DateHelper.toFormattedString(a" + dateType + ");",
											   false) );

        // getMethod as String.
        getMethodName = createGetterMethodName(name + "AsString");
		methodEntities.add( buildGetterOrSetter(getMethodName,
												fieldType, 
												"return this." + this.name + ";",
												true) );

        // setMethod as String
        setMethodName = createSetterMethodName(name + "AsString");
		methodEntities.add( buildGetterOrSetter(setMethodName,
												fieldType,
												this.name + " = " + "a" + this.fieldType +  ";",
												false) );
    }

}
	   
