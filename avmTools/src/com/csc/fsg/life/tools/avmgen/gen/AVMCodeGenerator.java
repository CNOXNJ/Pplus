package com.csc.fsg.life.tools.avmgen.gen;

import java.io.IOException;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.MasterCodeGenerator;
import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BackingBeanGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BaseViewGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BusinessObjectGenerator;
import com.csc.fsg.life.tools.xgen2.gen.HTMLGenerator;
import com.csc.fsg.life.tools.xgen2.gen.JSFGenerator;
import com.csc.fsg.life.tools.xgen2.gen.NavigationItemGenerator;
import com.csc.fsg.life.tools.xgen2.gen.ServiceGenerator;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 * Generates the artifacts required by an  AVM event.
 */
public class AVMCodeGenerator extends AbstractCodeGenerator implements MasterCodeGenerator {

	private static VelocityEngine velocityEngine = new VelocityEngine();

	static {
		// initialize Velocity
		try {

			velocityEngine.setProperty(VelocityEngine.RESOURCE_LOADER, "class");
			velocityEngine.setProperty("class.resource.loader.class",
					"org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
            velocityEngine.setProperty("class.resource.loader.cache", "true");
			velocityEngine.init();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private NavigationItemGenerator navItemGen;
	
	/**
	 * Default constructor.
	 */
	public AVMCodeGenerator() {
		super();
	}	

	/**
	 **/
	public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
		generate(spec);
	}

	/**
	 * Generate the code by creating instances of all the necessary generators.
	 * 
	 * @param avmspec
	 *            usecase spec from parser
	 * @exception
	 */
	public void generate(UseCaseSpec avmspec) throws Exception {
		if (isDebug()) {
			System.out.println("TEMPLATES: " + getTemplateDir());
			System.out.println("PT Dir:   " + getPtOutputDir(avmspec.getPtPackage()));
			//System.out.println("Web Dir :   " + getWebOutputDir(avmspec.getJspDir()));
		}

		resetNumGenerated();

		long startGen, endGen;

		// htmlfile option indicates if we are generating everything
		// or just preview only
		if (m_props.getGenerateHtml() == null) {

			// do we need to generate the business objects?
			if (avmspec.generateBO()) {
				if (isDebug())
					System.out.println("---- Running Generator: BO ----");
				startGen = System.currentTimeMillis();

				BusinessObjectGenerator gen = new BusinessObjectGenerator(velocityEngine);
				gen.setProps(m_props);
				gen.generate(avmspec, this);

				endGen = System.currentTimeMillis();
				UseCaseGenerator.profileLog(1, "BO Generator: " + (endGen - startGen));
			}

			if (m_props.getPerformGenerator(XGenProperties.PERFORM_JSF_GENERATOR)) {
				if (isDebug())
					System.out.println("---- Running Generator: JSF ----");
				startGen = System.currentTimeMillis();

				BaseViewGenerator gen = new JSFGenerator(velocityEngine);
				gen.setProps(m_props);
				gen.generate(avmspec, this);
				
                // generate navigation items
                if (navItemGen == null)
                	navItemGen = new NavigationItemGenerator(velocityEngine);
                navItemGen.setProps(m_props);
                navItemGen.generate(avmspec, this);
                
				endGen = System.currentTimeMillis();
				UseCaseGenerator.profileLog(1, "JSF Generator: " + (endGen - startGen));
			}

			if (m_props.getPerformGenerator(XGenProperties.PERFORM_SERVICE_GENERATOR)) {
				if (isDebug())
					System.out.println("---- Running Generator: Service ----");
				startGen = System.currentTimeMillis();

				ServiceGenerator gen = new ServiceGenerator(velocityEngine);
				gen.setProps(m_props);
				gen.generate(avmspec, this);

				endGen = System.currentTimeMillis();
				UseCaseGenerator.profileLog(1, "Service Generator: " + (endGen - startGen));
			}

			if (m_props.getPerformGenerator(XGenProperties.PERFORM_BACKINGBEAN_GENERATOR)) {
				if (isDebug())
					System.out.println("---- Running Generator: Backing Bean ----");
				startGen = System.currentTimeMillis();

				BackingBeanGenerator gen = new BackingBeanGenerator(velocityEngine);
				gen.setProps(m_props);
				gen.generate(avmspec, this);

				endGen = System.currentTimeMillis();
				UseCaseGenerator.profileLog(1, "Backing Bean Generator: " + (endGen - startGen));
			}
			
//			if (m_props.getPerformGenerator(XGenProperties.PERFORM_METADATA_GENERATOR)) {
//				if (isDebug())
//					System.out.println("---- Running Generator: METADATA ----");
//				startGen = System.currentTimeMillis();
//				FieldMetaDataGenerator gen = new FieldMetaDataGenerator();
//				gen.setProps(m_props);
//				gen.generate(avmspec, this);
//				endGen = System.currentTimeMillis();
//				UseCaseGenerator.profileLog(1, "MetaData Generator: " + (endGen - startGen));
//			}

		} else {
			if (m_props.getPerformGenerator(XGenProperties.PERFORM_HTML_GENERATOR)) {
				if (isDebug())
					System.out.println("---- Running Generator: HTML ----");
				startGen = System.currentTimeMillis();

				BaseViewGenerator gen = new HTMLGenerator(velocityEngine);
				gen.setProps(m_props);
				gen.generate(avmspec, this);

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
	   Perform any generation or cleanup needed after all 
	   files are processed.
	**/
	public void finish() throws GenException {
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
		
	}

	public String nameToId(String s, AbstractCodeSpec spec) {
		return null;
	}
}
