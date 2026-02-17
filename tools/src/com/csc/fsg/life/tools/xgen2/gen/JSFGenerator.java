package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.util.*;

// velocity
import org.apache.velocity.app.VelocityEngine;

// xgen2
import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 * Generator responsible for generating the JSF pages.
 */
public class JSFGenerator extends BaseViewGenerator
{

    public JSFGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    public String getTemplatePrefix()
    {
        return "JSF";
    }

    protected String getFileExtension()
    {
        return ".xhtml";
    }

    protected boolean mergePages()
    {
        return false;
    }

    protected void generatePages(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell, List pages)
    {
        // do nothing
    }

    protected void generateMessageBundle(UseCaseSpec useCaseSpec,
                                         AbstractCodeGenerator genShell,
                                         PageSpec pageSpec)
            throws Exception
    {
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = m_props.getTemplateDir() + File.separator + "JSFMsgBundle.vm";
        ITemplate template = new VelocityTemplate(velocityEngine, templateName);

        // replace template tags
        template.replace("pageTitle", pageSpec.getName());
        template.replace("eventName", useCaseSpec.getName());
        template.replace("groupList", pageSpec.getAllPgroups());
        template.replace("generator", this);

        // save the generated code to the filesystem
        String outputDir = getPtOutputDir(useCaseSpec.getPtPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        File saveFile = new File(outputDir + File.separator + pageSpec.getId() + ".properties");
        template.save(saveFile, true);

        genShell.bumpNumGenerated();
    }

    /**
     * Build the percent pattern that will be used by the JSF tag for
     * conversion.
     */
    public String getPercentPattern(PercentFieldSpec field)
    {
        StringBuffer result = new StringBuffer();

        int length = field.getPicSizeLength();
        int precision = field.getPicSizePrecision();

        for (int i = 0; i < length - 1; i++) {
            result.append("#");
        }
        result.append("0");

        if (precision > 0) {
            result.append(".");

            for (int i = 0; i < precision; i++) {
                result.append("0");
            }
        }
        result.append("%");

        return result.toString();
    }

    /**
     * Build a comma separated list of css classes for the columns in the table
     * control.
     */
    public String getColumnClasses(TableGroupSpec spec)
    {
        StringBuffer result = new StringBuffer();

        List fields = spec.getAllFields();
        FieldSpec field = (FieldSpec) fields.get(0);
        result.append(getColumnClass(field));

        for (int i = 1; i < fields.size(); i++) {
            field = (FieldSpec) fields.get(i);
            result.append(", ");
            result.append(getColumnClass(field));
        }

        return result.toString();
    }

    /**
     * Get the name of the css class to be used for the column representing the
     * given field.
     */
    protected String getColumnClass(FieldSpec field)
    {
        String type = getJboDataType(field);
        if (type.equalsIgnoreCase("Double") || type.equalsIgnoreCase("Long"))
            return "list-column-right";
        else
            return "list-column-left";
    }

    protected void generatePage(UseCaseSpec useCaseSpec,
                                AbstractCodeGenerator genShell,
                                PageSpec pageSpec)
            throws Exception
    {
        super.generatePage(useCaseSpec, genShell, pageSpec);

        // generate a message bundle
        generateMessageBundle(useCaseSpec, genShell, pageSpec);

        // generate a help file
        generateHelpFile(useCaseSpec, genShell, pageSpec);
    }

    /**
     * Generate an html file that will be used for the online help.
     */
    protected void generateHelpFile(UseCaseSpec useCaseSpec,
                                    AbstractCodeGenerator genShell,
                                    PageSpec pageSpec)
            throws Exception
    {
        genShell.bumpNumGenerateRequests();

        // get template
        String templateName = m_props.getTemplateDir() + File.separator + "HELP.vm";
        ITemplate template = new VelocityTemplate(velocityEngine, templateName);

        // replace template tags
        template.replace("eventName", useCaseSpec.getName());
        template.replace("pageTitle", pageSpec.getName());
        template.replace("useCase", useCaseSpec);
        template.replace("page", pageSpec);
        template.replace("groupList", pageSpec.getAllPgroups());
        template.replace("generator", this);

        // save the generated code to the filesystem
        String outputDir = getWebOutputDir(useCaseSpec.getPtSubPackage());
        if (isDebug())
            System.out.println("     " + outputDir);
        String target = pageSpec.getId() + "_Help.html";
        File saveFile = new File(outputDir + File.separator + target);
        template.save(saveFile, true);

        genShell.bumpNumGenerated();
    }

    /**
     * Render the field for the online help file.
     */
    public String renderHelpField(LayoutFieldSpec field)
    {
        if (!hasLabel(field))
            return "";

		return renderControl("HELPField", field, null, false);
    }

    /**
     * Returns the code required to render a ButtonFieldSpec.
     */
    public String renderControl(ButtonFieldSpec field)
    {
		Map additionalValues = new HashMap();
		String action = field.getAction();
		additionalValues.put("action", fixupAction(action));
		additionalValues.put("onclick", field.getOnclick());
		additionalValues.put("immediate", field.getImmediate());
		return renderControl("Button", field, additionalValues);
    }

	public String fixupAction(String action)
	{
		if (action != null && action.endsWith("()"))
		{
			String fixedAction = action.substring(0, action.indexOf("("));
			fixedAction = "#{" + getBackingBeanName() + "." + fixedAction + "}";
			return fixedAction;
		}
		return action;
	}	
	
	/**
	   Render project import template for JavaScriptAtEndOfOnLoanMain.
	**/
	public String renderJavaScriptAtEndOfOnLoanMain()
		throws IOException
	{
		String templateName = "JavaScriptAtEndOfOnLoanMain";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}
	
	/**
	   Render project import template for renderJsfControlsAndScriptAtPageStart.
	**/
	public String renderJsfControlsAndScriptAtPageStart()
		throws IOException
	{
		String templateName = "JsfControlsAndScriptAtPageStart";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}
	
	
	/**
	   Render project import template for renderJsfControlsAndScriptAtPageEnd.
	**/
	public String renderJsfControlsAndScriptAtPageEnd(PageSpec page)
		throws IOException
	{
		String templateName = "JsfControlsAndScriptAtPageEnd";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("useCaseSpec", useCaseSpec);
		template.replace("generator", this);
		template.replace("page", page);
		template.replace("xgenprops", m_props);

		// write template as string
		return template.getTemplate();
	}

	/**
	 * Render a suggestion box associated with <em>field</em>.
	 */
	public String renderSuggestionBox(TextFieldSpec field)
		throws IOException
	{
		String templateName = "JSFSuggestionBox";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
		template.replace("generator", this);
		template.replace("field", field);
		
		@SuppressWarnings("unchecked")
		List<TextFieldSpec> suggestionBoxColumns = useCaseSpec.getGroup(field.getSuggestionBox().getListOfSuggestions()).getChildren();
		template.replace("suggestionBoxColumns", suggestionBoxColumns);

		for (TextFieldSpec suggestionBoxColumn : suggestionBoxColumns)
		{
			String label = suggestionBoxColumn.getLabel();
			if (label != null && label.trim().length() > 0)
			{
				template.replace("doesSuggestionBoxHaveHeader", Boolean.TRUE);
				break;
			}
		}
		
		String actionProperty = field.getMethodId() + "Suggestions" ;
		template.replace("actionProperty", actionProperty.toString());
		
		String resultFetchValue = null;
		String fetchValueFullName = field.getSuggestionBox().getFetchValue();
		for (TextFieldSpec suggestionBoxColumn : suggestionBoxColumns)
		{
			if (suggestionBoxColumn.getName().equals(fetchValueFullName))
			{
				resultFetchValue = getFieldLeaf(suggestionBoxColumn);
				break;
			}
		}
		template.replace("resultFetchValue", resultFetchValue);
		
		// write template as string
		return template.getTemplate();
	}

	/**
	 * Render the portion of xhtml file, responsible for preserving 
	 * backing bean state on navigation between for additional 
	 * applicable pages.
	 */
	public String renderCustomStatePreserve()
		throws IOException
	{
		String templateName = "JsfCustomStatePreserve";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
        template.replace("generator", this);
        template.replace("useCase", useCaseSpec);
		
		// write template as string
		return template.getTemplate();
	}
	
	/**
	 * Render navigation buttons used for return navigation
	 * to Data Collect/Revolving Error.
	 */
	public String renderCustomNavigationButtons()
		throws IOException
	{
		String templateName = "JsfCustomNavigationButtons";
		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		
        template.replace("generator", this);
        template.replace("useCase", useCaseSpec);
		
		// write template as string
		return template.getTemplate();
	}
}
