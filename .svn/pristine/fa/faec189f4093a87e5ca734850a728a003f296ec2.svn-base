package com.csc.fsg.life.tools.pplusgen.gen;

import java.util.Iterator;
import java.util.List;

import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.gen.testcond.TestConditionsGenerator;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

class PPlusTestConditionsGenerator 
    extends TestConditionsGenerator
{
    // Replacement Literals
    private static final String PRODUCT_CODE      = "<<PRODUCT_CODE>>";
    private static final String SUSPEND_CODE      = "<<SUSPEND_CODE>>";

    // Use Case Product Attribute Test Conditions
    private static final String USECASE_PROD_TD  = "Process a <<SPEC_NAME_LITERAL>> on a <<PRODUCT_CODE>> policy.";
    private static final String USECASE_PROD_ER  = "<<SPEC_NAME_LITERAL>> processes in VTG-1.";
    
    // Use Case Trx Attribute Test Conditions
    private static final String USECASE_TRX_TD  = "Process a <SPL_TRX_CODE> transaction.";
    private static final String USECASE_TRX_ER  = "<SPL_TRX_CODE> processes in VTG-1.";
    
    // Use Case Act Client/Menu Item/Top Level Menu Item Attribute Test Conditions
    private static final String USECASE_NAV_TDA = "Process a <<SPEC_NAME_LITERAL>> while on an account.";
    private static final String USECASE_NAV_TDC = "Process a <<SPEC_NAME_LITERAL>> while on an client.";
    private static final String USECASE_NAV_TDN = "Process a <<SPEC_NAME_LITERAL>> when not on account or client.";
    private static final String USECASE_NAV_ERP = "Must go through navigation of <<NAVIGATION>> to get the <<SPEC_NAME_LITERAL>> page. <<SPEC_NAME_LITERAL>> processes in VTG1.";
    private static final String USECASE_NAV_ERN = "Cannot process <<SPEC_NAME_LITERAL>> - no navigation to get to page.";

    // Presentation Page Submit Section Test Conditions
    private static final String PRESPAGE_SUBMIT_TD  = "Process a <<PAGE_TITLE>> and click Submit.";
    private static final String PRESPAGE_SUBMIT_ER  = "<<TRX_CODE1>> processes to data collect.";
    private static final String PRESPAGE_SUBMIT_TDN = "Access the <<PAGE_TITLE>> page and attempt to click Submit.";
    private static final String PRESPAGE_SUBMIT_ERN = "The Submit option is disabled.";
    
    // Presentation Page Repeat Section Test Conditions
    private static final String PRESPAGE_REPEAT_TD  = "Access the <<PAGE_TITLE>> page and click Repeat.";
    private static final String PRESPAGE_REPEAT_ER  = "Prompted to enter new company and policy. When entered the user is taken to <<PAGE_TITLE>> page for a new policy.";
    private static final String PRESPAGE_REPEAT_TDN = "Access the <<PAGE_TITLE>> page and attempt to click Repeat.";
    private static final String PRESPAGE_REPEAT_ERN = "The Repeat option is disabled.";
    
    // Presentation Page Override Section Test Conditions
    private static final String PRESPAGE_OVERRIDE_TD  = "Process a <<PAGE_TITLE>> to get an overridable error. Once error is received click override checkbox and then submit.";
    private static final String PRESPAGE_OVERRIDE_ER  = "<<TRX_CODE1>> goes to data collect.";
    private static final String PRESPAGE_OVERRIDE_TDN = "Access the <<PAGE_TITLE>> page and attempt to click override.";
    private static final String PRESPAGE_OVERRIDE_ERN = "The Override option is disabled.";
    
    // Presentation Page Realtime Section Test Conditions
    private static final String PRESPAGE_REALTIME_TD  = "Enter a <<PAGE_TITLE>> page; click the realtime checkbox and submit.";
    private static final String PRESPAGE_REALTIME_ER  = "<<TRX_CODE1>> is processed realtime and the trx is in history.";
    private static final String PRESPAGE_REALTIME_TDN = "Enter a <<PAGE_TITLE>> and attempt to click the realtime checkbox.";
    private static final String PRESPAGE_REALTIME_ERN = "The Realtime option is disabled.";
    
    // Presentation Page Remove Restrict Section Test Conditions
    private static final String PRESPAGE_REMOVERESTRICT_TDA = "Process a <<PAGE_TITLE>> on a restricted policy, check the remove restrict checkbox and submit.";
    private static final String PRESPAGE_REMOVERESTRICT_ERA = "Remove restrict box is on the page, realtime LCI is generated to trx history.";
    private static final String PRESPAGE_REMOVERESTRICT_TDB = "Process a <<PAGE_TITLE>> on a restricted policy, DO NOT check the remove restrict checkbox and submit.";
    private static final String PRESPAGE_REMOVERESTRICT_ERB = "Error R043 is received.";
    private static final String PRESPAGE_REMOVERESTRICT_TDC = "Process a <<PAGE_TITLE>> on a policy the is not restricted.";
    private static final String PRESPAGE_REMOVERESTRICT_ERC = "The remove restrict check box is not on the page.";
    private static final String PRESPAGE_REMOVERESTRICT_TDN = "Access the <<PAGE_TITLE>> page on a policy that is restricted.";
    private static final String PRESPAGE_REMOVERESTRICT_ERN = "The remove restrict checkbox is not on the page.";
    
    // Presentation Page Remove Suspend Section Test Conditions
    private static final String PRESPAGE_REMOVESUSPEND_TDA = "Process a <<PAGE_TITLE>> on a policy suspended with a '<<SUSPEND_CODE>>', check the remove suspend checkbox and submit.";
    private static final String PRESPAGE_REMOVESUSPEND_ERA = "Remove suspend box is on the page, real time LCI is generated to trx history.";
    private static final String PRESPAGE_REMOVESUSPEND_TDB = "Process a <<PAGE_TITLE>> on a policy suspended with 'other than '<<SUSPEND_CODE>>'', and submit.";
    private static final String PRESPAGE_REMOVESUSPEND_ERB = "The remove suspend check box is not on the page.";
    private static final String PRESPAGE_REMOVESUSPEND_TDC = "Process a <<PAGE_TITLE>> on a policy suspended with a '<<SUSPEND_CODE>>', DO NOT check the remove suspend checkbox and submit..";
    private static final String PRESPAGE_REMOVESUSPEND_ERC = "Error R336 is received.";
    private static final String PRESPAGE_REMOVESUSPEND_TDN = "Process a <<PAGE_TITLE>> on a policy that is suspended.";
    private static final String PRESPAGE_REMOVESUSPEND_ERN = "The remove suspend checkbox is not on the page.";
    
    // Presentation Page Inhibit Confirm Section Test Conditions
    private static final String PRESPAGE_INHIBITCONFIRM_TDA = "Process a <<PAGE_TITLE>>, check the inhibit confirm checkbox and submit.";
    private static final String PRESPAGE_INHIBITCONFIRM_ERA = "Inhibit confirm checkbox is on the page and the <<TRX_CODE1>> has a Y in the confirm inhibit column in data collect.";
    private static final String PRESPAGE_INHIBITCONFIRM_TDB = "Process a <<PAGE_TITLE>>, DO NOT check the inhibit confirm checkbox and submit.";
    private static final String PRESPAGE_INHIBITCONFIRM_ERB = "<<TRX_CODE1>> appears in data collect with the confirm inhibit column blank in data collect.";
    private static final String PRESPAGE_INHIBITCONFIRM_TDN = "Process a <<PAGE_TITLE>>.";
    private static final String PRESPAGE_INHIBITCONFIRM_ERN = "The inhibit confirm checkbox is not on the page.";

    // Specific Processing Disqualifying Event Section Test Conditions
    private static final String SPECPRC_DISQEVENT_TDA = "Process a <SPL_TRX_CODE> backdated over a partial withdrawal.";
    private static final String SPECPRC_DISQEVENT_ERA = "When the backdated effective date field is tabbed out of on the <<SPEC_NAME_LITERAL>> page a pop up box will be displayed asking if you checked for disqualifying events.  OK button can be clicked.";
    private static final String SPECPRC_DISQEVENT_TDB = "Process a <SPL_TRX_CODE> backdated over a partial withdrawal.  Click the Disqualifying Events button, review, then click OK.";
    private static final String SPECPRC_DISQEVENT_ERB = "The Disqualifying events page will be returned with the events blocking the current event.  Effective date on top of page should reflect effective date of backdated event, Transaction should display transaction being processed.  Disqualifying event date(s) and trx(s) should be correct.  OK should return to original event processing page.";
    private static final String SPECPRC_DISQEVENT_TDC = "Process a <SPL_TRX_CODE> with a date equal to AART on a policy with a non auto reversible transaction processed effective the same day, but already on the policy, click the Disqualifying Events button.";
    private static final String SPECPRC_DISQEVENT_ERC = "Disqualifying event question pop up will not be received, the disqualifying events page should be returned showing the non auto reversible trx that is in the way.";
    private static final String SPECPRC_DISQEVENT_TDD = "Process a <SPL_TRX_CODE> backdated over a payment.  Click the Disqualifying Events button.";
    private static final String SPECPRC_DISQEVENT_ERD = "The disqualifying event page should not come up.";
    private static final String SPECPRC_DISQEVENT_TDN = "Process a <SPL_TRX_CODE> backdated over a partial withdrawal to data collect.";
    private static final String SPECPRC_DISQEVENT_ERN = "The disqualifying event page should not come up. R096 should NOT be received and <SPL_TRX_CODE> should process.";

    // Specific Processing Data Collect Applicable Section Test Conditions
    private static final String SPECPRC_DCAPPLC_TDA = "Process a <SPL_TRX_CODE> to data collect and view it in data collect.";
    private static final String SPECPRC_DCAPPLC_ERA = "The <SPL_TRX_CODE> should appear in data collect with all fields passed correctly.";
    private static final String SPECPRC_DCAPPLC_TDB = "Process a <SPL_TRX_CODE> to data collect. Process the same <SPL_TRX_CODE> to data collect in VTG-1.";
    private static final String SPECPRC_DCAPPLC_ERB = "Compare data collect screens to verify that all field data is exactly the same.";
    private static final String SPECPRC_DCAPPLC_TDC = "Process a <SPL_TRX_CODE> to data collect in PPLUS. Access that <SPL_TRX_CODE> in VTG data collect and process real time.";
    private static final String SPECPRC_DCAPPLC_ERC = "The <SPL_TRX_CODE> will process real time.";
    private static final String SPECPRC_DCAPPLC_TDN = "Attempt to process a <SPL_TRX_CODE> to data collect.";
    private static final String SPECPRC_DCAPPLC_TDN2 = "Attempt to process a <<SPEC_NAME_LITERAL>> to data collect.";
    private static final String SPECPRC_DCAPPLC_ERN = "Submit should be disabled.";

    // Specific Processing Data Collect Updateable Section Test Conditions
    private static final String SPECPRC_DCUPDT_TDA = "Process a <SPL_TRX_CODE> to data collect. Go to data collect and update a field and submit.";
    private static final String SPECPRC_DCUPDT_ERA = "Original <SPL_TRX_CODE> should appear in data collect as Revised and a new <SPL_TRX_CODE> should appear in data collect with the new field data.";
    private static final String SPECPRC_DCUPDT_TDN = "Process a <SPL_TRX_CODE> to data collect. Go to data collect and attempt to change a field and submit.";
    private static final String SPECPRC_DCUPDT_ERN = "All fields should be disabled when accessing from data collect.";

    // Specific Processing Data Collect Reversal Updatable Section Test Conditions
    private static final String SPECPRC_DCUPDTREVR_TDA = "Process a <SPL_TRX_CODE> reversal to data collect, go to data collect and attempt to change a field.";
    private static final String SPECPRC_DCUPDTREVR_ERA = "All fields are disabled.";
    private static final String SPECPRC_DCUPDTREVR_TDN = "Process a <SPL_TRX_CODE> reversal to data collect, go to data collect and attempt to change a field and submit.";
    private static final String SPECPRC_DCUPDTREVR_ERN = "All fields on the reversal should be disabled when accessing <<TRX_CODE1>> from data collect.";

    // Specific Processing Revolving Error Applicable Section Test Conditions
    private static final String SPECPRC_REAPPLC_TDA = "Process a <SPL_TRX_CODE> on a restricted policy and do NOT check the remove restrict box.";
    private static final String SPECPRC_REAPPLC_ERA = "The <SPL_TRX_CODE> should error in batch and appear in revolving error file.";
    private static final String SPECPRC_REAPPLC_TDN = "Process a <SPL_TRX_CODE> on a restricted policy and do NOT check the remove restrict box.";
    private static final String SPECPRC_REAPPLC_ERN = "The <SPL_TRX_CODE> will error but should NOT appear in revolving error file.";

    // Specific Processing Revolving Error Updatable Section Test Conditions
    private static final String SPECPRC_REUPDT_TDA = "Access a <SPL_TRX_CODE> in revolving error. Change a field and submit.";
    private static final String SPECPRC_REUPDT_ERA = "Original <SPL_TRX_CODE> should appear in revolving error as Revised and a new <SPL_TRX_CODE> should appear in data collect with the new field data.";
    private static final String SPECPRC_REUPDT_TDN = "Access a <SPL_TRX_CODE> in revolving error. Attempt to change a field and submit.";
    private static final String SPECPRC_REUPDT_ERN = "All fields on the <SPL_TRX_CODE> should be disabled when accessing <SPL_TRX_CODE> from revolving error.";

    // Specific Processing Revolving Error Reversal Updatable Section Test Conditions
    private static final String SPECPRC_REREVRUPDT_TDA = "Access a <SPL_TRX_CODE> reversal in revolving error.";
    private static final String SPECPRC_REREVRUPDT_ERA = "All fields should be disabled, submit should be disabled.";
    private static final String SPECPRC_REREVRUPDT_TDN = "Process a <SPL_TRX_CODE> reversal in revolving error. Attempt to change a field and submit.";
    private static final String SPECPRC_REREVRUPDT_ERN = "All fields on the <SPL_TRX_CODE> reversal should be disabled when accessing <<TRX_CODE1>> from revolving error.";

    // Specific Processing Trx History Applicable Section Test Conditions
    private static final String SPECPRC_TRXHIST_APPLC_TD  = "Process a <SPL_TRX_CODE>.";
    private static final String SPECPRC_TRXHIST_APPLC_ER  = "<SPL_TRX_CODE> should appear in trx history.";

    // Specific Processing Trx History Reversible Section Test Conditions
    private static final String SPECPRC_TRXHIST_REVR_TDA = "Reverse a <SPL_TRX_CODE> from trx history.";
    private static final String SPECPRC_TRXHIST_REVR_ERA = "The <SPL_TRX_CODE> should reverse and the reversal should appear in trx history.";
    private static final String SPECPRC_TRXHIST_REVR_TDB = "Reverse a <SPL_TRX_CODE>; update the <<TRX_HISTORY_TEXT>> field(s) and submit. ";
    private static final String SPECPRC_TRXHIST_REVR_ERB = "The <<TRX_HISTORY_TEXT>> field(s) should reflect the entered values on the reversal transaction in trx history.";
    private static final String SPECPRC_TRXHIST_REVR_TDN = "Attempt to reverse a <SPL_TRX_CODE> in trx history.";
    private static final String SPECPRC_TRXHIST_REVR_ERN = "Reversal check box is disabled.";

    public PPlusTestConditionsGenerator(VelocityEngine velocityEngine)
    {
        super(velocityEngine);
    }

    /**
     * Generates Test Conditions for the Usecase section  
	 **/
	protected void generateProjectUseCaseTC(boolean isInqOnlyTrx,
                                            StringBuffer testConditions,
                                            UseCaseSpec cspec)
    throws GenException 
    {
        if (isInqOnlyTrx)
            return;

        // Product
        if (cspec.getProductCode().equals("U")) {
            String specialTestDescription = replaceString(USECASE_PROD_TD, PRODUCT_CODE, "U1");
            createTestCondition(testConditions, "Product", specialTestDescription, USECASE_PROD_ER);
            specialTestDescription = replaceString(USECASE_PROD_TD, PRODUCT_CODE, "U2");
            createTestCondition(testConditions, "Product", specialTestDescription, USECASE_PROD_ER);
        }
        else if (cspec.getProductCode().equals("A")) {
            String specialTestDescription = replaceString(USECASE_PROD_TD, PRODUCT_CODE, "A1");
            createTestCondition(testConditions, "Product", specialTestDescription, USECASE_PROD_ER);
            specialTestDescription = replaceString(USECASE_PROD_TD, PRODUCT_CODE, "A2");
            createTestCondition(testConditions, "Product", specialTestDescription, USECASE_PROD_ER);
        }
        else {
            createTestCondition(testConditions, "Product", USECASE_PROD_TD, USECASE_PROD_ER);
        }
        
        // Trx
		String trxCode = cspec.getTrxCode();
		if (trxCode == null) 
            trxCode = "(no trx)";
		if (!trxCode.equalsIgnoreCase("N/A")) 
			createTestCondition(testConditions, "Trx Code", USECASE_TRX_TD, USECASE_TRX_ER);
        
        // Act Client and Menu Item and Top Level Menu Item
        if (!cspec.getTopLevelMenuItem().equals("not.on.menus")) {
            if (cspec.getActClient() == UseCaseSpec.ACTCLIENT_NONE) {
                // account client = none
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDN, USECASE_NAV_ERP);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDA, USECASE_NAV_ERN);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDC, USECASE_NAV_ERN);
            }
            else if (cspec.getActClient() == UseCaseSpec.ACTCLIENT_ACCOUNT) {
                // account client = account
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDN, USECASE_NAV_ERN);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDA, USECASE_NAV_ERP);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDC, USECASE_NAV_ERN);
            }
            else if (cspec.getActClient() == UseCaseSpec.ACTCLIENT_CLIENT) {
                // account client = client
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDN, USECASE_NAV_ERN);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDA, USECASE_NAV_ERN);
                createTestCondition(testConditions, "Navigation", USECASE_NAV_TDC, USECASE_NAV_ERP);
            }
        }
    }
    
	/**
     * Generates all the Test Conditions for a project's Specific Processing section 
	 **/
	protected void generateProjectSpecificProcessingTC(StringBuffer testConditions,
                                                       UseCaseSpec cspec)
    throws GenException 
    {
        boolean isInqChgTrx = false;
        boolean isInqOnlyTrx = false;
        
        // Set inquiry and inquiry\change transaction indicators
		if (cspec.isInquiryEvent()) {
			if (cspec.isUpdateEvent())
				isInqChgTrx = true;
			else
				isInqOnlyTrx = true;
		}
        
         // Disqualifying Event
        if (cspec.getDisqEventProcApplicable()) {
            createTestCondition(testConditions, "Disqualifying Event", SPECPRC_DISQEVENT_TDA, SPECPRC_DISQEVENT_ERA);
            createTestCondition(testConditions, "Disqualifying Event", SPECPRC_DISQEVENT_TDB, SPECPRC_DISQEVENT_ERB);
            createTestCondition(testConditions, "Disqualifying Event", SPECPRC_DISQEVENT_TDC, SPECPRC_DISQEVENT_ERC);
            createTestCondition(testConditions, "Disqualifying Event", SPECPRC_DISQEVENT_TDD, SPECPRC_DISQEVENT_ERD);
        }
        else if (!isInqOnlyTrx) {
            createTestCondition(testConditions, "Disqualifying Event", SPECPRC_DISQEVENT_TDN, SPECPRC_DISQEVENT_ERN);
        }

        // Data Collect Applicable
        if (cspec.getDCApplicable()) {
            createTestCondition(testConditions, "Data Collect Applicable", SPECPRC_DCAPPLC_TDA, SPECPRC_DCAPPLC_ERA);
            createTestCondition(testConditions, "Data Collect Applicable", SPECPRC_DCAPPLC_TDB, SPECPRC_DCAPPLC_ERB);
            if (!isInqChgTrx) {
				createTestCondition(testConditions, "Data Collect Applicable", SPECPRC_DCAPPLC_TDC, SPECPRC_DCAPPLC_ERC);
			}
        }
        else {
			if (isInqOnlyTrx)
				createTestCondition(testConditions, "Data Collect Applicable", SPECPRC_DCAPPLC_TDN2, SPECPRC_DCAPPLC_ERN);
			else
				createTestCondition(testConditions, "Data Collect Applicable", SPECPRC_DCAPPLC_TDN, SPECPRC_DCAPPLC_ERN);
        }

        // Data Collect Updatable
        if (cspec.getDCUpdatable()) {
            createTestCondition(testConditions, "Data Collect Updatable", SPECPRC_DCUPDT_TDA, SPECPRC_DCUPDT_ERA);
        }
        else if (!isInqOnlyTrx) {
            createTestCondition(testConditions, "Data Collect Updatable", SPECPRC_DCUPDT_TDN, SPECPRC_DCUPDT_ERN);
        }

        // Data Collect Reversal Updateable
        if (cspec.getDCReversalUpdateable()) {
            createTestCondition(testConditions, "Data Collect Reversal Updatable", SPECPRC_DCUPDTREVR_TDA, SPECPRC_DCUPDTREVR_ERA);
        }
        else {
            if ((!isInqChgTrx)
			&&  (!isInqOnlyTrx)) {
                createTestCondition(testConditions, "Data Collect Reversal Updatable", SPECPRC_DCUPDTREVR_TDN, SPECPRC_DCUPDTREVR_ERN);
            }
        }

        // Revolving Error Applicable
        if (cspec.getREApplicable()) {
            createTestCondition(testConditions, "Revolving Error Applicable", SPECPRC_REAPPLC_TDA, SPECPRC_REAPPLC_ERA);
        }
        else if (!isInqOnlyTrx) {
            createTestCondition(testConditions, "Revolving Error Applicable", SPECPRC_REAPPLC_TDN, SPECPRC_REAPPLC_ERN);
        }

        // Revolving Error Updateable
        if (cspec.getREUpdatable()) {
            createTestCondition(testConditions, "Revolving Error Updateable", SPECPRC_REUPDT_TDA, SPECPRC_REUPDT_ERA);
        }
        else {
            if ((!isInqChgTrx)
			&&  (!isInqOnlyTrx)) {
                createTestCondition(testConditions, "Revolving Error Updateable", SPECPRC_REUPDT_TDN, SPECPRC_REUPDT_ERN);
            }
        }

        // Revolving Error Reversal Updateable
        if (cspec.getREReversalUpdateable()) {
            createTestCondition(testConditions, "Revolving Error Reversal Updateable", SPECPRC_REREVRUPDT_TDA, SPECPRC_REREVRUPDT_ERA);
        }
        else {
            if ((!isInqChgTrx)
			&&  (!isInqOnlyTrx)) {
                createTestCondition(testConditions, "Revolving Error Reversal Updateable", SPECPRC_REREVRUPDT_TDN, SPECPRC_REREVRUPDT_ERN);
            }
        }

        // Trx History Applicable
        if (cspec.getTHApplicable()) {
            createTestCondition(testConditions, "Trx History Applicable", SPECPRC_TRXHIST_APPLC_TD, SPECPRC_TRXHIST_APPLC_ER);
        }
            
        // Trx History Reversal
        if (cspec.getTHReversable()) {
            createTestCondition(testConditions, "Trx History Reversal", SPECPRC_TRXHIST_REVR_TDA, SPECPRC_TRXHIST_REVR_ERA);
            createTestCondition(testConditions, "Trx History Reversal", SPECPRC_TRXHIST_REVR_TDB, SPECPRC_TRXHIST_REVR_ERB);
        }
        else if (!isInqOnlyTrx) {
            createTestCondition(testConditions, "Trx History Reversal", SPECPRC_TRXHIST_REVR_TDN, SPECPRC_TRXHIST_REVR_ERN);
        }
    }

    /**
     * Allows generalization on whether to generate shortcut Test COnditions 
	 **/
    protected boolean includeShortCutTC() 
    {
        return false;
    }
    
    /**
     * Generates all the project specific Test Conditions for a Presentation Page 
	 **/
	protected void generateProjectPresentationPageTC(PageSpec pspec,
                                                     StringBuffer testConditions,
                                                     UseCaseSpec cspec,
                                                     AbstractCodeGenerator genShell)
    throws GenException 
    {
        // Submit
        if (pspec.getSubmit()) 
            createTestCondition(testConditions, "Submit", PRESPAGE_SUBMIT_TD, PRESPAGE_SUBMIT_ER);
        else 
            createTestCondition(testConditions, "Submit", PRESPAGE_SUBMIT_TDN, PRESPAGE_SUBMIT_ERN);

        // Repeat
        if (pspec.getRepeat()) 
            createTestCondition(testConditions, "Repeat", PRESPAGE_REPEAT_TD, PRESPAGE_REPEAT_ER);
        else 
            createTestCondition(testConditions, "Repeat", PRESPAGE_REPEAT_TDN, PRESPAGE_REPEAT_ERN);

        // Override
        if (pspec.getOverride())
            createTestCondition(testConditions, "Override", PRESPAGE_OVERRIDE_TD, PRESPAGE_OVERRIDE_ER);
        else 
            createTestCondition(testConditions, "Override", PRESPAGE_OVERRIDE_TDN, PRESPAGE_OVERRIDE_ERN);

        // Realtime
        if (pspec.getRealTime())
            createTestCondition(testConditions, "Realtime", PRESPAGE_REALTIME_TD, PRESPAGE_REALTIME_ER);
        else 
            createTestCondition(testConditions, "Realtime", PRESPAGE_REALTIME_TDN, PRESPAGE_REALTIME_ERN);

        // Remove Restrict
        if (pspec.getRemoveRestrict()) {
            createTestCondition(testConditions, "Remove Restrict", PRESPAGE_REMOVERESTRICT_TDA, PRESPAGE_REMOVERESTRICT_ERA);
            createTestCondition(testConditions, "Remove Restrict", PRESPAGE_REMOVERESTRICT_TDB, PRESPAGE_REMOVERESTRICT_ERB);
            createTestCondition(testConditions, "Remove Restrict", PRESPAGE_REMOVERESTRICT_TDC, PRESPAGE_REMOVERESTRICT_ERC);
        }
        else 
            createTestCondition(testConditions, "Remove Restrict", PRESPAGE_REMOVERESTRICT_TDN, PRESPAGE_REMOVERESTRICT_ERN);

        // Remove Suspend
        if (pspec.getRemoveSuspend()) {
        	List<String> codes = pspec.getRemoveSuspendCode();
			String remCodes = "";
			if (codes != null) 
			{
				int i = 0;
				for(Iterator<String> codeItt = codes.iterator(); codeItt.hasNext(); i++) 
				{
					remCodes += (String)codeItt.next();
					if (i+1 < codes.size())
						remCodes += ", ";
				}
			}
			if (!pspec.hasRemoveSuspendCode()) 
				addReplacementValue(SUSPEND_CODE, "blank");
			else
				addReplacementValue(SUSPEND_CODE, remCodes);
            
            createTestCondition(testConditions, "Remove Suspend", PRESPAGE_REMOVESUSPEND_TDA, PRESPAGE_REMOVESUSPEND_ERA);
            createTestCondition(testConditions, "Remove Suspend", PRESPAGE_REMOVESUSPEND_TDB, PRESPAGE_REMOVESUSPEND_ERB);
            createTestCondition(testConditions, "Remove Suspend", PRESPAGE_REMOVESUSPEND_TDC, PRESPAGE_REMOVESUSPEND_ERC);
            removeReplacementValue(SUSPEND_CODE);
        }
        else 
            createTestCondition(testConditions, "Remove Suspend", PRESPAGE_REMOVESUSPEND_TDN, PRESPAGE_REMOVESUSPEND_ERN);

        // Inhibit Confirm
        if (pspec.getInhibitConfirm()) {
            createTestCondition(testConditions, "Inhibit Confirm", PRESPAGE_INHIBITCONFIRM_TDA, PRESPAGE_INHIBITCONFIRM_ERA);
            createTestCondition(testConditions, "Inhibit Confirm", PRESPAGE_INHIBITCONFIRM_TDB, PRESPAGE_INHIBITCONFIRM_ERB);
        }
        else 
            createTestCondition(testConditions, "Inhibit Confirm", PRESPAGE_INHIBITCONFIRM_TDN, PRESPAGE_INHIBITCONFIRM_ERN);
    }
}
