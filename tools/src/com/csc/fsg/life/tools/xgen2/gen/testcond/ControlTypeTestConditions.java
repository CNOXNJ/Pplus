package com.csc.fsg.life.tools.xgen2.gen.testcond;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

/**
 *  This class supports Control Type Test Conditions.
**/
public class ControlTypeTestConditions
{
    // Control Type Test Conditions
	private Map<String, List<TestCondition>> m_controlTypeTestConditions = null;

    // Date Control Type Test Conditions
    private static final String DATE_TD1  = "(Date) Verify <<FIELD_LABEL>>.";
    private static final String DATE_ER1  = "If the <<FIELD_LABEL>> field is not read only it should have a calender next to it.";

    // Dropdown Control Type Test Conditions
    private static final String DROPDOWN_TD1  = "(Dropdown) Verify <<FIELD_LABEL>>.";
    private static final String DROPDOWN_ER1  = "<<FIELD_LABEL>> should be a drop down.";

    // List Box Control Type Test Conditions
    private static final String LISTBOX_TD1  = "(Listbox) Verify <<FIELD_LABEL>>.";
    private static final String LISTBOX_ER1  = "<<FIELD_LABEL>> should be a listbox.";
    
    // Shuttle List Box Control Type Test Conditions
    private static final String SHUTTLE_LISTBOX_TD1  = "(Shuttlelistbox) Verify <<FIELD_LABEL>>.";
    private static final String SHUTTLE_LISTBOX_ER1  = "<<FIELD_LABEL>> should be a Shuttle listbox.";

    // Checkbox Control Type Test Conditions
    private static final String CHECKBOX_TD1  = "(Checkbox) Verify <<FIELD_LABEL>>.";
    private static final String CHECKBOX_ER1  = "<<FIELD_LABEL>> should be a checkbox.";
    private static final String CHECKBOX_TD2  = "(Checkbox) Process 2 <<PAGE_TITLE>>. The first with the checkbox checked and the second unchecked.";
    private static final String CHECKBOX_ER2  = "<<FIELD_LABEL>> has an N if the checkbox was unchecked and a Y if the checkbox was checked when the trx was processed.";

    // Radio Control Type Test Conditions
    private static final String RADIO_TD1  = "(Radio) Verify <<FIELD_LABEL>>.";
    private static final String RADIO_ER1  = "<<FIELD_LABEL>> should be radio buttons.";

    // Text Control Type Test Conditions
    private static final String TEXT_TD1  = "(Text) Verify <<FIELD_LABEL>>.";
    private static final String TEXT_ER1  = "<<FIELD_LABEL>> should be a text box.";
    private static final String TEXTAREA_TD1  = "(Text Area) Verify <<FIELD_LABEL>>.";
    private static final String TEXTAREA_ER1  = "<<FIELD_LABEL>> should be text area.";

    // Zip Code Control Type Test Conditions
    private static final String ZIPCODE_TD1  = "(Zipcode) Verify <<FIELD_LABEL>>.";
    private static final String ZIPCODE_ER1  = "<<FIELD_LABEL>> should be a zip code.";
    
    //Generic Field Name Expected Result
    private static final String FIELDNAME_ER  = " The Field Name should be correct.";

    //Generic Default Value Expected Result
    private static final String DEFAULT_ER  = " The Default Value should be <<DEFAULT_VALUE>>.";

    /**
	 **/
	public ControlTypeTestConditions(boolean isInqChgTrx, boolean isInqOnlyTrx)
	{
        m_controlTypeTestConditions = new HashMap<String, List<TestCondition>>();

        // if default values are to be excluded, don't populate the default String
        String defaultString = "";
        if ((!isInqChgTrx)
		&&  (!isInqOnlyTrx))
            defaultString = DEFAULT_ER;

        // Text Control Type
        List<TestCondition> testConditionsText = new ArrayList<TestCondition>();
        testConditionsText.add(new TestCondition(TEXT_TD1, TEXT_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeText = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_TEXT);
        m_controlTypeTestConditions.put(controlTypeText, testConditionsText);

		// File Upload Control Type
		List<TestCondition> testConditionsFile = new ArrayList<TestCondition>();
        testConditionsFile.add(new TestCondition(TEXT_TD1, TEXT_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeFile = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_FILE_UPLOAD);
        m_controlTypeTestConditions.put(controlTypeFile, testConditionsFile);

        // Text Area Control Type
        List<TestCondition> testConditionsTextArea = new ArrayList<TestCondition>();
        testConditionsTextArea.add(new TestCondition(TEXTAREA_TD1, TEXTAREA_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeTextArea = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_TEXTAREA);
        m_controlTypeTestConditions.put(controlTypeTextArea, testConditionsTextArea);

        // Dropdown Control Type
        List<TestCondition> testConditionsDropdown = new ArrayList<TestCondition>();
        testConditionsDropdown.add(new TestCondition(DROPDOWN_TD1, DROPDOWN_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeDropdown = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_DROPDOWN);
        m_controlTypeTestConditions.put(controlTypeDropdown, testConditionsDropdown);

        // List box Control Type
        List<TestCondition> testConditionsListbox = new ArrayList<TestCondition>();
        testConditionsListbox.add(new TestCondition(LISTBOX_TD1, LISTBOX_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeListbox = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_LISTBOX);
        m_controlTypeTestConditions.put(controlTypeListbox, testConditionsListbox);
        
        // Shuttle List box Control Type
        List testConditionsShuttleListBox = new ArrayList();
        testConditionsShuttleListBox.add(new TestCondition(SHUTTLE_LISTBOX_TD1, SHUTTLE_LISTBOX_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeShuttleListBox = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_SHUTTLE_LISTBOX);
        m_controlTypeTestConditions.put(controlTypeShuttleListBox, testConditionsShuttleListBox);

        // Date Control Type
        List<TestCondition> testConditionsDate = new ArrayList<TestCondition>();
		if (isInqOnlyTrx)
			testConditionsDate.add(new TestCondition(DATE_TD1, FIELDNAME_ER + defaultString));
		else
			testConditionsDate.add(new TestCondition(DATE_TD1, DATE_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeDate = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_DATE);
        m_controlTypeTestConditions.put(controlTypeDate, testConditionsDate);

        // Radio Control Type
        List<TestCondition> testConditionsRadio = new ArrayList<TestCondition>();
        testConditionsRadio.add(new TestCondition(RADIO_TD1, RADIO_ER1));
        String controlTypeRadio = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_RADIO);
        m_controlTypeTestConditions.put(controlTypeRadio, testConditionsRadio);

        // Check box Control Type
        List<TestCondition> testConditionsCheckbox = new ArrayList<TestCondition>();
        testConditionsCheckbox.add(new TestCondition(CHECKBOX_TD1, CHECKBOX_ER1 + FIELDNAME_ER + defaultString));
        testConditionsCheckbox.add(new TestCondition(CHECKBOX_TD2, CHECKBOX_ER2));
        String controlTypeCheckbox = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_CHECKBOX);
        m_controlTypeTestConditions.put(controlTypeCheckbox, testConditionsCheckbox);
        
        // Zip code Control Type
        List<TestCondition> testConditionsZipcode = new ArrayList<TestCondition>();
        testConditionsZipcode.add(new TestCondition(ZIPCODE_TD1, ZIPCODE_ER1 + FIELDNAME_ER + defaultString));
        String controlTypeZipcode = FieldSpec.getControlTypeString(FieldSpec.CONTROLTYPE_ZIPCODE);
        m_controlTypeTestConditions.put(controlTypeZipcode, testConditionsZipcode);
	}

	/**
	   Gets the Map of control type test conditions.
	**/
	public List getControlTypeTestConditions(int controlType)
	{
		return m_controlTypeTestConditions.get(FieldSpec.getControlTypeString(controlType));
	}
}
