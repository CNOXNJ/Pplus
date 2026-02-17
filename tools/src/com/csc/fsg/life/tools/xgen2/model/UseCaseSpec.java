package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/* Modifications: ENH860, ENH907 */

/**
 *  This class represents the root of the business specification.
 *
 * @author     Geoffrey Longo
 * @created    August 16, 2001
 */
public class UseCaseSpec
	extends Component
{
	// Instance Variables
	protected String id = "YourClassNameHere";
	protected String description = "";
	protected String eventId = null;
	protected String projectPrefix = "ota";

	/** What is required to get to page **/
	protected int actClient = ACTCLIENT_NONE;

	/** Possible values for actClient. **/
	public static final int ACTCLIENT_NONE    = 0;
	public static final int ACTCLIENT_ACCOUNT = 1;
	public static final int ACTCLIENT_CLIENT  = 2;
	public static final int ACTCLIENT_PARTY  = 3;

	protected String trxCode = null;
	protected String menuItem = null;
	protected String topLevelMenuItem = null;
	protected String objectId = null;
	protected String baseClass = null;

	// Custom overrides
    protected List<String>   jspIncludes = new ArrayList<String>();
	protected List<String>   javascriptIncludes = new ArrayList<String>();
	protected String customInitCode = null;
	protected boolean customDisqEvents = false;
	protected List<String>   customImports = new ArrayList<String>();
	protected List<BusinessObjectSpec>   businessObjects = new ArrayList<BusinessObjectSpec>();
	protected boolean generateNavigationItem = true;
    protected boolean generateAvmPageInfo = false;

    //Disqualifying Event Processing
    private boolean disqEventProcApplicable = false;

	// Back-Date Reason Processing
	protected boolean backDateReasonApplicable = false;
    
    //Revision
    private String author = null;

    //Data Collect
    private boolean dcApplicable = false;
    private boolean dcUpdateable = false;
    private boolean dcReversalUpdateable = false;

    //Revolving Error
    private boolean reApplicable = false;
    private boolean reUpdateable = false;
    private boolean reReversalUpdateable = false;

    //Trx History
    private String thDescription = null;
    private boolean thApplicable = false;
    private boolean thReversable = false;

    //Page Errors
    private List<ErrorSpec> pageErrorCodes = new ArrayList<ErrorSpec>();

    //Special Technical Considerations
    private List<String> specTechConsids = new ArrayList<String>();
    private boolean addlTechConsidsExist = false;

	private PresentationSpec pSpec;

	// Event type information
	private boolean m_inquiryEventType = false;
	private boolean m_updateEventType = false;
	private boolean m_addEventType = true;
	private boolean m_deleteEventType = false;

    private boolean m_quickView = false;
    
    // should business objects be generated?
    private boolean m_generateBO = false;
    private boolean m_generateService = true;
    
    // should application state be saved automatically?
    private boolean m_saveState = true;
    
	// Presentation tier package directory
	private String m_ptPackage = null;

	private String useCaseFileName="";
    
	// Custom event condition handler
    private String eventConditionHandler = null;
    
    // The use case field named here is used to drive 
    // the default company code persistance logic.
    private String defaultCompanyField = null;
    
	/** Possible values for functionalTestSearchContract. **/
    public static final String EXCLUDE_FROM_TEST = "NOTEST";
	public static final String SEARCH_CONTRACT_MRD = "MRD";
	public static final String SEARCH_CONTRACT_PDF = "PDF";
	public static final String SEARCH_CONTRACT_PRODUCT = "PRODUCT";
    public static final String SEARCH_SPECIFIC_CONTRACT = "SPECIFIC";

    // Functional Tests
	private String functionalTestSearchContract = SEARCH_CONTRACT_PRODUCT;
	private String functionalTestSpecificContract = null;
	private String functionalTestPreStep = null;
	private boolean functionalTestInvokePage = true;
	private String functionalTestPostStep = null;

	/**
	 *  Constructor for the UseCaseSpec object
	 */
	public UseCaseSpec()
	{
	}

	public String getRootElement() { return "usecase"; }

	public String getProjectPrefix()
	{
		return projectPrefix;
	}

	public void setProjectPrefix(String prefix)
	{
		projectPrefix = prefix;
	}

	/**
	 *  Set the usecase id.
	 *  This is used for classname generation.
	 */
	public void setId(String id)
	{
		this.id = id;
	}

	/**
	 *  Set the usecase description.
	 *  This is used for AVM Page description.
	 */
	public void setDescription(String description)
	{
		this.description = description;
	}

	/**
	 *  Sets the EventId used by the JBO Generator
	 *
	 * @param  eventId  The new EventId value
	 */
	public void setEventId(String eventId)
	{
		this.eventId = eventId;
	}

	/**
	 *  Sets the trxCode used by the DCRCMapGenerator
	 *
	 * @param  trxCode  The new trxCode value
	 */
	public void setTrxCode(String trxCode)
	{
		this.trxCode = trxCode;
	}

	/**
	 *  Sets the ActClient attribute.
	 *
	 * @param  actClient  The new ActClient value
	 */
	public void setActClient(int actClient)
	{
		this.actClient = actClient;
	}

	/**
	 *  Sets the MenuItem attribute.
	 *
	 * @param  menuItem  The new MenuItem value
	 */
	public void setMenuItem(String menuItem)
	{
		this.menuItem = menuItem;
	}

	/**
	 *  Sets the TopLevelMenuItem attribute.
	 *
	 * @param  topLevelMenuItem  The new TopLevelMenuItem value
	 */
	public void setTopLevelMenuItem(String topLevelMenuItem)
	{
		this.topLevelMenuItem = topLevelMenuItem;
	}

	/**
	 *  Sets the ObjectId used by JBOGenerator.
	 *
	 * @param  objectId  The new ObjectId value
	 */
	public void setObjectId(String objectId)
	{
		this.objectId = objectId;
	}

	/**
	 *  Sets the BaseClass.
	 *
	 * @param  baseClass  The new BaseClass value
	 */
	public void setBaseClass(String baseClass)
	{
		this.baseClass = baseClass;
	}

	/**
	 **/
	public void setCustomInitCode(String code)
	{
		if (hasValue(code))
			this.customInitCode = code;
	}

	public void setCustomDisqEvents(boolean val)
	{
		customDisqEvents = val;
	}

	public boolean isCustomDisqEvents()
	{
		return customDisqEvents;
	}

	public void addBusinessObject(BusinessObjectSpec spec)
	{
		businessObjects.add(spec);
	}

    public List<BusinessObjectSpec> getBusinessObjects()
    {
        return businessObjects;
    }
    
	public BusinessObjectSpec getBusinessObject(String boName)
	{
		for (int i = 0; i < businessObjects.size(); i++) {
			BusinessObjectSpec boSpec = businessObjects.get(i);
            if (boSpec.getName().equals(boName))
                return boSpec;
		}
		return null;
	}

    public List<String> getBusinessObjectPackages()
    {
        List<String> result = new ArrayList<String>();
        for (int i = 0; i < businessObjects.size(); i++) {
            BusinessObjectSpec boSpec = businessObjects.get(i);
            if (boSpec.getPkg() != null)
                result.add(boSpec.getPkg());
        }
        return result;
    }
    
	public void addCustomImport(String packageName)
	{
		customImports.add(packageName);
	}

	public List<String> getCustomImports()
	{
		return customImports;
	}

    /**
     *  Sets Disqualifying Event Processing Applicable property.
     *
     * @param disqEventProcApplicable (boolean) - New boolean value of the
     *                                 disqEventProcApplicable property
     */
    public void setDisqEventProcApplicable(boolean disqEventProcApplicable) {
        this.disqEventProcApplicable = disqEventProcApplicable;
    }

	/**
	   Is Back Date Reason Processing applicable.
	**/
	public void setBackDateReasonApplicable(boolean val) {
		backDateReasonApplicable = val;
	}

    /**
     *  Sets Author property.
     *
     * @param author (String) - New string value of the authorproperty
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     *  Sets Data Collect Applicable property.
     *
     * @param dcApplicable (boolean) - New boolean value of the dcApplicable property
     */
    public void setDCApplicable(boolean dcApplicable) {
        this.dcApplicable = dcApplicable;
    }

    /**
     *  Sets Data Collect Updatable property.
     *
     * @param dcUpdatable (boolean) - New boolean value of the dcUpdatable property
     */
    public void setDCUpdatable(boolean dcUpdateable) {
        this.dcUpdateable = dcUpdateable;
    }

    /**
     *  Sets Data Collect Reversal Updateable property.
     *
     * @param dcReversalUpdateable (boolean) - New boolean value of the dcReversalUpdateable property
     */
    public void setDCReversalUpdateable(boolean dcReversalUpdateable) {
        this.dcReversalUpdateable = dcReversalUpdateable;
    }

    /**
     *  Sets Revolving Error Applicable property.
     *
     * @param reApplicable (boolean) - New boolean value of the reApplicable property
     */
    public void setREApplicable(boolean reApplicable) {
        this.reApplicable = reApplicable;
    }

    /**
     *  Sets Revolving Error Updatable property.
     *
     * @param reUpdatable (boolean) - New boolean value of the reUpdatable property
     */
    public void setREUpdatable(boolean reUpdateable) {
        this.reUpdateable = reUpdateable;
    }

    /**
     *  Sets Revolving Error Reversal Updateable property.
     *
     * @param reReversalUpdateable (boolean) - New boolean value of the
     *                             reReversalUpdateable property
     */
    public void setREReversalUpdateable(boolean reReversalUpdateable) {
        this.reReversalUpdateable = reReversalUpdateable;
    }

    /**
     *  Sets Trx History Description property.
     *
     * @param  thDescription (String) - New String value of the thDescription property
     */
    public void setTHDescription(String thDescription) {
        this.thDescription = thDescription;
    }

    /**
     *  Sets Trx History Applicable property.
     *
     * @param  thApplicable (boolean) - New boolean value of the thApplicable property
     */
    public void setTHApplicable(boolean thApplicable) {
        this.thApplicable = thApplicable;
    }

    /**
     *  Sets Trx History Reversable property.
     *
     * @param  thReversable (boolean) - New boolean value of the thReversable property
     */
    public void setTHReversable(boolean thReversable) {
        this.thReversable = thReversable;
    }

	/**
	 *  Sets the pageErrorCodes property
	 *
	 * @param pageErrorCodes (List) - new List value of the pageErrorCodes property
	 */
	public void setPageErrorCodes(List<ErrorSpec> pageErrorCodes) {
		this.pageErrorCodes = pageErrorCodes;
	}

	/**
	 *  Sets the specTechConsids property
	 *
	 * @param specTechConsids (List) - new List value of the specTechConsids property
	 */
	public void setSpecTechConsids(List<String> specTechConsids) {
		this.specTechConsids = specTechConsids;
	}

	/**
	 *  Sets the addlTechConsidsExists property
	 *
	 * @param addlTechConsidsExists (boolean) - new List value of the addlTechConsidsExists property
	 */
	public void setAddlTechConsidsExists(boolean addlTechConsidsExist) {
		this.addlTechConsidsExist = addlTechConsidsExist;
	}

	public void setPresentationSpec(PresentationSpec spec)
	{
		pSpec = spec;
		pSpec.setParent(this);
	}

//
//// Getters //////////////////////////////////////////////////////////////////
//

	/**
	   Is this a standard style usecase?
	   The standard style has a button bar containing
	   submit, cancel, etc.
	**/
	public boolean isStandardStyle()
	{
		if (getPresentationSpec() == null)
			return false;
		else
            return getPresentationSpec().getStyle() == PresentationSpec.STYLE_DEFAULT;
	}
	
	/**
	 * Is this a wizard usecase?
	 * Assume for now that this is a global thing
	 * (in theory, wizard could apply to just a subset of pages).
	 */
	public boolean isWizardStyle()
	{
		if (getPresentationSpec() ==null)
			return false;
		else
			return getPresentationSpec().getStyle() == PresentationSpec.STYLE_WIZARD1;
	}

	/**
	 * @return A flag indicating whether at least one page in this use case 
	 *         allows multiple instances.
	 */
	public boolean isUsingMutiplePageInstances()
	{
		List<PageSpec> pages = getPresentationSpec().getPages();
		for (PageSpec page : pages)
			if (page.areMultipleInstancesAllowed)
				return true;
		
		return false;
	}
	
	/**
	 * Is this a popup usecase?
	 * (in theory there will be always one pop up page )
	 */
	public boolean isPopupStyle()
	{
		if (getPresentationSpec() ==null)
			return false;
		else
			return getPresentationSpec().getStyle() == PresentationSpec.STYLE_POPUP;
	}

	/**
	 *  Gets the usecase identifier.
	 *  This is used to generate class names.
	 *
	 * @return the id
	 */
	public String getId()
	{
		// rts: Let gen proceed even if ID not set (so BAs can work w/o developer changes).
		// This name is ignored by servlet using -htmlonly mode
		// Alternate: build an identifier from the usecase name.
		if (id==null || id.equals(""))
			return "id_not_set";
		else
			return getProductPrefix() + id;
	}

	/**
	 *  Gets the usecase description.
	 *  This is used to support passing Page description in AVM Page Field Generation.
	 *
	 * @return the id
	 */
	public String getDescription()
	{
		return description;
	}

	public PresentationSpec getPresentationSpec()
	{
		return pSpec;
	}

	/**
	 **/
	public PresentationGroupSpec getPGroupByName(String groupName)
	{
		Iterator<PageSpec> pages = getPresentationSpec().getPages().iterator();
		while (pages.hasNext()) {
			PageSpec pspec = pages.next();
			Vector groups = pspec.getPgroups();
			for(Iterator itt = groups.iterator(); itt.hasNext();) {
				PresentationGroupSpec nextObj =
					(PresentationGroupSpec)itt.next();

				PresentationGroupSpec foundGroup =
					getPGroupByName(nextObj, groupName);
				if (foundGroup != null)
					return foundGroup;
			}
		}
		return null;
	}

	/**
	 *  Gets the EventId needed by JBOGenerator.
	 *
	 * @return    The EventId value
	 */
	public String getEventId()
	{
		return eventId;
	}

	/**
	 *  Get the desired page width in %.
	 *
	 * @return    the page width, as an integer percent
	 */
	 /*
	public int getPageWidthPercent()
	{
		return pageWidthPercent;
	}
	*/

	/**
	 *  Gets the ActClient attribute of the UseCaseSpec object
	 *
	 * @return    The ActClient value
	 */
	public int getActClient()
	{
		return actClient;
	}

	/**
	 *  Gets the prefix pertaining to a particular product
	 *	code.
	 *
	 * @return  prefix  The prefix
	 */
	public String getProductPrefix()
	{
		if (productCode.equals("A3-A4")
		 || productCode.equals("A3-A4-AG")
		 || productCode.equals("A-A5"))
			return "Ann";
		else if (productCode.indexOf('-') > -1)
			return "";
		else if (productCode.startsWith("A"))
			return "Ann";
		else if (productCode.startsWith("U"))
			return "Ul";
		else if (productCode.startsWith("T"))
			return "Trd";
		else
			return "";
	}
    
	/**
	 *  Gets the trxCode attribute of the UseCaseSpec object.  
	 *  Comma separate list of trxs.
	 *
	 * @return  trxCode  The productCode value
	 */
	public String getTrxCode()
	{
		if ( (trxCode != null)             && 
			 (trxCode.trim().length() > 0) && 
			 !trxCode.equalsIgnoreCase("N/A") )
			return trxCode;
		else
			return null;
	}

	/**
	   Get the trx code property as a list.
	**/
	public List<String> getTrxCodeList()
	{
		List<String> trxCodeList = new ArrayList<String>();
		String trxCodes = getTrxCode();
		if (trxCodes != null) {
			trxCodes = trxCodes.trim();
			StringTokenizer tok = new StringTokenizer(trxCodes, ",");
			while(tok.hasMoreTokens()) {
				String nextTrxCode = tok.nextToken();
				trxCodeList.add(nextTrxCode.trim());
			}
		}
		return trxCodeList;
	}

	/**
	 *  Gets the MenuItem attribute of the UseCaseSpec object
	 *
	 * @return    The MenuItem value
	 */
	public String getMenuItem()
	{
		return menuItem;
	}

	/**
	 *  Gets the TopLevelMenuItem attribute of the UseCaseSpec object
	 *
	 * @return    The TopLevelMenuItem value
	 */
	public String getTopLevelMenuItem()
	{
		return topLevelMenuItem;
	}

	/**
	 *  Gets the ObjectId attribute of the UseCaseSpec object
	 *
	 * @return    The ObjectId value
	 */
	public String getObjectId()
	{
		return objectId;
	}

	/**
	 *  Gets the BaseClass attribute of the UseCaseSpec object
	 *
	 * @return    The BaseClass value
	 */
	public String getBaseClass()
	{
		return baseClass;
	}

	/**
	   Sets the package for the JSP java code.
	   Use only the sub-packages, a base package
	   name will be provided.
	**/
	public void setPtPackage(String pkg)
	{
		if ((pkg == null) || (pkg.equals("")))
			return;

		m_ptPackage = pkg;
	}

	/**
	   get the package for the JSP java code.
	   Use only the sub-packages,
	**/
	public String getPtSubPackage()
	{
		if (m_ptPackage == null)
			return "gentest";
		else
			return m_ptPackage;
	}


	/**
	   Gets the ax package name, returns a default
	   if one hasn't been set.  This is fully qualified.
	**/
	public String getPtPackage()
	{
		String pkgBase = m_props.getPtPackageBase();
		if (m_ptPackage == null)
			return pkgBase + "." + "gentest";

		return pkgBase + "." + m_ptPackage;
	}

	/**
	 **/
	public String getCustomInitCode()
	{
		return customInitCode;
	}

    /**
     *  Gets Disqualifying Event Processing Applicable property.
     *
     * @return (boolean) - boolean value of the disqEventProcApplicable property
     */
    public boolean getDisqEventProcApplicable() {
        return disqEventProcApplicable;
    }

	/**
	   Is Back Date Reason Processing applicable.
	**/
	public boolean getBackDateReasonApplicable() {
		return backDateReasonApplicable;
	}

    /**
     *  Gets Author property.
     *
     * @return (String) - string value of the author property
     */
    public String getAuthor()
	{
		if (author == null)
			return "unknown";
        return author;
    }

    /**
     *  Gets Data Collect Applicable property.
     *
     * @return (boolean) - boolean value of the dcApplicable property
     */
    public boolean getDCApplicable() {
        return dcApplicable;
    }

    /**
     *  Gets Data Collect Updatable property.
     *
     * @return (boolean) - boolean value of the dcUpdatable property
     */
    public boolean getDCUpdatable() {
        return dcUpdateable;
    }

    /**
     *  Gets Data Collect Reversal Updateable property.
     *
     * @return (boolean) - boolean value of the dcReversalUpdateable property
     */
    public boolean getDCReversalUpdateable() {
        return dcReversalUpdateable;
    }

    /**
     *  Gets Revolving Error Applicable property.
     *
     * @return (boolean) - boolean value of the reApplicable property
     */
    public boolean getREApplicable() {
        return reApplicable;
    }

    /**
     *  Gets Revolving Error Updatable property.
     *
     * @return (boolean) - boolean value of the reUpdatable property
     */
    public boolean getREUpdatable() {
        return reUpdateable;
    }

    /**
     *  Gets Revolving Error Reversal Updateable property.
     *
     * @return (boolean) - boolean value of the reReversalUpdateable property
     */
    public boolean getREReversalUpdateable() {
        return reReversalUpdateable;
    }

    /**
     *  Gets Trx History Description property.
     *
     * @return (String) - String value of the thDescription property
     */
    public String getTHDescription() {
        return thDescription;
    }

    /**
     *  Gets Trx History Applicable property.
     *
     * @return (boolean) - boolean value of the thApplicable property
     */
    public boolean getTHApplicable() {
        return thApplicable;
    }

    /**
     *  Gets Trx History Reversable property.
     *
     * @return (boolean) - boolean value of the thReversable property
     */
    public boolean getTHReversable() {
        return thReversable;
    }

	/**
	 *  Gets the pageErrorCodes property
	 *
	 * @return (List) - List value of the pageErrorCodes property
	 */
	public List<ErrorSpec> getPageErrorCodes() {
		return pageErrorCodes;
	}

	/**
	 *  Gets the specTechConsids property
	 *
	 * @return (List) - List value of the specTechConsids property
	 */
	public List<String> getSpecTechConsids() {
		return specTechConsids;
	}

	/**
	 *  Gets the addlTechConsidsExist property
	 *
	 * @return (boolean) - List value of the addlTechConsidsExist property
	 */
	public boolean getAddlTechConsidsExist() {
		return addlTechConsidsExist;
	}

	/**
	   Gets all of the groups in the top-level presentation groups
	   for each page in the presentation.
	**/
	public List getPresentationGroups()
	{
		List results = new ArrayList();
		Iterator<PageSpec> pages = getPresentationSpec().getPages().iterator();
		while (pages.hasNext()) {
			PageSpec pspec = pages.next();
			Vector groups = pspec.getPgroups();
			results.addAll(groups);
		}

		return results;
	}

    public List<PresentationGroupSpec> getAllPresentationGroups()
    {
        List<PresentationGroupSpec> results = new ArrayList<PresentationGroupSpec>();
        Iterator<PageSpec> pages = getPresentationSpec().getPages().iterator();
        while (pages.hasNext()) {
            PageSpec pspec = pages.next();
            List<PresentationGroupSpec> groups = pspec.getAllPgroups();
            results.addAll(groups);
        }

        return results;
    }

	/**
	 *  Sets the InquiryEventType
	 *
	 * @param  inquiryEventType  The new InquiryEventType value
	 */
	public void setInquiryEventType(boolean inquiryEventType)
	{
		m_inquiryEventType = inquiryEventType;				
	}

	/**
	   Checks whether or not this use case is an inquiry event.
	**/
	public boolean isInquiryEvent()
	{
		return m_inquiryEventType;
	}

	/**
	 *  Sets the UpdateEventType
	 *
	 * @param  updateEventType  The new UpdateEventType value
	 */
	public void setUpdateEventType(boolean updateEventType)
	{
		m_updateEventType = updateEventType;				
	}

	/**
	   Checks whether or not this use case is an update event.
	**/
	public boolean isUpdateEvent()
	{
		return m_updateEventType;
	}

	/**
	 *  Sets the AddEventType
	 *
	 * @param  addEventType  The new AddEventType value
	 */
	public void setAddEventType(boolean addEventType)
	{
		m_addEventType = addEventType;				
	}

	/**
	   Checks whether or not this use case is an update event.
	**/
	public boolean isAddEvent()
	{
		return m_addEventType;
	}

	/**
	 *  Sets the DeleteUpdateEventType
	 *
	 * @param  deleteEventType  The new DeleteEventType value
	 */
	public void setDeleteEventType(boolean deleteEventType)
	{
		m_deleteEventType = deleteEventType;				
	}

	/**
	   Checks whether or not this use case is an delete event.
	**/
	public boolean isDeleteEvent()
	{
		return m_deleteEventType;
	}

	public void addJspInclude(String file)
	{
		jspIncludes.add(file);
	}

	public List<String> getJspIncludes()
	{
		return jspIncludes;
	}

	public void addJavascriptInclude(String file)
	{
		javascriptIncludes.add(file);
	}

	public List<String> getJavascriptIncludes()
	{
		return javascriptIncludes;
	}

	/**
	 *  Prints out all attributes to console
	 */
	public void dumpAttributes(int debugLevel)
	{
		// print out UseCaseSpec attributes
		System.out.println("\n");
		System.out.println("==============================================");
		System.out.println("UseCaseSpec Attributes");
		System.out.println("==============================================");
		System.out.println("  PT Pkg= " + getPtPackage());
		System.out.println("  Biz Pkg= " + getBizPackage());
		System.out.println("  Name= " + getName());
		System.out.println("  Id= " + getId());
		System.out.println("  Description= " + getDescription());
		System.out.println("  ActClient= " + actClient);
		System.out.println("  MenuItem= " + menuItem);
		System.out.println("  TopLevelMenuItem= " + topLevelMenuItem);
		System.out.println("  ObjectId= " + objectId);
		System.out.println("  BaseClass= " + baseClass);

		super.dumpAttributes(debugLevel);

		if ( pSpec != null)
			pSpec.dumpAttributes(debugLevel);
	}

	/**
	 *  The web directory is the web directory the page is written to (JSP, JSF, etc).
	 * @return The web directory.
	 */
	public String getWebDir()
	{
		// First component of packagename after webapp
		String pkg = getPtPackage();
		int ix = pkg.indexOf("." + projectPrefix + ".") + 2 + projectPrefix.length();
		if (ix > 0)
			return pkg.substring(ix).replace('.', '/');
		else
			return "";
	}

    /**
	 *  Adds an error code to the page error codelist.
	 *
	 * @param  errorSpec (ErrorSpec) -  The error spec to be added to the pageErrorCodes
	 */
	public void addPageErrorCode(ErrorSpec errorSpec) {
		pageErrorCodes.add(errorSpec);
	}

    /**
	 *  Adds a special technical consideration to the spec considerations list.
	 *
	 * @param  specTechConsid (String) -  The special consideration to be added to the specTechConsids
	 */
	public void addSpecTechConsid(String specTechConsid) {
		specTechConsids.add(specTechConsid);
	}
	/**
	 * @return
	 */
	public String getUseCaseFileName() {
		return useCaseFileName;
	}

	/**
	 * @param string
	 */
	public void setUseCaseFileName(String string) {
		useCaseFileName = string;
	}

    public boolean generateBO()
    {
        return m_generateBO;
    }

    public void setGenerateBO(boolean m_generatebo)
    {
        m_generateBO = m_generatebo;
    }

    public boolean saveState()
    {
        return m_saveState;
    }

    public void setSaveState(boolean state)
    {
        m_saveState = state;
    }

    public boolean isQuickView()
    {
        return m_quickView;
    }

    public void setQuickView(boolean view)
    {
        m_quickView = view;
    }

    public boolean generateService()
    {
        return m_generateService;
    }

    public void setGenerateService(boolean service)
    {
        m_generateService = service;
    }

    /**
     * @return the generateNavigation
     */
    public boolean isGenerateNavigationItem() {
        return generateNavigationItem;
    }

    /**
     * @param generateNavigation the generateNavigation to set
     */
    public void setGenerateNavigationItem(boolean generateNavigation) {
        this.generateNavigationItem = generateNavigation;
    }

    /**
     * @return the generateAvmPageInfo
     */
    public boolean isGenerateAvmPageInfo() {
        return generateAvmPageInfo;
    }

    /**
     * @param generateAvmPageInfo the generateAvmPageInfo to set
     */
    public void setGenerateAvmPageInfo(boolean generateAvmPageInfo) {
        this.generateAvmPageInfo = generateAvmPageInfo;
    }
	
    public String getEventConditionHandler()
    {
        return eventConditionHandler;
    }

    public void setEventConditionHandler(String eventConditionHandler)
    {
        this.eventConditionHandler = eventConditionHandler;
    }
    
    /**
     * This method will scan all presentation groups in the use case, and identify 
     * that, which contains at least one field mapped at top level to the object,
     * whose name is provided as objectName.  It will then return the isTableAddFund
     * attribute of the identified presentation group.
     * If no presentation group is found, the value of false is returned.
     * 
     * @param objectName
     * 			This is the first part of the name of a field.  For example, 
     * 			if objectName is "AllocationFund", and a field named AllocationFund.number
     * 			is found in presentation group AnnEaFundInfo, which has a table layout, 
     *          then value of isTableAddFund would be obtained from AnnEaFundInfo.
     * @return boolean
     */
    public boolean isTableAddFundTrueForName(String objectName)
    {
    	List<PresentationGroupSpec> pGroups = getAllPresentationGroups();
    	for (Iterator<PresentationGroupSpec> i = pGroups.iterator(); i.hasNext();) {
    		Object pGroup = i.next();
    		if (pGroup instanceof TableGroupSpec) {
    			TableGroupSpec pGroupSpec = (TableGroupSpec) pGroup;
    			for (Iterator iChild = pGroupSpec.getChildren().iterator(); iChild.hasNext();) {
    				Object child = iChild.next();
    				if (child instanceof AbstractCodeSpec) {
    					AbstractCodeSpec childSpec = (AbstractCodeSpec) child;
    					String childName = childSpec.getName();
    					if (childName != null && childName.startsWith(objectName + '.'))
    						return pGroupSpec.isTableAddFund();
    				}
    			}
    		}
    	}
    	
    	return false;
    }

	public String getFunctionalTestSearchContract()
	{
		return functionalTestSearchContract;
	}

	public void setFunctionalTestSearchContract(String val)
	{
		functionalTestSearchContract = val;
	}

	public String getFunctionalTestSpecificContract()
	{
		return functionalTestSpecificContract;
	}

	public void setFunctionalTestSpecificContract(String val)
	{
		functionalTestSpecificContract = val;
	}

	public String getFunctionalTestPreStep()
	{
		return functionalTestPreStep;
	}

	public boolean hasFunctionalTestPreStep()
	{
		return ((functionalTestPreStep != null) && (functionalTestPreStep.length() > 0));
	}

	public void setFunctionalTestPreStep(String val)
	{
		functionalTestPreStep = val;
	}

	public boolean hasFunctionalTestInvokePage()
	{
		return functionalTestInvokePage;
	}

	public void setFunctionalTestInvokePage(boolean val)
	{
		functionalTestInvokePage = val;
	}
	
	public String getFunctionalTestPostStep()
	{
		return functionalTestPostStep;
	}

	public boolean hasFunctionalTestPostStep()
	{
		return ((functionalTestPostStep != null) && (functionalTestPostStep.length() > 0));
	}

	public void setFunctionalTestPostStep(String val)
	{
		functionalTestPostStep = val;
	}

	/**
	 * @return Value of defaultCompanyField
	 */
	public String getDefaultCompanyField()
	{
		return defaultCompanyField;
	}

	/**
	 * @param defaultCompanyField 
	 *        The defaultCompanyField to set.
	 */
	public void setDefaultCompanyField(String defaultCompanyField)
	{
		this.defaultCompanyField = defaultCompanyField;
	}
	
	/**
	 * @return A flag indicating whether or not default company field
	 *         has been identified for this use case.
	 */
	public boolean hasDefaultCompanyField()
	{
		return defaultCompanyField != null && defaultCompanyField.trim().length() > 0;
	}
	
	public List<TextFieldSpec> getFieldsWithSuggestionBoxes()
	{
		@SuppressWarnings("unchecked")
		List<FieldSpec> allFields = getAllFields();
		
		List<TextFieldSpec> fieldsWithSuggestionBoxes = new ArrayList<TextFieldSpec>();
		for (FieldSpec field : allFields)
		{
			if (field instanceof TextFieldSpec)
			{
				TextFieldSpec textField = (TextFieldSpec) field;
				if (textField.getSuggestionBox() != null)
					fieldsWithSuggestionBoxes.add(textField);
			}
		}
		
		return fieldsWithSuggestionBoxes;
	}
	
	/**
	 * @return A flag indicating whether the use case has at least one field, 
	 *         whose type is FieldSpec.DATATYPE_FILE.
	 */
	@SuppressWarnings("unchecked")
	public boolean hasFileUploadFields()
	{
		List<AbstractGroupSpec> groups = getDataSpec().getGroups();
		for (AbstractGroupSpec group : groups)
		{
			List<LayoutFieldSpec> fields = null;

            if (group instanceof GroupSpec)
                fields = ((GroupSpec) group).getFields();
            else
                fields = ((ComponentGroupSpec) group).getAllFields();

            for (LayoutFieldSpec field : fields)
            {
            	if (field instanceof FieldSpec)
            		if (((FieldSpec) field).getDataType() == FieldSpec.DATATYPE_FILE)
            			return true;
            }
		}
		
		return false;
	}
}
