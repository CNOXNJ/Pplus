package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;
import java.util.*;
import java.net.*;


/**
 * CodeGen wrapper for application properties
 *
 * @author     Chris Colebourn
 * @created    August 28, 2001
 */
public class XGenProperties
	implements CommandLineParser.CommandLineParserOptionReceiver
{

	// Let props carry the genout for now.
	// TODOrts: Create a GeneratorContext, which carries properties, output, etc.,
	// and pass that to all the generators.
	private GeneratorOutput m_genOut = null;

	private boolean    m_noSave = false;  // true will suppress saving to any files

	private Properties m_props = null;
	private boolean    m_defaultPropertiesLoaded = false;

	private boolean    m_overwrite = false;
	private int        m_debug = 0; // 0 means no debug.
	private String     m_generateHtml = null;
	private String     m_projectRootDir = null;
	private String     m_fsgRootDir = null;
	private List<String>       m_useCases = new ArrayList<String>();
    private boolean    m_genlistRun = false;
	private boolean[]  m_performGenerator = new boolean[PERFORM_ALL];

    public static final int PERFORM_HTML_GENERATOR          = 0;
    public static final int PERFORM_WIZARD_GENERATOR        = 1;
    public static final int PERFORM_BACKINGBEAN_GENERATOR   = 2;
    public static final int PERFORM_JSF_GENERATOR           = 3;
    public static final int PERFORM_WIZARDJSF_GENERATOR     = 4;
    public static final int PERFORM_SERVICE_GENERATOR       = 5;
    public static final int PERFORM_DEVELOPERSCHKLST_GENERATOR = 6;
    public static final int PERFORM_TESTCONDITION_GENERATOR = 7;
    public static final int PERFORM_METADATA_GENERATOR = 8;
    public static final int PERFORM_EVENTCONDITIONHANDLER_GENERATOR = 9;
	public static final int PERFORM_ALL = 11;
	public static final int PERFORM_SECURITYRESOURCES_GENERATOR = 10;


	/**
	 **/
	public XGenProperties()
	{
		this(null);
	}

	/**
	   Constructor for the XGenProperties object
	   @param  p  Description of Parameter
	**/
	public XGenProperties(GeneratorOutput out)
	{
		m_genOut = out;
		if (m_genOut == null)
			m_genOut = new GeneratorOutput();

        Arrays.fill(m_performGenerator, true);
    }

	/**
	 **/
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("overwrite: " + m_overwrite + "\n");
		buf.append("debug: " + m_debug + "\n");
		buf.append("htmlFile: " + m_generateHtml + "\n");
		buf.append("projectRootDir: " + m_projectRootDir + "\n");
        buf.append("fsgRootDir: " + m_fsgRootDir + "\n");
		return buf.toString();
	}

	/**
	 **/
	public void usage()
	{
		System.out.println("\n");
		System.out.println("Usage: ");
		System.out.println(" -usecase <use case filename>+               ");
		System.out.println(" OR -usecaselist <filename>                  ");
		System.out.println(" [ -props <properties file>                ]  ");
		System.out.println(" [ -rootdir <root directory>               ]  ");
		System.out.println(" [ -overwrite                              ]  ");
		System.out.println(" [ -debug <0-10> (0 == no debug)           ]  ");
		System.out.println(" [ -generator <0-9>*                       ]  ");
		System.out.println(" [    (0 == perform HTMLGenerator)               ]  ");
		System.out.println(" [    (1 == perform WizardGenerator)             ]  ");
		System.out.println(" [    (2 == perform BackingBeanGenerator)        ]  ");
		System.out.println(" [    (3 == perform JSFGenerator)                ]  ");
		System.out.println(" [    (4 == perform WizardJSFGenerator)          ]  ");
		System.out.println(" [    (5 == perform ServiceGenerator)            ]  ");
		System.out.println(" [    (6 == perform DeveloperChecklistGenerator) ]  ");
		System.out.println(" [    (7 == perform TestConditionGenerator)      ]  ");
		System.out.println(" [    (8 == perform MetaDataGenerator)]          ]  ");
		System.out.println(" [    (9 == perform AllGenerator)]               ]  ");
		System.out.println("\n");
		System.exit(1);
	}

	/**
	 **/
	public boolean optionFound(CommandLineParser.CommandLineOption option)
	{
		String optionLC = option.m_option.toLowerCase();

		if (optionLC.startsWith("-debug")) {
			m_debug = 10; // Maximum debug.
		}
		else if (optionLC.startsWith("-overwrite")) {
			m_overwrite = true;
		}
		else if (optionLC.startsWith("-nosavetofiles")) {
			m_noSave = true;
		}
		else {
			if (!optionLC.startsWith("-generator")) {
                System.out.println("Unknown option: " + option.m_option);
                return false;
            }
		}
		return true;
	}

	/**
	 **/
	public boolean valueOptionFound(CommandLineParser.
	                                CommandLineOptionValuePair option)
	{
		String optionLC = option.m_option.toLowerCase();
		if (optionLC.startsWith("-debug")) {
			try	{
				m_debug = Integer.parseInt(option.m_value);
			}
			catch(NumberFormatException nfe) {
				System.out.println("Debug level must be a number: " +
								   option.m_value);
				return false;
			}
		}
		else if (optionLC.equals("-generator")) {
			Vector<String> performGeneratorVector = new Vector<String>();
			if (option.m_value.equals("10") == false)
			{
				performGeneratorVector.add(option.m_value);
				return populateGenerator(performGeneratorVector);
			}
		}
		else if (optionLC.equals("-props")) {
			// load properties
			return _loadPropsFile(option.m_value);
		}
		else if (optionLC.equals("-htmlonly")) {
			m_generateHtml = option.m_value;
		}
        else if (optionLC.equals("-usecase")) {
            m_useCases.add(option.m_value);
        }
		else if (optionLC.equals("-usecaselist")) {
			m_genlistRun = true;
			addUseCaseList(option.m_value);
		}
		else if (optionLC.startsWith("-root")) {
			m_projectRootDir = option.m_value;
		}
        else {
			System.out.println("Unknown value/option: " + option.m_option);
			return false;
		}

		return true;
	}

	/**
	 **/
	public boolean listOptionFound(CommandLineParser.
	                               CommandLineOptionValueList option)
	{
		String optionLC = option.m_option.toLowerCase();
		if (optionLC.startsWith("-usecase")) {
			m_useCases.addAll(option.m_set);
			return true;
		}
		else if (optionLC.startsWith("-generator")) {
			return populateGenerator(option.m_set);
		}

		System.out.println("Unknown list/option: " + option.m_option);
		return false;
	}

	/**
	   Loads the default properties file if a properties file hasn't
	   already been loaded.
	**/
	public boolean loadPropsFile()
	{
		// Load the default properties file if not already loaded.
		if (m_props == null)
		{
			boolean returnVal = _loadPropsFile(DEFAULT_PROPS_FILE);
			if (returnVal == true)
			{
				System.out.println("Default properites loaded: " + DEFAULT_PROPS_FILE);
				m_defaultPropertiesLoaded = true;
			}
			return returnVal;
		}
		return true;
	}

	public static final String DEFAULT_PROPS_FILE_ROOT =
		"com/csc/fsg/life/tools/";
	public static final String DEFAULT_PROPS_FILE_FILE =
		"/appProperties.props";
	public static final String DEFAULT_PROPS_FILE =
		DEFAULT_PROPS_FILE_ROOT + "xgen2" + DEFAULT_PROPS_FILE_FILE;

	/**
	   The default prop file for this project based on the root element.
	**/
	public boolean loadProjectPropsFile(String rootElement)
	{
		// by default, pull off the "usecase" from the end of the
		// tag name.
		int idx = rootElement.indexOf("usecase");
		String propFile = "";
		String project = "wma";

		// if 0, then wma.
		if (idx > 0)
		{
			project = rootElement.substring(0, idx);

			// special case for pru - in same project as ota.
			if (project.equals("pru"))
				project = "ota";
		}

		String projectGen = project + "gen";
		propFile += DEFAULT_PROPS_FILE_ROOT;
		propFile += projectGen;
		propFile += DEFAULT_PROPS_FILE_FILE;
		System.out.println("Loading props file: " + propFile);
		boolean returnVal = _loadPropsFile(propFile);
		if (returnVal)
			m_projectRootDir = "/fsg/" + project + "/";
		return returnVal;
	}

	public boolean areDefaultPropertiesLoaded()
	{
		return m_defaultPropertiesLoaded;
	}

	protected void addUseCaseList( String filename )
	{
		File file = new File(filename);
		if (!file.exists())
			throw new Error("Usecase list does not exist: " + filename);
		
		if (file.isDirectory()) {
			System.out.println("No usecase list provided.  Searching in " + file.getAbsolutePath());
			
			// scan the directory for gen list files
			findGenlistFiles(file);
		} else {
			addUsecasesFromFile(file);
		}
	}
	
	/**
	 * Scan the given directory and all subdirectories and load any "gen_list*.txt" files.
	 */
	protected void findGenlistFiles(File dir) { 
		File[] files = dir.listFiles();
		
		for (int i = 0; i < files.length; i++) {
			File file = files[i];
			
			if (file.isDirectory()) {
				findGenlistFiles(file);
			} else {
				String filename = file.getName();
				
				// is this a gen list file?
				if (filename.startsWith("gen_list") && filename.endsWith(".txt"))
					addUsecasesFromFile(file);
			}
		}
	}
	
	protected void addUsecasesFromFile(File file) {
		System.out.println("Loading usecase list: " + file.getAbsolutePath());
		
		BufferedReader in = null;
		try {
			in = new BufferedReader(new FileReader(file));
			String line;
			while ( (line = in.readLine()) != null) {
				line = line.trim();
				if (line.length() > 0)
					m_useCases.add(line);
			}
		} catch (Exception e) {
			throw new Error(e.getMessage());
		} finally {
			try { in.close();} catch (Exception e) {}
		}
	}
	
	public boolean isGenListRun()
	{
		return m_genlistRun;
	}
	
	/**
	   Loads the  properties file
	**/
	public boolean loadPropsFile(String file)
	{
		return _loadPropsFile(file);

	}

	/**
	   Loads a properties file from the resource path.
	   @return false on failure, true on success.
	**/
	private boolean _loadPropsFile(String propsFile)
	{
		try
		{
			m_props = new Properties();

			ClassLoader cl = getClass().getClassLoader();
			URL url = cl.getResource(propsFile);
			if (url != null)
			{
				InputStream in = cl.getResourceAsStream(propsFile);
				m_props.load(in);
				in.close();
			}
			else
			{
				System.err.println("Properties file could not be loaded." + propsFile);
			}
		} catch (Exception e) {
			System.err.println("Properties file could not be loaded." + e);
			e.printStackTrace();
			return false;
		}
		return true;
	}

	/**
	   Should we print out debug information
	**/
	public boolean isDebug()
	{
		return m_debug > 0;
	}

	/**
	   Populates Perform Generator property
	**/
	public boolean populateGenerator(Vector<String> performGeneratorOptions)
	{
        Arrays.fill(m_performGenerator, false);

        for (int i=0; i<performGeneratorOptions.size(); i++) {
            String generatorOption = performGeneratorOptions.get(i);
			try	{
				int performGenerator = Integer.parseInt(generatorOption);
                if (performGenerator >= 0
                &&  performGenerator < 11) {
                    m_performGenerator[performGenerator] = true;
                }
                else {
                    System.out.println("Invalid Generator option specified: " +
                                       generatorOption);
                    return false;
                }

			}
			catch(NumberFormatException nfe) {
				System.out.println("Generator option must be a number: " +
								   generatorOption);
                return false;
			}
        }
        return true;
    }

	/**
	 **/
	public int getDebugLevel()
	{
		return m_debug;
	}

	/**
	 **/
	public void setDebugLevel(int l)
	{
		m_debug = l;
	}

	/**
	 * Should we only generate the HTML file?
	 */
	public String getGenerateHtml()
	{
		return m_generateHtml;
	}

	public void setHtmlFile(String val)
	{
		m_generateHtml = val;
	}

	/**
	   Returns the root of the use case.
	**/
	public String getUseCaseRoot()
	{
		return getProjectRootDir() + getProp("useCaseRoot");
	}

	/**
	   Gets the UseCaseInput files to generate.
	     @return The use cases to generate.
	  **/
	public Iterator<String> getUseCaseInputs()
	{
		return m_useCases.iterator();
	}

	/**
	 *  Gets the metadata file used by FieldMetaDataGenerator.
	 *
	 * @return    The MetaData File Path and Name
	 */
	public String getMetaDataFileInfo()
	{
		return getUseCaseRoot() +
			getProp("metadataFile");
	}

	/**
	 *  Gets the Root Directory.
	 *
	 * @return    The RootDir value
	 */
	public String getProjectRootDir()
	{
		if (m_projectRootDir != null)
			return m_projectRootDir;

		return getProp("projectRootDir");
	}

	/**
	 *  Gets the Root Directory.
	 *
	 * @return    The RootDir value
	 */
	public String getFSGRootDir()
	{
		if (m_fsgRootDir != null)
			return m_fsgRootDir;

		return getProjectRootDir() + ".." + File.separator;
	}

	/**
	 *  Gets the boolean that determines whether or not
	 *	the generator should overwrite existing files.
	 *
	 * @return    The OverWrite value
	 */
	public boolean getOverWrite()
	{
      if (m_overwrite == true)
         return m_overwrite;

	  String value = getProp("overWrite");
      if (value == null)
		  return false;
      if (value.equalsIgnoreCase("true"))
         return true;
      else
         return false;
	}

	/**
	 *  Gets the boolean that determines whether or not
	 *	the generator should overwrite existing edit files.
	 *
	 * @return    true if we should overwrite existing files
	 */
	public boolean getOverWriteEdits()
	{
	  String value = getProp("overWriteEdits");
      if (value == null)
		  return false;
      if (value.equalsIgnoreCase("true"))
         return true;
      else
         return false;
	}

	/**
	 *  Gets the Web Application Output Directory.
	 *  Used for JSF, JSP, Help files, etc.
	 * @return    The Web Application Output Directory value
	 */
	public String getWebOutputDir()
	{
		return getProp("webOutputDir");
	}

	/**
	 *  Gets the Web Application Config Directory.
	 *  Used for configuration files.
	 * @return    The Web Application Config Directory value
	 */
	public String getWebConfigDir()
	{
		return getProp("webConfigDir");
	}


	/**
	 *  Gets the Biz Output Directory.
	 * @return    The BizOutputDir value
	 */
	public String getBizOutputDir()
	{
		return getProp("bizOutputDir");
	}
	
	/**
	 *  Gets the Exisitng services Dir
	 *  services that are checked in	 
	 */
	public String getExistingServicesDir()
	{
		return getProp("existingServicesDir");
	}

	public String getBizPackageBase()
	{
		return getProp("bizPackageBase");
	}
	
	/**
	 *  Gets the Presentation Tier Output Directory.
	 * @return    The Presentation Tier Output Dir value
	 */
	public String getPtOutputDir()
	{
		return getProp("ptOutputDir");
	}

	public String getPtPackageBase()
	{
		return getProp("ptPackageBase");
	}

	
	/**
	 *  Gets the Test Condition Output Directory.
	 *
	 * @return    The tstCondOutputDir value
	 */
	public String getTstCondOutputDir()
	{
		return getProp("tstCondOutputDir");
	}

	/**
	 *  Gets the Template Directory.
	 *
	 * @return    The TemplateDir value
	 */
	public String getTemplateDir()
	{
		return fixSlashes(getProp("templateDir"));
	}


	/**
	 *  Gets the proejct template override directory.
	 *
	 * @return    The TemplateDir value
	 */
	public String getProjectTemplateDir()
	{
		String projTempDir = getProp("projectTemplateDir");
		if (projTempDir.length() == 0)
			return null;
		return fixSlashes(projTempDir);
	}

	/**
	   Note that this fixes slashes to the UNIX style b/c that
	   is what is used to load resources from the classpath.
	**/
	private String fixSlashes(String str)
	{
		if (str == null) return str;

		return str.replace('\\', '/');
	}

	/**
	 *  Gets the boolean that determines whether or not
	 *	the generator should compile the generated code.
	 *
	 * @return    The Compile value
	 */
	public boolean getCompile()
	{
      String value = getProp("compile");
      if (value == null)
         return true;
      return value.equalsIgnoreCase("true") ? true : false;
	}

	/**
	 *  Gets the errorGenerator.
	 *
	 * @return    boolean on whether to utilize the error generator
	 */
	public boolean getErrorGenerator()
	{
      String value = getProp("errorGenerator");
      if (value == null)
         return false;
      return value.equalsIgnoreCase("true") ? true : false;
	}

	/**
	 *  Gets the companyCode.
	 *
	 * @return    The companyCode value
	 */
	public String getCompanyCode()
	{
		return getProp("companyCode");
	}

	/**
	 *  Gets the db2Env.
	 *
	 * @return    The db2Env value
	 */
	public String getDb2Env()
	{
		return getProp("jdbc");
	}

	/**
	 *  Gets the storedProcSuffix.
	 *
	 * @return    The storedProcSuffix value
	 */
	public String getSuffix()
	{
        if ((getProp("suffix") != null )
        &&  (getProp("suffix").trim().length() > 0))
            return getProp("suffix");
        else
            return null;
	}

	/**
	 **/
	public String getProjectMasterGeneratorClass(String rootElement)
	{
		return getProp(rootElement + ".masterGen");
	}

	/**
	 **/
	public String getProjectErrorGeneratorClass(String rootElement)
	{
		return getProp(rootElement + ".errorGen");
	}

	/**
	 **/
	public String getProjectUseCaseSpecClass(String rootElement)
	{
		return getProp(rootElement + ".useCaseSpec");
	}

	/**
	 **/
	public String getProjectParserHandlerClass(String rootElement)
	{
		return getProp(rootElement + ".parserHandler");
	}

	/**
	 **/
	public String getProjectDataTypeNamerClass(String rootElement)
	{
		return getProp(rootElement + ".dataTypeNamer");
	}

	/**
	 * Return an empty string if props or prop are null.
	 */
	protected String getProp(String name)
	{
		String val = m_props==null ? null : m_props.getProperty(name);
		return val==null ? "" : val;
	}

	/**
	 * Returns Process Generator property for specific generator.
	 */
	public boolean getPerformGenerator(int performGenerator)
	{
		if (performGenerator >= 0
        &&  performGenerator < PERFORM_ALL)
            return m_performGenerator[performGenerator];

        return false;
	}

	public String getWebApp()
	{
		return getProp("webApp");
	}

	public GeneratorOutput getGenOutput()
	{
		return m_genOut;
	}

	public boolean getNoSaveToFiles()
	{
		return m_noSave;
	}

	public void setNoSaveToFiles(boolean val)
	{
		m_noSave = val;
	}

    public String getBaseBackingBean()
    {
        return getProp("baseBackingBean");
    }
}
