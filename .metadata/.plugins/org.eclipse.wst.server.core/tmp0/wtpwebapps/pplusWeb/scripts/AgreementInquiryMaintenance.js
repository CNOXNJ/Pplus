function initCustom()
{
	var isRulesLookupPageVisible = getById("isRulesLookupPageVisible").value;
	if (isRulesLookupPageVisible == "true")
	{
		disableButtons(false, true, true);
		return;
	}
	//C55964 START
	var savedCompanyCode = getById("savedCompanyCode").value;
	if (isRowSelected("AcrHindexModel"))
	{	
		if(savedCompanyCode == "CAF"){
			disableField("agentCommissionAgentCommissionAgentCommissionDataCafVestingCode", false);
		}else{
			disableField("agentCommissionAgentCommissionAgentCommissionDataCafVestingCode", true);
		}
	}else{
		disableField("agentCommissionAgentCommissionAgentCommissionDataCafVestingCode", true);
	}
	
	//myCondition();
	//C55964 END
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,false);
		getById("displayHierarchy").disabled=true;
		getById("changeprofileId").disabled=true;
		disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true );
		//CNODSS2PPS-119 - START
		if(savedCompanyCode == "CAF"){
			disableField("agentCommissionAgentCommissionAgentCommissionDataCafVestingCode", false);
		}
		//CNODSS2PPS-119 - END
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(true,false,true);
		disableFields(true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false );
		getById("changeprofileId").disabled=false;
		getById("displayHierarchy").disabled=false;
		getById("validateUpline").disabled=false;	
	}else if(getById("operation").value =="INQUIRY"){
		getById("changeprofileId").disabled=true;
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("displayHierarchy").disabled=true;
		getById("validateUpline").disabled=true;
	}else if(getById("operation").value =="NoContracts"){
		getById("changeprofileId").disabled=true;
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("addAgreements").disabled=true;
		getById("changeprofileId").disabled=true;
		getById("displayHierarchy").disabled=true;
	}
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertLevel", true);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentId", true);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentPro", true);	
}

function myCondition(){
	var savedCompanyCode = getById("savedCompanyCode").value;
	var savedTerminationDate = getById("agentCommissionAgentCommissionAgentCommissionDataTerminationDate").value;
	var reversionCodeValue = getById("agentCommissionAgentCommissionAgentCommissionDataReversionCode").value;

	if(isRowSelected("AcrHindexModel"))
	{
		if(savedCompanyCode == "CAF")// && savedTerminationDate == ""
		{
			if(reversionCodeValue == "T" || reversionCodeValue == "Z")
			{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertLevel", false);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentId", false);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentPro", false);	
			}
			else
			{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertLevel", true);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentId", true);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentPro", true);	
			}
		}
		//if(savedCompanyCode != "CAF")
		else
		{
			if(reversionCodeValue == "O" || reversionCodeValue == "5" || reversionCodeValue == "8")
			{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentId", false);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentPro", false);	
			}
			else
			{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentId", true);
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertAgentPro", true);	
			}
			if(reversionCodeValue == "L")
			{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertLevel", false);
			}else{
				disableField("agentCommissionAgentCommissionAgentCommissionDataRevertLevel", true);
			}
		}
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
if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
	
		if(getById("operation")!=null && getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}
	}else{
		if(getById("operation")!=null && getById("operation").value == "UPDATE"){
			disableButtons(false,false,true);
		}else{
			disableButtons(true,true,true);
		}
	}
}

function disableFields(profile, hierarchyLevel, contractTypeCode, distTableId, effectiveDate, advancePlanCode, noSuperiorAgent, superiorAgentId, superiorAgentProfile, referralFeeInd, expenseAllowanceInd, serviceFeeInd, netCommissionInd, netCommEligibilityDate, translNumber, regionNumber, waccIndicator, serviceDate, dartEffectiveDate, dartTerminDate, reversionCode, userArea1, userArea2, houseAccount, ficaInd, agentTermStatus, positionTypeInd, replacementInd)
{
	disableField("agentCommissionAgentProfile", profile);
	disableField("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel", hierarchyLevel);
	disableField("agentCommissionAgentCommissionAgentCommissionDataContractTypeCode", contractTypeCode);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDistTableId", distTableId);
	disableField("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate", effectiveDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataAdvancePlanCode", advancePlanCode);
	disableField("noSuperiorAgent", noSuperiorAgent);
	disableField("agentCommissionSuperiorAgentId", superiorAgentId);
	disableField("agentCommissionSuperiorAgentProfile", superiorAgentProfile);
	disableField("referralFeeInd", referralFeeInd);
	disableField("expenseAllowanceInd", expenseAllowanceInd);
	disableField("serviceFeeInd", serviceFeeInd);
	disableField("netCommissionInd", netCommissionInd);
	disableField("agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate", netCommEligibilityDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataTranslNumber", translNumber);
	disableField("agentCommissionAgentCommissionAgentCommissionDataRegionNumber", regionNumber);
	disableField("agentCommissionAgentCommissionAgentCommissionDataWaccIndicator", waccIndicator);
	disableField("agentCommissionAgentCommissionAgentCommissionDataServiceDate", serviceDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDartEffectiveDate", dartEffectiveDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate", dartTerminDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataReversionCode", reversionCode);
	disableField("agentCommissionAgentCommissionAgentCommissionDataUserArea1", userArea1);
	disableField("agentCommissionAgentCommissionAgentCommissionDataUserArea2", userArea2);
	disableField("houseAccount", houseAccount);
	disableField("ficaInd", ficaInd);
	disableField("agentCommissionAgentCommissionAgentCommissionDataAgentTermStatus", agentTermStatus);
	disableField("agentCommissionAgentCommissionAgentCommissionDataPositionTypeInd", positionTypeInd);
	disableField("replacementInd", replacementInd);
}

function onSubmit(){
	disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false );
}

function noSuperiorAgent_changed()
    {
        if (getById("noSuperiorAgent") == null)
            return;
        var fieldValue;
		if (getById("noSuperiorAgent").checked)
		    fieldValue = "Y";
	    else
		    fieldValue = "N";
        if (fieldValue == "Y")
        {
            var obj = getById("agentCommissionSuperiorAgentId");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("agentCommissionSuperiorAgentId");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionSuperiorAgentId") != null) {
                getById("agentCommissionSuperiorAgentId").value = '**********';
            }
        }

        if (fieldValue == "Y")
        {
            var obj = getById("agentCommissionSuperiorAgentProfile");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("agentCommissionSuperiorAgentProfile");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionSuperiorAgentProfile") != null) {
                getById("agentCommissionSuperiorAgentProfile").value = '***';
            }
        }
        if (fieldValue == "N")
        {
            if (getById("agentCommissionSuperiorAgentProfile").value == '***') {
                getById("agentCommissionSuperiorAgentProfile").value = '';
            }
        }

        if (fieldValue == "N")
        {
            if(getById("agentCommissionSuperiorAgentId").value == '**********') {
                getById("agentCommissionSuperiorAgentId").value = '';
            }
        }
        
        //begin ** SPR 23 ** VA ** 7/23/2008 ** Rel 8.02
        if(getById("operation").value =="INQUIRY")
        {
        getById("agentCommissionSuperiorAgentId").value = '';
        getById("agentCommissionSuperiorAgentProfile").value = '';
        disableField("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate", true);
		disableField("agentCommissionSuperiorAgentId", true);
		disableField("agentCommissionSuperiorAgentProfile", true);
        }
        //end ** SPR 23 ** VA ** 7/23/2008 ** Rel 8.02
    }
    
function onDelete(){
// SHK
	if (confirm("Do you want to delete the Agreement Record if Policy Hierarcy Records exist?")) {
		getById("overrideC763").value = "Y";
	} else {
		getById("overrideC763").value = "N";
	}
// SHK
	return true; 
}
    
function prepareIDChangeTypeGroupModalDialogControls(){

}

function isIDChangeTypeGroupModalDialogRendered(){
	if(getById("idChangeDisplay").value=="false"){
		return false;
	}else{
		return true;
	}
}

function onIDChangeTypeGroupModalDialogClose(){

}

function onIDChangeTypeGroupModalDialogSubmit(){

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
	if (!isRowSelected("AgentCommissionPlanTableOverrideData"))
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
function onAgentCommissionPlanTableOverrideDataRowSelection(a,  b)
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

/**
 * Prepare all applicable display attributes in anticipation 
 * of display of the Rules Lookup Input modal dialog.
 */
function prepareRulesLookupInputDialogModalDialogControls()
{
}

/**
 * @return A flag indicating whether the Rules Lookup Input 
 *         modal dialog should be displayed.
 */
function isRulesLookupInputDialogModalDialogRendered()
{
	var isRulesLookupInputDialogVisible = getById("isRulesLookupInputDialogVisible").value;
	return isRulesLookupInputDialogVisible == "true";
}

/**
 * A callback method invoked by the Rules Lookup Input 
 * modal dialog when it is submitted.
 */
function onRulesLookupInputDialogModalDialogSubmit()
{
	hideRulesLookupInputDialogModalDialog();
}

/**
 * A callback method invoked by the Rules Lookup Input 
 * modal dialog when it is closed.
 */
function onRulesLookupInputDialogModalDialogClose()
{
}

/**function indicatePanelOpening(panelId)
{
	getById("selectedPanel").value = panelId;
}*/
