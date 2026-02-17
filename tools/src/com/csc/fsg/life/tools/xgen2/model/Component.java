package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.common.*;


/**
 **/
public class Component
	extends AbstractCodeSpec
{
	protected XGenProperties m_props;
	protected DataSpec dSpec;
	protected PresentationGroupSpec pgroup;

	protected String productCode = "";
	
	// Members to deal with merged components.
	private   boolean  mergeMe = false; 
	private   Map<String, Component>      mergedComponents = new HashMap<String, Component>();
	private   Map<String, List>      flattenedGroups = new HashMap<String, List>();
	
	protected String customCodeClass = null;
	protected String componentInterface = null;
	protected String applyCustomCodeTo = null;
	private String  m_existingJbo = null;
	protected String jboType = "JBO";
	
	public void setProps(XGenProperties props)
	{
		m_props = props;
	}

	public XGenProperties getProps()
	{
		return m_props;
	}
	
	/**
	 *  Gets the productCode attribute of the UseCaseSpec object
	 *
	 * @return  productCode  The productCode value
	 */
	public String getProductCode()
	{
		return productCode;
	}
	
	/**
	 *  Sets the productCode used by the DCRCMapGenerator
	 *
	 * @param  productCode  The new productCode value
	 */
	public void setProductCode(String productCode)
	{
		this.productCode = productCode;
	}
	
	/**
	 *  Gets the pkg identifier pertaining to a particular 
	 *	product code.
	 *
	 * @return  pkg  The pkg identifier
	 */
	public String getProductPkg()
	{
		if (productCode.equals("A3-A4")
		 || productCode.equals("A3-A4-AG")
		 || productCode.equals("A-A5"))
			return "annuity";
		else if (productCode.indexOf('-') > -1)
			return "arch";
		else if (productCode.startsWith("A"))
			return "annuity";
		else if (productCode.startsWith("U"))
			return "ul";
		else if (productCode.startsWith("T"))
			return "traditional";
		else
			return "arch";
	}
	
	/**
	   Gets the presentation group on this component.
	**/
	public PresentationGroupSpec getPgroup()
	{
		return pgroup;
	}

	/**
	 *  Sets the Jbo Type used by <code>JBOGenerator</code>.
	 *
	 * @param  jboType The new JboType value
	 */
	public void setJboType(String jboType)
	{
		if (hasValue(jboType))
			this.jboType = jboType;
	}

	/**
	 *  Gets the JboType attribute of the UseCaseSpec object
	 *
	 * @return    The JboType value
	 */
	public String getJboType()
	{
		return jboType;
	}
	
	/**
	   Gets the base package for all business tier business object classes.
	**/
	public String getBizPackageBase()
	{
		if (jboType.equals("fsconnect"))
			return "csc.fs.life.vantage.admin";
		else
			return m_props.getBizPackageBase();
	}
	
	/**
	   Gets the business object package name, returns a default
	   if one hasn't been set.
	**/
	public String getBizPackage()
	{
		String prodPkg = getProductPkg();
		if (prodPkg.length() == 0)
			return getBizPackageBase();
		else
			return getBizPackageBase() + "." + prodPkg + ".bo";
	}

	/**
	   Gets the base package for all business tier service classs.
	**/
	public String getBizServicePackageBase() {
		return m_props.getBizPackageBase();
	}
	
	/**
	   Gets the service package.
	**/
	public String getBizServicePackage()
	{		
		String prodPkg = getProductPkg();
		if (prodPkg.length() == 0)
			return getBizServicePackageBase();
		else
			return getBizServicePackageBase() + "." + prodPkg + ".service";
	}

	public String getCustomCodeClass()
	{
		return customCodeClass;
	}
	
	public void setCustomCodeClass(String code)
	{
		customCodeClass = code;
	}
	
	
	public String getApplyCustomCodeTo()
	{
		return applyCustomCodeTo;
	}
	
	public void setComponentInterFace(String interfaceclass)
	{
		componentInterface = interfaceclass;
	}
	
	
	public String getComponentInterFace()
	{
		return componentInterface;
	}
	
	public void setApplyCustomCodeTo(String code)
	{
		applyCustomCodeTo = code;
	}


	/**
	 *  Sets the Jbo Super Class used by <code>JBOGenerator</code>.
	 *
	 * @param  existingJbo  The new ExistingJbo value
	 */
	public void setExistingJbo(String existingJbo)
	{
		if ( hasValue(existingJbo))
			m_existingJbo = existingJbo;
	}

	/**
	 *  Gets the ExistingJbo attribute of the UseCaseSpec object
	 *
	 * @return    The ExistingJbo value
	 */
	public String getExistingJbo()
	{
		return m_existingJbo;
	}

	
	public void setPgroup(PresentationGroupSpec p)
	{
		pgroup = p;
		p.setParent(this);
	}

	public void setDataSpec(DataSpec spec)
	{
		dSpec = spec;
		dSpec.setParent(this);
	}

	public DataSpec getDataSpec()
	{
		return dSpec;
	}


	/**
	 **/
	public PresentationGroupSpec getPGroupByName(String groupName)
	{
		return getPGroupByName(getPgroup(), groupName);
	}

	/**
	 **/
	public PresentationGroupSpec
		getPGroupByName(PresentationGroupSpec pgroup,
						String groupName)
	{
		String name = pgroup.getName();
		if (name != null)
		{
			if (name.equals(groupName))
				return pgroup;
		}
		for(Iterator itt = pgroup.getChildren().iterator(); itt.hasNext();)
		{
			Object nextObj = itt.next();
			if (nextObj instanceof PresentationGroupSpec)
			{
				PresentationGroupSpec foundGroup =
					getPGroupByName((PresentationGroupSpec)nextObj, groupName);
				if (foundGroup != null)
					return foundGroup;
			}
		}

		return null;
	}


	/**
	 * Get the specified group from the data branch.
	 *
	 * @return  The group if found, otherwise null.
	 */
	public AbstractGroupSpec getGroup(String groupName)
	{
		return getGroup(groupName, getDataSpec().getGroups());
	}

	public AbstractGroupSpec getGroup(String groupName, List groups)
	{
		Iterator groupIter = groups.iterator();
		while (groupIter.hasNext()) {
			AbstractGroupSpec group = (AbstractGroupSpec) groupIter.next();
			if (group.getName().equals(groupName))
				return group;
		}

		// It wasn't in the group so see if it is in one of the
		// merged components
		Set entries = mergedComponents.entrySet();
		for(Iterator mergedItt = entries.iterator(); mergedItt.hasNext();)
		{
			Map.Entry nextEntry = (Map.Entry)mergedItt.next();
			Component nextComp = 
				(Component)nextEntry.getValue();

			AbstractGroupSpec group =
				getGroup(groupName, nextComp.getDataSpec().getGroups());
			if (group != null)
				return group;
		}
		
		return null;
	}

	/**
	   Get the specified named object from the data branch.  The
	   result may be either an FieldSpec, GroupSpec,
	   or ComponentGroupSpec.

	   @return  The object if found (an AbstractCodeSpec), a set of
	   flattend fields from a group that was flattend or otherwise null.
	**/
	public Object getNamedObject(String id)
	{
		NamedObjectFinder finder = new NamedObjectFinder(this, id);
		finder.visit();
		AbstractCodeSpec obj = finder.getFoundObject();
		if (obj == null)
			return finder.getFlattenedGroup();
		else
			return obj;
	}

	/**
	   Get the specified named object from the presentation branch.  The
	   result may be either a LayoutFieldSpec, or PresentationGroupSpec.

	   @return the object if found.
	**/
	public AbstractCodeSpec getPresentationNamedObject(String id)
		throws ParseException
	{
		PresentationNamedObjectFinder finder =
			new PresentationNamedObjectFinder(this, id);
		finder.visit();
		return finder.getFoundObject();
	}
	
	/**
	   Gets all hidden fields in the component.
	**/
	public List<FieldSpec> getHiddenFields()
	{
		HiddenFieldCollector finder = 
			new HiddenFieldCollector(this);
		finder.visit();
		return finder.getHiddenFields();
	}

	
	/**
	 *  Get all fields defined under the data branch.
	 *
	 * @return    	The Fields value
	 * @deprecated	Use getAllFields()
	 */
	public Vector getFields()
	{
		// Visit entire tree of fields, tabs, groups to get a complete field list
		Vector v = new Vector();
		//v.addAll(fields);
		Iterator groupIter = getDataSpec().getGroups().iterator();
		while (groupIter.hasNext()) {
			v.addAll(((GroupSpec) groupIter.next()).getFields());
		}
		return v;
	}

	public Vector getAllFields()
	{
		Vector fields = new Vector();

		Iterator groupIter = getDataSpec().getGroups().iterator();
		
		while (groupIter.hasNext()) {
			AbstractGroupSpec spec = (AbstractGroupSpec)groupIter.next();
			if (spec instanceof GroupSpec) {
				GroupSpec group = (GroupSpec)spec;
				
				fields.addAll(group.getFields());
			}
		}
		
		return fields;
	}
	
	/**
	 * Gets all fields defined under the data branch that are not part of a table group.
	 * These drive generation of getters/setters/attributes in ax, jbo, etc.
	 *
	 * @return    The Fields value
	 */
	public Vector getSimpleFields()
	{
		// Visit entire tree of fields, tabs, groups to get a complete field list
		Vector v = new Vector();
		Iterator groupIter = getDataSpec().getGroups().iterator();
		while (groupIter.hasNext()) {
			GroupSpec group = (GroupSpec) groupIter.next();
			if (! (group instanceof TableGroupSpec))
				v.addAll( group.getFields() );
		}
		return v;
	}


	//====================================================================================
	//====================================================================================
	//               METHODS DEALING WITH MERGED COMPONENTS
	//====================================================================================
	//====================================================================================

	/**
	   Should this component be merged - meaning don't create
	   a separate JBO for the fields in the component.
	**/
	public boolean isMerged() { return mergeMe; }
	public void    setMerged(boolean value) { mergeMe = value; }

	/**
	   Adds a new merged component to the map
	   of merged components in this compoennt.
	**/
	public void    addMergedComponent(String name, Component comp)
	{
		mergedComponents.put(name, comp);
	}

	/**
	   Gets the specified merged compoennt.
	**/
	public Component getMergedComponent(String name)
	{
		return mergedComponents.get(name);
	}

	/**
	   Gets all of the merged components.
	**/
	public Map<String, Component> getMergedComponents()
	{
		return mergedComponents;
	}

	/**
	   Gets all of the flatten groups; meaning groups in the merged
	   components.  They are returned as a map where the KEY is the
	   group name, and the VALUE is a collection of fields that were
	   in that group.
	**/
	public Map<String, List> getFlattenedGroups()
	{
		return flattenedGroups;
	}

	
	/**
	   Flattens this component.  Returns all of the fields found
	   recursively in this component with each name expanded to
	   include the name specified in the paramter plus their scoped
	   name.
	**/
	public List flatten(String    name,
					   boolean   scopeMergedFields,
					   GroupSpec groupFlattenedTo)
	{
		Iterator groupIter = getDataSpec().getGroups().iterator();
		return flatten(groupIter, name, scopeMergedFields, groupFlattenedTo);
	}

	public List flatten(Iterator  groups,
						String    name,
						boolean   scopeMergedFields,
						GroupSpec groupFlattenedTo)
	{
		List fields = new ArrayList();
		
		while (groups.hasNext())
		{
			AbstractGroupSpec group = (AbstractGroupSpec) groups.next();
			String groupName = group.getName();
			
			// If this is a component then flatten it and add the flattened
			// component fields to the set.
			if (group instanceof ComponentGroupSpec)
			{
				List subFields =
					flatten(group.getChildren().iterator(),
							name,
							scopeMergedFields,
							groupFlattenedTo);
				
				fields.addAll(subFields);
				//System.out.println("Flatten: Storing group: " + groupName +
				//				   " with " + subFields.size() + " fields.");
				flattenedGroups.put(groupName, subFields);
			}
			else
			{
				GroupSpec gs = (GroupSpec)group;
				gs.setGroupFlattenedTo(groupFlattenedTo);
				
				List kids = group.getChildren();
				for(Iterator kidItt = kids.iterator(); kidItt.hasNext();)
				{
					FieldSpec fs = (FieldSpec)kidItt.next();

					// Scope the name of the field.
					String newName = name + "_" + fs.getScopedId();
					if (scopeMergedFields == false)
						newName = fs.getScopedId();
					//System.out.println("Flatten: " + fs.getName() + " -> " + newName);
					fs.setName(newName);
					
					// Add it to the set.
					fields.add(fs);
				}
				
				//System.out.println("Flatten: Storing group: " + groupName +
				//				   " with " + kids.size() + " fields.");
				flattenedGroups.put(groupName, kids);
			}
		}

		return fields;
	}
	

	//====================================================================================
	//====================================================================================
	//               DEBUG METHODS
	//====================================================================================
	//====================================================================================
	
	
	/**
	 *  Prints out all attributes to console
	 */
	public void dumpAttributes(int debugLevel)
	{
		System.out.println("  ExistingJbo= " + getExistingJbo());
		
		if ( dSpec != null)
			dSpec.dumpAttributes(debugLevel);

		Set entries = mergedComponents.entrySet();
		dumpMerged(entries, "");
	}
	
	public void dumpMerged(Set entries, String indent)
	{
		for(Iterator mergedItt = entries.iterator(); mergedItt.hasNext();)
		{
			Map.Entry nextEntry = (Map.Entry)mergedItt.next();
			Component nextComp = 
				(Component)nextEntry.getValue();

			System.out.println(indent + "Merged component: " + nextEntry.getKey() + ", " +
							   nextComp.getName());

			dumpMerged(nextComp.mergedComponents.entrySet(), indent + "   ");
		}
	}

}
