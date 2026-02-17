package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907,ENHT0111 */

public class FieldHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public FieldHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public void handle(Element tag, Object userData)
        throws ParseException
    {
        GroupSpec group = (GroupSpec)userData;

        // Create this field.
        String name = getRequiredValue(tag, "name");
        String label = getOptionalValue(tag, "label");
        String controlType = getRequiredValue(tag, "controltype");
        String datatype = getRequiredValue(tag, "datatype");

        //System.out.println("\t\tfieldname " + name);
		int ct = getControlType(controlType);
        int dt = getDataType(datatype);
        FieldSpec field =
            FieldSpec.construct(getControlType(controlType),
                                   dt,
                                   name,
                                   label);
        group.addField(field);
        field.setDataGroupParent(group);

        boolean flag = getBooleanValue(tag, "readonly", false);
        field.setReadOnly(flag);

        String reqValue = getOptionalValue(tag, "properties");
        if (reqValue == null)
            reqValue = "";
        if (reqValue.equals("required"))
            field.setRequired(true);
        else
            field.setRequired(false);

        String value = getRequiredValue(tag, "picsize");
        field.setPicSize(value);

        // Check to make sure that if the data type is appropriate
        // for the specified picsize.
        PicSize pic = field.getPicSize();
        if ((pic.getPrecision() > 0)
        &&  (!((dt == FieldSpec.DATATYPE_CURRENCY) ||
               (dt == FieldSpec.DATATYPE_PERCENT)  ||
               (dt == FieldSpec.DATATYPE_UNIT)     ||
               (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT) ||
               (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT) ||
               (dt == FieldSpec.DATATYPE_DOUBLE) ||
               (dt == FieldSpec.DATATYPE_STRING && controlType.equalsIgnoreCase("TEXTAREA")))))
        {
                throw new ParseException("Field datatype must be real.number, currency, unit, percent or text with control type TextArea) if there is a picsize on field '" + name + "'.");
        }

		// Check to make sure that datatype file is always and only used with
		// control file.upload.
		if (ct == FieldSpec.CONTROLTYPE_FILE_UPLOAD && dt != FieldSpec.DATATYPE_FILE)
			throw new ParseException("Only datatype of file is supported for controltype file.upload");
		if (ct != FieldSpec.CONTROLTYPE_FILE_UPLOAD && dt == FieldSpec.DATATYPE_FILE)
			throw new ParseException("Datatype of file is supported only for controltype file.upload");
        
        // Get the controller for percent.currencty fields.
        String controller = getOptionalValue(tag, "controller");
        boolean hasController = false;
        if ((controller != null)
        &&  (!controller.equals("")))
            hasController = true;
        if (hasController) {
            if (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT) {
                ((PercentAmountFieldSpec)field).
                    setController(controller);
            }
            else if (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT) {
                ((PercentAmountUnitFieldSpec)field).
                    setController(controller);
            }
            else {
                throw new ParseException("Error on field '" +
                                         field.getName() +
                                         "'.  Only percent.currency types are allowed to have a controller.");
            }
        }
        else {
            if (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT) {
                throw new ParseException("Error percent.currency field '" +
                                         field.getName() +
                                         "' must have a specified controller.");
            }
            else if (dt == FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT) {
                throw new ParseException("Error percent.currency.unit field '" +
                                         field.getName() +
                                         "' must have a specified controller.");
            }
        }

        // security related
        String area = getOptionalValue(tag, "functional.area");
        if (area != null)
            field.setFunctionalArea(area);
        else
            field.setFunctionalArea("");
        
        String busEvent = getOptionalValue(tag, "business.event");
        if (busEvent != null)
            field.setBusinessEvent(busEvent);
        else
            field.setBusinessEvent("");
        
        String busFunction = getOptionalValue(tag, "business.function");
        if (busFunction != null)
            field.setBusinessFunction(busFunction);
        else
            field.setBusinessFunction("");
        
        String busEventType = getOptionalValue(tag, "business.event.type");
        if (busEventType != null)
            field.setBusinessEventType(busEventType);
        else
            field.setBusinessEventType("");
        
        String productCode = getOptionalValue(tag, "productCode");
        if (productCode != null)
            field.setProductCode(productCode);
        
        setZeroDisplayAttribute(tag, field, dt);
        
        // Visit the children and gather info ...
        HashMap map = new HashMap();
        map.put("default.value",
                getHandler(tag.getTagName(), "default.value",
                           new DefaultValueHandler(getParserFactory())));
        map.put("description",
                getHandler(tag.getTagName(), "description",
                           new DescriptionHandler(getParserFactory())));
        map.put("jbodetails",
                getHandler(tag.getTagName(), "jbodetails",
                           new JBODetailsHandler(getParserFactory())));
        map.put("allowable.values",
                getHandler(tag.getTagName(), "allowable.values",
                           new AllowableValuesHandler(getParserFactory())));
        map.put("error.codes",
                getHandler(tag.getTagName(), "error.codes",
                           new ErrorCodesHandler(getParserFactory())));
        map.put("dev.details.f",
                getHandler(tag.getTagName(), "dev.details.f",
                           getFieldDevDetailsHandlerInstance()));
        map.put("conditions",
                getHandler(tag.getTagName(), "conditions",
                           new ConditionsHandler(getParserFactory())));
        map.put("tech.notes",
                getHandler(tag.getTagName(), "tech.notes",
                           new TechnicalNotesHandler(getParserFactory())));
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                           new ModCommentHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
        visitor.visit();
    }

    /**
     * For numeric fields, set the flag indicating whether zero values
     * should be displayed as zero, or left blank.
     */
    protected void setZeroDisplayAttribute(Element tag, FieldSpec field, int dataType)
    {
        field.setDisplayZeroes(getOptionalBooleanValue(tag, "displayZeroes", true));
    }
    
    /**
     * Factory method used to create an instance of a handler for 
     * the element <code>dev.details.f</code>.
     */
    protected FieldDevDetailsHandler getFieldDevDetailsHandlerInstance()
    {
        return new FieldDevDetailsHandler(getParserFactory());
    }
    
    /**
       Turns the text string into its int value.
    **/
    protected int getDataType(String value)
    {
        if (value.equalsIgnoreCase("currency"))
            return FieldSpec.DATATYPE_CURRENCY;
        else if (value.equalsIgnoreCase("percent"))
            return FieldSpec.DATATYPE_PERCENT;
        else if (value.equalsIgnoreCase("percent.currency"))
            return FieldSpec.DATATYPE_PERCENT_AMOUNT;
        else if (value.equalsIgnoreCase("percent.currency.unit"))
            return FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT;
        else if (value.equalsIgnoreCase("unit"))
            return FieldSpec.DATATYPE_UNIT;
        else if (value.equalsIgnoreCase("number"))
            return FieldSpec.DATATYPE_INT;
        else if (value.equalsIgnoreCase("text"))
            return FieldSpec.DATATYPE_STRING;
        else if (value.equalsIgnoreCase("date"))
            return FieldSpec.DATATYPE_DATE;
        else if (value.equalsIgnoreCase("date-all-nines"))
            return FieldSpec.DATATYPE_DATE_9;
        else if (value.equalsIgnoreCase("date-mmdd"))
            return FieldSpec.DATATYPE_DATE_MMDD;
        else if (value.equalsIgnoreCase("effective.date"))
            return FieldSpec.DATATYPE_DATE_EFFECTIVE;
        else if (value.equalsIgnoreCase("real.number"))
            return FieldSpec.DATATYPE_DOUBLE;
        else if (value.equalsIgnoreCase("timestamp"))
            return FieldSpec.DATATYPE_TIMESTAMP;
        else if (value.equalsIgnoreCase("boolean"))
            return FieldSpec.DATATYPE_BOOLEAN;
        else if (value.equalsIgnoreCase("file"))
			return FieldSpec.DATATYPE_FILE;
        else {
            throw new Error("Bad data type: " + value);
        }
    }

    /**
       Turns the text string into its int value.
    **/
    protected int getControlType(String value)
    {
        if (value.equalsIgnoreCase("text"))
            return FieldSpec.CONTROLTYPE_TEXT;
        else if (value.equalsIgnoreCase("textarea"))
            return FieldSpec.CONTROLTYPE_TEXTAREA;
        else if (value.equalsIgnoreCase("dropdown"))
            return FieldSpec.CONTROLTYPE_DROPDOWN;
        else if (value.equalsIgnoreCase("listbox"))
            return FieldSpec.CONTROLTYPE_LISTBOX;
        else if (value.equalsIgnoreCase("date"))
            return FieldSpec.CONTROLTYPE_DATE;
        else if (value.equalsIgnoreCase("radio"))
            return FieldSpec.CONTROLTYPE_RADIO;
        else if (value.equalsIgnoreCase("checkbox"))
            return FieldSpec.CONTROLTYPE_CHECKBOX;
        else if (value.equalsIgnoreCase("shuttle.listbox"))
            return FieldSpec.CONTROLTYPE_SHUTTLE_LISTBOX;
		else if (value.equalsIgnoreCase("file"))
			return FieldSpec.CONTROLTYPE_FILE_UPLOAD;
		else if (value.equalsIgnoreCase("zipcode"))
            return FieldSpec.CONTROLTYPE_ZIPCODE;
		else if (value.equalsIgnoreCase("file.upload"))
			return FieldSpec.CONTROLTYPE_FILE_UPLOAD;
		else {
            throw new Error("Bad control type: " + value);
        }
    }
}
