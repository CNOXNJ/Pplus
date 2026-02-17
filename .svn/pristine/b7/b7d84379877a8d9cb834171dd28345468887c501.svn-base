package com.csc.fsg.life.tools.pplusgen.gen;

import java.io.IOException;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.MasterCodeGenerator;
import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.gen.AvmPageFieldInformationGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BackingBeanGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BaseViewGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BusinessObjectGenerator;
import com.csc.fsg.life.tools.xgen2.gen.FieldMetaDataGenerator;
import com.csc.fsg.life.tools.xgen2.gen.HTMLGenerator;
import com.csc.fsg.life.tools.xgen2.gen.JSFGenerator;
import com.csc.fsg.life.tools.xgen2.gen.NavigationItemGenerator;
import com.csc.fsg.life.tools.xgen2.gen.ServiceGenerator;
import com.csc.fsg.life.tools.xgen2.gen.testcond.TestConditionsGenerator;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 * Generates the artifacts required by an PPLUS business event.
 */
public class PPlusCodeGenerator extends AbstractCodeGenerator implements MasterCodeGenerator {
   
	private static VelocityEngine velocityEngine = new VelocityEngine();
	
	static {
	    // initialize Velocity
        try {
        	velocityEngine.setProperty(VelocityEngine.RESOURCE_LOADER, "class");
            velocityEngine.setProperty("class.resource.loader.class",
                    "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
            velocityEngine.setProperty("class.resource.loader.cache", "true");
            velocityEngine.init();        	  
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
	}
	
//	private DataCollectGenerator dcgen;
	private NavigationItemGenerator navItemGen;
	private FieldMetaDataGenerator metaGen;
    private AvmPageFieldInformationGenerator avmPageFieldInfoGen;
//	private FunctionalTestGenerator funcGen;
	
    /**
     * Default constructor.
     */
    public PPlusCodeGenerator() {
        super();
    }

	/**
	   Perform any generation or cleanup needed after all 
	   files are processed.
	**/
	public void finish()
		throws GenException
	{
/*		if (dcgen != null) {
			try {
				dcgen.saveMap();
				bumpNumGenerated();
			}
			catch(IOException ioe) {
				reportGenFailure("Faces DC Generator", ioe);
				throw new GenException(ioe);
			}
		}
*/		
     if (navItemGen != null) {
         try {
             navItemGen.saveMap();
             bumpNumGenerated();
         }
         catch(IOException ioe) {
             reportGenFailure("NavigationItems Generator", ioe);
             throw new GenException(ioe);
         }
     }
     /*
     if (avmPageFieldInfoGen != null) {
         try {
             avmPageFieldInfoGen.saveMap();
             bumpNumGenerated();
         }
         catch(IOException ioe) {
             reportGenFailure("AvmPageFieldInformation Generator", ioe);
             throw new GenException(ioe);
         }
     }
     */
		if (metaGen != null) {
			try {
				metaGen.saveMap();
			}
			catch(IOException ioe) {
				reportGenFailure("MetaData Generator", ioe);
				throw new GenException(ioe);
			}
		}
/*		if (funcGen != null) {
			try {
				funcGen.saveMasterTest();
			}
			catch(IOException ioe) {
				reportGenFailure("Functional Test Generator", ioe);
				throw new GenException(ioe);
			}
		}
*/
	}
    
    
    /**
     **/
    public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
        generate(spec);
    }

    /**
     * Generate the code by creating instances of all the necessary generators.
     * 
     * @param pplusspec
     *            usecase spec from parser
     * @exception
     */
    public void generate(UseCaseSpec pplusspec) throws Exception {
        if (isDebug()) {
            System.out.println("Templates: " + getTemplateDir());
            System.out.println("Biz Dir:   " + getBizOutputDir(pplusspec.getPtPackage()));
            System.out.println("Web Dir :   " + getWebOutputDir(pplusspec.getPtSubPackage()));
        }

        resetNumGenerated();

        long startGen, endGen;

        // htmlfile option indicates if we are generating everything
        // or just preview only
        if (m_props.getGenerateHtml() == null) {

            // do we need to generate the business objects?
            if (pplusspec.generateBO()) {
                if (isDebug())
                    System.out.println("---- Running Generator: BO ----");
                startGen = System.currentTimeMillis();

                BusinessObjectGenerator gen = new BusinessObjectGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "BO Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_JSF_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: JSF ----");
                startGen = System.currentTimeMillis();

                BaseViewGenerator gen = new JSFGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                // generate navigation items
                if (navItemGen == null)
                	navItemGen = new NavigationItemGenerator(velocityEngine);
                navItemGen.setProps(m_props);
                navItemGen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "JSF Generator: " + (endGen - startGen));
                
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_SERVICE_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: Service ----");
                startGen = System.currentTimeMillis();

                ServiceGenerator gen = new ServiceGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Service Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_BACKINGBEAN_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: Backing Bean ----");
                startGen = System.currentTimeMillis();

                BackingBeanGenerator gen = new BackingBeanGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Backing Bean Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_DEVELOPERSCHKLST_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: DEV CHKLIST ----");
                startGen = System.currentTimeMillis();
                // DevelopersChecklistGenerator gen = new
                // DevelopersChecklistGenerator();
                // gen.setProps(m_props);
                // gen.generate(pplusspec, this);
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Dev Checklist Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_TESTCONDITION_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: TEST COND ----");
                startGen = System.currentTimeMillis();
                
                TestConditionsGenerator gen = new PPlusTestConditionsGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);
                
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Test Cond Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_METADATA_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: METADATA ----");
                startGen = System.currentTimeMillis();
                
                if(metaGen == null)
                	metaGen = new FieldMetaDataGenerator();
                
                metaGen.setProps(m_props);
                metaGen.generate(pplusspec, this);
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "MetaData Generator: " + (endGen - startGen));
            }

        } else {
            if (m_props.getPerformGenerator(XGenProperties.PERFORM_HTML_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: HTML ----");
                startGen = System.currentTimeMillis();

                BaseViewGenerator gen = new HTMLGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "HTML Generator: " + (endGen - startGen));
            }
        }

        System.out.println("   Generated " + getNumGenerated() + " of " + getNumGenerateRequests()
                + " files.");

        // If all failed, then give them a usage message.
        if (getNumGenerated() < 1)
            usage();
    }

    /**
     * Turns a name (group, field, etc.) into a valid identifier.
     * 
     * @param s
     *            The name to convert
     * @param spec
     *            The object the name is on.
     */
    public String nameToId(String s, AbstractCodeSpec spec) {
        // If this is a field spec and it is the effective date.
        if (spec instanceof FieldSpec) {
            FieldSpec fs = (FieldSpec) spec;
            if (fs.getDataType() == FieldSpec.DATATYPE_DATE_EFFECTIVE)
                return "processDate";
        }

        // Else, fallback on the core functionality.
        return null;
    }
}
