package com.csc.fsg.life.webapp.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.common.util.ReflectionUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rules.IRulesManager;

/* Modifications: ENH855 */

/**
 * This is a helper class that provides methods to get the allowable values from
 * AVM and build a list of SelectItems for use in a dropdown or radio
 * control.
 */
public class SelectHelper
{
    /** Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	protected static byte HIGH_VALUE = (byte) 0x9F;
	
	/**
	 * Returns up list of JSF select component using core/display/default values
	 * from allowable values. There are a few exceptional scenarios that are
	 * handled as described below.
	 * <p>
	 * EXCEPTIONAL SCENARIO 1: If blank is not a supported allowable value, and
	 * the current value in the object is blank, and there is a specified
	 * default value for this field in the allowable values list, then this
	 * method set's the object's property to the default value.
	 * </p>
	 * <p>
	 * EXCEPTIONAL SCENARIO 2: The current value is non-blank value, and that
	 * value is not a valid value in the list of allowable values. In this case
	 * the value is added to the list with a display value indicating that the
	 * value is invalid.
	 * </p>
	 * 
	 * @param context The user context.
	 * @param obj The object the attribute is on.
	 * @param attributeName The attribute to get allowable values for.
	 * @param currentValue The current value of the attribute in this object.
	 * @return The list of JSF SelectItems.
	 */
	public static List<SelectItem> setUpSelectItem(UserContext context, 
									   			   Object obj, 
									   			   String attributeName, 
									   			   Object currentValue)
	{
    	boolean forceAvmBase = false;
		MetaData metaData = MetaDataHelper.getMetaData(obj.getClass(), attributeName);
		if (metaData != null)
			forceAvmBase = metaData.forceAvmBase();
		
		Map<String, String> keys = AllowableValuesHelper.createKeys(context, forceAvmBase);
		
		// Turn the value into a string.
		String value = null;
		boolean valueIsZero = false;
		boolean valueIsList = false;
		
		if (currentValue != null) {
			if (currentValue instanceof String)
				value = (String)currentValue;
			// Current value is an instance of List for listbox controls.
			else if (currentValue instanceof List) 
				valueIsList = true;
			// Else, just do a toString().
			else
				value = currentValue.toString();
		}

		// Get the allowable values.
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Class<? extends Object> objClass = obj.getClass();
		Map coreAndDisplayDomain = 
			rulesManager.getCoreAndDisplayValues(objClass, attributeName, keys);

		// Get the default value if specified.
        String defaultValue = 
			rulesManager.getDefaultValue(objClass, attributeName, keys);
		boolean hasDefaultValue = false;
		boolean defaultValueBlank = false;
		if (defaultValue != null) {
			hasDefaultValue = true;
			if (defaultValue.trim().length() == 0)
				defaultValueBlank = true;
		}

		// Determine if the current value is non-blank.
		boolean currentValueBlank = false;
		if ((value == null) || (value.trim().length() == 0))
			currentValueBlank = true;

		// Check to see if the specified value is in the list of allowable values.
		boolean blankSupported = false;
		boolean currentValueValid = false;
		for (Iterator itt = coreAndDisplayDomain.keySet().iterator(); itt.hasNext();) {
			String nextKey = (String)itt.next();
			if (nextKey.trim().length() == 0)
				blankSupported = true;
			
			// If there is a current value, look for it in the core values.
			if (!currentValueBlank) { 
				// If the next AVM core value equals the value then we found the current value.
				if (nextKey.equals(value))
					currentValueValid = true;

				// If the current value is zero, then see if this value is zero
				// and if so we found the current value.
				if (valueIsZero && nextKey.equals("0"))
					currentValueValid = true;
			}
		}

		// If blank is not supported, and the current value is blank,
		// and there is a default value, then set the object's property
		// to the default value.
		if (currentValueBlank) {
			if ( !blankSupported    &&  // Blank is not a supported value
				 currentValueBlank  &&  // The current value in the object is blank
				 hasDefaultValue    &&  // There is a specified default
				 !defaultValueBlank &&  // The specified default is not blank
				 !valueIsList) {        // Value is a list; the control is a listbox 
				log.info("Setting value on object to default '" + defaultValue + 
						 "' as blank is not supported for attribute: " + 
						 objClass.getName() + "." + attributeName);

				// Use reflection to set the value.
				Method setterMethod = MetaDataHelper.getSetMethod(objClass, attributeName);
				if (setterMethod != null) {
					Object args[] = new Object[1];
					args[0] = defaultValue;
					try {
						setterMethod.invoke(obj, args);
					}
					catch(Exception e) {
						log.error("Unable to set object value to default for attribute: " + 
								  objClass.getName() + "." + attributeName);
					}
				}
				else
					log.error("Unable to find setter for attribute: " + 
							  objClass.getName() + "." + attributeName);
			}
		}

		// Else the current value is non-blank, so if the current value 
		// is non-valid we need to add it to the list as disabled.
		else if ( !currentValueValid ) {
			log.info("Current value '" + value + 
					 "' is not valid, adding current value to list as disabled for attribute: " +
					 objClass.getName() + "." + attributeName);
			
			List<SelectItem> items = setUpSelectItem(coreAndDisplayDomain, obj, attributeName);
			
			SelectItem badItem = new SelectItem(value, value + " - Invalid Value");
			badItem.setDisabled(true);
			items.add(0, badItem);

			return items;
		}

		return setUpSelectItem(coreAndDisplayDomain, obj, attributeName);
	}
	
	/**
	 * Returns up list of JSF select component using core and display value.  Only 
	 * use this version if you don't have an instance of the object.  If you do have an 
	 * instance then use the {@link #setUpSelectItem(UserContext, Object, String, Object)}
	 * method.
	 * @param context The user context.
	 * @param objClass The class the attribute is on.
	 * @param attributeName The attribute to get allowable values for.
	 * @return The list of JSF SelectItems.
	 */
	public static List<SelectItem> setUpSelectItem(UserContext context, Class<? extends Object> objClass, String attributeName)
	{
    	boolean forceAvmBase = false;
		MetaData metaData = MetaDataHelper.getMetaData(objClass, attributeName);
		if (metaData != null)
			forceAvmBase = metaData.forceAvmBase();

		Map<String, String> keys = AllowableValuesHelper.createKeys(context, forceAvmBase);
		
		// get the RulesManagerImpl from the Current Context
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Map coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues(objClass, attributeName,
																		keys);
        Set set = coreAndDisplayDomain.entrySet();

        // try to determine the attribute's type
        Class fieldType = ReflectionUtils.getAttributeType(objClass, attributeName);
        
        // create list of select items with core and display values
        List<SelectItem> selectItemsList = new ArrayList<SelectItem>();

        for (Iterator iter = set.iterator(); iter.hasNext();) {
            Map.Entry element = (Map.Entry) iter.next();
            String key = (String) element.getKey();
            
            // if possible, coerce core value to appropriate type
            Object coreValue = null;
            if (key != null && key.trim().length() > 0 && 
                    fieldType != null && Long.class.isAssignableFrom(fieldType))
                coreValue = new Long(key);
            else
                coreValue = key;
            
            String displayValue = (String) element.getValue();

            // create a JSF select item for each value
            selectItemsList.add(new SelectItem(coreValue, displayValue));
        }

        return selectItemsList;
	}

	/**
	 * Returns a list of JSF SelectItem objects using core and display value.  Use this version
	 * if you don't have attributes containing the AVMRef in the meta data on the object.
	 * @param context The user context needed to get AVM values.
	 * @param attributeAvmRef The AVM reference to use to get AVM values.
	 * @return a list of JSF SelectItem objects using core and display value.
	 */
	public static List<SelectItem> setUpSelectItem(UserContext context, String attributeAvmRef)
	{
		return setUpSelectItem(context, attributeAvmRef, false);
	}

	/**
	 * Returns a list of JSF SelectItem objects using core and display value.  Use this version
	 * if you don't have attributes containing the AVMRef in the meta data on the object.
	 * @param context The user context needed to get AVM values.
	 * @param attributeAvmRef The AVM reference to use to get AVM values.
	 * @param forceAvmBase If true, keys are created suitable for lookup 
     *                     of Allowable Values associated with application=AVM, 
     *                     and environment=BASE. Otherwise Application/Environment
     *                     from userContext is used.
     * @return a list of JSF SelectItem objects using core and display value.
	 */
	public static List<SelectItem> setUpSelectItem(UserContext context, String attributeAvmRef, boolean forceAvmBase)
	{
		Map<String, String> keys = AllowableValuesHelper.createKeys(context, forceAvmBase);
		
		// get the RulesManagerImpl from the Current Context
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Map coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues(attributeAvmRef, keys);
		return setUpSelectItem(coreAndDisplayDomain);
	}
	
    /** 
     * Returns a list of JSF SelectItem objects using core and display value.  Core values
     * will be coerced to the appropriate type, if possible.
     *  
     * @param coreAndDisplayDomain The map of name/value pairs to create the list from.
     * @return a list of JSF SelectItem objects using core and display value.
     */
    public static List<SelectItem> setUpSelectItem(Map coreAndDisplayDomain, Object obj, String attribute)
    {
        // try to determine the attribute's type
        Class fieldType = ReflectionUtils.getAttributeType(obj.getClass(), attribute);

        Set set = coreAndDisplayDomain.entrySet();
    
        // create list of select items with core and display values
        List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
    
        for (Iterator iter = set.iterator(); iter.hasNext();) {
            Map.Entry element = (Map.Entry) iter.next();
            String key = (String) element.getKey();
            
            // if possible, coerce core value to appropriate type
            Object coreValue = null;
            if (key != null && key.trim().length() > 0 && 
                    fieldType != null && Long.class.isAssignableFrom(fieldType))
                coreValue = new Long(key);
            else
                coreValue = key;
            
            String displayValue = (String) element.getValue();
    
            // create a JSF select item for each value
            selectItemsList.add(new SelectItem(coreValue, displayValue));
        }
        return selectItemsList;
    }

	/**
	 * Returns a list of JSF SelectItem objects using core and display value.
	 * 
	 * @param coreAndDisplayDomain The map of name/value pairs to create the
	 *            list from.
	 * @return a list of JSF SelectItem objects using core and display value.
	 */
    public static List<SelectItem> setUpSelectItem(Map coreAndDisplayDomain)
    {
        Set set = coreAndDisplayDomain.entrySet();

        // create list of select items with core and display values
        List<SelectItem> selectItemsList = new ArrayList<SelectItem>();

        for (Iterator iter = set.iterator(); iter.hasNext();) {
            Map.Entry element = (Map.Entry) iter.next();
            String coreValues = (String) element.getKey();
            String displayValue = (String) element.getValue();

            // create a JSF select item for each value
            selectItemsList.add(new SelectItem(coreValues, displayValue));
        }
        return selectItemsList;
    }

	/**
	 * Returns a list of JSF SelectItem objects using the items in the list.
	 * This method doesn't use core/display. It uses the parameter list items as
	 * both core and display.
	 * 
	 * @param items A list of string to turn into the JSF SelectItem list.
	 * @return a list of JSF SelectItem objects using the items in the list.
	 */
	public static List<SelectItem> setUpSelectItem(List items)
	{
        List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
        if (items != null) {
            for (Iterator iter = items.iterator(); iter.hasNext();) {
    			String item = iter.next().toString();
                selectItemsList.add(new SelectItem(item, item));
    		}
        }
        return selectItemsList;
	}

	/**
	 * Filter by business rules list. When accessing a list of true values from
	 * the business rules and then applying displayable allowable values to them
	 * this method is used.
	 * 
	 * @param bizRulesItems a list of String object that are the core values
	 *            supported by business rules.
	 * @param avmItems a list of SelectItem object acquired by using an allowable
	 *            value.
	 * @return the filtered list.
	 */
	public static List<SelectItem> filterSelectItem(List bizRulesItems, List avmItems)
	{
		List<SelectItem> returnList = new ArrayList<SelectItem>();
		for (Iterator itt = bizRulesItems.iterator(); itt.hasNext();) {
			String nextItem = (String)itt.next();

			// Look for it in AVM Values
			boolean foundVal = false;
			for (Iterator avmItt = avmItems.iterator(); avmItt.hasNext();) {
				SelectItem nextAvm = (SelectItem)avmItt.next();
				if (nextAvm.getValue().equals(nextItem)) {
					foundVal = true;
					returnList.add(nextAvm);
					avmItt.remove();
					break;
				}
			}
				
			if (!foundVal)
				//log.info("Non AVM Item: " + nextItem);
				returnList.add(new SelectItem(nextItem, nextItem));
		}
		return returnList;
	}

	/**
	 * Returns the default value for a AvRef.
	 * 
	 * @param context The user context needed to get AVM values.
	 * @param attributeAvmRef The AVM reference to use to get AVM values.
	 * @return the default value for a AvRef.
	 */
    public static String getDefaultValue(UserContext context, String attributeAvmRef)
    {
        return getDefaultValue(context, attributeAvmRef, false);
    }
    
	/**
	 * Returns the default value for a AvRef.
	 * 
	 * @param context The user context needed to get AVM values.
	 * @param attributeAvmRef The AVM reference to use to get AVM values.
	 * @param forceAvmBase If true, keys are created suitable for lookup of
	 *            Allowable Values associated with application=AVM, and
	 *            environment=BASE. Otherwise Application/Environment from
	 *            userContext is used.
	 * @return the default value for a AvRef.
	 */
	 public static String getDefaultValue(UserContext context, String attributeAvmRef, boolean forceAvmBase)
	 {
	     Map<String, String> keys = AllowableValuesHelper.createKeys(context, forceAvmBase);
	     
	     // get the RulesManagerImpl from the Current Context
	     IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
	     return rulesManager.getDefaultValue(attributeAvmRef, keys);
	 }
    
    /**
	 * Returns the default value for a AvRef.
	 * 
	 * @param context The user context needed to get AVM values.
	 * @param attributeAvmRef The AVM reference to use to get AVM values.
	 * @return the default value for a AvRef
	 */
    public static Long getDefaultValueLong(UserContext context, String attributeAvmRef)
    {
        return getDefaultValueLong(context, attributeAvmRef, false);
    }
    
    /**
     * Returns the default value for a AvRef.
     * @param context The user context needed to get AVM values.
     * @param attributeAvmRef The AVM reference to use to get AVM values.
     * @param forceAvmBase If true, keys are created suitable for lookup 
     *                     of Allowable Values associated with application=AVM, 
     *                     and environment=BASE. Otherwise Application/Environment
     *                     from userContext is used. 
	 * @return the default value for a AvRef
	 */
	 public static Long getDefaultValueLong(UserContext context, String attributeAvmRef, boolean forceAvmBase)
	 {
	     Map<String, String> keys = AllowableValuesHelper.createKeys(context, forceAvmBase);
	     
	     // get the RulesManagerImpl from the Current Context
	     IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
	     String defaultValue = rulesManager.getDefaultValue(attributeAvmRef, keys);
	     if (defaultValue == null)
	         return Long.valueOf("0");
	     return Long.valueOf(defaultValue);
	 }
    
    /**
     * Remove from the list of SelectItems those,
     * whose values contain high values.
     * 
     * @param items 
     * 			The list of items, from which the high-value 
     * 			selections are to be removed.
     * 
     * @return List
     * 			Returns a reference to items.
     */
    public static List removeSelectionsWithHighValues(List items)
    {
    	if (items != null) {
	    	for (int i = items.size() - 1; i >= 0; i--) {
	    		SelectItem item = (SelectItem) items.get(i);
	    		if (containsHighValue((String) item.getValue()))
	    			items.remove(i);
	    	}
    	}
    	
    	return items;
    }

    /**
     * Return a flag indicating whether or not the given String s
     * contains at least one character corresponding in the business rules
     * table to a high value.
     * 
     * @param s
     * 			The input string
     * 
     * return boolean
     * 			Flag indicating presence of at least one high-value character
     */
    private static boolean containsHighValue(String s)
    {
    	if (s == null)
    		return false;
    	
    	byte[] bytes = s.getBytes();
    	for (int i = 0; i < bytes.length; i++) {
    		if (bytes[i] == HIGH_VALUE)
    			return true;
    	}
    	
    	return false;
    }
}
