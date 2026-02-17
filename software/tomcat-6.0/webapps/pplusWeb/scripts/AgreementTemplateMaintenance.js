function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false );
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableFields(true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
	}
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		disableButtons(false,true,false);	
	}
}

function disableFields(profile, hierarchyLevel, contractTypeCode, effectiveDate, advancePlanCode, noSuperiorAgent, superiorAgentId, superiorAgentProfile, referralFeeInd, expenseAllowanceInd, serviceFeeInd, netCommissionInd, netCommEligibilityDate,  waccIndicator, serviceDate, dartEffectiveDate, dartTerminDate, reversionCode, userArea1, userArea2, houseAccount, ficaInd, agentTermStatus)
{
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile", profile);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataHierarchyLevel", hierarchyLevel);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode", contractTypeCode);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate", effectiveDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCode", advancePlanCode);
	disableField("templateInd", noSuperiorAgent);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", superiorAgentId);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", superiorAgentProfile);
	disableField("referralFeeInd", referralFeeInd);
	disableField("expenseAllowanceInd", expenseAllowanceInd);
	disableField("serviceFeeInd", serviceFeeInd);
	disableField("netCommissionInd", netCommissionInd);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate", netCommEligibilityDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicator", waccIndicator);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataServiceDate", serviceDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate", dartEffectiveDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartTerminDate", dartTerminDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode", reversionCode);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataUserArea1", userArea1);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataUserArea2", userArea2);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertLevel", houseAccount);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertAgentId", ficaInd);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertAgentPro", agentTermStatus);
}

function onSubmit(){
	disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function noSuperiorAgent_changed()
    {
        if (getById("templateInd") == null)
            return;
        var fieldValue;
		if (getById("templateInd").checked)
		    fieldValue = "Y";
	    else
		    fieldValue = "N";
        if (fieldValue == "Y")
            disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", true);
		else 
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", false);

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId") != null) {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '**********';
            }
        }

        if (fieldValue == "Y")
        	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", true);
		else
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", false);

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro") != null) {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '***';
            }
        }
        if (fieldValue == "N")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value == '***') {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '';
            }
        }

        if (fieldValue == "N")
        {
            if(getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value == '**********') {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '';
            }
        }
        
        if(getById("operation").value =="INQUIRY")
        {
	        getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '';
	        getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '';
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", true);
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", true);
        }
    }
    
    function onDelete(){
	return true; 
}

function isRateOverRideDetailModalDialogRendered()
{
	var rateOverrideDisplayMode = getById("rateOverrideDisplayMode").value;
	return rateOverrideDisplayMode == "A" 
	    || rateOverrideDisplayMode == "U";
}

function displayRateOverRideDetailModalDialog()
{

}

function prepareRateOverRideDetailModalDialogControls()
{
	if (!isRowSelected("AgentCommissionTemplatePlanTableOverrideData"))
	{	
		getById("cmdRateOverrideDelete").disabled = true;
		getById("cmdRateOverrideUpdate").disabled = true;				
	}
	else
	{	
		getById("cmdRateOverrideDelete").disabled = false;
		getById("cmdRateOverrideUpdate").disabled = false;		
	}
}
/**
 * A callback method invoked by Rate Override index table
 * when a row is selected or unselected.
 */
function onAgentCommissionTemplatePlanTableOverrideDataRowSelection(a,  b)
{
	prepareRateOverRideDetailModalDialogControls();
}

/**
 * A callback method invoked by Rate Override modal dialog when it is closed.
 */
function onRateOverRideDetailModalDialogClose()
{
	prepareRateOverRideDetailModalDialogControls();
}
		
/**
 * A callback method invoked by Rate Override modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onRateOverRideDetailModalDialogSubmit()
{
}