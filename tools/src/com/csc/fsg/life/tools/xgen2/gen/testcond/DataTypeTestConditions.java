package com.csc.fsg.life.tools.xgen2.gen.testcond;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

/**
 *  This class supports Data Type Test Conditions.
**/
public class DataTypeTestConditions
{
    // Data Type Test COnditions
	private Map<String, List<TestCondition>> m_dataTypeTestConditions = null;

    // Currency Data Type Test Conditions
    private static final String CURR_TD1 = "(Currency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String CURR_ER1 = "Field should have dollar sign in front and decimal. <<PAGE_TITLE>> should process.";
    private static final String CURR_TD2 = "(Currency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 10.2 bytes.";
    private static final String CURR_ER2 = "Should receive IE error.";

    // Date Data Type Test Conditions
    private static final String DATE_TD1 = "(Date) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String DATE_ER1 = "Field should be in mm/dd/yyyy format. <<PAGE_TITLE>> should process.";
    private static final String DATE_TD2  = "(Date) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 6 bytes.";
    private static final String DATE_ER2  = "Should receive error.";

    // Date All Nines Data Type Test Conditions
    private static final String DATE9_TD1 = "(Date-all-nines) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes of all 9's.";
    private static final String DATE9_ER1 = "Field should be in mm/dd/yyyy format. <<PAGE_TITLE>> should process.";
    private static final String DATE9_TD2 = "(Date-all-nines) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> using a current date.";
    private static final String DATE9_ER2 = "Should receive error.";

    // Date Month and Day Data Type Test Conditions
    private static final String DATEMMDD_TD1 = "(Date mm/dd) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String DATEMMDD_ER1 = "Field should be in mm/dd format. <<PAGE_TITLE>> should process.";
    private static final String DATEMMDD_TD2 = "(Date mm/dd) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 8 bytes.";
    private static final String DATEMMDD_ER2 = "Should receive error.";

    // Double Data Type Test Conditions
    private static final String DOUBLE_TD1 = "(Number) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String DOUBLE_ER1 = "Field should have no special format. <<PAGE_TITLE>> should process.";
    private static final String DOUBLE_TD2 = "(Number) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of an alpha character.";
    private static final String DOUBLE_ER2 = "Should receive error.";

    // Effective Date Data Type Test Conditions
    private static final String EFFDT_TD1 = "(Effective Date) Process a <<PAGE_TITLE>> with an Effective Date using <<FIELD_PIC_SIZE>> bytes.";
    private static final String EFFDT_ER1 = "Field should be in mm/dd/yyyy format. <<PAGE_TITLE>> should process.";
    private static final String EFFDT_TD2 = "(Effective Date) Process a <<PAGE_TITLE>> with an Effective Date using 6 bytes.";
    private static final String EFFDT_ER2 = "Should receive error.";

    // Int Data Type Test Conditions
    private static final String INT_TD1 = "(Number) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String INT_ER1 = "Field should have no special format. <<PAGE_TITLE>> should process.";
    private static final String INT_TD2 = "(Number) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of an alpha character.";
    private static final String INT_ER2 = "Should receive error.";

    // Percent Data Type Test Conditions
    private static final String PCT_TD1 = "(Percent) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String PCT_ER1 = "Field should have a percent sign after the percent value. <<PAGE_TITLE>> should process.";
    private static final String PCT_TD2 = "(Percent) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 'greater than <<FIELD_PIC_SIZE>>' bytes.";
    private static final String PCT_ER2 = "Should receive error.";

    // Percent/Amount Data Type Test Conditions
    private static final String PCTAMT_TD1 = "(Percent Currency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> using an valid amount/percent based on the radio button.";
    private static final String PCTAMT_ER1 = "If percent format should have a percent sign; if currency format should have a dollar sign. <<PAGE_TITLE>> should process.";
    private static final String PCTAMT_TD2 = "(Percent Curency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> using an invalid anount/percent based on the radio button.";
    private static final String PCTAMT_ER2 = "Should receive error.";

     // Percent/Amount/unit Data Type Test Conditions
    private static final String PCTAMTUNT_TD1 = "(Percent Currency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> using an valid amount/percent based on the radio button.";
    private static final String PCTAMTUNT_ER1 = "If percent format should have a percent sign; if currency format should have a dollar sign. <<PAGE_TITLE>> should process.";
    private static final String PCTAMTUNT_TD2 = "(Percent Curency) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> using an invalid anount/percent based on the radio button.";
    private static final String PCTAMTUNT_ER2 = "Should receive error.";

    // String Data Type Test Conditions
    private static final String STR_TD1 = "(Text) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String STR_ER1 = "Field should have a no special format. <<PAGE_TITLE>> should process.";
    private static final String STR_TD2 = "(Text) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 'greater than <<FIELD_PIC_SIZE>>' bytes.";
    private static final String STR_ER2 = "Should receive error or not be allowed to enter more than <<FIELD_PIC_SIZE>> bytes.";

    // Timestamp Data Type Test Conditions
    private static final String TIMESTAMP_TD1 = "(Text) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String TIMESTAMP_ER1 = "Field should have a no special format. <<PAGE_TITLE>> should process.";
    private static final String TIMESTAMP_TD2 = "(Text) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 'greater than <<FIELD_PIC_SIZE>>' bytes.";
    private static final String TIMESTAMP_ER2 = "Should receive error or not be allowed to enter more than <<FIELD_PIC_SIZE>> bytes.";

    // Unit Data Type Test Conditions
    private static final String UNIT_TD1 = "(Unit) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of <<FIELD_PIC_SIZE>> bytes.";
    private static final String UNIT_ER1 = "Field should have a no special format. <<PAGE_TITLE>> should process.";
    private static final String UNIT_TD2 = "(Unit) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>> of 'greater than <<FIELD_PIC_SIZE>>' bytes.";
    private static final String UNIT_ER2 = "Should receive error.";

	// File Data Type Test Conditions
	private static final String FILE_TD1 = "(File) Process a <<PAGE_TITLE>> with a <<FIELD_LABEL>>.";
	private static final String FILE_ER1 = "File selection dialog should be displayed; it should allow the user to select and upload a file.";
	
	/**
	 **/
	public DataTypeTestConditions()
	{
        m_dataTypeTestConditions = new HashMap<String, List<TestCondition>>();

        // Currency Data Type
        List<TestCondition> testConditionsCurrency = new ArrayList<TestCondition>();
        testConditionsCurrency.add(new TestCondition(CURR_TD1, CURR_ER1));
        testConditionsCurrency.add(new TestCondition(CURR_TD2, CURR_ER2));
        String dataTypeCurrency = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_CURRENCY);
        m_dataTypeTestConditions.put(dataTypeCurrency, testConditionsCurrency);

        // Date Data Type
        List<TestCondition> testConditionsDate = new ArrayList<TestCondition>();
        testConditionsDate.add(new TestCondition(DATE_TD1, DATE_ER1));
        testConditionsDate.add(new TestCondition(DATE_TD2, DATE_ER2));
        String dataTypeDate = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_DATE);
        m_dataTypeTestConditions.put(dataTypeDate, testConditionsDate);

        // Date All Nines Data Type
        List<TestCondition> testConditionsDateAllNines = new ArrayList<TestCondition>();
        testConditionsDateAllNines.add(new TestCondition(DATE9_TD1, DATE9_ER1));
        testConditionsDateAllNines.add(new TestCondition(DATE9_TD2, DATE9_ER2));
        String dataTypeDateAllNines = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_DATE_9);
        m_dataTypeTestConditions.put(dataTypeDateAllNines, testConditionsDateAllNines);

        // Effective Date Data Type
        List<TestCondition> testConditionsEffectiveDate = new ArrayList<TestCondition>();
        testConditionsEffectiveDate.add(new TestCondition(EFFDT_TD1, EFFDT_ER1));
        testConditionsEffectiveDate.add(new TestCondition(EFFDT_TD2, EFFDT_ER2));
        String dataTypeEffectiveDate = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_DATE_EFFECTIVE);
        m_dataTypeTestConditions.put(dataTypeEffectiveDate, testConditionsEffectiveDate);

        // Date mm/dd Data Type
        List<TestCondition> testConditionsDateMMDD = new ArrayList<TestCondition>();
        testConditionsDateMMDD.add(new TestCondition(DATEMMDD_TD1, DATEMMDD_ER1));
        testConditionsDateMMDD.add(new TestCondition(DATEMMDD_TD2, DATEMMDD_ER2));
        String dataTypeDateMMDD = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_DATE_MMDD);
        m_dataTypeTestConditions.put(dataTypeDateMMDD, testConditionsDateMMDD);

        // Int Data Type
        List<TestCondition> testConditionsInt = new ArrayList<TestCondition>();
        testConditionsInt.add(new TestCondition(INT_TD1, INT_ER1));
        testConditionsInt.add(new TestCondition(INT_TD2, INT_ER2));
        String dataTypeInt = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_INT);
        m_dataTypeTestConditions.put(dataTypeInt, testConditionsInt);

		// Double Data Type
        List<TestCondition> testConditionsDouble = new ArrayList<TestCondition>();
        testConditionsDouble.add(new TestCondition(DOUBLE_TD1, DOUBLE_ER1));
        testConditionsDouble.add(new TestCondition(DOUBLE_TD2, DOUBLE_ER2));
		String dataTypeDouble = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_DOUBLE);
		m_dataTypeTestConditions.put(dataTypeDouble, testConditionsDouble);

        // Percent Data Type
        List<TestCondition> testConditionsPercent = new ArrayList<TestCondition>();
        testConditionsPercent.add(new TestCondition(PCT_TD1, PCT_ER1));
        testConditionsPercent.add(new TestCondition(PCT_TD2, PCT_ER2));
        String dataTypePercent = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_PERCENT);
        m_dataTypeTestConditions.put(dataTypePercent, testConditionsPercent);

        // Percent Amount Data Type
        List<TestCondition> testConditionsPercentAmount = new ArrayList<TestCondition>();
        testConditionsPercentAmount.add(new TestCondition(PCTAMT_TD1, PCTAMT_ER1));
        testConditionsPercentAmount.add(new TestCondition(PCTAMT_TD2, PCTAMT_ER2));
        String dataTypePercentAmount = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_PERCENT_AMOUNT);
        m_dataTypeTestConditions.put(dataTypePercentAmount, testConditionsPercentAmount);

        // Percent Amount unit Data Type
        List<TestCondition> testConditionsPercentAmountUnit = new ArrayList<TestCondition>();
        testConditionsPercentAmountUnit.add(new TestCondition(PCTAMTUNT_TD1, PCTAMTUNT_ER1));
        testConditionsPercentAmountUnit.add(new TestCondition(PCTAMTUNT_TD2, PCTAMTUNT_ER2));
        String dataTypePercentAmountUnit = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_PERCENT_AMOUNT_UNIT);
        m_dataTypeTestConditions.put(dataTypePercentAmountUnit, testConditionsPercentAmountUnit);

        // String Data Type
        List<TestCondition> testConditionsString = new ArrayList<TestCondition>();
        testConditionsString.add(new TestCondition(STR_TD1, STR_ER1));
        testConditionsString.add(new TestCondition(STR_TD2, STR_ER2));
        String dataTypeString = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_STRING);
        m_dataTypeTestConditions.put(dataTypeString, testConditionsString);

        // Unit Data Type
        List<TestCondition> testConditionsUnit = new ArrayList<TestCondition>();
        testConditionsUnit.add(new TestCondition(UNIT_TD1, UNIT_ER1));
        testConditionsUnit.add(new TestCondition(UNIT_TD2, UNIT_ER2));
        String dataTypeUnit = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_UNIT);
        m_dataTypeTestConditions.put(dataTypeUnit, testConditionsUnit);

		// Timestamp Data Type
        List<TestCondition> testConditionsTimestamp = new ArrayList<TestCondition>();
        testConditionsTimestamp.add(new TestCondition(TIMESTAMP_TD1, TIMESTAMP_ER1));
        testConditionsTimestamp.add(new TestCondition(TIMESTAMP_TD2, TIMESTAMP_ER2));
        String dataTypeTimestamp = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_TIMESTAMP);
        m_dataTypeTestConditions.put(dataTypeTimestamp, testConditionsTimestamp);

		// File Data Type
		List<TestCondition> testConditionsFile = new ArrayList<TestCondition>();
		testConditionsFile.add(new TestCondition(FILE_TD1, FILE_ER1));
		String dataTypeFile = FieldSpec.getDataTypeString(FieldSpec.DATATYPE_FILE);
		m_dataTypeTestConditions.put(dataTypeFile, testConditionsFile);
	}

	/**
	   Gets the Map of data type test conditions.
	**/
	public List getDataTypeTestConditions(int dataType)
	{
		return m_dataTypeTestConditions.get(FieldSpec.getDataTypeString(dataType));
	}
}
