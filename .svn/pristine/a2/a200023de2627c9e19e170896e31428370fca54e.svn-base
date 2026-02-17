package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.velocity.app.*;
import org.springframework.util.StringUtils;
import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 * Generates the artifacts required by a business event.
 */
public class NavigationItemGenerator 
	extends AbstractCodeGenerator 
{
	private static Map<String, NavigationItemSpec> navigationBeans = null;

	public NavigationItemGenerator(VelocityEngine velocityEngine) {
		super(velocityEngine);
	}

	/**
	 * Generate navigation details for this spec.
	 */
	public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
		// Bail if generateNavigationItem is false
		if (!spec.isGenerateNavigationItem())
			return;

		// Build Map
		buildMap();

		// title of first page will be used as the label
		// if there is no page title then usecase name will be used as label
		List pages = spec.getPresentationSpec().getPages();
		PageSpec pageSpec = (PageSpec) pages.get(0);

		String id = spec.getId();
		String beanId = getNavigationPrefix() + id;
		String navigationId = id + "_ID";

		String navigationLabel = spec.getMenuItem();

		if (navigationLabel == null || navigationLabel.trim().equalsIgnoreCase("")){
			navigationLabel = pageSpec.getName();	
			if (navigationLabel == null || navigationLabel.trim().equalsIgnoreCase(""))
				navigationLabel = spec.getName();
		}
		
		if(spec.isWizardStyle())
			navigationLabel = spec.getName();

		// build URL for this page.
		String outputDir = "/pages/" + getPackageAsDirectory(spec.getPtSubPackage());
		String navigationUrl = outputDir + "/" + pageSpec.getId() + ".jsf";
		
		// build fromOutcome for this page
		List<String> trxCodeList = spec.getTrxCodeList();
		String prefix = getProductCodePrefix(spec);
		String navigationFromOutcome = "";
		String commaSeperator = "";
		for(Iterator<String> itt = trxCodeList.iterator(); itt.hasNext();) {
			String nextTrx = itt.next();
			navigationFromOutcome += commaSeperator + prefix + nextTrx;
			commaSeperator = ",";
		}

		NavigationItemSpec navigationItemSpec = new NavigationItemSpec();
		navigationItemSpec.setNavigationBeanId(beanId);
		navigationItemSpec.setNavigationId(navigationId);
		navigationItemSpec.setNavigationLabel(navigationLabel);
		navigationItemSpec.setNavigationUrl(navigationUrl);
		navigationItemSpec.setNavigationFromOutcome(navigationFromOutcome);
		navigationItemSpec.setFunctionalIdentifier(spec.getFunctionalIdentifier());
		navigationItemSpec.setBusinessEventType(spec.getBusinessEventType());
		navigationItemSpec.setProductCode(spec.getProductCode());
        
        if (StringUtils.hasText(spec.getEventConditionHandler()))
            navigationItemSpec.setEventConditionHandler(getEventConditionHandlerClass(spec, spec.getEventConditionHandler()));
        else if (spec.getDataSpec().hasConditions())
            navigationItemSpec.setEventConditionHandler(getEventConditionHandlerClass(spec));

		navigationBeans.put(beanId, navigationItemSpec);

	}

    private String getEventConditionHandlerClass(UseCaseSpec usecase)
    {
        return usecase.getPtPackage() + "." + usecase.getId() + "EventConditionHandler";
    }
    
    private String getEventConditionHandlerClass(UseCaseSpec usecase, String className)
    {
        return usecase.getPtPackage() + "." + className;
    }
    
	protected String getNavigationItemsFile() {
		return getWebConfigDir() + "navigation" + File.separator + "navigationItems.xml";
	}

	/**
	 **/
	private void buildMap() throws IOException, ParserConfigurationException, SAXException {
		if (navigationBeans != null)
			return;

		// Build map from navigationItems file.
		String navigationItemsFile = getNavigationItemsFile();
		File f = new File(navigationItemsFile);

		// if file doesn't exist, then build the map.
		navigationBeans = new TreeMap<String, NavigationItemSpec>();
		if (f.exists()) {
			FileInputStream fis = null;
			try {
				fis = new FileInputStream(f);
				InputSource input = new InputSource(fis);

				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				DocumentBuilder docBuilder = dbf.newDocumentBuilder();
				Document document = docBuilder.parse(input);
				buildMap(document);
			} finally {
				if (fis != null)
					fis.close();
			}
		}
	}

    /**
     * Build a map from the given xml document.
     */
	private void buildMap(Document document) {
		NodeList nodes = document.getDocumentElement().getElementsByTagName("bean");
		if (nodes == null)
			return;
		for (int nodeIdx = 0; nodeIdx < nodes.getLength(); nodeIdx++) {
			String beanId = null;
			Node nextNode = nodes.item(nodeIdx);
			if (nextNode.getNodeType() == Node.ELEMENT_NODE) {
				Element e = (Element) nextNode;
				beanId = e.getAttribute("id");
			}

			NavigationItemSpec navigationItemSpec = null;
			NodeList children = nextNode.getChildNodes();

			String navigationId = null;
			String navigationLabel = null;
			String navigationUrl = null;
			String navigationFromOutcome = null;
			String functionalIdentifier = null;
			String businessEventType = null;
			String productCode = null;
            String eventConditionHandler = null;

			for (int childIdx = 0; childIdx < children.getLength(); childIdx++) {
				Node nextChildNode = children.item(childIdx);
				if (nextChildNode.getNodeType() == Node.ELEMENT_NODE) {
					Element e = (Element) children.item(childIdx);
					if (e.getAttribute("name") != null
							&& e.getAttribute("name").trim().length() > 0) {
						if (e.getAttribute("name").equals("id"))
							navigationId = e.getAttribute("value");
						if (e.getAttribute("name").equals("label"))
							navigationLabel = e.getAttribute("value");
						if (e.getAttribute("name").equals("url"))
							navigationUrl = e.getAttribute("value");
						if (e.getAttribute("name").equals("fromOutcome"))
							navigationFromOutcome = e.getAttribute("value");
						if (e.getAttribute("name").equals("functionalIdentifier"))
							functionalIdentifier = e.getAttribute("value");
						if (e.getAttribute("name").equals("businessEventType"))
							businessEventType = e.getAttribute("value");
						if (e.getAttribute("name").equals("productCode"))
                            productCode = e.getAttribute("value");
                        if (e.getAttribute("name").equals("eventConditionHandler")) {
                            NodeList beans = e.getElementsByTagName("bean");
                            // assume 1 event condition handler
                            Element bean = (Element)beans.item(0);
                            eventConditionHandler = bean.getAttribute("class");
                        }
					}

				}
			}
			navigationItemSpec = new NavigationItemSpec();
			navigationItemSpec.setNavigationBeanId(beanId);
			navigationItemSpec.setNavigationId(navigationId);
			navigationItemSpec.setNavigationLabel(navigationLabel);
			navigationItemSpec.setNavigationUrl(navigationUrl);
			navigationItemSpec.setNavigationFromOutcome(navigationFromOutcome);
			navigationItemSpec.setFunctionalIdentifier(functionalIdentifier);
			navigationItemSpec.setBusinessEventType(businessEventType);
			navigationItemSpec.setProductCode(productCode);
			navigationItemSpec.setEventConditionHandler(eventConditionHandler);
            
			if (navigationId != null)
				navigationBeans.put(beanId, navigationItemSpec);
		}
	}

	/**
	 * This saves the map information to the file system. This should be called
	 * from the master CodeGenerator.finish()
	 */
	public void saveMap() throws IOException, TargetExistsException {
		// Bail if we never built the map info.
		if (navigationBeans == null)
			return;

		String templateName = "NavigationItems";

		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		template.replace("navBeanInfo", navigationBeans);
        
		String navigationItemsFile = getNavigationItemsFile();
		File f = new File(navigationItemsFile);
		template.save(f, true);
	}
	
	/**
	 * Default prefix for all generated navigation items.  Override this method if
	 * another prefix is preferred.
	 */
	protected String getNavigationPrefix() {
		return "nav";
	}
}