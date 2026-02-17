package com.csc.fsg.life.tools.xgen2.gen;

import java.io.File;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.Map.Entry;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.BlankFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.BookmarkFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ButtonFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.CheckboxFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ComponentGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.CurrencyFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.CustomConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.DateFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.DropdownFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.InhibitConfirmSpec;
import com.csc.fsg.life.tools.xgen2.model.LabelFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.LayoutFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PercentAmountFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PercentFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TableGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.TextAreaFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TextFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UnitFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xgen2.model.ZipcodeFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FileUploadFieldSpec;


public abstract class BaseViewGenerator extends AbstractCodeGenerator
{

    public BaseViewGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    // abstract methods
    public abstract String getTemplatePrefix();
    protected abstract String getFileExtension();
    protected abstract boolean mergePages();
    
    public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
            throws GenException
    {

        this.useCaseSpec = useCaseSpec;

        String targetPage = null;
        try {
            // Iterate over all fields of usecase
    		Vector<FieldSpec> fields = useCaseSpec.getAllFields();
    		Iterator<FieldSpec> fieldsIter = fields.iterator();
    		while (fieldsIter.hasNext()) {
    			FieldSpec fieldSpec = fieldsIter.next();
    			int dataType = fieldSpec.getDataType();
    			if(dataType == FieldSpec.DATATYPE_PERCENT_AMOUNT){
    				PercentAmountFieldSpec pAFieldSpec = (PercentAmountFieldSpec)fieldSpec;
    				FieldSpec controller = pAFieldSpec.getController();
    				Iterator<FieldSpec> temp = fields.iterator();
    				while(temp.hasNext()){
    					FieldSpec field = temp.next();
    					if(field.equals(controller)){
    						RadioButtonGroupFieldSpec radioField = (RadioButtonGroupFieldSpec)field;
    						radioField.setPercentCurrencyController(true);
    						break;
    					}
    				}
    			}
    		}

            // Iterate over each page generating each one.
            List<PageSpec> pages = useCaseSpec.getPresentationSpec().getPages();
            if (mergePages())
                generatePages(useCaseSpec, genShell, pages);
            else {
                Iterator<PageSpec> pagesItt = pages.iterator();
                while (pagesItt.hasNext()) {
                    PageSpec pageSpec = pagesItt.next();
    
                    // generate a view
                    generatePage(useCaseSpec, genShell, pageSpec);
                }
            }
        } catch (Exception e) {
            reportGenFailure(targetPage, e);
            throw new GenException(e);
        }
    }

    /**
     * Given a list of pages, merge all of the pages into a single html file.
     * This is used by the xgen server to give a preview of multipage events.
     */
    protected void generatePages(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell, List<PageSpec> pages)
        throws Exception
    {
        genShell.bumpNumGenerateRequests();
        
        // get template
        String templateName = getTemplatePrefix();
        
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);

        // replace template tags
        template.replace("eventName", useCaseSpec.getName());
        
        template.replace("useCase", useCaseSpec);
        template.replace("pages", pages);
        template.replace("customCondFieldList", getCustomConditionFieldList());
        template.replace("abstractCondFieldList", 
						 useCaseSpec.getPresentationSpec().getAllFieldsWithClientCondtiions());
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getPtPackage());

        // save the generated code to the filesystem
        String target = useCaseSpec.getId() + getFileExtension();
        
        m_props.getGenOutput().addToResults(target, target, template.getTemplate());
        
        genShell.bumpNumGenerated();
    }

    /**
     * Returns the code required to render a CurrencyFieldSpec.
     */
    public String renderPage(PageSpec pageSpec)
    {
        StringWriter pageCode = new StringWriter();

        // get template
        try {

            String templateName = _templateDir + File.separator + getTemplatePrefix()
                    + "Page.vm";
            Template t = velocityEngine.getTemplate(templateName);

            VelocityContext context = new VelocityContext();
            context.put("eventName", useCaseSpec.getName());
            context.put("pageTitle", pageSpec.getName());
            context.put("useCase", useCaseSpec);
            context.put("page", pageSpec);
            context.put("groupList", pageSpec.getPgroups());
            context.put("generator", this);
            context.put("package", useCaseSpec.getPtPackage());

            // write template as string
            t.merge(context, pageCode);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pageCode.toString();
    }
    
    /**
     * Generate the view for each PageSpec in the presentation section.
     */
    protected void generatePage(UseCaseSpec useCaseSpec,
                                AbstractCodeGenerator genShell,
                                PageSpec pageSpec)
            throws Exception
    {       
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = getTemplatePrefix();

		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
        
        // replace template tags
        template.replace("eventName", useCaseSpec.getName());
        template.replace("pageTitle", pageSpec.getName());
        template.replace("useCase", useCaseSpec);
        template.replace("page", pageSpec);
        template.replace("groupList", pageSpec.getPgroups());
        template.replace("allGroupList", pageSpec.getAllPgroups());
        template.replace("customCondFieldList", pageSpec.getCustomConditionFieldList());
        template.replace("abstractCondFieldList", pageSpec.getAllFieldsWithClientCondtiions());
        template.replace("generator", this);
        template.replace("package", useCaseSpec.getPtPackage());

        // save the generated code to the filesystem
        String outputDir = getWebOutputDir(useCaseSpec.getPtSubPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        String target = pageSpec.getId() + getFileExtension();
        File saveFile = new File(outputDir + File.separator + target);
        template.save(saveFile, true);
        
        genShell.bumpNumGenerated();
    }

    /**
     * Invoke the the appropriate render method based on the control type.
     */
    public String renderField(LayoutFieldSpec field)
    {
        String controlCode = "";

        try {
            Method method = this.getClass().getMethod("renderControl",
                    new Class[] { field.getClass() });
            controlCode = (String) method.invoke(this, new Object[] { field });

        } catch (Exception e) {
            e.printStackTrace();
        }

        return controlCode;
    }
    
    /**
     * Returns the code required to render a field's label
     */
    public String renderLabel(LayoutFieldSpec field)
    {
        if (!hasLabel(field))
            return "";
        
		return renderControl("FieldLabel", field);
    }
    
    public String renderErrorMessage(LayoutFieldSpec field)
    {
        if (!hasLabel(field))
            return "";
        
		return renderControl("ErrorMessage", field);
    }
    
    /**
     * Returns the code required to render a CurrencyFieldSpec.
     */
    public String renderControl(CurrencyFieldSpec field) { 
		return renderControl("Currency", field); 
	}

    /**
     * Returns the code required to render a PercentFieldSpec.
     */
    public String renderControl(PercentFieldSpec field) {
		return renderControl("Percent", field);
	}

    /**
     * Returns the code required to render a UnitFieldSpec.
     */
    public String renderControl(UnitFieldSpec field) {
		return renderControl("Unit", field);
	}
    
    /**
     * Returns the code required to render a ZipcodeFieldSpec.
     */
    public String renderControl(ZipcodeFieldSpec field) {
        return renderControl("Zip", field);
    }

    /**
     * Returns the code required to render a TextFieldSpec.
     */
    public String renderControl(TextFieldSpec field) {
		return renderControl("Text", field);
	}

    /**
     * Returns the code required to render a PPlusFileUploadFieldSpec.
     */
    public String renderControl(FileUploadFieldSpec field) {
		return renderControl("FileUpload", field);
    }
    
    /**
     * Returns the code required to render a TextAreaFieldSpec.
     */
    public String renderControl(TextAreaFieldSpec field) 
	{
		Map<String, String> additionalValues = new HashMap<String, String>();

		// add rows and columns
		String picSize = field.getPicSize().toString();
		int indexOfdot = picSize.indexOf(".");
		if(indexOfdot != -1) 
		{
			additionalValues.put("rows", picSize.substring(0, indexOfdot));
			additionalValues.put("cols", picSize.substring(indexOfdot+1, picSize.length()));
		}
            
		return renderControl("TextArea", field, additionalValues);
	}

    /**
     * Returns the code required to render a DropdownFieldSpec.
     */
    public String renderControl(DropdownFieldSpec field)
    {
		String templateName = null;
 
		// use different tamplate if the control is multi-select
		if (field.isMultiSelect())
			templateName = "MultiDropdown";
		else
			templateName = "Dropdown";

		return renderControl(templateName, field);
	}

    /**
     * Returns the code required to render a DateFieldSpec.
     */
    public String renderControl(DateFieldSpec field) {
		return renderControl("Date", field);
	}

    /**
     * Returns the code required to render a ButtonFieldSpec.
     */
    public String renderControl(ButtonFieldSpec field) 
	{
		Map<String, String> additionalValues = new HashMap<String, String>();
		additionalValues.put("onclick", field.getOnclick());
		return renderControl("Button", field, additionalValues);
	}

    /**
     * Returns the code required to render a BookmarkFieldSpec.
     */
    public String renderControl(BookmarkFieldSpec field)
    {
		return renderControl("Bookmark", field);
	}

    /**
     * Returns the code required to render a BlankFieldSpec.
     */
    public String renderControl(BlankFieldSpec field)
    {
		return renderControl("Blank", field);
	}

    /**
     * Returns the code required to render a CheckboxFieldSpec.
     */
    public String renderControl(CheckboxFieldSpec field)
    {
		return renderControl("Checkbox", field);
	}

    /**
     * Returns the code required to render a InhibitConfirmSpec.
     */
    public String renderControl(InhibitConfirmSpec field)
    {
		return renderControl("Checkbox", field);
	}
    
    /**
     * Returns the code required to render a RadioButtonGroupFieldSpec.
     */
    public String renderControl(RadioButtonGroupFieldSpec field)
    {
		return renderControl("Radio", field);
	}
    
    /**
     * Returns the code required to render a LabelFieldSpec.
     */
    public String renderControl(LabelFieldSpec field)
    {
		return renderControl("Label", field);
	}

    /**
     * Returns the code required to render a PercentAmountFieldSpec.
     */
    public String renderControl(PercentAmountFieldSpec field)
    {
    	return renderControl("PercentCurrency", field);
    }

	protected String renderControl(String templateId, LayoutFieldSpec field)
	{
		return renderControl(templateId, field, null);
	}

	protected String renderControl(String templateId, LayoutFieldSpec field, Map<String, String> additionalValues)
	{
		return renderControl(templateId, field, additionalValues, true);
	}

	/**
	 * Generic method used to render a control. 
	 * @param templateId The ID for the control's template.
	 * @param field The field
	 * @param additionalValues any additional values to add to the context.
	 */
	protected String renderControl(String templateId, LayoutFieldSpec field, Map<String, String> additionalValues, boolean prefix)
	{
        try 
		{
            String templateName = (prefix ? getTemplatePrefix() : "") + templateId;
			TemplateEditor template = new TemplateEditor();
			template.setTemplate(getTemplateDir(), templateName);
			
            // build velocity context
            buildFieldContext(template, field);

			// Add any additional values to the context.
			if (additionalValues != null)
			{
				Set<Entry<String,String>> entries = additionalValues.entrySet();
				for(Iterator<Entry<String, String>> itt = entries.iterator(); itt.hasNext();)
				{
					Entry<String,String> nextEntry = itt.next();
					template.replace(nextEntry.getKey(), nextEntry.getValue());
				}
			}

            // write template as string
			return template.getTemplate();

        } catch (Exception e) {
            e.printStackTrace();
			return "";
        }
    }

    /**
     * Create the Velocity Context for a given field and add common elements.
     */
    protected void buildFieldContext(TemplateEditor template, LayoutFieldSpec field)
    {
        template.replace("field", field);
        template.replace("backingBean", getBackingBeanName());
        template.replace("generator", this);
		template.replace("group", field.getParent());
		
		// If there is a tab index, then set it.
		int tabIndex = field.getTabIndex();
		if (tabIndex > 0)
			template.replace("fieldIndex", new Integer(tabIndex));

        if (field.getName() != null) 
		{
            String qualifiedFieldName = getQualifiedFieldName(field);
            
            String value = null;
            if (field.getMapping() != null)
                value = getFieldNameAsId(qualifiedFieldName);
            else
                value = qualifiedFieldName;
                       
            template.replace("value", value);
            
            String id = buildFieldId(field);
            template.replace("id", id);
    
            String fieldLeaf = getFieldLeaf(field);
            template.replace("fieldLeaf", fieldLeaf);
        }

		if (field instanceof TextFieldSpec)
		{
			TextFieldSpec textField = (TextFieldSpec)field;
			int size = upSize(textField.getMaxLength(), textField);
			template.replace("size", String.valueOf(size));
		}
    }
    
    /**
     * Calculate the colspan for a given field.
     */
    public int getColSpan(LayoutFieldSpec field)
    {
        // calculate colspan
        int colspan = 1;
        if (field.getColSpan() > 1)
            colspan = (field.getColSpan() * 2) - 1;
        return colspan;
    }

    /**
     * Render the heading for the given group.
     */
    public String renderGroupHeading(PresentationGroupSpec group)
    {
        StringWriter groupCode = new StringWriter();
        
        // get template
        try {               
            String templateName = _templateDir + File.separator + getTemplatePrefix() + "GroupHeading.vm";
            Template t = velocityEngine.getTemplate(templateName);

            // replace template tags
            VelocityContext context = new VelocityContext();

            context.put("useCase", useCaseSpec);
            context.put("group", group);
            context.put("generator", this);
            context.put("groupId", getFieldNameAsId(group.getLabel()));
			context.put("backingBean", getBackingBeanName());

            // write template as string
            t.merge(context, groupCode);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return groupCode.toString();
    }
    
    /**
     * Render the view for the given group.
     */
    public String renderGroup(AbstractGroupSpec group)
    {
        StringWriter groupCode = new StringWriter();
		PresentationGroupSpec pgroup = (PresentationGroupSpec)group;
		
        // get template
        try {

			String templateSuffix = "Group.vm";
			if (group instanceof TableGroupSpec)
				templateSuffix = getTemplatePrefix() + "Table" + templateSuffix;
			else if (pgroup.isCollapsible())
				templateSuffix = getTemplatePrefix() + "Collapsible" + templateSuffix;
				
            String templateName = _templateDir + File.separator + templateSuffix;
            Template t = velocityEngine.getTemplate(templateName);

            // replace template tags
            VelocityContext context = new VelocityContext();

            context.put("useCase", useCaseSpec);
            context.put("group", group);
            context.put("generator", this);
			context.put("backingBean", getBackingBeanName());

            // write template as string
            t.merge(context, groupCode);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return groupCode.toString();
    }

    /**
     * Build a list of fields with custom conditions.
     */
    public List<LayoutFieldSpec> getCustomConditionFieldList()
    {
        List<LayoutFieldSpec> customCondFieldList = new ArrayList<LayoutFieldSpec>();
        Iterator<AbstractGroupSpec> groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) {
            AbstractGroupSpec spec = groupIter.next();
            Iterator fieldsItt = null;
            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find fields with conditions
            while (fieldsItt.hasNext()) {
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
                if (field.hasAbstractFieldConditions())
                    customCondFieldList.add(field);
            }
        }
        return customCondFieldList;
    }

    /**
     * Build a list of conditions evaluated client-side.
     */
    public List<AbstractConditionSpec> getClientConditions()
    {
        List<AbstractConditionSpec> clientConditionsList = new ArrayList<AbstractConditionSpec>();
        Iterator<AbstractGroupSpec> groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
        while (groupIter.hasNext()) 
		{
            AbstractGroupSpec spec = groupIter.next();
            Iterator fieldsItt = null;
            if (spec instanceof GroupSpec)
                fieldsItt = ((GroupSpec) spec).getAllFields().iterator();
            else
                fieldsItt = ((ComponentGroupSpec) spec).getAllFields().iterator();

            // loop through fields to find fields with conditions
            while (fieldsItt.hasNext()) 
			{
                LayoutFieldSpec field = (LayoutFieldSpec) fieldsItt.next();
				clientConditionsList.addAll(field.getClientConditions());
            }
        }
        return clientConditionsList;
    }

	/**
	   Accepts a list of fields that have conditions on them and organizes
	   them into a group by tables.
	**/
	public Map<String, List<LayoutFieldSpec>> organizeByTables(List<LayoutFieldSpec> fieldsWithConditions)
	{
		Map<String, List<LayoutFieldSpec>> tableConditions = new HashMap<String, List<LayoutFieldSpec>>();
		for(Iterator<LayoutFieldSpec> itt = fieldsWithConditions.iterator(); itt.hasNext();)
		{
			LayoutFieldSpec field = itt.next();

			// Skip fields not in tables.
			if (field.isInTable() == false)
				continue;

			// Get table name.
            String name = field.getBOListName();

			List<LayoutFieldSpec> tableList = tableConditions.get(name);
			if (tableList == null)
			{
				tableList = new ArrayList<LayoutFieldSpec>();
				tableConditions.put(name, tableList);
			}
			tableList.add(field);
		}
		return tableConditions;
	}

    /**
     * Render the custom condition call for a field.
     */
    public String renderCustomConditionCall(LayoutFieldSpec field)
    {
        return renderCustomConditionCall(field, true); 
    }
    
    /**
     * Render the custom condition call for a field.
     */
    public String renderCustomConditionCall(LayoutFieldSpec field, boolean includeOnMain)
    {
        String customCondCall = "";
        if (field.hasCustomConditions()) {
            List<Object> custConds = field.getCustomConditions();
            for (int i=0; i<custConds.size(); i++) {
                CustomConditionSpec custCond = (CustomConditionSpec)custConds.get(i);
				if (custCond.isClientCondition()) {
                    if (includeOnMain || custCond.getOnload()) {
                        if (!includeOnMain)
                            customCondCall = "          " + custCond.getFunction();
                        else
                            customCondCall = custCond.getFunction();
					    if (customCondCall.indexOf("(") == -1) {
							if (includeOnMain && field.isInTable())
								customCondCall += "(this)";
							else
								customCondCall += "()";
						}
                        if (!includeOnMain)
                            customCondCall += ";\n";
                    }
                }
            }
        }
        return customCondCall;
    }

    /**
     * Render the abstract condition call for a field.
     */
    public String renderAbstractFieldConditionCall(LayoutFieldSpec field)
	{ 
        return renderAbstractFieldConditionCall(field, false); 
    }
    
    public String renderAbstractFieldConditionCall(LayoutFieldSpec field, boolean init)
    {
        if (field.hasAbstractFieldConditions()) {
			// If in table then ....
			if (field.isInTable()) {
				return field.getScopedId() + "_changed(control)";
			}
			else {
				if (field instanceof RadioButtonGroupFieldSpec) {
					if (init)
						return field.getScopedId() +
							"_changed(getCheckedRadio(document.getElementsByName(\"" + field.getScopedId() + "\")))";
					else
						return field.getScopedId() + "_changed(obj)";
				}
				else {
					return field.getScopedId() + "_changed()";
				}
			}
        }
        return "";
    }

    /**
     * Render the abstract condition code for a field.
     */
    public String renderAbstractFieldConditionCode(LayoutFieldSpec field)
    {
        StringWriter conditionCode = new StringWriter();
        // get template
        try {
            String templateSuffix = "AbstractCondition.vm";
			if (field.isInTable())
				templateSuffix = "AbstractTableCondition.vm";
            String templateName = _templateDir + File.separator + templateSuffix;
            Template t = velocityEngine.getTemplate(templateName);

            // replace template tags
            VelocityContext context = new VelocityContext();
            context.put("useCase", useCaseSpec);
            context.put("field", field);
            context.put("generator", this);

            // write template as string
            t.merge(context, conditionCode);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }

        return conditionCode.toString();
    }

    /**
     * Returns the code required to render a AbstractConditionSpec.
     */
    public String renderAbstractCondition(LayoutFieldSpec field, 
                                          AbstractConditionSpec cond)
    {
        StringWriter conditionCode = new StringWriter();

        try {
            String templateName = _templateDir + File.separator  + "JSF";
			templateName += "AbstractConditionFieldSpec.vm";
            Template t = velocityEngine.getTemplate(templateName);

            // build velocity context
            VelocityContext context = buildConditionContext(field, cond);
            
            // write template as string
            t.merge(context, conditionCode);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conditionCode.toString();
    }

    /**
     * Create the Velocity Context for a given condition.
     */
    protected VelocityContext buildConditionContext(LayoutFieldSpec field,
                                                    AbstractConditionSpec cond)
    {
        VelocityContext context = new VelocityContext();
        
        context.put("field", field);
        context.put("cond", cond);
        context.put("backingBean", getBackingBeanName());
        context.put("generator", this);

        return context;
    }

    public boolean isPresentationGroupSpec(AbstractCodeSpec spec)
    {
        if (spec instanceof PresentationGroupSpec)
            return true;
        return false;
    }

	public String getQualifiedBoName(LayoutFieldSpec field)
	{
		String name = getQualifiedFieldName(field);
        if (name != null && name.indexOf('.') >= 0)
		{
			int idx = name.lastIndexOf('.');
			name = name.substring(0, idx);
		}
		return name;
	}
   
    /**
     * Append colon to field label.
     */
    public String getFieldLabel(LayoutFieldSpec field)
    {
        String label = field.getLabel();
        
        if (!(field instanceof ButtonFieldSpec) &&
                !(field instanceof BookmarkFieldSpec) &&
                !(field instanceof LabelFieldSpec) &&
                !field.isInTable()) {
            if (label != null && label.trim().length() > 0 && !field.getFlip())
                label = label.trim() + ":";
        }
        
        return label;
    }
    
    public int upSize(int len, TextFieldSpec fs)
    {
        // If the size is specified then use that instead
        // of len.
        if (fs.hasVisiblePicSize())
            len = fs.getVisiblePicSize();

        // HTML size:
        // Add 75% to length for large fields.
        if (len > 15)
            return len + 1 + ((int)(len * 0.75));
        // Add 20% to length for small fields.
        else
            return len + 1 + (len/5);
    }
    
    /**
     * Returns whether or not the field displays a label in addition
     * to the control.
     */
    public boolean hasLabel(LayoutFieldSpec field)
    {
        if (field instanceof BookmarkFieldSpec ||
                field instanceof ButtonFieldSpec ||
                field instanceof BlankFieldSpec ||
                field instanceof LabelFieldSpec)
            return false;
        
        return true;
    }

	/**
	   Utility method accessable from temples to HTML encode
	   a string.
	**/
	public String normalize(String s)
	{
		return TagHelper.normalize(s);
	}
    
    /**
     * Retrieve a list of fields that require a "total".
     */
    public List<LayoutFieldSpec> getTotalList()
    {
        List<LayoutFieldSpec> result = new ArrayList<LayoutFieldSpec>();
        
        try {
            Iterator<PresentationGroupSpec> groupItt = useCaseSpec.getAllPresentationGroups().iterator();
            while (groupItt.hasNext()) {
                PresentationGroupSpec group = groupItt.next();
                Iterator<AbstractCodeSpec> fieldsItt = group.getAllFieldsInLayoutOrder().iterator();
                while (fieldsItt.hasNext()) {
                    AbstractCodeSpec codeSpec = fieldsItt.next();
                    if (codeSpec instanceof LayoutFieldSpec) {
                        LayoutFieldSpec field = (LayoutFieldSpec)codeSpec;
                        if (field.hasTotal())
                            result.add(field);
                    }
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        return result;
    }
    
    public int getTotalType(LayoutFieldSpec field)
    {
        if (field instanceof CurrencyFieldSpec)
            return 0;
        else if (field instanceof PercentFieldSpec)
            return 1;
        else
            return 3;
    }

	/**
	   Returns true if there is at least one filter condition in this spec.
	**/
	public boolean hasFilterCondition()
	{
		List<LayoutFieldSpec> fields = useCaseSpec.getPresentationSpec().getAllFieldsWithClientCondtiions();
		for(Iterator<LayoutFieldSpec> itt = fields.iterator(); itt.hasNext();)
		{
			LayoutFieldSpec f = itt.next();
			if (f.hasFilterCondition())
				return true;
		}
		return false;
	}

}
