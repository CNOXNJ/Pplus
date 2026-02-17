package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import com.csc.fsg.life.avm.api.*;


/**
 * This class represents the AllowableValues for a field.
 */
public class AllowableValuesSpec {
    private List<AllowableValueSpec> m_allowableValues = new ArrayList<AllowableValueSpec>();
    private String m_default = null;
    private String m_ref = null;
    private TableAccessSpec m_coreTableRef = null;
    private TableAccessSpec m_displayTableRef = null;

    /**
     * Has allowable values? True if there is a ref or there are allowable
     * values on this object.
     */
    public boolean hasAllowableValues() {
        boolean hasValues = false;
        if ((m_allowableValues != null) 
                && (m_allowableValues.size() > 0))
            hasValues = true;
        if (hasRef() || hasValues)
            return true;
        return false;
    }

    /**
     * Used to determine if the field has an allowable values reference
     */
    public boolean hasRef() {
        if (getRef() != null 
                && !getRef().equals(""))
            return true;
        return false;
    }

    /**
     * Adds an allowable value to the list.
     * 
     * @param value
     *            The new allowable value.
     */
    public void addAllowableValue(AllowableValueSpec value) {
        // Add the new value either as the default, or not.
        if (m_default != null && value.getCore().equals(m_default))
            value.setIsDefault(true);
        m_allowableValues.add(value);
    }

    public List<AllowableValueSpec> getAllowableValues() {
        return m_allowableValues;
    }

    public void buildAVList() {
        String ref = getRef();
        try {
            if ((ref != null && !ref.equals("")))
			{
                m_allowableValues = new ArrayList<AllowableValueSpec>();

                // use AVM to get the domain values
                AccessKeys accessKeys = new AccessKeys(null,
                                                       null,
                                                       AccessKeys.AllPageKey,
                                                       AccessKeys.AllCompanyKey,
                                                       AccessKeys.AllProductKey,
                                                       AccessKeys.AllTrxCodeKey,
                                                       ref);
				
                IFieldAllowableValues iFieldAllowableValues =
					AVMManager.getInstance().getFieldAllowableValues(accessKeys, 2);
				
                if (iFieldAllowableValues != null) {
                    AllowableValues allowableValues = iFieldAllowableValues.getAllowableValues();
                    List coreValues = ((ListAllowableValues) allowableValues).getCoreValues();
                    List displayValues = ((ListAllowableValues) allowableValues).getDisplayValues();
                    String defaultDomain = iFieldAllowableValues.getFieldDefault();
                    for (Iterator iter1 = coreValues.iterator(); iter1.hasNext();) {
                        String coreValue = (String) iter1.next();
                        if (coreValue != null && coreValue.trim().length() == 0)
                            coreValue = " ";
                        String displayValue = getDisplayValue(coreValues, coreValue, displayValues);
                        if (coreValue.equalsIgnoreCase(defaultDomain))
                            m_allowableValues.add(new AllowableValueSpec(coreValue,
                                                                         displayValue,
                                                                         true));
                        else
                            m_allowableValues.add(new AllowableValueSpec(coreValue,
                                                                         displayValue,
                                                                         false));
                    }
                }
            }
        } catch (Exception e) {
        	e.printStackTrace();
            String v = "ref: " + ref + " not valid.";
            m_allowableValues.add(new AllowableValueSpec(v, v));
        }
    }

    /**
     * Prints out all attributes to console
     */
    public void dumpAttributes() {
        System.out.println("Ref          : " + m_ref);
        System.out.println("Default      : " + m_default);
        if ((m_allowableValues != null) && (m_allowableValues.size() > 0)) {
            for (Iterator<AllowableValueSpec> i = m_allowableValues.iterator(); i.hasNext();) {
                AllowableValueSpec value = i.next();
                value.dumpAttributes();
            }
        } else {
            // System.out.println(" -> No allowable values found.");
        }
    }

   public void setRef(String ref) {
        if (ref == null)
            m_ref = "";
        else
            m_ref = ref;
    }

    public String getRef() {
        return m_ref;
    }

    public void setDefault(String defaultVal) {
        m_default = defaultVal;
    }

    public String getDefault() {
        return m_default;
    }

    public void setCoreTableRef(TableAccessSpec coreTableRef) {
        m_coreTableRef = coreTableRef;
    }

    public TableAccessSpec getCoreTableRef() {
        return m_coreTableRef;
    }

    public void setDisplayTableRef(TableAccessSpec displayTableRef) {
        m_displayTableRef = displayTableRef;
    }

    public TableAccessSpec getDisplayTableRef() {
        return m_displayTableRef;
    }

    private String getDisplayValue(List coreValues, String coreValue, List displayValues) {
        for (int i = 0; i < coreValues.size(); i++) {
            if (((String) coreValues.get(i)).equals(coreValue)) {
                String displayValue = (String) displayValues.get(i);
                if (displayValue.trim().length() == 0)
                    return " ";
                else
                    return displayValue;
            }
        }
        return "";
    }
}
