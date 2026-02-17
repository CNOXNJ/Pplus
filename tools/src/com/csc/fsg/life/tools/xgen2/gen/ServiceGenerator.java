package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 * Generator responsible for generating the Service interfaces and
 * implementation classes.
 */
public class ServiceGenerator extends AbstractCodeGenerator
{

    public ServiceGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws GenException
    {
        this.useCaseSpec = useCaseSpec;

        try {

            // should we generate the service classes?
            if (useCaseSpec.generateService()) {
                generateServiceInterface(useCaseSpec, genShell);
                generateServiceImplementation(useCaseSpec, genShell);
            }
        } catch (Exception e) {
            throw new GenException(e);
        }

    }

    /**
     * Generate the business service implementation class.
     */
    protected void generateServiceImplementation(UseCaseSpec useCaseSpec,
                                                 AbstractCodeGenerator genShell)
            throws Exception
    {
        genShell.bumpNumGenerateRequests();
  
        try {
            // get template
            String templateName = "ServiceImplementation";
            TemplateEditor template = new TemplateEditor();
    		template.setTemplate(getTemplateDir(), templateName);

            // replace template tags
            template.replace("useCaseSpec", useCaseSpec);
            template.replace("generator", this);

            // save the generated code to the filesystem
			String existingDir = getExistingServicesDir(useCaseSpec.getBizServicePackage());
			String outputDir = getBizOutputDir(useCaseSpec.getBizServicePackage());
            if (isDebug())
                System.out.println("     " + outputDir);
            File saveFile = new File(outputDir + File.separator + getServiceName() + "Impl.java");
            File existingFile = new File(existingDir + File.separator + getServiceName() + "Impl.java");
            template.save(existingFile,saveFile, false);

            genShell.bumpNumGenerated();
            
        } catch (TargetExistsException e) {           
            System.out.println(e.getMessage());
        }
    }

    /**
     * Generate the business service interface class.
     */
    protected void generateServiceInterface(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws Exception
    {
        try {
            genShell.bumpNumGenerateRequests();

            // get template
            String templateName = "ServiceInterface";
            TemplateEditor template = new TemplateEditor();
    		template.setTemplate(getTemplateDir(), templateName);

            // replace template tags
            template.replace("useCaseSpec", useCaseSpec);
            template.replace("generator", this);

            // save the generated code to the filesystem
			String existingDir = getExistingServicesDir(useCaseSpec.getBizServicePackage());
			String outputDir = getBizOutputDir(useCaseSpec.getBizServicePackage());
            if (isDebug())
                System.out.println("     " + outputDir);
            File saveFile = new File(outputDir + File.separator + getServiceName() + ".java");
            File existingFile = new File(existingDir + File.separator + getServiceName() + ".java");
            template.save(existingFile,saveFile, false);

            genShell.bumpNumGenerated();
            
        } catch (TargetExistsException e) {
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Render project import template for backing bean.
     */
	public String renderProjectImports()
		throws IOException
	{
		String templateName = "ServiceImports";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}
}
