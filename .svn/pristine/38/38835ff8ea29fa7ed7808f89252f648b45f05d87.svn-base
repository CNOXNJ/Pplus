package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.*;

public class BusinessObjectGenerator extends AbstractCodeGenerator
{

    public BusinessObjectGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws GenException
    {

        this.useCaseSpec = useCaseSpec;

        String targetPage = null;
        try {
            Map<String, List<FieldInfo>> objectMap = getBusinessObjectMap(useCaseSpec);

            Iterator<String> keysItt = objectMap.keySet().iterator();
            while (keysItt.hasNext()) {
                String objectName = keysItt.next();
                List fields = objectMap.get(objectName);
                generateObject(useCaseSpec, genShell, objectName, fields);
            }

        } catch (Exception e) {
            reportGenFailure(targetPage, e);
            throw new GenException(e);
        }

    }

    /**
     * Generate a business object with the given objectName and list
     * of fields.
     */
    private void generateObject(UseCaseSpec useCaseSpec,
                                AbstractCodeGenerator genShell,
                                String objectName,
                                List fields)
            throws Exception
    {
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = "BusinessObjectInterface";
        TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
        

        // replace template tags
        template.replace("useCaseSpec", useCaseSpec);
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getBizPackage());
        template.replace("name", objectName);
        template.replace("fields", fields);

        // save the generated code to the filesystem
        String outputDir = getBizOutputDir(useCaseSpec.getBizPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        File saveFile = new File(outputDir + File.separator + objectName + ".java");
        template.save(saveFile, true);

        // get template
        templateName = "BusinessObjectImplementation";
        template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);

        // replace template tags
        template.replace("useCaseSpec", useCaseSpec);
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getBizPackage());
        template.replace("name", objectName);
        template.replace("fields", fields);

        // save the generated code to the filesystem
        if (isDebug())
            System.out.println("     " + outputDir);
        saveFile = new File(outputDir + File.separator + objectName + "Impl.java");
        template.save(saveFile, true);
        
        genShell.bumpNumGenerated();
    }

    /**
     * Build a map of all business objects and their fields.
     */
    protected Map<String, List<FieldInfo>> getBusinessObjectMap(UseCaseSpec useCaseSpec)
    {
        Map<String, List<FieldInfo>> objectMap = new HashMap<String, List<FieldInfo>>();

        List groups = useCaseSpec.getDataSpec().getGroups();
        Iterator groupsItt = groups.iterator();

        while (groupsItt.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupsItt.next();
            getObjectMap(objectMap, spec);
        }

        return objectMap;
    }

    private void getObjectMap(Map<String, List<FieldInfo>> objectMap, AbstractGroupSpec spec)
    {
        List fields = new ArrayList();
        if (spec instanceof GroupSpec) {
            fields = ((GroupSpec) spec).getFields();

            addObjectToMap(objectMap, spec, fields);
        } else if (spec instanceof ComponentGroupSpec) {

            // loop through the component's contained groups and recurse
            Iterator groupItt = spec.getChildren().iterator();
            while (groupItt.hasNext()) {
                AbstractGroupSpec group = (AbstractGroupSpec) groupItt.next();

                getObjectMap(objectMap, group);
            }
        }
    }

    private void addObjectToMap(Map<String, List<FieldInfo>> objectMap, AbstractGroupSpec spec, List fields)
    {
        Iterator fieldsItt = fields.iterator();
        while (fieldsItt.hasNext()) {
            Object obj = fieldsItt.next();
            if (obj instanceof FieldSpec) {
                FieldSpec field = (FieldSpec) obj;
                String boName = field.getBOName();

                // make sure we have a business object name
                if (boName == null)
                    continue;
                
                if (spec.isCollection()) {
                    String listName = field.getBOListName();

                    // add a field to the business object to represent the list
                    List<FieldInfo> boFields = objectMap.get(boName);
                    if (boFields == null) {
                        boFields = new ArrayList<FieldInfo>();
                        objectMap.put(boName, boFields);
                    }

                    FieldInfo listField = new FieldInfo(AbstractCodeGenerator.lowerCaseFirstChar(listName), "List");
                    if (!boFields.contains(listField))
                        boFields.add(listField);

                    if (!objectMap.containsKey(listName)) {
                        List<FieldInfo> fieldList = new ArrayList<FieldInfo>();
                        fieldList.add(getFieldInfo(field));
                        objectMap.put(listName, fieldList);
                    } else {
                        List<FieldInfo> fieldList = objectMap.get(listName);
                        fieldList.add(getFieldInfo(field));
                    }
                } else {
                    if (!objectMap.containsKey(boName)) {
                        List<FieldInfo> fieldList = new ArrayList<FieldInfo>();
                        fieldList.add(getFieldInfo(field));
                        objectMap.put(boName, fieldList);
                    } else {
                        List<FieldInfo> fieldList = objectMap.get(boName);
                        fieldList.add(getFieldInfo(field));
                    }
                }
            }
        }
    }

    public FieldInfo getFieldInfo(FieldSpec field)
    {
        String name = field.getBOFieldName();
        String type = getJboDataType(field);
        int size = field.getPicSizeLength();
        int scale = field.getPicSizePrecision();
        boolean required = field.isRequired();
        AllowableValuesSpec av = field.getAllowableValuesSpec();

        String avref = null;
        if (av != null && av.getRef() != null)
            avref = av.getRef();
        FieldInfo fieldInfo = new FieldInfo(name, type, size, scale, required, avref);

        return fieldInfo;
    }

    public class FieldInfo
    {
        String name;

        String type;

        int size;

        int scale;

        boolean required = false;

        String avref;

        public FieldInfo(String name, String type)
        {
            this.name = name;
            this.type = type;
        }

        public FieldInfo(String name, String type, int size, int scale, boolean required,
                String avref)
        {
            this.name = name;
            this.type = type;
            this.size = size;
            this.scale = scale;
            this.required = required;
            this.avref = avref;
        }

        public String getName()
        {
            return name;
        }

        public String getType()
        {
            return type;
        }

        public String getAvref()
        {
            return avref;
        }

        public boolean isRequired()
        {
            return required;
        }

        public int getSize()
        {
            return size;
        }

        public int getScale()
        {
            return scale;
        }

        public boolean equals(Object obj)
        {
            FieldInfo field = (FieldInfo) obj;
            if (getName().equals(field.getName()) && getType().equals(field.getType()))
                return true;

            return false;
        }
    }
}
