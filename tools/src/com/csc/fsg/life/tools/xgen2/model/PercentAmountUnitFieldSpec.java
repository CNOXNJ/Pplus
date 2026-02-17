package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;


/**
 **/
public class PercentAmountUnitFieldSpec
	extends PercentAmountFieldSpec
{
	private PicSize m_unitPicSize;


	public PercentAmountUnitFieldSpec(String name, String label)
	{
		super(name, label, DATATYPE_PERCENT_AMOUNT_UNIT);
		// Defaults
		m_unitPicSize= new PicSize(1, 6, 5);

	}

	public void setUnitPicSize(String pic)
		throws ParseException
	{
		if ((pic != null) && (pic.length() > 0))
			m_unitPicSize = new PicSize(pic);
	}

	public PicSize getUnitPicSize()
		throws ParseException
	{
		return	m_unitPicSize;
	}

	/**
	   Sometimes we need to transform a field before generating it
	   in the jbo layer.  This method does that. for units
	**/
	public void transformUnitForJboLayer(List<FieldSpec> jboFields)
	{
		UnitFieldSpec ufs = getUnitField();
		jboFields.add(ufs);
	}

	private static final String UNIT_SUFFIX = "U";


	public UnitFieldSpec getUnitField()
	{
		UnitFieldSpec ufs =
			new UnitFieldSpec(getName(),
									getLabel());
		copyInto(ufs);
		return ufs;
	}

	/**
	   This generates a chunk of code that will get the appropriate
	   amount/percent value from the jboObject.

	   @param setVar The name of a java variable which the code will
	   set the percent/amount to.
	   @param trxObject The name of the JBO Trx, needed to grab the
	   controller from.
	   @param jboObject The name of the JBO Object where the percent/amount
	   fields live.
	**/
	public void getFromTrxCodeForUnits(StringBuffer buf,String setVar,String varName,
								 String trxObject,
								 String jboObject)
		throws GenException
	{

		// if the controller is Readonly and the field is not in Table group
		if(((FieldSpec)getController()).getPresentationOnly() &&
			!((AbstractGroupSpec)getParent() instanceof TableGroupSpec))
		{
			buf.append("\n\t\t}else if(");
			buf.append(jboObject + "." + getUnitField().getGetterName() + "() != null)");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\tview."+getController().getSetterName()+"(\"U\");");
			buf.append("\n\t\t\tview." + getSetterName() +
                                       "(" + jboObject + "." + getUnitField().getGetterName() + "());");

		}
		else if(!(((FieldSpec)getController()).getPresentationOnly()) &&
			!((AbstractGroupSpec)getParent() instanceof TableGroupSpec))
		{
			// CAC: this assumes the controller is directly on the
			// jboObject, it may be in a component and we need to fix this
			// to support that case.
			// controller is not readOnly and is not in Table group
			buf.append("\n\t\t\telse");
			buf.append("\n\t\t\t\t");
			buf.append(setVar);
			buf.append(" = ");
			buf.append(jboObject + "." + getUnitField().getGetterName() + "();");
			buf.append("\n\t\t}");

		}
		else
		{
			// If the field is in Table
			buf.append("\n\t\t}else if(");
			buf.append(jboObject + "." + getUnitField().getGetterName() + "() != null)");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\treturn "+ jboObject + "." + getPercentField().getGetterName() +"();");
			buf.append("\n\t\t}");
			buf.append("\n\t\telse");
			buf.append("\n\t\t\t return \"\";");

		}
	}

	/**
	 **/
	public void getToTrxCodeForUnits(StringBuffer buf,String varName,String jboObject)
		throws GenException
	{

		// CAC: this assumes the controller is directly on the
		// trx, it may be in a component and we need to fix this
		// to support that case.
		buf.append("\n\t\telse {");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getUnitField().getSetterName() + "(new Double(" + varName + "AmtPct.doubleValue()));");
		buf.append(jboObject + "." + getPercentField().getSetterName() + "(new Double(0));");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getAmountField().getSetterName() + "(new Double(0));");
		buf.append("\n\t\t}\n");


	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(UnitFieldSpec target)
	{
		super.copyInto(target);

		// Now make sure the picsize is correct.
		target.setName(target.getName() + UNIT_SUFFIX);
		try
		{
			target.setPicSize(m_unitPicSize.toString());
		}
		// Ignore exception, we know we won't get it.
		catch(ParseException pe) {;}
	}


	public String getPageElementParams()
	{
		return ", PageElement.VAL_CURRENCY_OR_PERCENT, 40";
	}
}
