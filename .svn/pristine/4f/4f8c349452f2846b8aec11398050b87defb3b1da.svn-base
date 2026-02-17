package com.csc.fsg.life.tools.xgen2.gen;

import java.text.NumberFormat;
import java.util.*;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.model.AllowableValueSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.CurrencyFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.DropdownFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PercentFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;

public class HTMLGenerator extends BaseViewGenerator {
    public HTMLGenerator(VelocityEngine velocityEngine) {
        super(velocityEngine);
    }

    public String getTemplatePrefix() {
        return "HTML";
    }

    protected String getFileExtension() {
        return ".html";
    }

    protected boolean mergePages() {
        return true;
    }
    
    /**
     * Returns the code required to render a DropdownFieldSpec.
     */
    public String renderControl(DropdownFieldSpec field) 
    {
		String templateName = null;
 
		// use different tamplate if the control is multi-select
		if (field.isMultiSelect())
			templateName = "MultiDropdown";
		else
			templateName = "Dropdown";

		Map additionalValues = new HashMap();
		AllowableValuesSpec avSpec = field.getAllowableValuesSpec();
		avSpec.buildAVList();
		List<AllowableValueSpec> values = avSpec.getAllowableValues();
		additionalValues.put("allowableValues", values);

		return renderControl(templateName, field, additionalValues);
    }
    
    /**
     * Returns the code required to render a RadioButtonGroupFieldSpec.
     */
    public String renderControl(RadioButtonGroupFieldSpec field)
    {
		Map additionalValues = new HashMap();

		AllowableValuesSpec avSpec = field.getAllowableValuesSpec();
		avSpec.buildAVList();
		List<AllowableValueSpec> values = avSpec.getAllowableValues();
		additionalValues.put("allowableValues", values);

		return renderControl("Radio", field, additionalValues);
    }
    
    /**
     * Format a string for display in read only currency fields.
     */
    public String getDisplayCurrency(CurrencyFieldSpec field)
    {
        int length = field.getPicSizeLength();
        int scale = field.getPicSizePrecision();
        
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        nf.setMinimumIntegerDigits(length);
        nf.setMaximumIntegerDigits(length);
        nf.setMinimumFractionDigits(scale);
        nf.setMaximumFractionDigits(scale);
        
        return nf.format(0.0);
    }
    
    /**
     * Format a string for display in read only percent fields.
     */
    public String getDisplayPercent(PercentFieldSpec field)
    {
        int length = field.getPicSizeLength();
        int scale = field.getPicSizePrecision();
        
        NumberFormat nf = NumberFormat.getPercentInstance();
        nf.setMinimumIntegerDigits(length);
        nf.setMaximumIntegerDigits(length);
        nf.setMinimumFractionDigits(scale);
        nf.setMaximumFractionDigits(scale);
        
        return nf.format(0.0);
    }
}
