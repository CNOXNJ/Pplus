package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 * Generator responsible for generating the JSF Backing Bean class.
 */
public class BackingBeanGenerator extends AbstractCodeGenerator
{

    public BackingBeanGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws GenException
    {

        this.useCaseSpec = useCaseSpec;

        String targetPage = null;
        try {
            generateBean(useCaseSpec, genShell);

        } catch (Exception e) {
            reportGenFailure(targetPage, e);
            throw new GenException(e);
        }

    }

    /**
     * Generate one JavaServer Faces backing bean for each UseCaseSpec.
     */
    private void generateBean(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
		throws Exception
    {
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = "BackingBean";
        TemplateEditor template = new TemplateEditor();
        template.setTemplate(getTemplateDir(), templateName);

        // replace template tags
		List pages = useCaseSpec.getPresentationSpec().getPages();
		PageSpec firstPage = (PageSpec)pages.get(0);
        template.replace("useCaseSpec", useCaseSpec);
        template.replace("groupList", useCaseSpec.getAllPresentationGroups());
        template.replace("generator", this);
		template.replace("xgenprops", m_props);
        template.replace("pages", pages);
        template.replace("firstPage", firstPage);

        // save the generated code to the filesystem
        String outputDir = getPtOutputDir(useCaseSpec.getPtPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        File saveFile = new File(outputDir + File.separator + getBackingBeanName() + ".java");
        template.save(saveFile, true);

        genShell.bumpNumGenerated();
    }

	/**
	   Render project import template for backing bean.
	**/
	public String renderProjectImports()
		throws IOException
	{
		String templateName = "BackingBeanImports";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}

	/**
	   Render condition template for backing bean.
	**/
	public String renderConditions()
		throws IOException
	{
		String templateName = "BackingBeanConditions";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}

    /**
     * Build a list of fields that are marked as presentation only.
     */
    public List<FieldSpec> getPresentationOnlyFields()
    {
        List<FieldSpec> result = new ArrayList<FieldSpec>();

        Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();

            // ignore presentation only fields in tables
            if (spec.isCollection())
                continue;
            
            Iterator fieldsItt = null;

            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find the ones marked 'presentation only'
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field instanceof FieldSpec) {
                    FieldSpec fs = (FieldSpec) field;
                    if (fs.getPresentationOnly())
                        result.add(fs);
                }
            }
        }

        return result;
    }

    /**
     * Build a list of choice lists (dropdowns, radios).
     */
    public List<LayoutFieldSpec> getChoiceLists()
    {
        List<LayoutFieldSpec> choiceLists = new ArrayList<LayoutFieldSpec>();

        Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();

            Iterator fieldsItt = null;

            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find the dropdowns/radios
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field instanceof DropdownFieldSpec
                        || field instanceof RadioButtonGroupFieldSpec) {
                    AllowableValuesSpec avSpec = ((FieldSpec) field).getAllowableValuesSpec();
                    if (!avSpec.hasRef())
                        System.out.println("   Warning: " + field.getName()
                                + " needs to have a AV Ref assigned to it!");
                    choiceLists.add(field);
                }
            }
        }

        return choiceLists;

    }

    /**
     * Build a list of fields that are mapped to list elements.
     */
    public List<LayoutFieldSpec> getFieldsMappedToListElements()
    {
        List<LayoutFieldSpec> fields = new ArrayList<LayoutFieldSpec>();

        Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();

            Iterator fieldsItt = null;

            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find the dropdowns/radios
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field.isMappedToListElement())
                    fields.add(field);
            }
        }

        return fields;

    }
    
    /**
     * Construct the getter method for the collection the given
     * field belongs to.
     * <p>
     * ex: AnnPayment.AnnPaymentFundInfo will return
     * getAnnPayment().getAnnPaymentFundInfo()
     * </p>
     */
    public String getTableGetter(LayoutFieldSpec field)
    {      
        // break fully qualified field name into its components
        String tableName = field.getName().substring(0, field.getName().lastIndexOf("."));
        String[] groupParts = tableName.split("\\.");
        
        if (groupParts == null || groupParts.length == 0)
            return null;
        
        StringBuffer sb = new StringBuffer("get");
        sb.append(groupParts[0]);
        sb.append("()");
        for (int i = 1; i < groupParts.length; i++) {
            sb.append(".get");
            sb.append(groupParts[i]);
            sb.append("()");
        }

        return sb.toString();
    }
    
    public String getTableParentGetter(LayoutFieldSpec field)
    {      
        // break fully qualified field name into its components
        String tableName = field.getName().substring(0, field.getName().lastIndexOf("."));
        String[] groupParts = tableName.split("\\.");
        
        if (groupParts == null || groupParts.length == 0)
            return null;
        
        StringBuffer sb = new StringBuffer("get");
        sb.append(groupParts[0]);
        sb.append("()");
        for (int i = 1; i < groupParts.length-1; i++) {
            sb.append(".get");
            sb.append(groupParts[i]);
            sb.append("()");
        }

        return sb.toString();
    }
    
    /**
     * Construct the getter method for the collection's parent.
     * <p>
     * ex: AnnPayment.AnnPaymentCurrent.AnnPaymentFundInfo will return
     * getAnnPayment().getAnnPaymentCurrent()
     * </p>
     */
    public String getTableParentGetter(GroupSpec table)
    {
        // get first field to determine table name
        List fields = table.getAllFields();
        LayoutFieldSpec field = (LayoutFieldSpec)fields.get(0);
        
        return getTableParentGetter(field);
    }
    
    /**
     * Construct the getter method for the collection.
     * <p>
     * ex: AnnPayment.AnnPaymentFundInfo will return
     * getAnnPayment().getAnnPaymentFundInfo()
     * </p>
     */
    public String getTableGetter(GroupSpec table)
    {
        // get first field to determine table name
        List fields = table.getAllFields();
        LayoutFieldSpec field = (LayoutFieldSpec)fields.get(0);
        
        return getTableGetter(field);
    }
    
    /**
     * Build the getter for a field that is mapped to an element in
     * a list.
     * <p>
     * For example, "AnnPayment.ErrorCodes[0].errorCode" is mapped to
     * the errorCode field in the first occurrence of the ErrorCodes list.
     * This method will build <code>getAnnPayment().getErrorCodes(0)</code>.
     */
    public String getGetterForFieldInList(LayoutFieldSpec field)
    {
        StringBuffer getter = new StringBuffer();
        
        // check for any mapping defined
        String fieldMapping = field.getMapping();
        
        // split mapping into parts
        String[] parts = fieldMapping.split("\\.");
        
        for (int i = 0; i < parts.length-1; i++) {
            String part = parts[i];
            
            if (i != 0)
                getter.append(".");
            
            // check for reference to item in list
            if (part.indexOf("[") > 0) {
                getter.append("get");
                String listName = part.substring(0, part.indexOf("["));
                getter.append(capitalizeFirstChar(listName));
                getter.append("().");
                
                String listIndex = part.substring(part.indexOf("[")+1, part.indexOf("]"));
                getter.append("get(");
                getter.append(listIndex);
                
                getter.append(")");
            } else {  
                getter.append("get");
                getter.append(capitalizeFirstChar(part));
                getter.append("()");
            }
        }
        
        return getter.toString();
    }
    
    /**
     * Build the getter to retrieve the bound value for the
     * given field.
     */
    public String getPresentationFieldControlValue(FieldSpec field)
    {
        // if the field is bound to another field's value,
        // build the getter
        String controlValue = field.getControlValue();
        if (controlValue != null) {
            StringBuffer sb = new StringBuffer();
            String[] parts = controlValue.split("\\.");
            sb.append("get");
            sb.append(AbstractCodeGenerator.capitalizeFirstChar(parts[0]));
            sb.append("()");
            for (int i = 1; i < parts.length; i++) {
                sb.append(".get");
                sb.append(AbstractCodeGenerator.capitalizeFirstChar(parts[i]));
                sb.append("()");
            }
            
            return sb.toString();
        } else {
            return field.getBOFieldName();
        }
    }
    
    /**
     * Build a list of fields that have a condition of type disable.and.set-value. 
     */
    public List<LayoutFieldSpec> getFieldsWithDisableAndSetValueCondition()
    {
        List<LayoutFieldSpec> result = new ArrayList<LayoutFieldSpec>();

        Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();

            // ignore presentation only fields in tables
            if (spec.isCollection())
                continue;
            
            Iterator fieldsItt = null;

            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find the ones equipped with conditions of type disable.and.set-value
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field instanceof FieldSpec) {
                    List<Object> conditions = ((FieldSpec) field).getAbstractFieldConditions();
                    for (Iterator<Object> condItt = conditions.iterator(); condItt.hasNext();) {
                    	AbstractFieldConditionSpec cond = (AbstractFieldConditionSpec) condItt.next();
                    	if (cond.getAction() == AbstractConditionSpec.ACTION_DISABLE_AND_SETVALUE) {
                    		result.add(field);
                    		break;
                    	}
                   	}
                }
            }
        }

        return result;
    }

	/**
	 * Get a list of all fields or groups with object conditions on them.
	 */
	public List<ConditionHolder> getConditionObjects()
	{
		ObjectConditionCollector collector = new ObjectConditionCollector(useCaseSpec);
		collector.visit();
		return collector.getConditionObjects();
	}

    /**
     * Builds the getter method based on the field name.
     */
    public String getFieldGetter(String fieldName)
    {
    	StringBuffer sb = new StringBuffer();
    	String[] parts = fieldName.split("\\.");
    	sb.append("get");
    	sb.append(capitalizeFirstChar(parts[0]));
    	sb.append("()");
    	for (int i = 1; i < parts.length; i++) {
    		sb.append(".get");
    		sb.append(capitalizeFirstChar(parts[i]));
    		sb.append("()");
    	}
            
    	return sb.toString();
    }
    
    /**
     * Builds the setter method based on the field name.
     */
    public String getFieldSetter(String fieldName, String valueExpression)
    {
    	StringBuffer sb = new StringBuffer();
    	String[] parts = fieldName.split("\\.");
    	
    	// 1. If fieldName is a presentation-only field
    	if (parts.length == 1)
    	{
    		sb.append("set");
        	sb.append(capitalizeFirstChar(parts[0]));
        	sb.append("(");
        	sb.append(valueExpression);
        	sb.append(")");
        	return sb.toString();
    	}
    	
    	// 2. If fieldName is a property of a business object
    	sb.append("get");
    	sb.append(capitalizeFirstChar(parts[0]));
    	sb.append("()");
    	
    	for (int i = 1, n = parts.length, lastIteration = n - 1; i < n; i++) 
    	{
    		if (i == lastIteration)
    		{
    			sb.append(".set");
    			sb.append(capitalizeFirstChar(parts[i]));
    			sb.append("(");
    			sb.append(valueExpression);
    			sb.append(")");
    		}
    		else
    		{
    			sb.append(".get");
    			sb.append(capitalizeFirstChar(parts[i]));
    			sb.append("()");
    		}
    	}
            
    	return sb.toString();
    }
    
    public class ObjectConditionCollector extends DataVisitor 
	{
		private List<ConditionHolder> conditionObjects = new ArrayList<ConditionHolder>();

		public ObjectConditionCollector(AbstractCodeSpec obj) {
			super(obj);
		}

		public List<ConditionHolder> getConditionObjects() 
		{
			return conditionObjects;
		}

		/**
		   Visit the specified field
		   @return true to continue visiting, false otherwise.
		**/
		public boolean visit(FieldSpec field)
		{
			List<AbstractConditionSpec> objectConditions = field.getObjectConditions();
			if (objectConditions.size() > 0)
				conditionObjects.add(field);
			return true;
		}

		public boolean visit(AbstractGroupSpec group)
		{
			// Let super class do it's work.
			boolean res = super.visit(group);
			if (res == false)
				return res;

			List<AbstractConditionSpec> objectConditions = group.getObjectConditions();
			if (objectConditions.size() > 0)
				conditionObjects.add(group);

			return true;
		}
	}
    
    /**
     * Build a list of fields that have binding
     */
    public List<FieldSpec> getBoundFields()
    {
        List<FieldSpec> result = new ArrayList<FieldSpec>();

        Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();

            // ignore presentation only fields in tables
            if (spec.isCollection())
                continue;
            
            Iterator fieldsItt = null;

            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();
            
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field instanceof FieldSpec) {
                    FieldSpec fs = (FieldSpec) field;
                    if (fs.getBinding())
                        result.add(fs);
                }
            }
        }

        return result;
    }
    
    /**
     * Returns the short view id of the first page in the wizard.
     */
    public String getFirstPageViewId()
    {
        List pages = useCaseSpec.getPresentationSpec().getPages();
        PageSpec page = (PageSpec)pages.get(0);
        return page.getId() + ".xhtml";
    }
    
    /**
     * Returns the short view id of the last page in the wizard.
     */
    public String getLastPageViewId()
    {
        List pages = useCaseSpec.getPresentationSpec().getPages();
        PageSpec page = (PageSpec)pages.get(pages.size()-1);
        return page.getId() + ".xhtml";
    }
    
    /**
     * Visitor class to collect all fields that need security checks.
     * A field is marked as needing security if it has a functional 
     * identifier defined in the usecase.
     */
    public class SecuredFieldsCollector extends PresentationVisitor 
    {
        private List<LayoutFieldSpec> securedFields = new ArrayList<LayoutFieldSpec>();

        public SecuredFieldsCollector(AbstractCodeSpec obj) {
            super(obj);
        }

        public List<LayoutFieldSpec> getSecuredFields() 
        {
            return securedFields;
        }

        /**
           Visit the specified field
           @return true to continue visiting, false otherwise.
        **/
        public boolean visit(LayoutFieldSpec field)
        {
            // fields with functional identifiers or product codes need to be secured
            if (field.hasFunctionalIdentifier() || field.hasProductCode())
                securedFields.add(field);
            return true;
        }
    }
    
    /**
       Get a list of all fields that require security.
    **/
    public List<LayoutFieldSpec> getSecuredFields()
    {
        List<LayoutFieldSpec> results = new ArrayList<LayoutFieldSpec>();
        try {
            SecuredFieldsCollector collector = new SecuredFieldsCollector(useCaseSpec);
            collector.visit();
            results = collector.getSecuredFields();
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        return results;
    }

    public String renderTableButtons(TableGroupSpec group, String tableName)
        throws IOException
    {
        String templateName = "BackingBeanTableButtons";
        TemplateEditor template = new TemplateEditor();
        template.setTemplate(getTemplateDir(), templateName);
        
        template.replace("generator", this);
        template.replace("group", group);
        template.replace("tableName", tableName);
        
        // write template as string
        return template.getTemplate();
    }
    
    /**
     * @see UseCaseSpec#isTableAddFundTrueForName(String objectName) 
     */
    public boolean isTableAddFundTrueForName(String objectName)
    {
    	return useCaseSpec.isTableAddFundTrueForName(objectName);
    }
    
	/**
	 * Render the portion of the backing bean, which provides
	 * support for special navigation features.
	 */
    public String renderSpecialNavigationSupport()
    	throws IOException
    {
		String templateName = "SpecialNavigationSupport";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
        template.replace("generator", this);
        template.replace("useCaseSpec", useCaseSpec);
		
		// write template as string
		return template.getTemplate();
    }
}
