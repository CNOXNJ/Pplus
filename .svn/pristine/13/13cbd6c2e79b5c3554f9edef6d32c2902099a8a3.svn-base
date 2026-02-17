package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.*;
import com.csc.fsg.life.tools.xgen2.common.*;


/**
 *  Abstract superclass of use case elements
 *
 */
public abstract class AbstractCodeSpec
{
	private AbstractCodeSpec parent;
	private String name;
	private String description;
	private Vector children = new Vector();

    // Mod Comment Objects
    private List<ModComment> modComments = new ArrayList<ModComment>(); 
    
	/**
	   Override for scoped id (usually used to
	   specify a variable name
	**/
	private String m_scopedIdOverride = null;

    // security related attributes 
    private String functionalArea;
    private String businessEvent;
    private String businessFunction;
    private String businessEventType;
    private String productCode;

	/**
	   Copy all data into the target.
	**/
	public void copyInto(AbstractCodeSpec target)
	{
		target.name = name;
		target.description = description;

		// Not currently copied !!!!  Just referenced
		target.parent = parent;
		target.children = children;
	}


	public void setParent(AbstractCodeSpec parent)
	{
		this.parent = parent;
	}

	/**
	 * Derived classes should dump their state and that of their children here.
	 * TODO: build a StringBuffer instead of going to sysout.
	 */
	abstract void dumpAttributes(int debugLevel);

	/**
	 *  Sets the Name attribute of the AbstractCodeSpec object
	 *
	 * @param  name  The new Name value
	 */
	public void setName(String name)
	{
		this.name = name;
	}


	/**
	 *  Sets the Description attribute of the AbstractCodeSpec object
	 *
	 * @param  description  The new Description value
	 */
	public void setDescription(String description)
	{
		this.description = description;
	}

	/**
	 *  Gets the Name attribute of the AbstractCodeSpec object
	 *
	 * @return    The Name value
	 */
	public String getSimpleId()
	{
		// Allow for project specific overrides
		AbstractCodeSpec root = getRoot();
		if (root instanceof UseCaseSpec)
		{
			UseCaseSpec uc = (UseCaseSpec)root;
			try
			{
				MasterCodeGenerator masterGen =
					ProjectFactory.
					getProjectMasterGenerator(((UseCaseSpec)root).getRootElement(),
											  uc.getProps());
				
				String id = masterGen.nameToId(getName(), this);
				if (id != null)
					return id;
			}
			catch(GenException gen)
			{
				// Fallback to default case.
				//System.out.println("Master Gen retrieve failed for root: " +
				//				   root.getClass().getName() + " " + root.getName() +
				//				   " defaulting to default naming.");
			}
		}

		// Base implementation.
		// id is computed from name
		return nameToId(getName());
	}

	/**
	 *  Gets the Name attribute of the AbstractCodeSpec object
	 *
	 * @return    The Name value
	 */
	public String getName()
	{
		return name;
	}

	/**
	 *  Gets the Literal Component of Name attribute of the AbstractCodeSpec object
	 *
	 * @return (String)  The literal component of Name value
	 */
	public String getNameLiteral()
	{
		if (name == null)
            return "";
        
        int idxLastStrtPara = name.lastIndexOf('(');
        if (idxLastStrtPara == -1)
            return name.trim();
        
        return name.substring(0, idxLastStrtPara).trim();
	}

	/**
	 *  Gets the Specification Number component Name attribute of the AbstractCodeSpec object
	 *
	 * @return (String)  The specification number component of Name value
	 */
	public String getNameSpecNumber()
	{
		if (name == null)
            return "";
        
		int idxLastStrtPara = name.lastIndexOf('(');
        if (idxLastStrtPara == -1)
            return "";
        
		int idxLastEndPara = name.lastIndexOf(')');
        if (idxLastEndPara == -1)
            idxLastEndPara = name.trim().length();
        
        return name.substring(idxLastStrtPara + 1, idxLastEndPara);
	}

	/**
	   Gets the scoped name for this node.
	   Scoped by prepending name of parent node, if any other than
	   a DataSpec (which is where we can stop)

	   @return The scoped name for this object.
	**/
	public String getScopedId()
	{
		AbstractCodeSpec parent = getParent();
		return getScopedId(parent);
	}

	/**
	   This is called when we need the id of a compnent as a
	   parent to create a scoped id for a child.  We need a differnet
	   method here b/c sometimes the id is differnt that the one we
	   get when we go directly at the object, but the default is to do
	   the same thing.
	**/
	public String getParentScopedId()
	{
		AbstractCodeSpec parent = getParent();
		return getScopedId(parent);
	}

	/**
	 **/
	public String getScopedIdOverride()
	{
		return m_scopedIdOverride;
	}

	/**
	   Set an override, usually used to set a variable.
	   Set to null to remove the override.
	**/
	public void setScopedIdOverride(String id)
	{
		m_scopedIdOverride = id;
	}

	/**
	 **/
	public String getScopedId(AbstractCodeSpec parent)
	{
		if (m_scopedIdOverride != null)
			return m_scopedIdOverride;

		// Stop at the data spec.
		if ((parent instanceof DataSpec) ||
			(parent instanceof PresentationSpec))
			return getSimpleId();
		else
		{
			if (parent == null)
				System.out.println(getClass().getName());

			String parentId = parent.getParentScopedId();
			if (parentId == null)
				parentId = "";
			else
				parentId += "_";

			return  parentId + getSimpleId();
		}
	}

	/**
	 *  Converts a field or module name to an "_" separated
	 *	identifier.
	 *
	 *  ex. someModuleName becomes SOME_MODULE_NAME or
	 *	some_module_name depending on the <code>upper</code>
	 *	boolean.
	 *
	 * @return    The identifier separated by "_"
	 */
	public static String createIdentifier(String name, boolean upper)
	{
		return createIdentifier(name, upper, '_');
	}

	public static String createIdentifier(String name, boolean upper, char separator)
	{
		// Start with the first character.
		StringBuffer sb = new StringBuffer();
		sb.append(name.substring(0, 1));

		// Loop over the rest putting separator characters in
		// where words are separated;  A word starts with
		// any number of upper case characters followed by
		// any number of lower case characters.
		boolean upperStr = true;
		for (int i = 1; i < name.length(); i++)
		{
			char c = name.charAt(i);
			if (Character.isUpperCase(c))
			{
				if (upperStr == false)
				{
					sb.append(separator);
					upperStr = true;
				}
			}
			else
			{
				upperStr = false;
			}
			sb.append(name.substring(i, i + 1));
		}

		if (upper)
			return sb.toString().toUpperCase();
		else
			return sb.toString().toLowerCase();
	}
	
	public static String nameToId(String s)
	{
		/*
			"foo bar"  --> "fooBar"
			"fooBar"   --> "fooBar"
			"foo_Bar"  --> "foo_Bar"
			1. Remove illegal chars
			2. char following illegal char is uppercase
			3. all other chars are lowercase
		*/

		if (s==null || s.trim().length() == 0)
			return "";

		StringBuffer sb = new StringBuffer();

		char c = s.charAt(0);

		if (Character.isJavaIdentifierStart(c))
			sb.append(Character.toLowerCase(c));
		else
			// Have to append something, else change logic to keep
			// looking for a valid start char (e.g. 2nd char may not be valid
			// for 1st char, either
			sb.append("_");

		boolean forceNextToUpper = false;
		for (int i=1; i<s.length(); i++) {
			c = s.charAt(i);
			if (Character.isJavaIdentifierPart(c)) {
				sb.append( forceNextToUpper ? Character.toUpperCase(c) : c);
				forceNextToUpper = false;
			}
			else
				forceNextToUpper = true;
		}

		return sb.toString();
	}


	/**
	 *  Gets the Description attribute of the AbstractCodeSpec object
	 *
	 * @return    The Description value
	 */
	public String getDescription()
	{
		return description;
	}

	public boolean hasDescription()
	{
		return (description != null) && (description.trim().length() > 0);
	}
	
	public void addChild(AbstractCodeSpec as)
	{
		addChild(as, true);
	}

	public void addChild(AbstractCodeSpec as, boolean reParent)
	{
		children.addElement(as);
		if (reParent)
			as.setParent(this);
	}
	
	public AbstractCodeSpec getParent()
	{
		return parent;
	}

	/**
	 * Return the root node of the tree.
	 */
	public AbstractCodeSpec getRoot()
	{
		AbstractCodeSpec spec = this;
		while (spec.getParent()!=null) {
			spec = spec.getParent();
		}
		return spec;
	}

	public Vector getChildren()
	{
		return children;
	}

	public void removeAllChildren()
	{
		children = new Vector();
	}

	protected static String capitalizeFirstChar(String s)
	{
		StringBuffer sb = new StringBuffer(s);
		if (sb.length() > 0) {
			sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)) );
		}
		return sb.toString();
	}

	protected boolean hasValue(String s)
	{
		return s!=null && s.length()>0;
	}
    
    /**
	   Return the String that represents the mod comments on this object.
	**/
	public String getModCommentsText(String commentType)
    {
        StringBuffer modCommentText = new StringBuffer();
        Iterator<ModComment> modCommentIter = modComments.iterator();
        ModComment modComment = new ModComment();
        if (modComments.size() > 0) {
            modCommentText.append("\n /** " + commentType + " (" + getName() + ") Comment");
            while (modCommentIter.hasNext()) {
                modComment = modCommentIter.next();
                modCommentText.append(modComment.getModComment());
            } 
            modCommentText.append("\t\n  **/");
        }
        return modCommentText.toString();
    }
    
    /**
	   Return the String that represents the mod comments on this object.
	**/
	public String getModCommentsText(LayoutFieldSpec lfs, String commentType)
    {
        StringBuffer modCommentText = new StringBuffer();
        Iterator<ModComment> modCommentIter = modComments.iterator();
        ModComment modComment = new ModComment();
        while (modCommentIter.hasNext()) {
            modComment = modCommentIter.next();
            modCommentText.append("\n /** " + commentType + " (" + lfs.getName() + ") Comment");
            modCommentText.append(modComment.getModComment());
            modCommentText.append("\t\n  **/");
        } 
        return modCommentText.toString();
    }
    
    /**
	   Return the String that represents the mod comments on this object.
	**/
	public String getTerminateModCommentsText(String commentType)
    {
        return " /** End of " + commentType + " (" + getName() + ") Comment(s) **/";
    }
    
    /**
	   Return the String that represents the mod comments on this object.
	**/
	public String getTerminateModCommentsText(LayoutFieldSpec lfs, String commentType)
    {
        return " /** End of " + commentType + " (" + lfs.getName() + ") Comment(s) **/";
    }
    
    /**
	   Return the list of mod comments on this object.
	**/
	public List<ModComment> getModComments()
    {
        return modComments;
    }

	/**
	   Returns true if there are mod comments on this object,
	   false otherwise.
	**/
	public boolean hasModComments()
    {
        if (modComments.size() > 0)
            return true;
        return false;
    }
	
	/**
	   Add a mod comment.
	**/
	public void addModComment(ModComment comment)
    {
        modComments.add(comment);
    }
    
    /**
     * @return the businessEvent
     */
    public String getBusinessEvent() {
        return businessEvent;
    }

    /**
     * @param businessEvent the businessEvent to set
     */
    public void setBusinessEvent(String businessEvent) {
        this.businessEvent = businessEvent;
    }

    /**
     * @return the businessFunction
     */
    public String getBusinessFunction() {
        return businessFunction;
    }

    /**
     * @param businessFunction the businessFunction to set
     */
    public void setBusinessFunction(String businessFunction) {
        this.businessFunction = businessFunction;
    }

    /**
     * @return the functionalArea
     */
    public String getFunctionalArea() {
        return functionalArea;
    }

    /**
     * @param functionalArea the functionalArea to set
     */
    public void setFunctionalArea(String functionalArea) {
        this.functionalArea = functionalArea;
    }

    /**
     * @return the businessEventType
     */
    public String getBusinessEventType() {
        return businessEventType;
    }

    /**
     * @param businessEventType the businessEventType to set
     */
    public void setBusinessEventType(String businessEventType) {
        this.businessEventType = businessEventType;
    }
    
    /**
     * Create functionalidentifer from fuctionalarea.businessevent.businessfunction
     */
    public String getFunctionalIdentifier()
    {
        String functionalIndentifier = getFunctionalArea();
        if (functionalIndentifier != null && functionalIndentifier.trim().length()>0)
        {
            if (getBusinessFunction() != null && getBusinessFunction().trim().length() > 0)
            {
                functionalIndentifier += "."+getBusinessFunction();
                if(getBusinessEvent() != null && getBusinessEvent().trim().length() > 0)
                    functionalIndentifier += "."+getBusinessEvent();
            }
            else
            {
                if(getBusinessEvent() != null && getBusinessEvent().trim().length() > 0)
                    functionalIndentifier += "."+getBusinessEvent();
            }
        }
        return functionalIndentifier;
    }
    
    public boolean hasFunctionalIdentifier()
    {
        String functionalId = getFunctionalIdentifier();
        return functionalId != null && functionalId.trim().length() > 0;
    }

    public String getProductCode()
    {
        return productCode;
    }


    public void setProductCode(String productCode)
    {
        this.productCode = productCode;
    }
    
    public boolean hasProductCode()
    {
        return productCode != null && productCode.trim().length() > 0;
    }
    
    /** Is this an element residing inside of a modal dialog? **/
    public boolean isInsideModalDialog()
    {
    	AbstractCodeSpec parent = getParent();

    	if (parent == null)
    		return false;
    	else
    		return parent.isInsideModalDialog();
    }
}