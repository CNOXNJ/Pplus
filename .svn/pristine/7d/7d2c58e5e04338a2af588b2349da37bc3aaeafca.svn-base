package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

public class FunctionalTestObjectHandler
	extends AbstractTagHandler
	implements TagHandler
{
	public FunctionalTestObjectHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		UseCaseSpec useCase = (UseCaseSpec)userData;
        
        String searchContract = getOptionalValue(tag, "search.contract");
        if (searchContract != null && searchContract.trim().length() > 0)
        	useCase.setFunctionalTestSearchContract(searchContract);
        
        String specificContract = getOptionalValue(tag, "specific.contract");
        if (specificContract != null && specificContract.trim().length() > 0)
        	useCase.setFunctionalTestSpecificContract(specificContract);

        String preStep = getOptionalValue(tag, "pre.step");
        if (preStep != null && preStep.trim().length() > 0)
        	useCase.setFunctionalTestPreStep(preStep);

        boolean invokePage = getOptionalBooleanValue(tag, "invoke.page", true);
        useCase.setFunctionalTestInvokePage(invokePage);
        
        String postStep = getOptionalValue(tag, "post.step");
        if (postStep != null && postStep.trim().length() > 0)
        	useCase.setFunctionalTestPostStep(postStep);
	}
}
