package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.GroupDetails;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.parser.GroupDevDetailsHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/**
 */
public class PPlusGroupDevDetailsHandler
    extends GroupDevDetailsHandler 
{
    
    public PPlusGroupDevDetailsHandler(ParserHandlerFactory factory) {
        super(factory);
    }
    
    public void handle(Element tag, 
                       Object userData)
        throws ParseException 
    {
        // Do all the base work first.
        super.handle(tag, userData);
        
        if (userData instanceof GroupSpec) {
            GroupSpec group = (GroupSpec)userData;
            GroupDetails details = (GroupDetails)group.getUserObject();
            if (details == null) {
                details = new GroupDetails();
                group.setUserObject(details);
            }
            
            details.setViewTable(getOptionalValue(tag, "viewTable"));
        }
    }
}
