package com.csc.fsg.life.tools.copybook;

import java.io.File;
import java.io.FileWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.copybook.model.ClassData;
import com.csc.fsg.life.tools.copybook.model.CopyBookMapModel;
import com.csc.fsg.life.tools.copybook.model.CopyBookObjectVisitor;
import com.csc.fsg.life.tools.copybook.model.FieldData;
import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.tools.copybook.model.GlobalFieldGenInfo;
import com.csc.fsg.life.tools.copybook.parser.CopybookInterpreter;
import com.csc.fsg.life.tools.copybook.utility.TemplateUtility;

/**
 * This class converts a copybook to a series of objects.
 */
public class CopyBookToObjectTool
{
    public Map parseCopybook(File copybookFile,
                             String copybookName,
                             String eventName,
                             String copyObjectPackage,
                             Map fieldGenInfosMap,
                             Map<String, FieldMetaData> metadataEventInfosMap,
                             Map<String, GlobalFieldGenInfo> globalFieldGenInfosMap,
                             List<File> sourcePathList)
            throws Exception
    {
        // Build the copy book data structures.
        CopybookInterpreter parser = new CopybookInterpreter(sourcePathList);
        FieldDefinitionEntry[] fields = parser.interpretCopybook(copybookFile);
        CopyBookMapModel fieldMap = new CopyBookMapModel(fields, fieldGenInfosMap);
        CopyBookObjectVisitor visitor = new CopyBookObjectVisitor(fieldMap, copybookName,
                eventName, copyObjectPackage, fieldGenInfosMap, metadataEventInfosMap, globalFieldGenInfosMap);

        // Call method to recurse on fields.
        CopyBookObjectVisitor.VisitorData data = new CopyBookObjectVisitor.VisitorData();
        visitor.visit(data);

        return data.objectMap;
    }


    public void createBusinessObjects(VelocityEngine ve,
    		                          Map objectMap,
                                      String sourceDestination,
                                      String businessObjectCodeDirectory,
                                      String project)
            throws Exception
    {
        // write the objects to the file system
        writeBusinessObjects(ve, objectMap, sourceDestination, businessObjectCodeDirectory, project);
    }

    private void writeBusinessObjects(VelocityEngine ve,
                                      Map objectMap,
                                      String sourceDestination,
                                      String businessObjectCodeDirectory,
                                      String project)
		throws Exception
    {
        for(Iterator itt = objectMap.values().iterator(); itt.hasNext();) {
        	ClassData cd = (ClassData)itt.next();

            if (cd.getClassType().equals(ClassData.ExternalClass)
                    || cd.getClassType().equals(ClassData.OccursClass)) {
                String classname = cd.getName();
                writeBusinessObject(ve, classname, sourceDestination,
									businessObjectCodeDirectory, cd, project);
            } else {
                String classname = cd.getName();
                writeBusinessObject(ve, classname, sourceDestination,
									businessObjectCodeDirectory, cd, project);
            }
        }

    }

    private void writeBusinessObject(VelocityEngine ve,
                                     String classname,
                                     String sourceDestination,
                                     String businessObjectCodeDirectory,
                                     ClassData cd,
                                     String project)
            throws Exception
    {

        // get template
        Template t = ve.getTemplate("businessobject.vm");

        VelocityContext context = new VelocityContext();

        // setup utility class
        context.put("utility", new TemplateUtility());

        context.put("name", classname);
        context.put("superclass", cd.getSuperClass());
		context.put("classdata", cd);
        context.put("pkg", cd.getPkg());
        context.put("project", project);
        	
        String packageLocation = businessObjectCodeDirectory.replace('/', '.');
        context.put("packageInfo", packageLocation);

        context.put("isBaseClass", cd.getIsBaseClass());
        
        String classObjectIsOccurs = cd.getIsOccursClass();
        context.put("isOccursClass", classObjectIsOccurs);

        String classObjectIsExternal = cd.getIsExternalClass();
        context.put("isExternalClass", classObjectIsExternal);

        List<FieldData> fieldList = cd.getFields();
        context.put("fieldList", fieldList);

        // write template as string
        StringWriter businessObjectCode = new StringWriter();
        t.merge(context, businessObjectCode);

        String codeDirectory = sourceDestination + businessObjectCodeDirectory;

        // check to see it directory exists
        File boDirectory = new File(codeDirectory);
        if (!boDirectory.exists())
            boDirectory.mkdirs();

        String businessObjectClass = codeDirectory + File.separator + classname + ".java";
        FileWriter fileWriter = new FileWriter(businessObjectClass);
        fileWriter.write(businessObjectCode.toString());
        fileWriter.flush();
        fileWriter.close();
    }

    /**
     * Create XML files containing the usecases for a business event.
     * 
     * @param ve Velocity engine
     * @param eventName Name of the event
     * @param objectMaps List of object maps (1 map per copybook)
     * @param sourceDestination Destination directory of generated source
     * @param usecaseCodeDirectory Subdirectory for data section output
     */
    public void createUsecases(VelocityEngine ve,
                               String eventName,
                               Map objectMaps,
                               String usecaseCodeDirectory)
            throws Exception
    {
        // get the common fields
		// TODO: Deal with this in usecase generation.
        //ClassData commonClass = new ClassData(null, eventNamePrefix, eventName);
        //commonClass.setFields(commonFields);

        Set entries = objectMaps.entrySet();
        for (Iterator itt = entries.iterator(); itt.hasNext();) {
            Map.Entry n = (Map.Entry) itt.next();
        	
            Map objectMap = (Map) n.getValue();

            List classList = new ArrayList(objectMap.values());
            String name = eventName;
            
            // if no common fields, don't add the common class
			// TODO: 
            //if (commonFields.size() > 0)
            //    classList.add(0, commonClass);

            writeUsecase(ve, name, (eventName), classList, usecaseCodeDirectory);
        }
    }

    private void writeUsecase(VelocityEngine ve,
                              String name,
                              String eventName,
                              List classList,
                              String usecaseCodeDirectory)
            throws Exception
    {
        // get template
        Template t = ve.getTemplate("usecase.vm");

        VelocityContext context = new VelocityContext();

        // setup utility class
        context.put("utility", new TemplateUtility());

        // expose the class list to the template
        context.put("classList", classList);

        context.put("name", name);
        context.put("eventName", eventName);

        // write template as string
        StringWriter businessObjectCode = new StringWriter();
        t.merge(context, businessObjectCode);

        // check to see it directory exists
        File boDirectory = new File(usecaseCodeDirectory);
        if (!boDirectory.exists())
            boDirectory.mkdirs();

        String usecasePathAndFile = usecaseCodeDirectory + name + ".xml";

        FileWriter fileWriter = new FileWriter(usecasePathAndFile);
        fileWriter.write(businessObjectCode.toString());
        fileWriter.flush();
        fileWriter.close();
    }

    /**
     * Searches through the given list of ClassData objects to determine which
     * fields are common and therefore can be factored to a superclass.
     * 
     * @param classDataList
     * @return list of common fields
     */
    public List<FieldData> getCommonFields(List<ClassData> classDataList)
    {
        List<FieldData> result = new ArrayList<FieldData>();

        List<FieldData> fields1 = ((ClassData) classDataList.get(0)).getFields();
        Iterator<FieldData> fieldsItt = fields1.iterator();

        while (fieldsItt.hasNext()) {
            FieldData field1 = (FieldData) fieldsItt.next();

            // flag to indicate if the field exists in ALL copybooks
            boolean common = false;

            Map<FieldData,List<FieldData>> potentialCommonFields = new HashMap<FieldData,List<FieldData>>();

            // check to see if the field is common
            for (int j = 1; j < classDataList.size(); j++) {
                ClassData cd = (ClassData) classDataList.get(j);
                List<FieldData> fields2 = cd.getFields();

                boolean found = false;
                for (int k = 0; k < fields2.size(); k++) {
                    FieldData field2 = (FieldData) fields2.get(k);

                    if (field1.equalsBase(field2)) {
                        found = true;
                        common = true;

                        potentialCommonFields.put(field2, fields2);
                        break;
                    }
                }

                if (!found) {
                    common = false;
                    break;
                }
            }

            if (common) {
                // remove field from ClassData list so that it will not
                // be included in the subclass
                fieldsItt.remove();

                // any fields in the potential common fields list are now
                // considered
                // common, so they need to be removed from their parent's field
                // list
                Iterator<FieldData> potentialItt = potentialCommonFields.keySet().iterator();
                while (potentialItt.hasNext()) {
                    FieldData fd = (FieldData) potentialItt.next();
                    List<FieldData> fields = potentialCommonFields.get(fd);
                    fields.remove(fd);
                    potentialItt.remove();
                }

                result.add(field1);
            }
        }

        return result;
    }

    public void createCopyObjects(VelocityEngine ve,
                                  String copybookName,
                                  Map objectMap,
                                  String sourceDestination,
                                  String packageCode,
                                  String project)
            throws Exception
    {
        // get template
        Template t = ve.getTemplate("copyobject.vm");

        // build list of all fields (including fields in external groups)
        List<FieldData> allFields = new ArrayList<FieldData>();
        Iterator<ClassData> itt = objectMap.values().iterator();
        while (itt.hasNext()) {
            ClassData cd = (ClassData) itt.next();
            allFields.addAll(cd.getFields());
        }
        
        // iterate over results
        itt = objectMap.values().iterator();
        while (itt.hasNext()) {
            VelocityContext context = new VelocityContext();
            ClassData cd = (ClassData) itt.next();
            
            String classObjectName = cd.getName();
            String classname = classObjectName + "CopyObject";
            context.put("name", classObjectName);
            context.put("copybook", copybookName);
			context.put("classdata", cd);
			context.put("project", project);
		
			String packageLocation = packageCode.replace('/', '.');

            context.put("packageInfo", packageLocation);
            context.put("pkg", cd.getPkg());
            
            String classObjectStringLength = cd.getStringLength();
            context.put("stringCopyObjectLength", classObjectStringLength);

            String classObjectIsOccurs = cd.getIsOccursClass();
            context.put("isOccursClass", classObjectIsOccurs);

            String classObjectIsExternal = cd.getIsExternalClass();
            context.put("isExternalClass", classObjectIsExternal);

            String classObjectIsBase = cd.getIsBaseClass();
            context.put("isBaseClass", classObjectIsBase);
            
            String classObjectHasRedefines = cd.getHasRedefines();
            context.put("hasRedefines", classObjectHasRedefines);

            List<FieldData> fieldList = cd.getFields();
            context.put("fieldList", fieldList);

            // if we are a base copyobject, we need to expose the list of
            // every field in the copybook in order for the offset map to
            // be built
            if (cd.getClassType().equals(ClassData.BaseClass))
                context.put("offsetFieldList", allFields);
            
            List<FieldData> redefinesList = cd.getRedefiningFields();
            context.put("redefinesList", redefinesList);

            // setup utility class
            TemplateUtility utility = new TemplateUtility();
            context.put("utility", utility);

            // write template as string
            StringWriter copyObjectCode = new StringWriter();
            t.merge(context, copyObjectCode);

            String codeDirectory = sourceDestination + packageCode;           
            
            // check to see it directory exists
            File coDirectory = new File(codeDirectory);
            if (!coDirectory.exists())
                coDirectory.mkdirs();

            String copyObjectClass = codeDirectory + File.separator + classname + ".java";
            
            FileWriter fileWriter = new FileWriter(copyObjectClass);
            fileWriter.write(copyObjectCode.toString());
            fileWriter.flush();
            fileWriter.close();
        }
    }
    
    public void createCopyObjectMap(VelocityEngine ve,
                                    Map<String,ClassData> copyObjectMap,
                                    String copyObjectCodeDirectory,
                                    String copyObjectMapCodeDirectory)
            throws Exception
    {
        // get template
        Template t = ve.getTemplate("copyobjectmap.vm");

        VelocityContext context = new VelocityContext();
        
        String packageLocation = copyObjectCodeDirectory.replace('/', '.');
        
        // build a map of the base copy object classes keyed by copybook name
        Map<String,String> baseCopyObjectMap = new HashMap<String,String>();
        Iterator<String> itt = copyObjectMap.keySet().iterator();
        while (itt.hasNext()) {
            String copybookName = (String)itt.next();
            Map<String,ClassData> objectMap = (Map)copyObjectMap.get(copybookName);
            
            Iterator<String> objectMapItt = objectMap.keySet().iterator();
            while (objectMapItt.hasNext()) {
                ClassData cd = (ClassData)objectMap.get(objectMapItt.next());
                
                if (cd.getClassType().equals(ClassData.BaseClass)) {
                    String className;
                    if (cd.getPkg() != null)
                        className = packageLocation + "." + cd.getPkg() + ".copyobject." + cd.getName();
                    else
                        className = packageLocation + ".arch.copyobject." + cd.getName();
                    baseCopyObjectMap.put(copybookName, className);
                }
            }
        }
        context.put("baseCopyObjectMap", baseCopyObjectMap);
        
        // write template as string
        StringWriter copyObjectCode = new StringWriter();
        t.merge(context, copyObjectCode);
        

        // check to see it directory exists
        File dir = new File(copyObjectMapCodeDirectory);
        if (!dir.exists())
            dir.mkdirs();

        String copyObjectClass = copyObjectMapCodeDirectory + File.separator + "copyObjectContext.xml";
        
        FileWriter fileWriter = new FileWriter(copyObjectClass);
        fileWriter.write(copyObjectCode.toString());
        fileWriter.flush();
        fileWriter.close();
    }
}
