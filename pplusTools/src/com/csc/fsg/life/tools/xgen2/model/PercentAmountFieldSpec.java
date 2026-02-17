package com.csc.fsg.life.tools.xgen2.model;

import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;


/**
 **/
public class PercentAmountFieldSpec
	extends AbstractPercentAmountUnitFieldSpec
{
	private String  m_controller;
	private PicSize m_amtPicSize;
	private PicSize m_pctPicSize;


	public PercentAmountFieldSpec(String name, String label)
	{
		super(name, label, DATATYPE_PERCENT_AMOUNT);

		// Defaults
		m_amtPicSize = new PicSize(1, 9, 2);
		m_pctPicSize = new PicSize(1, 3, 2);
	}

	public PercentAmountFieldSpec(String name, String label,int dataType)
	{
		super(name, label, dataType);

		// Defaults
		m_amtPicSize = new PicSize(1, 9, 2);
		m_pctPicSize = new PicSize(1, 3, 2);
	}


	public void setController(String controller)
	{
		m_controller = controller;
	}

	public void setAmountPicSize(String pic)
		throws ParseException
	{
		if ((pic != null) && (pic.length() > 0))
			m_amtPicSize = new PicSize(pic);
	}

	public void setPercentPicSize(String pic)
		throws ParseException
	{
		if ((pic != null) && (pic.length() > 0))
			m_pctPicSize = new PicSize(pic);
	}

	public PicSize getPercentPicSize()
		throws ParseException
	{
		return	m_pctPicSize;
	}

	public PicSize getAmountPicSize()
		throws ParseException
	{
		return 	m_amtPicSize;
	}
	
	public int getPercentPicSizeLength()
	throws ParseException
	{
		return	getPercentPicSize().getLength();
	}

	public int getAmountPicSizeLength()
	throws ParseException
	{
		return 	getAmountPicSize().getLength();
	}
	
	public int getPercentPicSizePrecision()
	throws ParseException
	{
		return	getPercentPicSize().getPrecision();
	}

	public int getAmountPicSizePrecision()
	throws ParseException
	{
		return 	getAmountPicSize().getPrecision();
	}

	public String getControllerName()
	{
		String[] parts = m_controller.split("\\.");
		StringBuffer sb = new StringBuffer();
		sb.append(AbstractCodeGenerator.lowerCaseFirstChar(parts[0]));
		for(int i=1;i<parts.length;i++)
			sb.append(AbstractCodeGenerator.capitalizeFirstChar(parts[i]));
		return sb.toString();
	}
	
	public FieldSpec getController()
		throws GenException
	{
		// Resolve the controller.
		Object namedObj = getControllerObject();
		if (namedObj == null)
			throw new GenException("Controller '" + m_controller +
								   "' for field '" + getName() +
								   "' does not exist.");
		if (namedObj instanceof FieldSpec)
			return (FieldSpec)namedObj;

		throw new GenException("Controller '" + m_controller +
							   "' for field '" + getName() +
							   "' is not a field, must be a field.");
	}

	/**
	   Sometimes we need to transform a field before generating it
	   in the jbo layer.  This method does that.
	**/
	public List transformFieldForJboLayer()
	{
		List jboFields = new ArrayList();


		PercentFieldSpec pfs = getPercentField();
		jboFields.add(pfs);

		CurrencyFieldSpec cfs = getAmountField();
		jboFields.add(cfs);

		transformUnitForJboLayer(jboFields);
//		for (Iterator iter = jboFields.iterator(); iter.hasNext();) {
//			FieldSpec element = (FieldSpec) iter.next();
//			System.out.println(" with UNti is ********************* " + element.getClass().getName());
//
//		}

		return jboFields;
	}

	public void transformUnitForJboLayer(List jboFields)
	{
		;// implemented in PercentAmountUnitFieldSpec
	}

	private static final String AMOUNT_SUFFIX = "A";
	private static final String PERCENT_SUFFIX = "P";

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
	public String getFromTrxCode(String setVar,String varName,
								 String trxObject,
								 String jboObject)
		throws GenException
	{
		StringBuffer buf = new StringBuffer();
		// if the controller is Readonly and the field is not in Table group
		if(((FieldSpec)getController()).getPresentationOnly() &&
			!((AbstractGroupSpec)getParent() instanceof TableGroupSpec))
		{
			buf.append("\n\t\tif(");
			buf.append(jboObject + "." + getAmountField().getGetterName() + "() != null &&");
			buf.append("\n\t\t\t!("+jboObject + "." + getAmountField().getGetterName() + "().equals(new Double(0))))");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\tview."+getController().getSetterName()+"(\"D\");");
			buf.append("\n\t\t\tview." + getSetterName() +
                                       "(" + jboObject + "." + getAmountField().getGetterName() + "());");

			buf.append("\n\t\t}else if(");
			buf.append(jboObject + "." + getPercentField().getGetterName() + "() != null &&");
			buf.append("\n\t\t\t!("+jboObject + "." + getPercentField().getGetterName() + "().equals(new Double(0))))");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\tview."+getController().getSetterName()+"(\"P\");");
			buf.append("\n\t\t\tview." + getSetterName() +
                                       "(" + jboObject + "." + getPercentField().getGetterName() + "());");

            // implemented in PercentAmountUnitFieldSpec
            getFromTrxCodeForUnits(buf,setVar,varName,trxObject,jboObject);

            buf.append("\n\t\t}else{");
            buf.append("\n\t\t\tview."+getController().getSetterName()+"(\"D\");");
            buf.append("\n\t\t}");
			return buf.toString();
		}
		else if(!(((FieldSpec)getController()).getPresentationOnly()) &&
			!((AbstractGroupSpec)getParent() instanceof TableGroupSpec))
		{
			// CAC: this assumes the controller is directly on the
			// jboObject, it may be in a component and we need to fix this
			// to support that case.
			// controller is not readOnly and is not in Table group
			buf.append("\n\t\tString " + varName + " = " +
				   jboObject + "." + getController().getGetterName() + "();");

			// If amount then ...
			buf.append("\n\t\tif(" + varName + "!= null) {");
			buf.append("\n\t\t\tif (" + varName +".equalsIgnoreCase(\"D\"))");
			buf.append("\n\t\t\t\t");
			buf.append(setVar);
			buf.append(" = ");
			buf.append(jboObject + "." + getAmountField().getGetterName() + "();");

			// Else percent so ...
			buf.append("\n\t\t\telse if (" + varName + ".equalsIgnoreCase(\"P\"))");
			buf.append("\n\t\t\t\t");
			buf.append(setVar);
			buf.append(" = ");
			buf.append(jboObject + "." + getPercentField().getGetterName() + "();");
			buf.append("\n\t\t}");

			// if PercentAmountUnitFieldSpec Then
			// implemented in PercentAmountUnitFieldSpec
            getFromTrxCodeForUnits(buf,setVar,varName,trxObject,jboObject);

			return buf.toString();
		}
		else
		{
			// If the field is in Table
			buf.append("\n\t\tif(");
			buf.append(jboObject + "." + getAmountField().getGetterName() + "() != null &&");
			buf.append("\n\t\t\t(!"+jboObject + "." + getAmountField().getGetterName() + "().equals(\"0.0\")))");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\treturn NumberHelper.formatCurrency(" + jboObject + "." + getAmountField().getGetterName() +"());");
			buf.append("\n\t\t}else if(");
			buf.append(jboObject + "." + getPercentField().getGetterName() + "() != null &&");
			buf.append("\n\t\t\t(!"+jboObject + "." + getPercentField().getGetterName() + "().equals(\"0.0\")))");
			buf.append("\n\t\t{");
			buf.append("\n\t\t\treturn NumberHelper.formatPercent(" + jboObject + "." + getPercentField().getGetterName() +"());");
			buf.append("\n\t\t}");
			// implemented in PercentAmountUnitFieldSpec
            getFromTrxCodeForUnits(buf,setVar,varName,trxObject,jboObject);

			buf.append("\n\t\telse");
			buf.append("\n\t\t\t return \"\";");
			return buf.toString();
		}
	}

	/**
	 **/
	public String setToTrxCode(String varName,String jboObject)
		throws GenException
	{
		StringBuffer buf = new StringBuffer();

		// CAC: this assumes the controller is directly on the
		// trx, it may be in a component and we need to fix this
		// to support that case.
		buf.append("\n\t\t// Double amtpctValue");
		buf.append("\n\t\tString " + varName + " = " +
				   "view." + getController().getGetterName() + "();");
		buf.append("\n\t\tDouble " + varName + "AmtPct = " +
				   "view." + getGetterName() + "();");
		buf.append("\n\t\tif (" + varName + "AmtPct == null )");
		buf.append("\n\t\t\t" + varName + "AmtPct = new Double(0);");

		// If amount then ...
		buf.append("\n\t\tif (" + varName + ".equalsIgnoreCase(\"D\")) {");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getAmountField().getSetterName() + "(" + varName + "AmtPct);");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getPercentField().getSetterName() + "(new Double(0));");
		buf.append("\n\t\t}");

		// Else percent so ...
		buf.append("\n\t\telse if (" + varName + ".equalsIgnoreCase(\"P\")) {");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getPercentField().getSetterName() + "(new Double(" + varName + "AmtPct.doubleValue()));");
		buf.append("\n\t\t\t");
		buf.append(jboObject + "." + getAmountField().getSetterName() + "(new Double(0));");
		buf.append("\n\t\t}\n");

		// implemented in PercentAmountUnitFieldSpec
        getToTrxCodeForUnits(buf,varName,jboObject);

		return buf.toString();
	}


	public PercentFieldSpec getPercentField()
	{
		PercentFieldSpec pfs =
			new PercentFieldSpec(getName(),
									getLabel());
		copyInto(pfs);
		return pfs;
	}

	public CurrencyFieldSpec getAmountField()
	{
		CurrencyFieldSpec cfs =
			new CurrencyFieldSpec(getName(),
									 getLabel());
		copyInto(cfs);
		return cfs;
	}


	/**
	   Copy all data into the target.
	**/
	public void copyInto(CurrencyFieldSpec target)
	{
		super.copyInto(target);

		// Now make sure the picsize is correct.
		target.setName(target.getName() + AMOUNT_SUFFIX);
		try
		{
			target.setPicSize(m_amtPicSize.toString());
		}
		// Ignore exception, we know we won't get it.
		catch(ParseException pe) {;}
	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(PercentFieldSpec target)
	{
		super.copyInto(target);

		// Now make sure the picsize is correct.
		target.setName(target.getName() + PERCENT_SUFFIX);
		try
		{
			target.setPicSize(m_pctPicSize.toString());
		}
		// Ignore exception, we know we won't get it.
		catch(ParseException pe) {;}
	}


	public Object getControllerObject()
	{
		Component root = (Component) (getParent().getRoot());
		NamedObjectFinder finder = new NamedObjectFinder(root, m_controller, true);
		finder.visit();
		List<AbstractCodeSpec> foundObjs = finder.getAllFoundObjects();
		if (foundObjs == null)
			return finder.getFlattenedGroup();

		// If there was only one then return it.
		if (foundObjs.size() == 1)
			return foundObjs.get(0);

		// There was more than one so we want to find the closest one
		// previous to this object.
		AbstractCodeSpec parent = getParent();
		List kids = parent.getChildren();
		int count = 0;
		for(; count < kids.size(); count++)
			if (kids.get(count).equals(this))
				break;

		// If we didn't find ourselves in the parent then something is
		// very wrong - return null.
		if (count >= kids.size())
		{
			return null;
		}


		// Go back from where we are looking for a previous match on
		// the controllers found.
		count = count - 1;
		for(; count >= 0; count--)
		{
			FieldSpec fs = (FieldSpec)kids.get(count);
			if (foundObjs.contains(fs))
			{
				// found closest match
				return fs;
			}
		}

		// Else no match in the group so just return the first one found.
		return foundObjs.get(0);
	}

	public void getFromTrxCodeForUnits(StringBuffer buff,String setVar,String varName,
								 String trxObject,
								 String jboObject) throws GenException
	{
		; // implemented in PercentAmountUnitSpec
	}

	public void getToTrxCodeForUnits(StringBuffer buff,String varName,String jboObject) throws GenException
	{
		; // implemented in PercentAmountUnitSpec
	}

	public String getPageElementParams()
	{
		return ", PageElement.VAL_CURRENCY_OR_PERCENT, 40";
	}
}
