package com.csc.fsg.life.tools.xgen2.gen;

import java.io.*;
import java.sql.*;
import java.util.*;

import org.apache.velocity.app.*;

import com.csc.fsg.life.tools.xgen2.*;
import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;


/**
 * Base class for all code generators.
 */
public abstract class AbstractCodeGenerator
{
	protected VelocityEngine velocityEngine = null;
	
	//// Abstracts ////////////////////////////////////////////////////////////////

	/**
	 * Derived class generates one or more files based on GenCodeSpec
	 */
	abstract public void generate(UseCaseSpec spec, AbstractCodeGenerator shell)
		throws Exception;

	/**
	   Default constructor.
	**/
	public AbstractCodeGenerator(VelocityEngine velocityEngine)
	{
		this.velocityEngine = velocityEngine;
	}

	public AbstractCodeGenerator()
	{
	}
	
	public void setProps(XGenProperties props)
		throws GenException
	{
		m_props = props;

		_rootDir 		          = props.getProjectRootDir();

		// Output Directories.
		_bizOutputDir 	          = _rootDir + props.getBizOutputDir();
		_existingServicesDir	  = _rootDir + props.getExistingServicesDir();
		_ptOutputDir              = _rootDir + props.getPtOutputDir();
		_webOutputDir 	          = _rootDir + props.getWebOutputDir();
		_webConfigDir 	          = _rootDir + props.getWebConfigDir();
		_tstCondOutputDir 	      = _rootDir + props.getTstCondOutputDir();

		// Template Directories
		_templateDir 	          = props.getTemplateDir();
		if (props.getProjectTemplateDir() != null)
			_projectTemplateDir       = props.getProjectTemplateDir();
		
		_overWriteOK 	          = props.getOverWrite();
		_genOutput                = props.getGenOutput();
		_debug                    = props.isDebug();

		_htmlOnlyFile = props.getGenerateHtml();
	}


//// Protected ////////////////////////////////////////////////////////////////

	public static String quote(String s)
	{
		return "\"" + s + "\"";
	}

	public static String quoteAndEscape(String s)
	{
		//rts: could replace simple quote method w/ this, but existing callers may
		//already be escaping backslashes, so too risky.
		StringBuffer sb = new StringBuffer(s);
		TemplateEditor.replace(sb, "\\", "\\\\");
		return quote(sb.toString());
	}

	protected int getNumArgs()
	{
		return _args.length;
	}

	protected String getArgs(int which)
	{
		if (which >=0 && which < getNumArgs())
		   return _args[which];
		else
		   return null;
	}

	public void usage()
	{
		System.out.println("Usage: java <moduleName> [options]");
		baseUsage();
	}


	protected void baseUsage()
	{
		System.out.println(" Options: ");
		System.out.println("    -r            : OK to overwrite existing file");
		System.out.println("    -root         : override root directory (drive letter) for javadir & templatedir");
		System.out.println("    -javadir      : override base path for generated java files");
		System.out.println("    -webdir       : override base path for generated jsp files");
		System.out.println("    -tstconddir   : override base path for generated test condition files");
		System.out.println("    -templatedir  : override location of templates");
	}

	protected List<String> getTemplateDir()
	{
		List<String> dirs = new ArrayList<String>();
		if (_projectTemplateDir != null)
			dirs.add(_projectTemplateDir);
		dirs.add(_templateDir);
		return dirs;
	}

	protected String getRootDir()
	{
		return _rootDir;
	}

	/**
	   Utility method to change a java package (dot separated) to
	   a file system path.
	**/
	public String getPackageAsDirectory(String pkg)
	{
		// Null check.
		if (pkg == null)
			return "";
		
		//Note: must be fwd slash for web files
		return pkg.replace('.', '/');
	}
	

	protected String getBizOutputDir(String pkg)
	{
		return _bizOutputDir + File.separator + getPackageAsDirectory(pkg);
	}

	protected String getFunctionTestOutputDir()
	{
		return _ptOutputDir + File.separator + ".." + File.separator + "tst" + File.separator + "display-gen";
	}

	protected String getPtOutputDir(String pkg)
	{
		return _ptOutputDir + File.separator + getPackageAsDirectory(pkg);
	}
	
	protected String getWebOutputDir(String pkg)
	{
		return _webOutputDir + File.separator + getPackageAsDirectory(pkg);
	}

	protected String getWebConfigDir()
	{
		return _webConfigDir + File.separator;
	}

	protected String getTstCondOutputDir()
	{
		return _tstCondOutputDir;
	}

	protected Timestamp getTimestamp()
	{
		return new Timestamp(System.currentTimeMillis());
	}

	protected String getToolGenNote()
	{
		return "";
	}

	protected boolean isOverWriteOK()
	{
		return _overWriteOK;
	}

	protected boolean isOverWriteEditsOK()
	{
		return _overWriteEditsOK;
	}

	protected String templateName( String basename )
	{
		return "Foo" + basename + ".tmpl";
	}

	/**
	   Gets the data type namer object.
	**/
	public DataTypeNamer getDataTypeNamer(FieldSpec fs)
	{
		try
		{
			AbstractCodeSpec root = fs.getRoot();
			if (root instanceof UseCaseSpec)
			{
				UseCaseSpec uc = (UseCaseSpec)root;
				String rootElement = uc.getRootElement();

				DataTypeNamer namer =
					ProjectFactory.
					getProjectDataTypeNamer(rootElement,
											m_props);
				return namer;
			}
		}
		catch(GenException e)
		{
			System.out.println(e.getMessage());
		}

		// Default
		return new DataTypeNamer();
	}

	/**
	   Gets the java data type as a string.
	   @return data type.
	 **/
	public String getJavaDataType(FieldSpec fs)
	{
		DataTypeNamer dtn = getDataTypeNamer(fs);
		return dtn.getJavaDataType(fs);
	}


	/**
	   Gets the Ax level data type.  We have more types at
	   the Ax level than in regular Java.
	**/
	public String getAxDataType(FieldSpec fs)
	{
		DataTypeNamer dtn = getDataTypeNamer(fs);
		return dtn.getAxDataType(fs);
	}

	/**
	 *  Gets the JBO DataType attribute of the OTAField object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for Currency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getFsDataType(FieldSpec fs)
	{
		DataTypeNamer dtn = getDataTypeNamer(fs);
		return dtn.getFsDataType(fs);
	}

	/**
	 *  Gets the JBO DataType attribute of the OTAField object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for Currency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getJboDataType(FieldSpec fs)
	{
		DataTypeNamer dtn = getDataTypeNamer(fs);
		return dtn.getJboDataType(fs);
	}

    /**
     * Generates code to reflect all custom.import elements in the use case.
     */
	protected String generateCustomImports(UseCaseSpec cspec) {
		StringBuffer buf = new StringBuffer();

		List<String> imports = cspec.getCustomImports();

		if (imports.size() > 0)
			buf.append("\n// Custom imports\n");

		Iterator<String> i = imports.iterator();
		while (i.hasNext()) {
			buf.append("import ");
			buf.append(i.next());
			buf.append(";\n");
		}

		return buf.toString();
	}

	protected void reportGenFailure(String target, Exception e)
	{
		System.out.println("   ** Generate failed for " + target + " ...\n   ..." + e.getMessage());
		_genOutput.addError(e);
		if (_debug && ! ( e instanceof java.io.IOException) )
			 e.printStackTrace();
	}

	protected String stripActionPrefix(UseCaseSpec spec, String path)
	{
		String projPrefix = spec.getProjectPrefix();
		int ix = path.indexOf("/" + projPrefix + "/");
		return path.substring(ix + 2 + projPrefix.length());
	}

	protected String pad(String s, int len)
	{
		if (s.length() > len)
			return s;
		else
			return (s+"                         ").substring(0,len);
	}

	public static String capitalizeFirstChar(String s)
	{
		StringBuffer sb = new StringBuffer(s);
		if (sb.length() > 0) {
			sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)) );
		}
		return sb.toString();
	}

	public static String lowerCaseFirstChar(String s)
	{
		StringBuffer sb = new StringBuffer(s);
		if (sb.length() > 0) {
			sb.setCharAt(0, Character.toLowerCase(sb.charAt(0)) );
		}
		return sb.toString();
	}

	protected void resetNumGenerated()
	{
		_numGenerateRequests = 0;
		_numGenerated = 0;
	}

	protected boolean didAllFilesGenerate()
	{
		return _numGenerated == _numGenerateRequests;
	}

	public void bumpNumGenerateRequests()
	{
		_numGenerateRequests++;
	}

	public void bumpNumGenerated()
	{
		_numGenerated++;
	}

	public int getNumGenerateRequests()
	{
		return _numGenerateRequests;
	}

	public int getNumGenerated()
	{
		return _numGenerated;
	}

	protected boolean isDebug()
	{
		return m_props.isDebug();
	}

	/**
	 * Given a fully qualified field name, return its leaf
	 * node.
	 * <p>
	 * Ex: AnnPayment.AnnPaymentFundInfo.fundNo will return
	 * fundNo
	 * </p>
	 */
	public String getFieldLeaf(LayoutFieldSpec field) {
		String fullName = field.getName();
		return fullName.substring(fullName.lastIndexOf(".")+1);
	}

	/**
	 * Builds the id based on the given field name.
	 * @param fieldName the name of the field
	 * @return the id
	 */
    public String getFieldNameAsId(String fieldName)
    {   
        return AbstractCodeSpec.nameToId(fieldName);
    }
    
    /**
     * Builds the id of the given field.
     * @param field the field to build the id for
     * @return the id
     */
    public String getFieldId(FieldSpec field)
    {   
    	String fieldName = getQualifiedFieldName(field);
        return AbstractCodeSpec.nameToId(fieldName);
    }

    public String buildFieldId(LayoutFieldSpec field)
    {
        if (field.getName() != null) 
        {
            String qualifiedFieldName = getQualifiedFieldName(field);
            String id = getFieldNameAsId(qualifiedFieldName);
            return id;
        }
        
        return null;
    }
    
    public String getQualifiedFieldName(LayoutFieldSpec field)
    {
        String qualifiedName = "";
        
        String fieldName = field.getName();
    
        String boName = "";
        if (fieldName != null && fieldName.indexOf(".") >= 0)
            boName = fieldName.substring(0, fieldName.indexOf("."));
        else
            return fieldName;
        
        // check for any aliasing defined in the spec
        BusinessObjectSpec boSpec = useCaseSpec.getBusinessObject(boName);
        
        if (boSpec != null && boSpec.getAlias() != null)
            qualifiedName = fieldName.replaceAll(boName, boSpec.getAlias());
        else
            qualifiedName = fieldName;
        
        qualifiedName = formatName(qualifiedName);
        
        return qualifiedName;
    }
    
    /**
     * Make sure that each node in the object path begins
     * with a lowercase letter.
     */
    protected String formatName(String name)
    {
        StringBuffer sb = new StringBuffer();
        
        String[] parts = name.split("\\.");
        
        if (parts == null || parts.length == 0)
            return name;
        
        sb.append(lowerCaseFirstChar(parts[0]));
        for (int i = 1; i < parts.length; i++) {
            sb.append(".");
            sb.append(lowerCaseFirstChar(parts[i]));
        }
        
        return sb.toString();
    }
    
	/**
	 * Constructs the name of the backing bean class.
	 */
	public String getBackingBeanName() {
		return useCaseSpec.getId() + "BackingBean";
	}

	/**
	 * Constructs the name of the service class.
	 */
	public String getServiceName() {
		return useCaseSpec.getId() + "Service";
	}
    
    /**
     * Constructs the name of the event condition handler class.
     */
    public String getEventConditionHandlerName() {
        return useCaseSpec.getId() + "EventConditionHandler";
    }

	// Line ending character for files.
	protected static final String newline = System.getProperty("line.separator");

	protected XGenProperties m_props = null;
	public static String formname="mainform";

	private String _rootDir;

	// Template Directories
	protected String _templateDir;      	  // Where templates are stored
	private String _projectTemplateDir;       // Where project template overrides are stored

	// Output directories
	private String _bizOutputDir;    		  // Where generated Business Objects, Interfaces, Services go
	private String _existingServicesDir;
	private String _ptOutputDir;              // Where presentation tier code files go.
	private String _webOutputDir;     		  // Where generated webapplication files go
	private String _webConfigDir;             // Where web config files are
	private String _tstCondOutputDir;  		  // Where generated test condition files go

	private String _toolsSoureDir;            // Where the Generator source is.
	private boolean _overWriteOK;     		  // OK to overwrite existing files?
	private boolean _overWriteEditsOK;		  // OK to overwrite existing jbo edit files?
	private String[] _args;           		  // args left over after options processed
	private String  _htmlOnlyFile;            // Override computed out directories

	private boolean _debug;

	private GeneratorOutput _genOutput;
	protected UseCaseSpec useCaseSpec = null;

	private int _numGenerateRequests;
	private int _numGenerated;

	public VelocityEngine getVelocityEngine() {
		return velocityEngine;
	}

	public void setVelocityEngine(VelocityEngine velocityEngine) {
		this.velocityEngine = velocityEngine;
	}

	/**
	 * Get all Business Objects that are not collections.
	 */
    public List<String> getBusinessObjects() 
    { 
    	return getBusinessObjects(false); 
    }
    
	/**
	 * Get all Business Objects that are collections.
	 */
	public List<String> getCollectionBusinessObjects() 
	{ 
		return getBusinessObjects(true); 
	}
	
	/**
	 * Get all Business Objects that are or are not collections, as indicated.
	 */
    public List<String> getBusinessObjects(boolean getCollections)
    {
    	return getUseCaseObjects(getCollections, false);
    }    
    
    /**
     * Get a list of names of all Business Objects, which meet the criteria indicated 
     * by input parameters.
     * 
     * @param getCollections
     * 			A flag indicating whether or not Business Objects, which are collections,
     * 			are to be included in the returned list
     * 
     * @param getControlledObjects
     * 			A flag indicating whether to return only Business Objects named in groups,
     * 			which are associated with the attribute control.group, or only those 
     * 			Business Objects named in groups not associated with this attribute.
     * 
     * @return List
     * 			A list of Business Object names, which meet the prescribed criteria.
     */
    public List<String> getUseCaseObjects(boolean getCollections, boolean getControlledObjects)
    {
    	List<String> businessObjects = new ArrayList<String>();
    	Iterator groupIter = useCaseSpec.getDataSpec().getGroups().iterator();
    	
    	while (groupIter.hasNext()) 
    	{
    		AbstractGroupSpec spec = (AbstractGroupSpec) groupIter.next();
    		if (spec instanceof GroupSpec) 
    		{
    			GroupSpec group = (GroupSpec) spec;
				
				// If we want only collections and this isn't one then 
				// skip it.
				if (getCollections && (!group.isCollection()))
					continue;

				// Process only those groups, which are, or are not associated with 
				// the attribute control.group, as indicated by the parameter getControlObjects.
				if (getControlledObjects != group.hasControlGroup())
					continue;
				
				List fields = group.getFields();
				Iterator fieldsItt = fields.iterator();
				while (fieldsItt.hasNext()) 
				{
					Object n = fieldsItt.next();
					if (n instanceof FieldSpec) 
					{
						FieldSpec field = (FieldSpec) n;
						
						// Retrieve the business object name from 
						// the fully qualified name
						String boName = field.getBOName();
                        if (boName != null) 
						{
							// Check bo depth.  
							if (getCollections)
							{
								// We are gathering collections so the 
								// BO Depth must be 1.
								if (field.getBODepth() != 1)
									continue;
							}
							else
							{
								// We are not gathering collection so skip if the BO depth is 1.
								if (group.isCollection() && field.getBODepth() == 1)
									continue;
							}

                            // Check for any aliasing defined in spec
                            BusinessObjectSpec boSpec = useCaseSpec.getBusinessObject(boName);
                            if (boSpec != null && boSpec.getAlias() != null)
                                boName = boSpec.getAlias();
                            
    						// Add only unique business object names
    						if (!businessObjects.contains(boName))
    							businessObjects.add(boName);
                        }
					}
				}
    		}		
    	}
    	
    	return businessObjects;
    }

    /**
     * Given name of a Business Object in a group associated with the attribute 
     * control.group, find the corresponding control group, and return name of 
     * the Business Object associated with the first field in this group.
     * 
     * @param controlledObjectName
     * 			Name of the Business Object in the controlled group
     * 
     * @return String
     * 			Name of of the corresponding Business Object in the controlling group. 
     */
    public String getControllingObjectName(String controlledObjectName)
    {
    	String controlGroupName = null;
    	
    	// Find the group containing the controlled object
    	for (Iterator i = useCaseSpec.getDataSpec().getGroups().iterator(); i.hasNext();)
    	{
    		Object spec = i.next();
    		if (spec instanceof GroupSpec)
    		{
    			GroupSpec gSpec = (GroupSpec) spec;
    			if (!gSpec.hasControlGroup())
    				continue;
    						
    			List groupFields = gSpec.getAllFields();
    			if (groupFields.size() > 0)
    			{
    				AbstractCodeSpec fieldSpec = (AbstractCodeSpec) groupFields.get(0);
    				if (fieldSpec.getName().startsWith(controlledObjectName + "."))
    				{
    					controlGroupName = gSpec.getControlGroup();
    					break;
    				}
    			}
    		}
    	}

    	// Find object name corresponding to the controlling group
    	if (controlGroupName != null)
    	{
	    	for (Iterator i = useCaseSpec.getDataSpec().getGroups().iterator(); i.hasNext();)
	    	{
	    		Object spec = i.next();
	    		if (spec instanceof GroupSpec)
	    		{
	    			GroupSpec gSpec = (GroupSpec) spec;
	    			if (!gSpec.getName().equals(controlGroupName))
	    				continue;
	    			
	    			List groupFields = gSpec.getAllFields();
	    			if (groupFields.size() > 0)
	    			{
	    				AbstractCodeSpec fieldSpec = (AbstractCodeSpec) groupFields.get(0);
	    				String[] name = fieldSpec.getNameLiteral().split("\\.");
	    				return name[0];
	    			}
	    		}
	    	}
    	}
    	
    	return controlledObjectName;
    }
    
	/**
	 * @return Returns the _existingServicesDir.
	 */
	public String getExistingServicesDir(String pkg)
	{
		return _existingServicesDir + File.separator + getPackageAsDirectory(pkg);
	}
	
	public String getProductCodePrefix(UseCaseSpec spec) 
	{
		String prefix = "";
		if (spec.getActClient() == UseCaseSpec.ACTCLIENT_NONE)
			prefix = "NO_POLICY_";

		String productCode = spec.getProductCode();
		if ((productCode != null) 
		&&  (productCode.length() > 0)) {
			if (productCode.startsWith("A5"))
				prefix += "A5_";
			else if (productCode.startsWith("A"))
				prefix += "A_"; 
			else if (productCode.startsWith("U"))
				prefix += "U_";
			else if (productCode.startsWith("T"))
				prefix += "T_";
		}
		return prefix;
	}

	/**
	 * @param totalType
	 *        Type of the <code>total</code> attribute, to be used to identify
	 *        fields to return from this method.
	 *        
	 * @return List of fields, each matching the following criteria:
	 *         <ol>
	 *         <li>It is member of a group with layout of <code>table</code></li>
	 *         <li>The table is pageable</li>
	 *         <li>The field has total of type matching <code>totalType</code></li>
	 *         </ol> 
	 */
	public List<LayoutFieldSpec> getFieldsWithTotal(int totalType)
	{
		List<LayoutFieldSpec> fieldsWithTotals = new ArrayList<LayoutFieldSpec>();
		List<LayoutFieldSpec> allFields = useCaseSpec.getAllFields();
		
		for (LayoutFieldSpec field : allFields) {
			if (!field.isInTable())
				continue;
			
			PresentationGroupSpec parent = (PresentationGroupSpec) field.getParent();
			if (!parent.isTablePageable())
				continue;
				
			if (field.hasTotal() && field.getTotal() == totalType)
				fieldsWithTotals.add(field);
		}
		
		return fieldsWithTotals;
	}
}
