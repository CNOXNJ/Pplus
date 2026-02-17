package com.csc.fsg.life.tools.xgen2.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/**
 * This class represents a field on a JBO/JSP
 *
 * @author Geoffrey Longo
 * @created August 16, 2001
 */
public abstract class FieldSpec extends LayoutFieldSpec implements Cloneable
{
    private boolean m_pageCondition = false;

    // Data type values.
    private int dataType = DATATYPE_STRING;
    public static final int DATATYPE_CURRENCY = 0;
    public static final int DATATYPE_PERCENT = 1;
    public static final int DATATYPE_INT = 2;
    public static final int DATATYPE_STRING = 3;
    public static final int DATATYPE_DATE = 4;
    public static final int DATATYPE_DATE_9 = 5;
    public static final int DATATYPE_DATE_MMDD = 6;
    public static final int DATATYPE_BAD = 7;
    public static final int DATATYPE_UNIT = 8;
    public static final int DATATYPE_PERCENT_AMOUNT = 9;
    public static final int DATATYPE_DATE_EFFECTIVE = 10;
    public static final int DATATYPE_DOUBLE = 11;
    public static final int DATATYPE_TIMESTAMP = 12;
    public static final int DATATYPE_PERCENT_AMOUNT_UNIT = 13;
    public static final int DATATYPE_BOOLEAN = 14;
    public static final int DATATYPE_FILE = 15;

    // Control type values
    private int controlType = CONTROLTYPE_TEXT;
    public static final int CONTROLTYPE_TEXT = 0;
    public static final int CONTROLTYPE_TEXTAREA = 1;
    public static final int CONTROLTYPE_DROPDOWN = 2;
    public static final int CONTROLTYPE_LISTBOX = 3;
    public static final int CONTROLTYPE_DATE = 4;
    public static final int CONTROLTYPE_RADIO = 5;
    public static final int CONTROLTYPE_CHECKBOX = 6;
    public static final int CONTROLTYPE_BAD = 7;
    public static final int CONTROLTYPE_SHUTTLE_LISTBOX = 8;
    public static final int CONTROLTYPE_FILE_UPLOAD = 9;
    public static final int CONTROLTYPE_ZIPCODE = 10;

    // Condition State
    private int conditionState = CONDITIONSTATE_READONLY;
    public static final int CONDITIONSTATE_READONLY = 2;
    public static final int CONDITIONSTATE_DISABLED = 10;
    private DefaultValueSpec defaultValue;
    private boolean readOnly = false;
    private boolean fieldRequired = false;
    private PicSize picSize = null;
    private PicSize presentationpicsize = null;

    // Developer details attributes.
    private String alignment = null;        // JBO Details
    private String capitalization = null;   // JBO Details
    private String filler = null;           // JBO Details
    private String metadataPrefix = null;
    
    // can this field's options be unique per row
    private boolean rowOptionsUnique = false;

    // is this field presentation only?
    private boolean presentationOnly = false;

    // is the field bound to another field's value?
    private String controlValue = null;

    private boolean deleteType = false;
    
    // should this field display zeroes or should it convert zeroes to spaces
    private boolean displayZeroes = false;
    
	// field binding - jsf component binding
    private boolean binding = false;

    // Technical Notes
    private List<String> techNotes = new ArrayList<String>();
    private boolean addlTechNotesExist = false;

    /**
     * Description contains the text description of this field (all markup
     * removed) htmlDescription contains the marked-up description of this
     * field.
     */
    private String description = null;
    private String htmlDescription = null;

	static public final int NOT_HIDDEN = 0;
	static public final int HIDDEN = 1;
	static public final int CONDITIONALLY_HIDDEN = 2;
    private int hiddenStatus = NOT_HIDDEN;

    private String width = null;
    private AllowableValuesSpec m_allowableValuesSpec = new AllowableValuesSpec();
    private boolean m_useAllowableValues = true;
    private String m_indexDetailType = null;

    // Control type values
    public static final String INDEXDETAILTYPE_BOTH = "Both";
    public static final String INDEXDETAILTYPE_ONADD = "OnAdd";
    public static final String INDEXDETAILTYPE_ONSELECTION = "OnSelection";
    public static final String INDEXDETAILTYPE_READONLY = "ReadOnly";
    public static final String INDEXDETAILTYPE_NO = "No";
    private List<ErrorSpec> errorCodes = new ArrayList<ErrorSpec>();
    private String correspondingDetailField = null;

    /**
     * FieldSpec are referenced by both presentation groups
     * (OTAPresenationGroupSpec) and data groups (GroupSpec) thus we need to
     * have two parents. This is the data group parent, and getParent() will
     * give you the OTAPresenationGroup parent.
     */
    private GroupSpec m_dataGroupParent;

    /**
     * Used to make a clone - this throws an exception. Implement in the derived
     * class in order to make a clone. Be sure to call the copyInto() method in
     * your clone() method in order to get this classes member data copied into
     * your class.
     */
    public Object clone()
            throws CloneNotSupportedException
    {
        throw new CloneNotSupportedException();
    }

    /**
     * Copy all data into the target.
     */
    public void copyInto(FieldSpec target)
    {
        super.copyInto(target);

        // Not needed for copy, all constructors force
        // to correct values. If we have these in here they can
        // actually screw up the datatype field.
        // target.dataType = dataType;
        // target.controlType = controlType;
        target.defaultValue = defaultValue;
        target.conditionState = conditionState;
        target.readOnly = readOnly;
        target.fieldRequired = fieldRequired;
        target.alignment = alignment;
        target.capitalization = capitalization;
        target.filler = filler;
        target.metadataPrefix = metadataPrefix;
        target.presentationOnly = presentationOnly;
        target.description = description;
        target.htmlDescription = htmlDescription;
        target.hiddenStatus = hiddenStatus;
        target.width = width;
        target.m_useAllowableValues = m_useAllowableValues;
        target.m_indexDetailType = m_indexDetailType;

        // Not currently copied !!!! Just referenced
        target.picSize = picSize;
        target.m_allowableValuesSpec = m_allowableValuesSpec;
        target.errorCodes = errorCodes;
        target.m_dataGroupParent = m_dataGroupParent;
    }

    // methods for putting onclick event only if page condition exists
    public void setPageCondition(boolean pageCondition)
    {
        m_pageCondition = pageCondition;
    }

    public boolean hasPageCondition()
    {
        return m_pageCondition;
    }

    public void setWidth(String s)
    {
        width = s;
    }

    public void setHiddenStatus(int status)
    {
        hiddenStatus = status;
    }

    public boolean isHidden()
    {
        return (hiddenStatus == HIDDEN);
    }

	public boolean isConditionallyHidden()
	{
		return (hiddenStatus == CONDITIONALLY_HIDDEN);
	}

    /**
     * factory
     */
    public static FieldSpec construct(int controlType, int dataType, String name, String label)
    {
        if (controlType == CONTROLTYPE_TEXT) {
            if (dataType == DATATYPE_CURRENCY)
                return new CurrencyFieldSpec(name, label);
            else if (dataType == DATATYPE_PERCENT)
                return new PercentFieldSpec(name, label);
            else if (dataType == DATATYPE_UNIT || dataType == DATATYPE_DOUBLE)
                return new UnitFieldSpec(name, label);
            else if (dataType == DATATYPE_PERCENT_AMOUNT)
                return new PercentAmountFieldSpec(name, label);
            else if (dataType == DATATYPE_PERCENT_AMOUNT_UNIT)
                return new PercentAmountUnitFieldSpec(name, label);
            else
                return new TextFieldSpec(name, label, dataType);
        } else if (controlType == CONTROLTYPE_DROPDOWN)
            return new DropdownFieldSpec(name, label, dataType);
        else if (controlType == CONTROLTYPE_LISTBOX)
            return new DropdownFieldSpec(name, label, dataType, true);
        else if (controlType == CONTROLTYPE_DATE)
            return new DateFieldSpec(name, label, dataType);
        else if (controlType == CONTROLTYPE_CHECKBOX)
            return new CheckboxFieldSpec(name, label, dataType);
        else if (controlType == CONTROLTYPE_RADIO)
            return new RadioButtonGroupFieldSpec(name, label);
        else if (controlType == CONTROLTYPE_TEXTAREA)
            return new TextAreaFieldSpec(name, label, dataType);
        else if (controlType == CONTROLTYPE_SHUTTLE_LISTBOX)
            return new DropdownFieldSpec(name, label, dataType, true, true);
        else if (controlType == CONTROLTYPE_FILE_UPLOAD)
            return new FileUploadFieldSpec(name, label);
        else if (controlType == CONTROLTYPE_ZIPCODE)
            return new ZipcodeFieldSpec(name, label, dataType, CONTROLTYPE_ZIPCODE);
        else {
            throw new Error("ControlType " + getControlTypeString(controlType)
                    + " not yet supported.");
        }
    }

    /**
     * Constructor for the FieldSpec object
     *
     * @param name Name of field
     * @param label Label for field
     */
    public FieldSpec(String name, String label)
    {
        this(name, label, DATATYPE_STRING);
    }

    /**
     * Constructor for the FieldSpec object
     *
     * @param name Name of field
     * @param label Label for field
     * @param dataType Datatype of field
     */
    public FieldSpec(String name, String label, int dataType)
    {
        this(name, label, dataType, CONTROLTYPE_TEXT);
    }

    /**
     * Constructor for the FieldSpec object
     *
     * @param name Description of Parameter
     * @param dataType Description of Parameter
     * @param label Description of Parameter
     */
    public FieldSpec(String name, String label, int dataType, int controlType)
    {
        super(label);
        super.setName(name);
        this.dataType = dataType;
        this.controlType = controlType;
        // this.picSize = 5;
    }

    /**
     * Sometimes we need to transform a field before generating it in the jbo
     * layer. This method does that.
     *
     * Default behavior is to just return a list with this one field.
     */
    public List<FieldSpec> transformFieldForJboLayer()
    {
        List<FieldSpec> jboFields = new ArrayList<FieldSpec>();
        // don't add field spec if field is presentation only
        if (!presentationOnly)
            jboFields.add(this);
        return jboFields;
    }

    /**
     * Sets the DefaultValue attribute of the FieldSpec object
     *
     * @param defaultValue The new DefaultValue value
     */
    public void setDefaultValue(DefaultValueSpec defaultValue)
    {
        if (defaultValue != null)
            this.defaultValue = defaultValue;
    }

    /**
     * Sets the ReadOnly attribute of the FieldSpec object
     *
     * @param readOnly The new ReadOnly value
     */
    public void setReadOnly(boolean readOnly)
    {
        this.readOnly = readOnly;
    }

    /**
     * Sets the required attribute of the field object.
     */
    public void setRequired(boolean val)
    {
        fieldRequired = val;
    }

    /**
     * Sets the PicSize attribute of the FieldSpec object
     *
     * @param picSize The new PicSize value
     */
    public void setPicSize(String picSize)
            throws ParseException
    {
        this.picSize = new PicSize(picSize);
    }

    /**
     * Sets the Alignment attribute of the FieldSpec object
     *
     * @param alignment The new Alignment value
     */
    public void setAlignment(String alignment)
    {
        this.alignment = alignment;
    }

    /**
     * Sets the Capitalization attribute of the FieldSpec object
     *
     * @param capitalization The new Capitalization value
     */
    public void setCapitalization(String capitalization)
    {
        this.capitalization = capitalization;
    }

    /**
     * Sets the Filler attribute of the FieldSpec object
     *
     * @param filler The new Filler value
     */
    public void setFiller(String filler)
    {
        this.filler = filler;
    }

    /**
     * Sets the Description attribute of the FieldSpec object
     *
     * @param description The new Description value
     */
    public void setDescription(String description)
    {
        this.description = description;
    }

    /**
     * Sets the htmlDescription attribute of the FieldSpec object
     *
     * @param description The new Description value
     */
    public void setHtmlDescription(String description)
    {
        this.htmlDescription = description;
    }

    /**
     * Sets the AllowableValues attribute of the FieldSpec object
     *
     * @param allowableValues The new AllowableValues value
     */
    public void setAllowableValues(AllowableValuesSpec allowableValues)
    {
        m_allowableValuesSpec = allowableValues;
    }

	public boolean hasAllowableValues()
	{
		return ( (m_allowableValuesSpec != null) &&
				 m_allowableValuesSpec.hasRef() );
	}
	
    public void setUseAllowableValues(boolean val)
    {
        m_useAllowableValues = val;
    }

    public void setIndexDetailType(String val)
    {
        m_indexDetailType = val;
    }

    /**
     * Sets the ErrorCodes attribute of the FieldSpec object
     *
     * @param errorCodes The new ErrorCodes value
     */
    public void setErrorCodes(List<ErrorSpec> errorCodes)
    {
        this.errorCodes = errorCodes;
    }

    /**
     * Gets the DataType attribute of the FieldSpec object (String, Date,
     * Currency, ...)
     *
     * @return The DataType value
     */
    public int getDataType()
    {
        return dataType;
    }

    /**
     * Is this datatype a subset of Double?
     *
     * @return true if this is a Double
     */
    public boolean isDoubleType()
    {
        return isDoubleSpecial();
    }

    /**
     * Is this datatype a boolean?
     *
     * @return true if this is a boolean
     */
    public boolean isBooleanType()
    {
        return dataType == DATATYPE_BOOLEAN;
    }
    
    /**
	 * Is this dataype a whole number.
	 */
	public boolean isIntType()
	{
		return dataType == DATATYPE_INT;
	}
    
    /**
	 * Is this dataype a timestamp.
	 */
	public boolean isTimestampType()
	{
		return dataType == DATATYPE_TIMESTAMP;
	}
	
    /**
     * Is this datatype a User Area?
     *
     * @return true if this is a User Area
     */
    public boolean isUserAreaType()
    {
        if (getPicSize().getCount() > 1)
            return true;
        else
            return false;
    }

    /**
     * Is this datatype a subset of Double?
     *
     * @return true if this is a Double
     */
    public boolean isDoubleSpecial()
    {
        return (dataType == DATATYPE_CURRENCY || dataType == DATATYPE_PERCENT || dataType == DATATYPE_PERCENT_AMOUNT);
    }

    /**
     * Gets the ControlType attribute of the FieldSpec object
     *
     * @return The ControlType value
     */
    public int getControlType()
    {
        return controlType;
    }

    /**
     * Gets the CondState attribute of the FieldSpec object
     *
     * @return The ConditionState value
     */
    public String getConditionState()
    {
        if (conditionState == FieldSpec.CONDITIONSTATE_READONLY)
            return "readOnly";
        else if (conditionState == FieldSpec.CONDITIONSTATE_DISABLED)
            return "disabled";
        else {
            throw new Error("Bad condition state type: " + String.valueOf(conditionState));
        }
    }

    /**
     * Gets the DefaultValue attribute of the FieldSpec object
     *
     * @return The DefaultValue value
     */
    public DefaultValueSpec getDefaultValue()
    {
        return defaultValue;
    }

    /**
     * Gets the ReadOnly attribute of the FieldSpec object
     *
     * @return The ReadOnly value
     */
    public boolean isReadOnly()
    {
        return readOnly;
    }

    /**
     * Gets the required state of this field.
     */
    public boolean isRequired()
    {
        return fieldRequired;
    }

    /**
     * Gets the PicSize attribute of the FieldSpec object
     *
     * @return The PicSize value
     */
    public PicSize getPicSize()
    {
        return picSize;
    }

    /**
     * Gets the Alignment attribute of the FieldSpec object
     *
     * @return The Alignment value
     */
    public String getAlignment()
    {
        return alignment;
    }

    /**
     * Gets the Capitalization attribute of the FieldSpec object
     *
     * @return The Capitalization value
     */
    public String getCapitalization()
    {
        return capitalization;
    }

    /**
     * Gets the Filler attribute of the FieldSpec object
     *
     * @return The Filler value
     */
    public String getFiller()
    {
        return filler;
    }

    /**
     * Gets the description of the field.
     *
     * @return The Description
     */
    public String getDescription()
    {
        return description;
    }

	public boolean hasDescription()
	{
		return (description != null) && (description.trim().length() > 0);
	}
	
    /**
     * Gets the HTML description of the field.
     *
     * @return The Description
     */
    public String getHtmlDescription()
    {
        return htmlDescription;
    }

    /**
     * Gets the description in a formatted string. The formatted string will be
     * used by the JBO javadoc so it will have embedded newline chars for
     * prettier display.
     *
     * @return The Description value
     */
    public String getFormattedDescription()
    {
        StringBuffer desc = new StringBuffer(description);
        if (desc.length() < 50)
            return desc.toString();
        int lastSpace = 0;
        for (int i = 0; i < desc.length(); i++) {
            if ((i != 0) && (i % 50) == 0)
                desc.replace(lastSpace, lastSpace + 1, "\n\t *\t");
            if (desc.charAt(i) == ' ')
                lastSpace = i;
        }
        return desc.toString();
    }

    /**
     * Returns the width specified on this field or null if no width has been
     * specified.
     */
    public String getWidth()
    {
        if ((width == null) || (width.length() <= 0))
            return null;
        return width;
    }

    /**
     * Gets the AllowableValues attribute of the FieldSpec object
     *
     * @return The AllowableValues value
     */
    public AllowableValuesSpec getAllowableValuesSpec()
    {
        return m_allowableValuesSpec;
    }

    /**
     **/
    public boolean useAllowableValues()
    {
        return m_useAllowableValues;
    }

    /**
     **/
    public String getIndexDetailType()
    {
        return m_indexDetailType;
    }

    /**
     * Gets the ErrorCodes attribute of the FieldSpec object
     *
     * @return The ErrorCodes value
     */
    public List<ErrorSpec> getErrorCodes()
    {
        return errorCodes;
    }

    /**
     * Adds an error code to the list.
     *
     * @param code The feature to be added to the ErrorCode attribute
     */
    public void addErrorCode(ErrorSpec err)
    {
        errorCodes.add(err);
        err.setParent(this);
    }

    /**
     * The data group parent, getParent() gives you the presentation group
     * parent.
     */
    public void setDataGroupParent(GroupSpec parent)
    {
        m_dataGroupParent = parent;
    }

    /**
     * The data group parent, getParent() gives you the presentation group
     * parent.
     */
    public GroupSpec getDataGroupParent()
    {
        return m_dataGroupParent;
    }

    /**
     * Gets the scoped name for this field
     *
     * @return The scoped name for this field.
     */
    public String getScopedId()
    {
        // The parent for scoping purposes is the data group parent.
        return getScopedId(m_dataGroupParent);
    }

    /**
     * Get a getter name for this field.
     */
    public String getGetterName()
    {
        return "get" + getMethodId();
    }

    /**
     **/
    public String getSetterName()
    {
        return "set" + getMethodId();
    }

    public String getFullSetterName()
    {
    	String name = getName();
    	if (name == null)
    		return null;
    	
    	String[] namePart = name.split("\\.");
    	StringBuffer buf = new StringBuffer();
    	
    	if (namePart.length > 1)
    	{
	    	buf.append(namePart[0]);
	    	buf.setCharAt(0, Character.toLowerCase(buf.charAt(0)));
	    	buf.append('.');
    	}
    	
    	for (int i = 1; i < namePart.length - 1; i++)
    	{
    		buf.append("get");
    		buf.append(capitalizeFirstChar(namePart[i]));
    		buf.append("().");
    	}

    	buf.append("set");
		buf.append(capitalizeFirstChar(namePart[namePart.length - 1]));
    	return buf.toString();
    }
    
    public String getFullGetterName()
    {
        String name = getName();
        if (name == null)
            return null;
        
        String[] namePart = name.split("\\.");
        StringBuffer buf = new StringBuffer();
        
        if (namePart.length > 1)
        {
            buf.append(namePart[0]);
            buf.setCharAt(0, Character.toLowerCase(buf.charAt(0)));
            buf.append('.');
        }
        
        for (int i = 1; i < namePart.length - 1; i++)
        {
            buf.append("get");
            buf.append(capitalizeFirstChar(namePart[i]));
            buf.append("().");
        }

        buf.append("get");
        buf.append(capitalizeFirstChar(namePart[namePart.length - 1]));
        buf.append("()");
        return buf.toString();
    }
    
    /**
     * GetScoped a getter name for this field.
     */
    public String getScopedGetterName()
    {
        return "get" + getScopedMethodId();
    }

    /**
     **/
    public String getScopedSetterName()
    {
        return "set" + getScopedMethodId();
    }

    /**
     **/
    public String getScopedMethodId()
    {
        String fieldId = getScopedId();
        return capitalizeFirstChar(fieldId);
    }

    /**
     **/
    public String getMethodId()
    {
        String fieldId = getSimpleId();
        return capitalizeFirstChar(fieldId);
    }

    /**
     * Prints out all attributes to console
     */
    public void dumpAttributes(int debugLevel)
    {
        dumpAttributes(debugLevel, "   ");
    }

    /**
     **/
    public String getMetadataPrefix()
    {
        return metadataPrefix;
    }

    /**
     **/
    public void setMetadataPrefix(String v)
    {
        metadataPrefix = v;
    }

    /**
     **/
    public void setPresentationPicsize(String v)
            throws ParseException
    {
        if (v != null && v.length() > 0)
            this.presentationpicsize = new PicSize(v);
    }

    /**
     **/
    public PicSize getPresentationPicsize()
    {
        return presentationpicsize;
    }

    public int getMaxLength()
    {
        if (getPresentationPicsize() != null)
            return getPresentationPicsize().getLength() + getPresentationPicsize().getPrecision()
                    + 2;

        if (getPicSize().getPrecision() > -1)      
            return getPicSize().getLength() + getPicSize().getPrecision() + 2;
        else
            return getPicSize().getLength();
    }

    public int getPicSizeLength()
    {
        if (getPresentationPicsize() != null)
            return getPresentationPicsize().getLength();
        return getPicSize().getLength();
    }

    public int getPicSizePrecision()
    {
        if (getPresentationPicsize() != null)
            return getPresentationPicsize().getPrecision();
        return getPicSize().getPrecision();
    }

    public String getFormatMask()
    {
    	if (dataType != DATATYPE_INT)
    		throw new UnsupportedOperationException("getFormatMask is currently not supported for data type " + String.valueOf(dataType));
    	
    	StringBuffer buf = new StringBuffer();
    	int len = getPicSizeLength();
    	for (int i = 0; i < len; i++)
    		buf.append('0');
    	
    	return buf.toString();
    }
    
    /**
     **/
    public boolean getPresentationOnly()
    {
        return presentationOnly;
    }

    /**
     **/
    public void setPresentationOnly(boolean presentOnly)
    {
        presentationOnly = presentOnly;
    }
   
    public boolean getDisplayZeroes() 
    {
		return displayZeroes;
	}

	public void setDisplayZeroes(boolean displayZeroes) 
	{
		this.displayZeroes = displayZeroes;
	}
	
    /**
     * This returns true if the field has binding - will be used to create component binding 
     */
    public boolean getBinding()
    {
        return binding;
    }

    /**
     **/
    public void setBinding(boolean binding)
    {
        this.binding = binding;
    }

    public boolean getDeleteType()
    {
        return deleteType;
    }

    /**
     **/
    public void setDeleteType(boolean b)
    {
        deleteType = b;
    }

    public void dumpAttributes(int debugLevel, String indent)
    {
        System.out.print(indent + "  Field " + getName());
        System.out.print("   id = " + getScopedId());
        System.out.print("   dType=" + getDataType());
        System.out.print("   req=" + isRequired());
        if (debugLevel >= 3) {
            System.out.print("   cType=" + getControlTypeString(getControlType()));
            System.out.print("   dflt=" + getDefaultValue());
            System.out.print("   r/o=" + isReadOnly());
            System.out.print("   pic=" + getPicSize());
            System.out.print("   align=" + getAlignment());
            System.out.print("   capitalization=" + getCapitalization());
            System.out.print("   fill=" + getFiller());
            System.out.print("   metadataPrefix=" + getMetadataPrefix());
            System.out.print("   presentationOnly=" + getPresentationOnly());
        }
        System.out.println("");
        if (debugLevel >= 10)
            System.out.println(indent + "  description= " + getDescription());
        // print out AllowableValueSpec attributes
        if (debugLevel >= 5)
            m_allowableValuesSpec.dumpAttributes();
        if (debugLevel >= 5)
            if ((errorCodes != null) && (errorCodes.size() > 0)) {
                // System.out.println("\n Error Codes.");
                for (Iterator<ErrorSpec> i = errorCodes.iterator(); i.hasNext();) {
                    ErrorSpec espec = i.next();
                    espec.dumpAttributes(debugLevel);
                }
            } else {
                // System.out.println(" -> No error codes found.");
            }
    }

    /**
     * Turns the control type int to a string.
     */
    static public String getControlTypeString(int value)
    {
        if (value == FieldSpec.CONTROLTYPE_TEXT)
            return "text";
        else if (value == FieldSpec.CONTROLTYPE_TEXTAREA)
            return "textarea";
        else if (value == FieldSpec.CONTROLTYPE_DROPDOWN)
            return "dropdown";
        else if (value == FieldSpec.CONTROLTYPE_LISTBOX)
            return "listbox";
        else if (value == FieldSpec.CONTROLTYPE_DATE)
            return "date";
        else if (value == FieldSpec.CONTROLTYPE_RADIO)
            return "radio";
        else if (value == FieldSpec.CONTROLTYPE_CHECKBOX)
            return "checkbox";
        else if (value == FieldSpec.CONTROLTYPE_SHUTTLE_LISTBOX)
            return "shuttle";
        else if (value == FieldSpec.CONTROLTYPE_FILE_UPLOAD)
            return "fileupload";
        else if (value == FieldSpec.CONTROLTYPE_ZIPCODE)
            return "zipcode";
        else
            throw new Error("Bad control type: " + value);
    }

    /**
     * Turns the data type int to a string.
     */
    static public String getDataTypeString(int value)
    {
        if (value == FieldSpec.DATATYPE_CURRENCY)
            return "currency";
        else if (value == FieldSpec.DATATYPE_PERCENT)
            return "percent";
        else if (value == FieldSpec.DATATYPE_INT)
            return "int";
        else if (value == FieldSpec.DATATYPE_STRING)
            return "string";
        else if (value == FieldSpec.DATATYPE_DATE)
            return "date";
        else if (value == FieldSpec.DATATYPE_DATE_9)
            return "date-all-nines";
        else if (value == FieldSpec.DATATYPE_DATE_MMDD)
            return "date-mmdd";
        else if (value == FieldSpec.DATATYPE_UNIT)
            return "unit";
        else if (value == FieldSpec.DATATYPE_PERCENT_AMOUNT)
            return "percent-amount";
        else if (value == FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT)
            return "percent-amount-unit";
        else if (value == FieldSpec.DATATYPE_DATE_EFFECTIVE)
            return "effective-date";
        else if (value == FieldSpec.DATATYPE_DOUBLE)
            return "double";
        else if (value == FieldSpec.DATATYPE_TIMESTAMP)
            return "timestamp";
        else if (value == FieldSpec.DATATYPE_BOOLEAN)
            return "boolean";
        else if (value == FieldSpec.DATATYPE_FILE)
            return "file";
        else
            throw new Error("Bad data type: " + value);
    }

    public void setCorrespondingDetailField(String detailField)
    {
        correspondingDetailField = detailField;
    }

    public void setConditionState(String condState)
    {
        if (condState.equals("readonly"))
            conditionState = CONDITIONSTATE_READONLY;
        else if (condState.equals("disabled"))
            conditionState = CONDITIONSTATE_DISABLED;
        else
            throw new Error("ConditionState " + condState + " not yet supported.");
    }

    public String getCorrespondingDetailField()
    {
        return correspondingDetailField;
    }

    /**
     * Sets the techNotes property
     *
     * @param techNotes (List) - new List value of the techNotes property
     */
    public void setTechNotes(List<String> inTechNotes)
    {
        this.techNotes = inTechNotes;
    }

    /**
     * Sets the addlTechNotesExist property
     *
     * @param addlTechNotesExist (boolean) - new Boolean value of the
     *            addlTechNotesExist property
     */
    public void setAddlTechNotesExist(boolean addlTechNotesExist)
    {
        this.addlTechNotesExist = addlTechNotesExist;
    }

    /**
     * Gets the techNotes property
     *
     * @return (List) - List value of the techNotes property
     */
    public List<String> getTechNotes()
    {
        return techNotes;
    }

    /**
     * Gets the addlTechNotesExist property
     *
     * @return (boolean) - Boolean value of the addlTechNotesExist property
     */
    public boolean getAddlTechNotesExist()
    {
        return addlTechNotesExist;
    }

    /**
     * Adds a technical note to the technical notes list.
     *
     * @param techNote (String) - The technical note to be added to the
     *            techNotes
     */
    public void addTechNote(String techNote)
    {
        techNotes.add(techNote);
    }

    public String getControlValue()
    {
        return controlValue;
    }

    public void setControlValue(String controlValue)
    {
        this.controlValue = controlValue;
    }

    public boolean hasControlValue()
    {
        return (controlValue != null);
    }

	/**
	 * Retrieve the name of the list class from this field. 
	 * <p>
	 * The list class may be overriden on the field details or the group details.
	 * The order is to check the field override first, then the group override, then
	 * if neither override is present to List field will be taken from the field name.
	 **/
	public String getBOListClassName()
	{
		// If an override was specified on the group then use it.
		if (m_dataGroupParent != null)
		{
			if ( hasValue(m_dataGroupParent.getExistingJbo()) )
				return m_dataGroupParent.getExistingJbo();
		}
		
		return super.getBOListClassName();
	}
	
	public void addCondition(Object cond)
	{
		boolean isSupported = true;		
		if (cond instanceof AbstractFieldConditionSpec)
		{
			//AbstractFieldConditionSpec abstractCond = (AbstractFieldConditionSpec) cond;
        	//if (abstractCond.getAction() == AbstractConditionSpec.ACTION_DISABLE_AND_SETVALUE
        	// && getControlType() != CONTROLTYPE_DROPDOWN
        	// && getControlType() != CONTROLTYPE_CHECKBOX)
        	//{
        	//	isSupported = false;
        	//	System.out.println("   Warning: Bypassing condition of type disable.and.set-value.  This type of condition s currently supported only for dropdowns and checkboxes.");  
        	//}
        }

		if (isSupported)
			super.addCondition(cond);
	}
	
	public String buildSetExpression(String value)
	{
		String setExpression = null;
		
		if (dataType == DATATYPE_CURRENCY
		 || dataType == DATATYPE_PERCENT 
		 || dataType == DATATYPE_UNIT
		 || dataType == DATATYPE_PERCENT_AMOUNT
		 || dataType == DATATYPE_DOUBLE
		 || dataType == DATATYPE_PERCENT_AMOUNT_UNIT)
			setExpression = buildDoubleSetExpression(value);
		
		else if (dataType == DATATYPE_INT)
			setExpression = buildLongSetExpression(value);
		
		else if (dataType == DATATYPE_DATE)
			setExpression = buildDateSetExpression(value);
		
		else if (dataType == DATATYPE_BOOLEAN)
			setExpression = buildBooleanSetExpression(value);
		
		else
	    	setExpression = buildStringSetExpression(value);
		
		return setExpression;
	}
	
	private String buildDoubleSetExpression(String value)
	{
		StringBuffer buf = new StringBuffer("new Double(");
		
		if (value == null || value.trim().length() == 0)
			buf.append("0.0");
		else
			buf.append(value);
		
		buf.append(")");
		return buf.toString();
	}

	private String buildLongSetExpression(String value)
	{
		StringBuffer buf = new StringBuffer("new Long(");
		
		if (value == null || value.trim().length() == 0)
			buf.append("0L");
		else
			buf.append(value);
		
		buf.append(")");
		return buf.toString();
	}
	
	private String buildDateSetExpression(String value)
	{
		StringBuffer buf = new StringBuffer();
		
		if (value == null || value.trim().length() == 0)
			buf.append("null");
		else
			throw new UnsupportedOperationException("Specific values of dates are not currently supported by disable.and.set-value condition.");
		
		return buf.toString();
	}
	
	private String buildBooleanSetExpression(String value)
	{
		if (value == null || !value.trim().toLowerCase().equals("true"))
			return "false";
		else
			return "true";
	}
	
	private String buildStringSetExpression(String value)
	{
		StringBuffer buf = new StringBuffer("\"");
		
		if (value != null)
			buf.append(value);
		
		buf.append("\"");
		return buf.toString();
	}

    public boolean isRowOptionsUnique()
    {
        return rowOptionsUnique;
    }

    public void setRowOptionsUnique(boolean rowOptionsUnique)
    {
        this.rowOptionsUnique = rowOptionsUnique;
    }
}