package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/**
   Table Access.   
**/
public class TableAccessSpec 
    extends TableRef 
{
    public static final String POLICY_CODE = 
		"policy.policyEffDate.getValue()";
	public static final String AART_CODE = 
		"getAARTDate(policy.companyCode.getInternalValue().toString())";
	private String PAGE_CODE = "";
	public static final String NOTAPPLICABLE_CODE = "";
	
    public TableAccessSpec(String tableNumber,String field,String effectiveDate) {
        super(tableNumber, field, effectiveDate);
    }

    /**
     * Returns the code that will access the date to be utilized for the
     * table access.
     *
     * @returns (String) - Returns the code required to access the applicable 
     *                   effective date for this table reference.
	**/
	public String getEffDtCode(FieldSpec fs)
	{
		if(fs != null)
		{			
			AxEffDateTypeFinder af = new AxEffDateTypeFinder(fs);
			af.visit();
			if(af.getEffDateField() != null)			
				PAGE_CODE = "view."+af.getEffDateField().getGetterName()+"()";
		}
        if (this.getEffectiveDateStr().equals(TableRef.POLICY_LIT)) {
			return POLICY_CODE;
        }
        else if (this.getEffectiveDateStr().equals(TableRef.AART_LIT)) {
            return AART_CODE;
        }
        else if (this.getEffectiveDateStr().equals(TableRef.PAGE_LIT)) {
            return PAGE_CODE;
        }
        else {
            return NOTAPPLICABLE_CODE;
        }
	}
	

	
	/**
	 * visitor class to find out field with EffectiveDate as datatype
	 */
	public class AxEffDateTypeFinder extends DataVisitor
	{
		FieldSpec fs;		
		
		public AxEffDateTypeFinder(FieldSpec fs)
		{
			super(fs);			
		}
		
		/**
		   Visit the specified field
		   @return false if the field has the specific datatype, false
		   otherwise.
		**/
		public boolean visit(FieldSpec field)
		{
			if(field.getDataType() == 10)
			{
				fs = field;
				return false;
			}
			return true;
		}
		public FieldSpec getEffDateField()
		{
			return fs;
		}
		
	}
}
