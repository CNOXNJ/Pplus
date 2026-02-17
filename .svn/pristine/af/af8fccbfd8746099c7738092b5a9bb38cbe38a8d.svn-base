package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

public class FieldDevDetailsHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public FieldDevDetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
      	FieldSpec field = (FieldSpec)userData;

      	field.setAlignment  ( getOptionalValue(tag, "alignment"));
		field.setCapitalization  ( getOptionalValue(tag, "capitalization"));

	  	String filler = getOptionalValue(tag, "filler");
	  	if ((filler != null) && (filler.length() > 0))
	  	{
		  	if (filler.equalsIgnoreCase("space"))
				filler = " ";
			else if (filler.equalsIgnoreCase("none"))
				filler = "";
			field.setFiller(filler);
	  	}

	  	field.setPresentationPicsize  	( getOptionalValue(tag, "presentation.picsize") );
	  	if (field instanceof PercentAmountUnitFieldSpec)
		{
			PercentAmountUnitFieldSpec paufield =
				(PercentAmountUnitFieldSpec) field;
			paufield.setAmountPicSize          ( getOptionalValue(tag, "amount.picsize"));
			paufield.setPercentPicSize         ( getOptionalValue(tag, "percent.picsize"));
			paufield.setUnitPicSize		       ( getOptionalValue(tag, "unit.picsize"));
		}
		else if (field instanceof PercentAmountFieldSpec)
		{
			PercentAmountFieldSpec pafield =
				(PercentAmountFieldSpec) field;
			pafield.setAmountPicSize          ( getOptionalValue(tag, "amount.picsize"));
			pafield.setPercentPicSize         ( getOptionalValue(tag, "percent.picsize"));
		}
        field.setPresentationOnly       ( getOptionalBooleanValue(tag, "presentation.only", false));     
        field.setMetadataPrefix         ( getOptionalValue(tag, "metadataPrefix"));
		field.setDeleteType		  		( getOptionalBooleanValue(tag, "deleteType", false));
		field.setUseAllowableValues     ( getOptionalBooleanValue(tag, "use.allowable.values", true));
		field.setBinding	  			( getOptionalBooleanValue(tag, "binding", false));
        field.setRowOptionsUnique       ( getOptionalBooleanValue(tag, "row.options.unique", false));
        
        String controlValue = getOptionalValue(tag, "control.value");
        if (controlValue != null && controlValue.trim().length() > 0)
            field.setControlValue(controlValue);
        
		//set corresponding detail field for Index/detail case to call appropriate getter
		//method in table model
		String correspondingDetailField = getOptionalValue(tag, "correspondingDetailField");
		if(!correspondingDetailField.equals(""))
			field.setCorrespondingDetailField(correspondingDetailField);
		field.setIndexDetailType(getOptionalValue(tag, "index.detail.type"));

		if(!getOptionalValue(tag, "conditionState").equals(""))
            field.setConditionState(getOptionalValue(tag, "conditionState"));

		if (field instanceof DateFieldSpec) {
			DateFieldSpec dfield = (DateFieldSpec) field;
			dfield.setDateDefault( getOptionalValue(tag, "dateDefault"));
		}
        
        String mapping = getOptionalValue(tag, "mapping");
        if (mapping != null && mapping.trim().length() > 0)
            field.setMapping(mapping);
        
        String uploadFileTypes = getOptionalValue(tag, "upload.file.types");
        if (uploadFileTypes != null && uploadFileTypes.trim().length() > 0)
        {
        	if (field instanceof FileUploadFieldSpec) 
        	{
        		FileUploadFieldSpec ffield = (FileUploadFieldSpec) field;
        		ffield.setUploadFileTypes(uploadFileTypes);
        	}
            else
            {
            	throw new UnsupportedOperationException("\"upload.file.types\" can only be an attribute of a field, whose controltype is \"file.upload\"");
            }
        }
	}
}