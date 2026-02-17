package com.csc.fsg.life.tools.xgen2.gen;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.DataSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

public class EventConditionHandlerGenerator extends AbstractCodeGenerator
{
    // list of objects used for event conditions
    private List<String> usedObjects = null;
    
    public EventConditionHandlerGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws GenException
    {

        this.useCaseSpec = useCaseSpec;
        
        // create new list of new objects
        usedObjects = new ArrayList<String>();

        // bail if we have no event conditions
        DataSpec dataSpec = useCaseSpec.getDataSpec();
        if (!dataSpec.hasConditions())
            return;
        
        String targetPage = null;
        try {
            generateHandler(useCaseSpec, dataSpec, genShell);
        } catch (Exception e) {
            reportGenFailure(targetPage, e);
            throw new GenException(e);
        }

    }

    /**
     * Generate an Event Condition Handler if necessary.
     */
    private void generateHandler(UseCaseSpec useCaseSpec, DataSpec dataSpec, AbstractCodeGenerator genShell)
		throws Exception
    {
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = "EventConditionHandler";
        TemplateEditor template = new TemplateEditor();
        template.setTemplate(getTemplateDir(), templateName);

        // replace template tags
        template.replace("useCaseSpec", useCaseSpec);
        template.replace("conditions", dataSpec.getConditions());
        template.replace("generator", this);
		template.replace("xgenprops", m_props);

        // save the generated code to the filesystem
        String outputDir = getPtOutputDir(useCaseSpec.getPtPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        File saveFile = new File(outputDir + File.separator + getEventConditionHandlerName() + ".java");
        template.save(saveFile, true);

        genShell.bumpNumGenerated();
    }
    
    /**
     * 
     * @param objectName
     * @return
     */
    public boolean hasObjectBeenUsed(String objectName)
    {
    	if (usedObjects.contains(objectName))
            return true;
        else {
            usedObjects.add(objectName);
            return false;
        }
    }
    
    /**
     * 
     * @return
     */
    public boolean isObjectFirst()
    {
    	if (usedObjects.size() == 1)
    		return true;
    	else
            return false;
    }
}