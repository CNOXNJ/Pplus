package com.csc.fsg.life.tools.xgen2.gen.testcond;

import java.io.File;
import java.util.*;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.ITemplate;
import com.csc.fsg.life.tools.xgen2.common.VelocityTemplate;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.model.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;


public class TestConditionsGenerator
    extends AbstractCodeGenerator
{
    // Replacement Literals
    private static final String TRX_CODE1         = "<<TRX_CODE1>>";
    private static final String ERROR_ID          = "<<ERROR_ID>>";
    private static final String ERROR_TEXT        = "<<ERROR_TEXT>>";
    private static final String PRODUCT_CODE      = "<<PRODUCT_CODE>>";
    private static final String NAVIGATION        = "<<NAVIGATION>>";
    private static final String SPEC_NAME_LITERAL = "<<SPEC_NAME_LITERAL>>";
    private static final String TRX_HISTORY_TEXT  = "<<TRX_HISTORY_TEXT>>";
    private static final String DISABLE_TYPE      = "<<DISABLE_TYPE>>";
    private static final String DISABLE_INFO      = "<<DISABLE_INFO>>";
    private static final String DISABLE_TEXT      = "<<DISABLE_TEXT>>";
    private static final String DISABLE_MESSAGE   = "<<DISABLE_MESSAGE>>";
    private static final String SPEC_TECH_CONSID  = "<<SPEC_TECH_CONSID>>";
    private static final String FIELD_TYPE        = "<<FIELD_TYPE>>";
    private static final String FIELD_LABEL       = "<<FIELD_LABEL>>";
    private static final String FIELD_PIC_SIZE    = "<<FIELD_PIC_SIZE>>";
    private static final String DEFAULT_VALUE     = "<<DEFAULT_VALUE>>";
    private static final String ALLOWABLE_VALUES  = "<<ALLOWABLE_VALUES>>";
    private static final String TABLE_DATE        = "<<TABLE_DATE>>";
    private static final String TABLE_NAME        = "<<TABLE_NAME>>";
    private static final String TABLE_FIELD       = "<<TABLE_FIELD>>";
    private static final String TABLE_VALUE       = "<<TABLE_VALUE>>";
    private static final String COND_ACTION       = "<<COND_ACTION>>";
    private static final String COND_VALUE        = "<<COND_VALUE>>";
    private static final String COND_FIELD        = "<<COND_FIELD>>";
    private static final String COND_ALLOW_VALUES = "<<COND_ALLOW_VALUES>>";
    private static final String COND_TARGET_VALUE = "<<COND_TARGET_VALUE>>";
    private static final String BUTTON_LABEL      = "<<BUTTON_LABEL>>";
    private static final String BUTTON_DESC       = "<<BUTTON_DESC>>";
    private static final String CUSTOM_COND       = "<<CUSTOM_COND>>";
    private static final String PAGE_TITLE        = "<<PAGE_TITLE>>";
    private static final String BOOKMARK_LABEL    = "<<BOOKMARK_LABEL>>";
    private static final String BOOKMARK_TARGET   = "<<BOOKMARK_TARGET>>";
    private static final String OCCURS_GROUP_NAME = "<<OCCURS_GROUP_NAME>>";
    private static final String OCCURS_NUMBER     = "<<OCCURS_NUMBER>>";
    private static final String SUSPEND_CODE      = "<<SUSPEND_CODE>>";
    private static final String FIELD_TECH_CONSID = "<<FIELD_TECH_CONSID>>";

    // Special Creation of multiple Test Conditions
    private static final String SPL_TRX_CODE = "<SPL_TRX_CODE>";

    // Data Type Test Conditions
	private DataTypeTestConditions dataTypesTC;

    // Control Type Test Conditions
	private ControlTypeTestConditions controlsTC;

    // Replacement Values
	private Map m_replacementValues = null;

    // Test Condition Elements
    private static final String priority    = "H";
    private String testPlanGroup;
    private String tester;
    private String trxCode = "";
    private String prodCode;
    private String productCode;
    private String specNameLiteral;
    private boolean isInqChgTrx = false;
    private boolean isInqOnlyTrx = false;
    private boolean isComponent = false;

    // List of Trx Codes for Use Case
    private List<String> trxCodes = new ArrayList<String>();

    // Generic System Testing Test Conditions
    private static final String SYSTST_TD  = "Is this test plan ready for system testing?";
    private static final String SYSTST_ER  = "This test plan has been peer reviewed, distributed to client and signed off.";

    // Error Messages Test Conditions
    private static final String ERROR_TD  = "Create the situation to receive error <<ERROR_ID>> - <<ERROR_TEXT>>.";
    private static final String ERROR_FIELDLEVEL_TD = "Create the situation to receive error <<ERROR_ID>> - <<ERROR_TEXT>> on the <<FIELD_LABEL>> field.";
    private static final String ERROR_REGULAR_ER = "<<ERROR_ID>> should be received on the page.";
    private static final String ERROR_JBO_ER = "<<ERROR_ID>> should not be received, page will return error upon submit/process.";
    private static final String ERROR_IE_ER  = "IE error should be received on the page. <<ERROR_ID>> should not be received.";

    // UseCase Technical Considerations Section Test Conditions
    private static final String TECHCONS_TD  = "Access <<SPEC_NAME_LITERAL>> page and <<SPEC_TECH_CONSID>>.";
    private static final String TECHCONS_ER  = "<<SPEC_TECH_CONSID>>.";
    private static final String TECHCONS_TDSP = "Process a <<SPEC_NAME_LITERAL>>.";
    private static final String TECHCONS_ERSP = "Special technical consideration(s) exist, see business specification for specific testing requirement.";

    // FieldLevel Technical Notes Section Test Conditions
    private static final String FLTECHNOTE_TD  = "Access <<FIELD_LABEL>> field on <<PAGE_TITLE>> page and verify, <<FIELD_TECH_CONSID>>, field level technical note.";
    private static final String FLTECHNOTE_ER  = "<<FIELD_TECH_CONSID>>.";
    private static final String FLTECHNOTE_TDSP = "Access the <<PAGE_TITLE>> page and verify special field level tech consideration(s) on <<FIELD_LABEL>>.";
    private static final String FLTECHNOTE_ERSP = "Special field level technical consideration(s) exist on <<FIELD_LABEL>>, see business specification for specific testing requirement.";

    // Data Section Event Disabling Test Conditions
    private static final String EVTDISABLE_TD  = "Attempt to access the <<SPEC_NAME_LITERAL>> page with a <<DISABLE_TYPE>> <<DISABLE_INFO>> <<DISABLE_TEXT>>.";
    private static final String EVTDISABLE_ER  = "Page does not display. Get message <<DISABLE_MESSAGE>>.";

    // Data Section Ocurrence Test Conditions
    private static final String OCCUR_TD  = "Access the <<SPEC_NAME_LITERAL>> page. Look at the <<OCCURS_GROUP_NAME>> table.";
    private static final String OCCUR_ER  = "Number of occurrences is <<OCCURS_NUMBER>>.";

    // Data Section Read Only Test Conditions
    private static final String DATA_READONLY_TD = "Access the <<PAGE_TITLE>> page and attempt to enter a value into <<FIELD_LABEL>> field.";
    private static final String DATA_READONLY_ER = "A value cannot be entered into <<FIELD_LABEL>> as the field is read only.";
    private static final String DATA_READONLY_ERN  = "The data of the <<FIELD_LABEL>> field can be modified and the data is passed through upon submit/process.";

    // Data Section Inquiry/Change and Inquiy Transaction Test Conditions
    private static final String DATA_INQCHG_TD = "Access the <<PAGE_TITLE>> page.";
    private static final String DATA_INQCHG_ER = "Verify that all fields have the correct value displayed. The values should be the same as the VTG-1 <<PAGE_TITLE>> screen.";

    // Data Allowable Values Section Test Conditions
    private static final String DATA_ALLOWVALUES_TD  = "Access the <<PAGE_TITLE>> page and view <<FIELD_LABEL>>.";
    private static final String DATA_ALLOWVALUES_ER  = "The allowable values for <<FIELD_LABEL>> should be <<ALLOWABLE_VALUES>>.";
    private static final String DATA_ALLOWVALUES_TDCT = "(Core Table) Access the <<PAGE_TITLE>> page and view <<FIELD_LABEL>>.";
    private static final String DATA_ALLOWVALUES_ERCT = "The allowable values for <<FIELD_LABEL>> are obtained from table <<TABLE_NAME>> field <<TABLE_FIELD>> using <<TABLE_DATE>> effective date and displayed as core.";
    private static final String DATA_ALLOWVALUES_TDDT = "(Display Table) Access the <<PAGE_TITLE>> page and view <<FIELD_LABEL>>.";
    private static final String DATA_ALLOWVALUES_ERDT = "The allowable values for <<FIELD_LABEL>> are obtained from table <<TABLE_NAME>> field <<TABLE_FIELD>> using <<TABLE_DATE>> effective date and displayed as display.";

    // Data Conditions Section Test Conditions
    private static final String DATA_CONDITIONS_TD = "(Condition) Process a <<PAGE_TITLE>> with a <<COND_VALUE>> <<FIELD_LABEL>>.";
    private static final String DATA_CONDITIONS_ER = "The <<COND_FIELD>> should be <<COND_ACTION>>.";
    private static final String DATA_CONDITIONS_ERWT = "The <<COND_FIELD>> should be <<COND_ACTION>> with <<COND_TARGET_VALUE>>.";
    private static final String DATA_CONDITIONS_TDPC  = "(Policy Condition) Process a <<PAGE_TITLE>> on a policy with <<COND_FIELD>> <<COND_VALUE>>.";
    private static final String DATA_CONDITIONS_ERPC  = "The <<FIELD_LABEL>> should be <<COND_ACTION>>.";
    private static final String DATA_CONDITIONS_TDPCA = "(Policy Condition with allowable value attribute) Process a <<PAGE_TITLE>> on a policy with <<COND_FIELD>> <<COND_VALUE>>.";
    private static final String DATA_CONDITIONS_ERPCA = "The <<COND_ALLOW_VALUES>> should be <<COND_ACTION>> on the <<FIELD_LABEL>>.";
    private static final String DATA_CONDITIONS_TDPCT = "(Policy Condition with target value attribute) Process a <<PAGE_TITLE>> with <<COND_FIELD>> <<COND_VALUE>>.";
    private static final String DATA_CONDITIONS_ERPCT = "The <<FIELD_LABEL>> should be <<COND_ACTION>> with a value of <<COND_TARGET_VALUE>> in the field.";
    private static final String DATA_CONDITIONS_TDTC  = "(Table Condition) Process a <<PAGE_TITLE>> on a policy with <<TABLE_VALUE>> in the <<TABLE_FIELD>> in table <<TABLE_NAME>>.";
    private static final String DATA_CONDITIONS_ERTC  = "The <<FIELD_LABEL>> should be <<COND_ACTION>>.";
    private static final String DATA_CONDITIONS_TDTCA = "(Table Condition with allowable value attribute) Process a <<PAGE_TITLE>> on a policy with <<TABLE_VALUE>> in <<TABLE_FIELD>> in table <<TABLE_NAME>>.";
    private static final String DATA_CONDITIONS_ERTCA = "The <<COND_ALLOW_VALUES>> should be <<COND_ACTION>> on the <<FIELD_LABEL>>.";
    private static final String DATA_CONDITIONS_TDTCT = "(Table Condition with target value attribute) Process a <<PAGE_TITLE>> on a policy with <<TABLE_VALUE>> in table <<TABLE_NAME>>.";
    private static final String DATA_CONDITIONS_ERTCT = "The <<FIELD_LABEL>> should be <<COND_ACTION>> with a value of <<COND_TARGET_VALUE>> in the field.";
    private static final String DATA_CONDITIONS_TDCC  = "(Custon Condition) Process a <<PAGE_TITLE>> and view the custom condition on <<FIELD_LABEL>>.";
    private static final String DATA_CONDITIONS_ERCC  = "Verify custom conditon works.";

    // Presentation Page Presentation Test Conditions
    private static final String PRESPAGE_PRESENTATION_TD = "Access the <<PAGE_TITLE>> page.";
    private static final String PRESPAGE_PRESENTATION_ER = "Verify the page looks EXACTLY like the HTML page.";

    // Presentation Page Reset Section Test Conditions
    private static final String PRESPAGE_RESET_TD  = "Access the <<PAGE_TITLE>> page, enter data into all enterable fields and click Reset.";
    private static final String PRESPAGE_RESET_ER  = "Page initializes all fields to same as when the page was first entered.";
    private static final String PRESPAGE_RESET_TDN = "Access the <<PAGE_TITLE>> page and attempt to click Reset.";
    private static final String PRESPAGE_RESET_ERN = "The Reset option is disabled.";

    // ShortCut Section Test Conditions
    private static final String SHORTCUT_TD = "Access the <<SPEC_NAME_LITERAL>> page and click the <<SHORTCUT_NAME>> tab.";
    private static final String SHORTCUT_CURRENT_ER  = "The <<SPEC_NAME_LITERAL>> page remains displayed with no action taken.";
    private static final String SHORTCUT_ENABLED_ER  = "The <<SHORTCUT_NAME>> page is displayed.";
    private static final String SHORTCUT_DISABLED_ER = "The <<SHORTCUT_NAME>> tab is Disabled and the new Page is not displayed.";

    // Presentation Group Button Test Conditions
    private static final String PRESGRP_BUTTON_TD = "(Button) Access the <<PAGE_TITLE>> Page, enter data to test the <<BUTTON_LABEL>> button and click the <<BUTTON_LABEL>> button.";
    private static final String PRESGRP_BUTTON_ER = "<<BUTTON_DESC>>.";
    private static final String PRESGRP_BUTTON_TDCC = "(Button) Access the <<PAGE_TITLE>> Page, enter data to test the Custom Condition of the <<BUTTON_LABEL>> button and click the <<BUTTON_LABEL>> button.";
    private static final String PRESGRP_BUTTON_ERCC = "When clicked this button will <<CUSTOM_COND>>.";

    // Presentation Group Total Section Test Conditions
    private static final String PRESGRP_TOTAL_TD = "(Total) Process a <<PAGE_TITLE>> that will produce data for the <<FIELD_LABEL>>.";
    private static final String PRESGRP_TOTAL_ER = "<<FIELD_LABEL>> <<FIELD_TYPE>>s correctly. The format is also correct.";

    // Presentation Group Bookmark Section Test Conditions
    private static final String PRESGRP_BOOKMARK_TD = "(Bookmark) Access the <<PAGE_TITLE>> page and click the <<BOOKMARK_LABEL>> bookmark.";
    private static final String PRESGRP_BOOKMARK_ER = "Bookmark takes the user to the <<BOOKMARK_TARGET>> section of the page.";

    // Performance Test Conditions
    private static final String PERFORMANCE_TDA = "Access the <<SPEC_NAME_LITERAL>> page.";
    private static final String PERFORMANCE_ERA = "Should take no more than 5 seconds to display.";
    private static final String PERFORMANCE_TDB = "Process a <<SPEC_NAME_LITERAL>> by clicking Submit/Process.";
    private static final String PERFORMANCE_ERB = "Should take no more than 5 seconds to process.";
    private static final String PERFORMANCE_TDC = "Process a <<SPEC_NAME_LITERAL>> realtime.";
    private static final String PERFORMANCE_ERC = "Should take no more than 5 seconds to complete.";

	// Special Dropdown Expected Result which utilizes a table access with no blank allowed
    private static final String TBLDRPDWNOBLNK = "the first value in the dropdown if required, otherwise blank";

	// Special User Area field test condition
    private static final String USERAREA_TD = "(Text) Process a <<SPEC_NAME_LITERAL>> using all 10 lines of User Area.";
    private static final String USERAREA_ER = "All lines should be 30 bytes and should be passed to the backend.";

    public TestConditionsGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

	/**
	 **/
	public void generate(UseCaseSpec cspec, AbstractCodeGenerator genShell)
		throws GenException
	{
		generateTestConditions(cspec, genShell);
	}

	/**
	 **/
	protected void generateTestConditions(UseCaseSpec cspec,
									      AbstractCodeGenerator genShell)
		throws GenException
	{
    	genShell.bumpNumGenerateRequests();
        String target;
        String template = "TestConditions";

        // setup specification data
        testPlanGroup = cspec.getNameSpecNumber();
        prodCode = cspec.getProductCode();
		if (prodCode.equalsIgnoreCase("U"))
			productCode = "U*";
        else
			productCode = prodCode;

        tester = parseAuthor(cspec.getAuthor().trim());
        specNameLiteral = cspec.getNameLiteral();

        // determine if this is a Component or a Trx Spec
        // this is not the best approach but it will indicate this is not a trx
        if (cspec.getTopLevelMenuItem() == null) {
            isComponent = true;
            // for Component the target file will be the Spec Name Plus the text Component
            target = capitalizeFirstChar(cspec.getName()) + "Component-" + template;
            // for Component utilize the following text as the trx code in test conditions
            trxCodes.add(cspec.getNameLiteral());
        }
        else {
            // set up the target file to be the spec name plus the template name
            String testNum = cspec.getNameSpecNumber();
            if ((testNum == null)
            || (testNum.trim().length() == 0))
                testNum = cspec.getName();
            target = capitalizeFirstChar(testNum) + "-" + template;
            int commaIdx;
            // build the trx list to be utilized in the creation of test
            String trxCodeList = cspec.getTrxCode();
			String parsedTrxCode = "";
			if (trxCodeList == null) trxCodeList = "";
            while (trxCodeList.length() > 0) {
				trxCodeList = trxCodeList.trim();
                commaIdx = trxCodeList.trim().indexOf(",");
                if (commaIdx == -1) {
                    trxCode = trxCode + trxCodeList.trim();
                    trxCodes.add(trxCodeList.trim());
                    trxCodeList = "";
                }
                else {
                    parsedTrxCode = trxCodeList.substring(0, commaIdx);
                    trxCodes.add(parsedTrxCode);
                    trxCode = trxCode + parsedTrxCode.concat(" & ");
                    trxCodeList = trxCodeList.substring(commaIdx + 1);
                }
            }
        }

        // remove any slashes that will affect the file location
        target = target.replace('/','-');

        // load in replacement data
        m_replacementValues = new HashMap();
        m_replacementValues.put(PRODUCT_CODE, productCode);
        m_replacementValues.put(SPEC_NAME_LITERAL, specNameLiteral);

		if (trxCodes.size() > 0)
			m_replacementValues.put(TRX_CODE1, trxCodes.get(0));
		else
			m_replacementValues.put(TRX_CODE1, "<inquiry-only>");

        if (!isComponent) {
            String navigation = cspec.getTopLevelMenuItem().replace('.','-') + '-' +
                                cspec.getMenuItem();
            navigation = cspec.getTopLevelMenuItem().replace('.','-') + '-' +
                         cspec.getMenuItem();
            m_replacementValues.put(NAVIGATION, navigation);

            String trxHistoryText = cspec.getTHDescription();
			if (trxHistoryText == null) trxHistoryText = "";
            // remove extraneous comments, just need field names
            if (trxHistoryText.indexOf(" are ") != -1)
                trxHistoryText = trxHistoryText.substring(0, trxHistoryText.indexOf(" are "));
            m_replacementValues.put(TRX_HISTORY_TEXT, trxHistoryText);
        }

        // Set inquiry and inquiry\change transaction indicators
		if (cspec.isInquiryEvent()) {
			if (cspec.isUpdateEvent())
				isInqChgTrx = true;
			else
				isInqOnlyTrx = true;
		}

        // Data Type Test Conditions
        dataTypesTC = getDataTypeTestConditionsInstance();

        // Control Type Test Conditions
        controlsTC = getControlTypeTestConditionsInstance(isInqChgTrx, isInqOnlyTrx);

        // String Buffer that retains all Test Conditions for Use Case
        StringBuffer testConditions = new StringBuffer();

        if (!isComponent) {
            //Generate generic system test Test Condition
            createTestCondition(testConditions, "Test Plan Readiness", SYSTST_TD, SYSTST_ER);

            // generate Use Case Section Test Conditions
			generateUseCaseTC(isInqOnlyTrx, testConditions, cspec);

       		// generate Specific Processing Section Test Conditions
            generateSpecificProcessingTC(testConditions, cspec);

       		// generate Special Considerations Section Test Conditions
            generateSpecialConsiderationsTC(testConditions, cspec);

       		// generate Data Section Test Conditions
            generateEventDisableTC(testConditions, cspec);

        }

        // process each page
        Iterator pages = cspec.getPresentationSpec().getPages().iterator();
        while (pages.hasNext()) {
            PageSpec pspec = (PageSpec) pages.next();

            if (isComponent)
                // if this is a component utilize the spec name as the page title
                m_replacementValues.put(PAGE_TITLE, specNameLiteral);
            else
                // utilize the name of the page spec as the title
                m_replacementValues.put(PAGE_TITLE, pspec.getName());

            // Generic Page Message
            createTestCondition(testConditions, "Page Display", PRESPAGE_PRESENTATION_TD, PRESPAGE_PRESENTATION_ER);

            if (!isComponent)
                // generate Presentation Page Section Test Conditions
                generatePresentationPageTC(pspec, testConditions, cspec, genShell);

            // Generic Inquiry/Change - Inquiry Trx Test Condition
            if (isInqChgTrx
			||  isInqOnlyTrx)
                createTestCondition(testConditions, "Inquiry-Change", DATA_INQCHG_TD, DATA_INQCHG_ER);

            Iterator pGroupsIter = pspec.getPgroups().iterator();
            while (pGroupsIter.hasNext()) {
                PresentationGroupSpec pgspec = (PresentationGroupSpec) pGroupsIter.next();
                generatePresentationGroup(pgspec, testConditions, cspec, genShell);
            }

            m_replacementValues.remove(PAGE_TITLE);
        }

   		if (!isComponent)
            // generate Performance Test Conditions
            generatePerformanceTC(testConditions, cspec, genShell);

        try	{
            String templateName = _templateDir + File.separator + template + ".vm";
            ITemplate te = new VelocityTemplate(velocityEngine, templateName);
            te.replace("testConditions", testConditions.toString());

            String outputDir = this.getTstCondOutputDir();
            if (isDebug())
                System.out.println("     " + outputDir);
            File saveFile = new File(outputDir + File.separator + target + ".xls");
            te.save(saveFile, true);
        }
        catch (Exception e) {
                reportGenFailure(target, e);
        }

        genShell.bumpNumGenerated();
    }

	/**
     * Generates all the Test Conditions for the Overall Use Case
	 **/
	private void generateUseCaseTC(boolean isInqOnlyTrx,
                                   StringBuffer testConditions,
                                   UseCaseSpec cspec)
     throws GenException
    {
        // generalization to allow project's Specific Processing Section Test Conditions
        generateProjectUseCaseTC(isInqOnlyTrx, testConditions, cspec);
    }

	/**
     * Allows generalization to each project to Generates project's Use Case Section Test Conditions
	 **/
	protected void generateProjectUseCaseTC(boolean isInqOnlyTrx,
                                            StringBuffer testConditions,
                                            UseCaseSpec cspec)
    throws GenException
    {
    }

	/**
     * Generates all the Test Conditions for the Specific Processing section
	 **/
	private void generateSpecificProcessingTC(StringBuffer testConditions,
                                              UseCaseSpec cspec)
    throws GenException
    {
        // generalization to allow project's Specific Processing Section Test Conditions
        generateProjectSpecificProcessingTC(testConditions, cspec);

        // Specific Page Errors
        if (cspec.getPageErrorCodes() != null) {
            Iterator<ErrorSpec> errorCodesIter = cspec.getPageErrorCodes().iterator();
            errorMessagesTC(testConditions, "Page Error", errorCodesIter, false);
        }
    }

	/**
     * Allows generalization to each project to Generates project's Specific Processing Section Test Conditions
	 **/
	protected void generateProjectSpecificProcessingTC(StringBuffer testConditions,
                                                       UseCaseSpec cspec)
    throws GenException
    {
    }

	/**
     * Generates all the Test Conditions for the Special Considerations section
	 **/
	private void generateSpecialConsiderationsTC(StringBuffer testConditions,
                                                 UseCaseSpec cspec)
    throws GenException
    {
        // Special Technical Considerations
        if (cspec.getSpecTechConsids() != null) {
            String specTechConsid;
            Iterator<String> specTechConsidIter = cspec.getSpecTechConsids().iterator();
            while (specTechConsidIter.hasNext()) {
          		specTechConsid = specTechConsidIter.next();
                // don't generate test condition if it contains Status Type Code text
                if (specTechConsid.indexOf("Status Type Code") == -1) {
                    m_replacementValues.put(SPEC_TECH_CONSID, specTechConsid);
                    createTestCondition(testConditions, "Technical Consideration", TECHCONS_TD, TECHCONS_ER);
                    m_replacementValues.remove(SPEC_TECH_CONSID);
                }
            }
        }

        // Additional Special Technical Considerations
        if (cspec.getAddlTechConsidsExist())
            createTestCondition(testConditions, "Technical Consideration", TECHCONS_TDSP, TECHCONS_ERSP);
    }

	/**
     * Generates all the Test Conditions for field level Technical Notes
	 **/
	private void generateFieldTechnicalNotesTC(StringBuffer testConditions,
                                          FieldSpec fspec)
    throws GenException
    {
        // Technical Notes
        if (fspec.getTechNotes() != null) {
            String techNote;
            Iterator<String> techNotesIter = fspec.getTechNotes().iterator();
            while (techNotesIter.hasNext()) {
          		techNote = techNotesIter.next();
                m_replacementValues.put(FIELD_TECH_CONSID, techNote);
                createTestCondition(testConditions, "Technical Note", FLTECHNOTE_TD, FLTECHNOTE_ER);
                m_replacementValues.remove(FIELD_TECH_CONSID);
            }
        }

        // Additional Field Level Technical Notes Exist
        if (fspec.getAddlTechNotesExist())
            createTestCondition(testConditions, "Technical Note", FLTECHNOTE_TDSP, FLTECHNOTE_ERSP);
    }

	/**
     * Generates all the Test Conditions for the Performance
	 **/
	private void generatePerformanceTC(StringBuffer testConditions,
                                                 UseCaseSpec cspec,
                                                 AbstractCodeGenerator genShell)
    throws GenException
    {
        // Page display performance
        createTestCondition(testConditions, "Page Performance", PERFORMANCE_TDA, PERFORMANCE_ERA);

        // Data Collect performance
        if ((cspec.getDCApplicable())
		&&  (!isInqOnlyTrx))
            createTestCondition(testConditions, "Page Performance", PERFORMANCE_TDB, PERFORMANCE_ERB);

        // Realtime performance
        if (!isInqOnlyTrx)
			createTestCondition(testConditions, "Page Performance", PERFORMANCE_TDC, PERFORMANCE_ERC);
    }

	/**
     * Generates all the Test Conditions for the Event Disabling Conditions
	 **/
	private void generateEventDisableTC(StringBuffer testConditions,
                                        UseCaseSpec cspec)
    throws GenException
    {
        // Event Disabling
        EventCond eventCond;
        DataSpec dataSpec = cspec.getDataSpec();
        Iterator<Object> condIter = dataSpec.getConditions().iterator();
        while (condIter.hasNext()) {
			eventCond = (EventCond) condIter.next();
			if (eventCond instanceof ObjectEventCondBase
			||  eventCond instanceof TableEventCondBase) {
                if (eventCond instanceof ObjectEventCondBase) {
                    ObjectEventCondBase peCond = (ObjectEventCondBase) eventCond;
                    m_replacementValues.put(DISABLE_TYPE, "Policy");
                    ObjectFieldRef objectFieldRef = peCond.getObjectFieldRef();
                    m_replacementValues.put(DISABLE_INFO, objectFieldRef.getObjectFieldName());
                    m_replacementValues.put(DISABLE_TEXT, peCond.getValue().toString());
                    m_replacementValues.put(DISABLE_MESSAGE, peCond.getMessage());
                }
                else if (eventCond instanceof TableEventCondBase) {
                    TableEventCondBase teCond = (TableEventCondBase) eventCond;
                    m_replacementValues.put(DISABLE_TYPE, "Table");
                    TableRef tableRef = teCond.getTableRef();
                    m_replacementValues.put(DISABLE_INFO, tableRef.getNumber());
                    m_replacementValues.put(DISABLE_TEXT, teCond.getValue().toString());
                    m_replacementValues.put(DISABLE_MESSAGE, teCond.getMessage());
                }
                createTestCondition(testConditions, "Event Disabling", EVTDISABLE_TD, EVTDISABLE_ER);
                m_replacementValues.remove(DISABLE_TYPE);
                m_replacementValues.remove(DISABLE_INFO);
                m_replacementValues.remove(DISABLE_TEXT);
                m_replacementValues.remove(DISABLE_MESSAGE);
            }
        }
    }

    /**
     * Allows generalization on whether to generate shortcut Test COnditions
	 **/
    protected boolean includeShortCutTC()
    {
        return true;
    }

    /**
     * Generates all the Test Conditions for a Presentation Page
	 **/
	private void generatePresentationPageTC(PageSpec pspec,
                                            StringBuffer testConditions,
                                            UseCaseSpec cspec,
                                            AbstractCodeGenerator genShell)
    throws GenException
    {
        // generalization to allow project specific Presentation Page Section Test Conditions
        generateProjectPresentationPageTC(pspec, testConditions, cspec, genShell);

        // Reset
        if (pspec.getReset())
            createTestCondition(testConditions, "Reset", PRESPAGE_RESET_TD, PRESPAGE_RESET_ER);
        else
            createTestCondition(testConditions, "Reset", PRESPAGE_RESET_TDN, PRESPAGE_RESET_ERN);
    }

	/**
     * Allows generalization to each project to Generates project specific Presentation Page Section Test Conditions
	 **/
	protected void generateProjectPresentationPageTC(PageSpec pspec,
                                                   StringBuffer testConditions,
                                                   UseCaseSpec cspec,
                                                   AbstractCodeGenerator genShell)
    throws GenException
    {
    }

    /**
     * Generates all the Test Conditions for the Data section
	 **/
	private void generatePresentationGroup(PresentationGroupSpec pgspec,
                                           StringBuffer testConditions,
                                           UseCaseSpec cspec,
                                           AbstractCodeGenerator genShell)
    throws GenException
    {
        // Generate occurrence test condition if occurences > 1
        if (pgspec.isCollection()) {
            m_replacementValues.put(OCCURS_GROUP_NAME, pgspec.getName());
            m_replacementValues.put(OCCURS_NUMBER, Integer.toString(pgspec.getNumRows()));
            createTestCondition(testConditions, "Occurrence", OCCUR_TD, OCCUR_ER);
            m_replacementValues.remove(OCCURS_GROUP_NAME);
            m_replacementValues.remove(OCCURS_NUMBER);
        }

		// Generate a specific test condition if Presentation Group defines a User Area
		if ((pgspec.getLabel() != null)
		&&  (pgspec.getLabel().indexOf("User Area") >= 0)) {
            createTestCondition(testConditions, "User Area", USERAREA_TD, USERAREA_ER);
		}
		else {
			// Iterate through all Fields of Presentation Group
			Iterator fields = pgspec.getAllFieldsInLayoutOrder(false,false).iterator();
			while (fields.hasNext()) {
	            Object nextField = fields.next();

		        // If it is a group then recurse ...
			    if (nextField instanceof PresentationGroupSpec) {
					generatePresentationGroup((PresentationGroupSpec)nextField,
						                       testConditions,
							                   cspec,
								               genShell);
					continue;
				}

				LayoutFieldSpec lfspec = (LayoutFieldSpec) nextField;
				// Button Object
				if (lfspec instanceof ButtonFieldSpec) {
	                buttonFieldSpecTC(testConditions, lfspec);
	                continue;
	            }
	            // Bookmark
	            else if (lfspec instanceof BookmarkFieldSpec) {
	                bookmarkFieldSpecTC(testConditions, lfspec);
	                continue;
	            }

				// If it isn't a real field spec then continue.
				if (!(lfspec instanceof FieldSpec))
	                continue;

				FieldSpec fspec = (FieldSpec)lfspec;

				String fieldLabel = fspec.getLabel().trim();
				if (fieldLabel.trim().length() == 0)
	                fieldLabel = fspec.getName() + "(Note:Label Blank,utilized Name)";
	            m_replacementValues.put(FIELD_LABEL, fieldLabel);
	            m_replacementValues.put(FIELD_PIC_SIZE, fspec.getPicSize().toString());
	            m_replacementValues.put(DEFAULT_VALUE, getDefaultValue(fspec));

				// Read Only Field
				if (fspec.isReadOnly()) {
	                createTestCondition(testConditions, "ReadOnly", DATA_READONLY_TD, DATA_READONLY_ER);
	            }
	            else {
	                // Pic Size and Data Type  Test Conditions for Field
	                // don't generate the Data Type Test Conditions if field is read only
	                // or the control type is Drop Down(2) or Radio Buttion(5)
                    // or when control type is Checkbox(6) and data type is String(3) or Boolean (14)
       				if ((fspec.getControlType() != 2)
					&&  (fspec.getControlType() != 5)
                    &&  ((fspec.getControlType() != 6)
                     ||  (fspec.getDataType() != 3 && fspec.getDataType() != 14)))
	                    generateDataTypeTC(testConditions, fspec);

					createTestCondition(testConditions, "Non-ReadOnly", DATA_READONLY_TD, DATA_READONLY_ERN);
				}

	            // Controls and Default Value for Field
	            generateControlTypeTC(testConditions, fspec);

				// Allowable Values Test Conditions
				allowableValuesTC(testConditions, fspec);

				// Field Conditions Test Conditions
				generateFieldCondTC(testConditions, fspec);

				// Field Errors Test Conditions
				if (fspec.getErrorCodes() != null) {
	                Iterator<ErrorSpec> errorCodesIter = fspec.getErrorCodes().iterator();
	                errorMessagesTC(testConditions, "Field Error", errorCodesIter, true);
	            }

				// Field Level Tech Notes
				generateFieldTechnicalNotesTC(testConditions, fspec);

	            m_replacementValues.remove(FIELD_LABEL);
	            m_replacementValues.remove(FIELD_PIC_SIZE);
	            m_replacementValues.remove(DEFAULT_VALUE);
			}
        }
    }

    /**
     * Drives the process of creating a new Test Conditions for button fields
     **/
	private void buttonFieldSpecTC(StringBuffer testConditions, LayoutFieldSpec lfspec)
    {
        ButtonFieldSpec bfspec = (ButtonFieldSpec)lfspec;
        m_replacementValues.put(BUTTON_LABEL, bfspec.getLabel());
        m_replacementValues.put(BUTTON_DESC, bfspec.getDescription());
        createTestCondition(testConditions, "Button", PRESGRP_BUTTON_TD, PRESGRP_BUTTON_ER);
        if (bfspec.hasConditions()) {
            Iterator<Object> bCondIter = bfspec.getConditions().iterator();
            while (bCondIter.hasNext()) {
                CustomConditionSpec ccspec = (CustomConditionSpec) bCondIter.next();
                m_replacementValues.put(CUSTOM_COND, ccspec.getFunction());
                createTestCondition(testConditions, "Button Condition", PRESGRP_BUTTON_TDCC, PRESGRP_BUTTON_ERCC);
                m_replacementValues.remove(CUSTOM_COND);
            }
            m_replacementValues.remove(BUTTON_LABEL);
            m_replacementValues.remove(BUTTON_DESC);
        }
    }

    /**
     * Drives the process of creating a new Test Conditions for bookmarks
     **/
	private void bookmarkFieldSpecTC(StringBuffer testConditions, LayoutFieldSpec lfspec)
    {
        BookmarkFieldSpec bmfspec = (BookmarkFieldSpec)lfspec;
        m_replacementValues.put(BOOKMARK_LABEL, bmfspec.getLabel());
        m_replacementValues.put(BOOKMARK_TARGET, bmfspec.getTarget());
        createTestCondition(testConditions, "Bookmark", PRESGRP_BOOKMARK_TD, PRESGRP_BOOKMARK_ER);
        m_replacementValues.remove(BOOKMARK_LABEL);
        m_replacementValues.remove(BOOKMARK_TARGET);
    }

    /**
     * Drives the process of creating a new Test Conditions for data types
     **/
	private void generateDataTypeTC(StringBuffer testConditions,
                                    FieldSpec fspec)
    {
        String testDesc;
        String expectedRslt;
        TestCondition testCondition = new TestCondition();
        int dataType = fspec.getDataType();
        List dataTypeTCList = dataTypesTC.getDataTypeTestConditions(dataType);
        Iterator dataTypeTCIter = dataTypeTCList.iterator();
        while (dataTypeTCIter.hasNext()) {
            testCondition = (TestCondition) dataTypeTCIter.next();
            testDesc = testCondition.getTestDescription();
            expectedRslt = testCondition.getExpectedResult();
            createTestCondition(testConditions, "Field-DataType", testDesc, expectedRslt);
        }
    }


    /**
     * Drives the process of creating a new Test Conditions for controls
     **/
	private void generateControlTypeTC(StringBuffer testConditions,
                                       FieldSpec fspec)
    {
        String testDesc;
        String expectedRslt;
        TestCondition testCondition = new TestCondition();
        int controlType = fspec.getControlType();

        List controlTCList = controlsTC.getControlTypeTestConditions(controlType);
        Iterator controlTCIter = controlTCList.iterator();
        while (controlTCIter.hasNext()) {
            testCondition = (TestCondition) controlTCIter.next();
            testDesc = testCondition.getTestDescription();
            expectedRslt = testCondition.getExpectedResult();
			createTestCondition(testConditions, "Field-ControlType", testDesc, expectedRslt);
        }
    }

    /**
     * Creates the default value based on the field spec's Default Value Spec
     **/
	private String getDefaultValue(FieldSpec fspec)
    {
        DefaultValueSpec dvspec = fspec.getDefaultValue();
        AllowableValuesSpec avsspec = fspec.getAllowableValuesSpec();
        if (dvspec instanceof FixedDefaultValueSpec) {
            FixedDefaultValueSpec fdvspec = (FixedDefaultValueSpec)dvspec;
            String defaultValue = fdvspec.getValue();
            if (defaultValue == null)
                return "Default Value Not Applicable";
//            else {
//                String ref = avsspec.getRef();
//                if (ref != null
//                && !ref.equals(""))
//                    return getDomainDisplay(avsspec, defaultValue.trim(), fspec);
//                else
//                    return getAllowableValuesDisplay(avsspec, defaultValue.trim());
//            }
        }

        if (dvspec instanceof ObjectDefaultValueSpec) {
            ObjectDefaultValueSpec pdvspec = (ObjectDefaultValueSpec)dvspec;
            ObjectFieldRef objectFieldRef = pdvspec.getObjectFieldRef();
            String defaultValue = objectFieldRef.getObjectFieldName();
            if (defaultValue == null)
                return "Default Value Not Applicable";
            else
                return "Verify Default from Policy field - " + defaultValue.trim();
        }

        if (dvspec instanceof TableDefaultValueSpec) {
            TableDefaultValueSpec tdvspec = (TableDefaultValueSpec)dvspec;
            StringBuffer defaultValue = new StringBuffer();
            TableAccessSpec taspec = tdvspec.getTableAccessSpec();
            defaultValue.append("TableNumber - ");
            defaultValue.append(taspec.getNumber());
            defaultValue.append(", Field Name");
            defaultValue.append(taspec.getField());
            defaultValue.append(", Access Date of ");
            defaultValue.append(taspec.getEffectiveDateStr());
            return defaultValue.toString();
        }

        return "blank";
    }

    /**
     * Creates the Allowable Values Test Conditions
     **/
	private void allowableValuesTC(StringBuffer testConditions, FieldSpec fspec)
    {
        // Allowable Values from Allowable Value Spec List
        StringBuffer allowableValues = new StringBuffer("");
        AllowableValuesSpec avsspec = fspec.getAllowableValuesSpec();
        Iterator<AllowableValueSpec> allowableValuesIter = avsspec.getAllowableValues().iterator();
        while (allowableValuesIter.hasNext()) {
            AllowableValueSpec avspec = allowableValuesIter.next();
            if (avspec.getDisplay() != null) {
                allowableValues.append(avspec.getDisplay());
                if (allowableValuesIter.hasNext())
                    allowableValues.append(", ");
            }
        }

        // Core Allowable Values
        if (avsspec.getCoreTableRef() != null) {
            tableAccessSpecTC(testConditions,
                              avsspec.getCoreTableRef(),
                              DATA_ALLOWVALUES_TDCT,
                              DATA_ALLOWVALUES_ERCT);
        }

        // Display Allowable Values
        if (avsspec.getDisplayTableRef() != null) {
            tableAccessSpecTC(testConditions,
                              avsspec.getDisplayTableRef(),
                              DATA_ALLOWVALUES_TDDT,
                              DATA_ALLOWVALUES_ERDT);
        }
    }

	/**
     * Generates all the Field Level Conditions Test Conditions
	 **/
	private void generateFieldCondTC(StringBuffer testConditions,
                                     FieldSpec fspec)
    throws GenException
    {
        String condValue = "";
        String condField = "";
        AbstractCodeSpec acspec;
        Iterator<Object> fieldCondIter = fspec.getConditions().iterator();
        while (fieldCondIter.hasNext()) {
			acspec = (AbstractCodeSpec) fieldCondIter.next();
			if (acspec instanceof ConditionSpec) {
                ConditionSpec cond = (ConditionSpec) acspec;
                condValue = cond.getValueSet().toString().trim();
                if (condValue.length() == 0)
                    condValue = "blank";
                String condTargetValue = cond.getNewValue();
                if (condTargetValue != null
                &&  condTargetValue.trim().length() == 0)
                    condTargetValue = "blank";
                m_replacementValues.put(COND_TARGET_VALUE, condTargetValue);
                m_replacementValues.put(COND_VALUE, condValue);
                m_replacementValues.put(COND_ACTION, cond.getActionString());
                condField = targetToString(cond.getTargets());
                m_replacementValues.put(COND_FIELD, condField);
                if (condTargetValue == null)
                    createTestCondition(testConditions, "Condition", DATA_CONDITIONS_TD, DATA_CONDITIONS_ER);
                else
                    createTestCondition(testConditions, "Condition", DATA_CONDITIONS_TD, DATA_CONDITIONS_ERWT);
                m_replacementValues.remove(COND_TARGET_VALUE);
                m_replacementValues.remove(COND_VALUE);
                m_replacementValues.remove(COND_ACTION);
                m_replacementValues.remove(COND_FIELD);
            }
			if (acspec instanceof CustomConditionSpec) {
                createTestCondition(testConditions, "Custom Condition", DATA_CONDITIONS_TDCC, DATA_CONDITIONS_ERCC);
            }
            else if (acspec instanceof ObjectConditionSpec) {
                ObjectConditionSpec pcspec = (ObjectConditionSpec) acspec;
                ObjectFieldRef ObjectFieldRef = pcspec.getObjectFieldRef();
                m_replacementValues.put(COND_FIELD, ObjectFieldRef.getObjectFieldName());
                m_replacementValues.put(COND_ACTION, pcspec.getActionString());
                m_replacementValues.put(COND_VALUE, pcspec.getValueSet().toString());
                if (pcspec.getCondAllowableValue() != null) {
                    m_replacementValues.put(COND_ALLOW_VALUES, pcspec.getCondAllowableValue().toString());
                    createTestCondition(testConditions, "Policy Condition", DATA_CONDITIONS_TDPCA, DATA_CONDITIONS_ERPCA);
                    m_replacementValues.remove(COND_ALLOW_VALUES);
                }
                else if (pcspec.getNewValue() != null) {
                    String newValue = pcspec.getNewValue();
                    if (newValue.trim().length() == 0)
                        newValue = "blank";
                    m_replacementValues.put(COND_TARGET_VALUE, newValue);
                    createTestCondition(testConditions, "Policy Condition", DATA_CONDITIONS_TDPCT, DATA_CONDITIONS_ERPCT);
                    m_replacementValues.remove(COND_TARGET_VALUE);
                }
                else {
                    createTestCondition(testConditions, "Policy Condition", DATA_CONDITIONS_TDPC, DATA_CONDITIONS_ERPC);
                }
                m_replacementValues.remove(COND_FIELD);
                m_replacementValues.remove(COND_ACTION);
                m_replacementValues.remove(COND_VALUE);
            }
            else if (acspec instanceof TableConditionSpec) {
                TableConditionSpec tcspec = (TableConditionSpec) acspec;
                TableAccessSpec taspec = tcspec.getTableAccessSpec();
                m_replacementValues.put(TABLE_VALUE, tcspec.getValueSet().toString());
                m_replacementValues.put(TABLE_FIELD, taspec.getField());
                m_replacementValues.put(TABLE_NAME, taspec.getNumber());
                m_replacementValues.put(COND_ACTION, tcspec.getActionString());
                if (tcspec.getCondAllowableValue() != null) {
                    m_replacementValues.put(COND_ALLOW_VALUES, tcspec.getCondAllowableValue().toString());
                    createTestCondition(testConditions, "Table Condition", DATA_CONDITIONS_TDTCA, DATA_CONDITIONS_ERTCA);
                    m_replacementValues.remove(COND_ALLOW_VALUES);
                }
                else if (tcspec.getNewValue() != null) {
                    String newValue = tcspec.getNewValue();
                    if (newValue.trim().length() == 0)
                        newValue = "blank";
                    m_replacementValues.put(COND_TARGET_VALUE, newValue);
                    createTestCondition(testConditions, "Table Condition", DATA_CONDITIONS_TDTCT, DATA_CONDITIONS_ERTCT);
                    m_replacementValues.remove(COND_TARGET_VALUE);
                }
                else {
                    createTestCondition(testConditions, "Table Condition", DATA_CONDITIONS_TDTC, DATA_CONDITIONS_ERTC);
                }
                m_replacementValues.remove(TABLE_VALUE);
                m_replacementValues.remove(TABLE_NAME);
                m_replacementValues.remove(TABLE_FIELD);
                m_replacementValues.remove(COND_ACTION);
            }
        }
    }

    /**
     * Generates a Test condition based on Table Access Spec utilizing Test
     * Description and Expected Result
     **/
    private void tableAccessSpecTC(StringBuffer testConditions,
                                   TableAccessSpec taspec,
                                   String testDesc,
                                   String expectRslt)
    {
        m_replacementValues.put(TABLE_NAME, taspec.getNumber());
        m_replacementValues.put(TABLE_FIELD, taspec.getField());
        m_replacementValues.put(TABLE_DATE, taspec.getEffectiveDateStr());
        createTestCondition(testConditions, "Table Access", testDesc, expectRslt);
        m_replacementValues.remove(TABLE_NAME);
        m_replacementValues.remove(TABLE_FIELD);
        m_replacementValues.remove(TABLE_DATE);
    }

    /**
     * Creates the Error Messages Test Conditions
     **/
	private void errorMessagesTC(StringBuffer testConditions,
                                 String testName,
                                 Iterator<ErrorSpec> errorCodesIter,
                                 boolean fieldLevel)
    {
        String testDesc;
        if (fieldLevel)
            testDesc = ERROR_FIELDLEVEL_TD;
        else
            testDesc = ERROR_TD;

        String errorText;
        ErrorSpec errorSpec;
        while (errorCodesIter.hasNext()) {
      		errorSpec = errorCodesIter.next();
            m_replacementValues.put(ERROR_ID, errorSpec.getCode());
            errorText = errorSpec.getDescription();
            errorText = removeLast(errorText, '.');
            m_replacementValues.put(ERROR_TEXT, errorText);
            if (errorSpec.getType().equals(ErrorSpec.ERROR_Regular)) {
                createTestCondition(testConditions, testName, testDesc, ERROR_REGULAR_ER);
            }
            else if (errorSpec.getType().equals(ErrorSpec.ERROR_JBO)) {
                createTestCondition(testConditions, testName, testDesc, ERROR_JBO_ER);
            }
            else if (errorSpec.getType().equals(ErrorSpec.ERROR_IE)) {
                createTestCondition(testConditions, testName, testDesc, ERROR_IE_ER);
            }
            m_replacementValues.remove(ERROR_ID);
            m_replacementValues.remove(ERROR_TEXT);
        }
    }

    /**
     * Drives the process of creating a new Test Conditions
     **/
	protected void createTestCondition(StringBuffer testConditions,
                                       String testName,
                                       String _testDescription,
                                       String _expectedResult)
    {
        String testDescription = replaceLiterals(_testDescription);
        testDescription = replaceString(testDescription, "\t", " ");
        testDescription = replaceString(testDescription, "\n", " ");
        testDescription = replaceString(testDescription, "&quot;", "\"");

        String expectedResult = replaceLiterals(_expectedResult);
        expectedResult = replaceString(expectedResult, "\t", " ");
        expectedResult = replaceString(expectedResult, "\n", " ");
        expectedResult = replaceString(expectedResult, "&quot;", "\"");

        // if testDescription or expected result contains _SPLTRXCODE generate a test condition for each trx code
        if (testDescription.indexOf(SPL_TRX_CODE) == -1 )
            appendTestCondition(testConditions, testName, testDescription, expectedResult);
        else
            createNewTrxCodeTC(testConditions, testName, testDescription, expectedResult);
    }

    /**
     * Creates a Test Condition for each trx code for the supplied Test Description and
     * Expected Result.
     **/
    private void createNewTrxCodeTC(StringBuffer testConditions,
                                    String testName,
                                    String _testDesc,
                                    String _expectedRslt)
    {
        String testDescription;
        String expectedResult;
        for (int i=0; i<trxCodes.size();i++) {
            testDescription = replaceString(_testDesc, SPL_TRX_CODE, trxCodes.get(i));
            expectedResult = replaceString(_expectedRslt, SPL_TRX_CODE, trxCodes.get(i));
            appendTestCondition(testConditions, testName, testDescription, expectedResult);
        }
    }

    /**
     * Adds a new test condition to the Test Conditions String Buffer
     **/
	private void appendTestCondition(StringBuffer testConditions,
                                     String testName,
                                     String testDescription,
                                     String expectedResult)
    {
        testConditions.append(priority + "\t" +
                              testPlanGroup + "\t" +
                              productCode + "\t" +
                              tester + "\t" +
                              trxCode + "\t" +
                              testName + "\t" +
                              testDescription + "\t" +
                              expectedResult + "\n");
    }

    /**
     * Locates and Replaces all replacement literals.
     **/
    private String replaceLiterals(String message)
    {
        String replaceLiteral = "";
        String replaceValue = "";
        int literalEndIdx;
        int replaceIdx = 0;
        while (replaceIdx != -1) {
            // are there any replacement literals
            replaceIdx = message.indexOf("<<");
            if (replaceIdx == -1) {
                continue;
            }
            // locate the end of the replacement literal
            literalEndIdx = message.indexOf(">>", replaceIdx);
            if (literalEndIdx == -1) {
                continue;
            }

            // capture literal to replace
            replaceLiteral = message.substring(replaceIdx, literalEndIdx + 2);

            // replace all occurences of literal
            replaceValue = (String) m_replacementValues.get(replaceLiteral);
            if (replaceValue == null) {
                System.out.print("\n\tReplace Value not found in HashTable: " + replaceLiteral);
                message = "Value Not Found ERROR";
            }
            else
                message = replaceString(message, replaceLiteral, replaceValue);
        }
        return message;
    }

    /**
     * Replaces every occurrence of a replacement literal with the supplied value
     **/
    protected String replaceString(String message,
                                   String replaceLiteral,
                                   String replaceValue)
    {
        int literalIndex = message.indexOf(replaceLiteral);
        int endIndex = literalIndex + replaceLiteral.length();
        StringBuffer messageSB = new StringBuffer(message);
        while (literalIndex > -1) {
            messageSB.replace(literalIndex, endIndex, replaceValue);
            message = messageSB.toString();
            literalIndex = message.indexOf(replaceLiteral);
            endIndex = literalIndex + replaceLiteral.length();
        }
        return messageSB.toString();
    }

    /**
     * Removes the last charater if it exists at the end of the string
     **/
    private String removeLast(String message, char character)
    {
		// Empty cases.
		if (message == null) return "";
		if (message.length() == 0)
			return message;

        if (message.charAt(message.length() - 1) == character)
            return message.substring(0, message.length() - 1);

        return message;
    }

    /**
     * Builds a string from a list of targets
     **/
    private String targetToString(List<Object> targetList)
    {
        String target = "";
        String fieldLabel = "";
        for (int i=0; i<targetList.size();i++) {
            if (targetList.get(i) instanceof FieldSpec) {
                FieldSpec fspec = (FieldSpec) targetList.get(i);
                fieldLabel = fspec.getLabel();
                if (fieldLabel == null
                ||  fieldLabel.trim().length() == 0)
                    fieldLabel = fspec.getName();
            }
            else if (targetList.get(i) instanceof ComponentGroupSpec) {
                ComponentGroupSpec cgspec = (ComponentGroupSpec) targetList.get(i);
                fieldLabel = cgspec.getName() + " Group";
            }
            else if (targetList.get(i) instanceof GroupSpec) {
                GroupSpec gspec = (GroupSpec) targetList.get(i);
                fieldLabel = gspec.getName() + " Group";
            }
            if (i < targetList.size() - 1)
                target += fieldLabel + ", ";
            else
                target += fieldLabel;
        }
        return target;
    }

    /**
     * Returns the display value from the allowable values
     **/
    private String getAllowableValuesDisplay(AllowableValuesSpec avsspec, String coreValue)
    {
        Iterator<AllowableValueSpec> allowableValuesIter = avsspec.getAllowableValues().iterator();
        while (allowableValuesIter.hasNext()) {
            AllowableValueSpec avspec = allowableValuesIter.next();
            if (avspec.getCore() != null
            &&  avspec.getCore().equalsIgnoreCase(coreValue))
                return avspec.getDisplay();
        }
        return coreValue + "(Core Default, Display not found in Allowable Values)";
    }

	/**
     * Returns the Author in Last Name First Name form
     **/
    private String parseAuthor(String author)
    {
        if (author == null
		||  author.trim().length() == 0)
			return "Author not in UseCase";

		int firstSpace = author.indexOf(' ');
		if (firstSpace == -1)
			return author;

		String firstName = author.substring(0,firstSpace);
		String lastName = author.substring(firstSpace).trim();
        return lastName + ", " + firstName;
    }

    /**
     * adds replacement value
     **/
    public void addReplacementValue(String replacementKey,
                                    String replacementValue)
    {
        m_replacementValues.put(replacementKey, replacementValue);
    }

    /**
     * adds replacement value
     **/
    public void removeReplacementValue(String replacementKey)
    {
        m_replacementValues.remove(replacementKey);
    }

    /**
     * returns the Data Type Test Conditions instance
     **/
    public DataTypeTestConditions getDataTypeTestConditionsInstance()
    {
        return new DataTypeTestConditions();
    }

    /**
     * returns the Control Type Test Conditions instance
     **/
    public ControlTypeTestConditions getControlTypeTestConditionsInstance(boolean isInqChgTrx,
                                                                          boolean isInqOnlyTrx)
    {
        return new ControlTypeTestConditions(isInqChgTrx, isInqOnlyTrx);
    }
}
