package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

public class BusinessObjectHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public BusinessObjectHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		UseCaseSpec useCase = (UseCaseSpec) userData;

        BusinessObjectSpec spec = new BusinessObjectSpec();
        
        spec.setName(getRequiredValue(tag, "name"));
        
        String alias = getOptionalValue(tag, "alias");
        if (alias != null && alias.trim().length() > 0)
            spec.setAlias(alias);

        String pkg = getOptionalValue(tag, "package");
        if (pkg != null && pkg.trim().length() > 0)
            spec.setPkg(pkg);
        
        String type = getOptionalValue(tag, "type");
        if (type != null && type.trim().length() > 0)
            spec.setType(type);
        
        useCase.addBusinessObject(spec);
	}

}
