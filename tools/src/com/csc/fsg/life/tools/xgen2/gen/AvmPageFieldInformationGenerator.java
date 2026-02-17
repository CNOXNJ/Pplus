package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.velocity.app.VelocityEngine;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TargetExistsException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.*;

public class AvmPageFieldInformationGenerator extends AbstractCodeGenerator
{
    private Map<String, NavigationItemSpec> avmPageMap = null;

    public AvmPageFieldInformationGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    /**
     * Generate avm page and field details for this spec.
     */
    public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
        // Bail if generateNavigationItem is false
        if (!spec.isGenerateNavigationItem())
            return;

        // Build Maps
        buildPageMap();

        // title of first page will be used as the label
        // if there is no page title then usecase name will be used as label
        List pages = spec.getPresentationSpec().getPages();
        PageSpec pageSpec = (PageSpec) pages.get(0);

        String id = spec.getId();
        String beanId = id;
        String pageId = id + "_ID";
        String pageDescription = spec.getDescription();
        if (pageDescription == null
        ||  pageDescription.trim().length() == 0)
            pageDescription = spec.getName();

        // build URL for this page.
        String outputDir = "/pages/" + getPackageAsDirectory(spec.getPtSubPackage());
        String navigationUrl = outputDir + "/" + pageSpec.getId() + ".jsf";

        NavigationItemSpec navigationItemSpec = new NavigationItemSpec();
        navigationItemSpec.setNavigationBeanId(beanId);
        navigationItemSpec.setNavigationId(pageId);
        navigationItemSpec.setNavigationLabel(pageDescription);
        navigationItemSpec.setNavigationUrl(navigationUrl);
        navigationItemSpec.setFunctionalIdentifier(spec.getFunctionalIdentifier());
        navigationItemSpec.setBusinessEventType(spec.getBusinessEventType());
        navigationItemSpec.setEventConditionHandler(getAvmReferences(spec));

        avmPageMap.put(beanId, navigationItemSpec);
    }

    private String getAvmPageInformationFile() {
        return getWebConfigDir() + "avmPageInformation.xml";
    }

    private void buildPageMap() throws IOException, ParserConfigurationException, SAXException {
        if (avmPageMap != null)
            return;

        // Build map from navigationItems file.
        String avmPageInformationFile = getAvmPageInformationFile();
        System.out.println("file name : " + avmPageInformationFile);
        File f = new File(avmPageInformationFile);

        // if file doesn't exist, then build the map.
        avmPageMap = new TreeMap<String, NavigationItemSpec>();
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
            String functionalIdentifier = null;
            String businessEventType = null;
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
                        if (e.getAttribute("name").equals("functionalIdentifier"))
                            functionalIdentifier = e.getAttribute("value");
                        if (e.getAttribute("name").equals("businessEventType"))
                            businessEventType = e.getAttribute("value");
                        if (e.getAttribute("name").equals("fieldReferenceHandler"))
                            eventConditionHandler = e.getAttribute("value");
                    }

                }
            }
            navigationItemSpec = new NavigationItemSpec();
            navigationItemSpec.setNavigationBeanId(beanId);
            navigationItemSpec.setNavigationId(navigationId);
            navigationItemSpec.setNavigationLabel(navigationLabel);
            navigationItemSpec.setNavigationUrl(navigationUrl);
            navigationItemSpec.setFunctionalIdentifier(functionalIdentifier);
            navigationItemSpec.setBusinessEventType(businessEventType);
            navigationItemSpec.setEventConditionHandler(eventConditionHandler);
            
            if (navigationId != null)
                avmPageMap.put(beanId, navigationItemSpec);
        }
    }

    /**
     * This saves the map information to the file system. This should be called
     * from the master CodeGenerator.finish()
     */
    public void saveMap() throws IOException, TargetExistsException {
        // Bail if we never built the map info.
        if (avmPageMap == null)
            return;

        String templateName = "AvmPageFieldInformation";

        TemplateEditor template = new TemplateEditor();
        template.setTemplate(getTemplateDir(), templateName);
        template.replace("avmPageInfo", avmPageMap);
        
        String avmPageInformationFile = getAvmPageInformationFile();
        File f = new File(avmPageInformationFile);
        template.save(f, true);
    }
    
    /**
     * Build a String of allowable value references.
     */
    public String getAvmReferences(UseCaseSpec spec)
    {
        StringBuffer avmReferencesSB = new StringBuffer();
        boolean firstRefAdded = false;

        Iterator groupIter = spec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec abstractGroupspec = (AbstractGroupSpec) groupIter.next();
            Iterator fieldsItt = null;
            if (abstractGroupspec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) abstractGroupspec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) abstractGroupspec).getAllFields().iterator();

            // loop through fields to find the dropdowns/radios
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field instanceof DropdownFieldSpec
                ||  field instanceof RadioButtonGroupFieldSpec) {
                    AllowableValuesSpec avSpec = ((FieldSpec) field).getAllowableValuesSpec();
                    if (avSpec.hasRef()) {
                        if (firstRefAdded)
                            avmReferencesSB.append(",");
                        avmReferencesSB.append(avSpec.getRef());
                        firstRefAdded = true;
                    }
                }
            }
        }

        return avmReferencesSB.toString();
    }
}
