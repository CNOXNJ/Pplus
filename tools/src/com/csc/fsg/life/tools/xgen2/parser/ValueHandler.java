package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class ValueHandler
	extends AbstractTagHandler
	implements TagHandler
{
    private boolean warningIssued = false;
    
	public ValueHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;
		AllowableValuesSpec avs = field.getAllowableValuesSpec();
        String core = getRequiredValue(tag, "id");
        
        if (avs.hasRef() && !warningIssued) {
            System.out.println("   Warning: " + field.getName() + " has AV values and AV ref defined.");
            warningIssued = true;
            return;
        }
        
		if (field.getDefaultValue() != null 
		&& field.getDefaultValue() instanceof FixedDefaultValueSpec) {
			 FixedDefaultValueSpec dspec = (FixedDefaultValueSpec)field.getDefaultValue();
			 avs.setDefault(dspec.getValue().trim());
		}

        avs.addAllowableValue(new AllowableValueSpec(core.trim(), getText(tag)));
	}
}
