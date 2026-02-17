package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;
import java.util.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class DevDetailsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DevDetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		UseCaseSpec useCase = (UseCaseSpec)userData;
        
		useCase.setEventId(getOptionalValue(tag, "eventid"));
		useCase.setId(getOptionalValue(tag, "id"));
		useCase.setDescription(getOptionalValue(tag, "description"));
		useCase.setInquiryEventType(getOptionalBooleanValue(tag, "inquiryeventtype", false));
		useCase.setUpdateEventType(getOptionalBooleanValue(tag, "updateeventtype", false));
		useCase.setAddEventType(getOptionalBooleanValue(tag, "addeventtype", false));
		useCase.setDeleteEventType(getOptionalBooleanValue(tag, "deleteeventtype", false));
        useCase.setQuickView(getOptionalBooleanValue(tag, "quickView", false));
        useCase.setGenerateBO(getOptionalBooleanValue(tag, "generateBO", false));
        useCase.setGenerateService(getOptionalBooleanValue(tag, "generateService", true));
        useCase.setSaveState(getOptionalBooleanValue(tag, "saveState", true));
		useCase.setExistingJbo(getOptionalValue(tag, "existingJbo"));
		useCase.setJboType(getOptionalValue(tag, "jboType"));	
		useCase.setPtPackage(getOptionalValue(tag, "axPackage"));
		useCase.setCustomInitCode(getOptionalValue(tag, "custom.init.code"));
		useCase.setCustomDisqEvents(getOptionalBooleanValue(tag, "custom.dq.trx", false));
		useCase.setGenerateNavigationItem(getOptionalBooleanValue(tag, "generateNavigationItem", true));
        useCase.setEventConditionHandler(getOptionalValue(tag, "event.condition.handler"));
        useCase.setDefaultCompanyField(getOptionalValue(tag, "default.company.field"));
        
		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("custom.include",
				getHandler(tag.getTagName(), "custom.include",
						   new CustomIncludeHandler(getParserFactory())));

		map.put("custom.import",
				getHandler(tag.getTagName(), "custom.import",
						   new CustomImportHandler(getParserFactory())));

        map.put("business.object",
                getHandler(tag.getTagName(), "business.object",
                           new BusinessObjectHandler(getParserFactory())));
        
        map.put("functional.test.object",
                getHandler(tag.getTagName(), "functional.test.object",
                           new FunctionalTestObjectHandler(getParserFactory())));
        
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}

}
