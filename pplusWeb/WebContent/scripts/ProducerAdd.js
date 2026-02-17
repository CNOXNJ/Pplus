function initCustom()
{
	modifyOnClickSubmitEvent();
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
// SHK
		disableCorporateFields(false);
// SHK
	}
	else if(masterInd == "INDIVIDUAL")
	{
// SHK
		disableIndividualFields(false);
// SHK
	}
	disableStandardButtons(true, true, true) ;
	if( masterInd != "NONE")
	{
		if(!mandatoryFldsEmpty())
		disableStandardButtons(false, true, true) ;
	}
	
}

function modifyOnClickSubmitEvent(){
	var submitButton = document.getElementById("submitbutton");
	
	if(!submitButton)
		return;
	submitButton.onclick = submitOnClick_Custom;
}

function submitOnClick_Custom(){
	var today = new Date();
	var aprDate = convertStringToDate(getById("agentPersonalEffectiveDate").value);

	if(getById("hasContracts").value=="true"){
		if(today<aprDate){
			var conf = confirm("Contract/ Agreements will not be added as Contracts are future dated");
			if (conf == false)
    			return false;
		}
	}
	document.getElementById('Submit').click();
	return true;
}

function mandatoryFldsEmpty(){

 if(getById("agentPersonalEffectiveDate").value == "")
 	return true;
 if(getById("agentPersonalAgencyNumber").value == "")
 	return true;
 if(getById("agentPersonalAgentType").value == "")
 	return true;
 if(getById("agentPersonalRegionCode").value == "")
 	return true;
 if(getById("agentPersonalAddressLine1").value == "")
	 return true;
 if(getById("agentPersonalCityCode").value == "")
 	return true;
 if(getById("agentPersonalStateCode").value == "")
 	return true;
 if(getById("agentPersonalZipPrefix").value == "")
 	return true;
if(getById("agentPersonalCountryCode").value == "")
 	return true;
 if(getById("paymentMethod").value == "")
 	return true;
 if(getById("frequencyCode").value == "")
 	return true;
else
	return false;

}

function disableCorporateFields(option)
{
	disableField("agentPersonalCorpTaxNumber", option);
	disableField("agentPersonalCorpTaxSuffix", option);
	disableField("agentPersonalCorporateName", option);
	disableField("agentPersonalSexCode", option);
	disableField("agentPersonalNationalProdNo", option);
	disableField("agentPersonalBirthDate", option);
	disableField("agentPersonalMprPayNameCode", option);
}

function disableIndividualFields(option)
{
	disableField("agentPersonalTaxNumber", option);
	disableField("agentPersonalTaxSuffix", option);
	disableField("agentPersonalLastName", option);
	disableField("agentPersonalFirstName", option);
	disableField("agentPersonalMiddleName", option);

	disableField("agentPersonalNamePrefix", option);
	disableField("agentPersonalNameSuffix", option);
	disableField("agentPersonalSexCode", option);
	disableField("agentPersonalNationalProdNo", option);	
	disableField("agentPersonalMprPayNameCode", option);
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButtons()
{
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	}
}

function onSubmit()
{
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
	else
	{
		if (getById("agentPersonalSexCode") == null)
            return;
        var sexCode = getById("agentPersonalSexCode").value
        
        if (sexCode == "E")
        {
        	disableField("agentPersonalCorpTaxNumber", false);
        	disableField("agentPersonalCorpTaxSuffix", false);
        }

        if (sexCode == "F" || 
             sexCode == "M")
        {
        	disableField("agentPersonalTaxNumber", false);
        	disableField("agentPersonalTaxSuffix", false);
        }
	}
}

function showPayInfo()
{
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
}

function showCommOptions()
{
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
}

function disableAllFields(option)
{
	disableField("agentPersonalCorpTaxNumber", option);
	disableField("agentPersonalCorpTaxSuffix", option);
	disableField("agentPersonalCorporateName", option);
	disableField("agentPersonalSexCode", option);
	disableField("agentPersonalNationalProdNo", option);
	disableField("agentPersonalBirthDate", option);
	
	disableField("agentPersonalTaxNumber", option);
	disableField("agentPersonalTaxSuffix", option);
	disableField("agentPersonalLastName", option);
	disableField("agentPersonalFirstName", option);
	disableField("agentPersonalMiddleName", option);

	disableField("agentPersonalNamePrefix", option);
	disableField("agentPersonalNameSuffix", option);
	disableField("agentPersonalNationalProdNo", option);
	
	disableField("agentPersonalEffectiveDate", option);
	disableField("ssnVerifyInd", option);
	disableField("agentPersonalAgentType", option);
	disableField("agentPersonalOverCtrNumber", option);
	disableField("agentPersonalCrdNumber", option);
	disableField("agentPersonalAgencyNumber", option);
	disableField("agentPersonalRegionCode", option);
	disableField("payInfoFlag", option);
	disableField("savedTaxSuffix", option);
	disableField("agentPersonalAddressLine1", option);
	disableField("agentPersonalAddressLine2", option);
	disableField("agentPersonalAddressLine3", option);
	disableField("agentPersonalAddressLine4", option);
	disableField("agentPersonalCityCode", option);
	disableField("agentPersonalStateCode", option);
	disableField("agentPersonalCountryCode", option);
	disableField("agentPersonalZipPrefix", option);
	disableField("agentPersonalZipSuffix", option);
	
	disableField("agentPersonalAccountNumber", option);
	disableField("agentPersonalTransitRoutingNumber", option);
	disableField("agentPersonalPayNameCode", option);
	disableField("agentPersonalMaximumAdvanceBalance", option);
	disableField("agentPersonalAdvanceInterestRateCode", option);
	disableField("netCommissionInd", option);
	disableField("agentPersonalNetCommEligibilityDate", option);
	disableField("agentPersonalProtectedCommissionLimit", option);
	disableField("agentPersonalMinCheckOverride", option);
	disableField("agentPersonalHoldCode", option);
	disableField("employeeInd", option);
	disableField("agentPersonalEoPolicyNumber", option);
	disableField("agentPersonalEoEffectiveDate", option);
	disableField("agentPersonalEoEndDate", option);
	disableField("agentPersonalUserArea1", option);
	disableField("agentPersonalUserArea2", option);
}

function agentPersonalPayNameCode_changed()
{
   	enableButtons();
	if( getById("masterInd").value != "NONE")
		return;
	
    if (getById("agentPersonalSexCode") == null)
        return;
    var sexCode = getById("agentPersonalSexCode").value  
                      
    if(sexCode == "E")
    {
    	if(getById("agentPersonalMprPayNameCode").value =="C")
    	{
// SHK
    		disableField("agentPersonalCorporateName", false);
    		disableField("agentPersonalFirstName", false);
    		disableField("agentPersonalMiddleName", false);
    		disableField("agentPersonalLastName", false);
// SHK
    		getById("agentPersonalLastName").value = '';
    		getById("agentPersonalMiddleName").value = '';
    		getById("agentPersonalFirstName").value = '';
    	}
    	else
    	{
// SHK
    		disableField("agentPersonalFirstName", false);
        	disableField("agentPersonalMiddleName", false);
        	disableField("agentPersonalLastName", false);
        	disableField("agentPersonalCorporateName", false);
// SHK
    	}
    }
    else
    {
    	if(getById("agentPersonalMprPayNameCode").value=="I")
    	{
// SHK
    		disableField("agentPersonalCorporateName", false);
    		getById("agentPersonalCorporateName").value = '';
    		disableField("agentPersonalLastName", false);
    		disableField("agentPersonalMiddleName", false);
    		disableField("agentPersonalFirstName", false);
// SHK
    	}
    	else if(getById("agentPersonalMprPayNameCode").value=="N")
    	{
// SHK
    		disableField("agentPersonalCorporateName", false);
    		disableField("agentPersonalLastName", false);
    		disableField("agentPersonalMiddleName", false);
    		disableField("agentPersonalFirstName", false);
// SHK
    		getById("agentPersonalLastName").value = '';
    		getById("agentPersonalMiddleName").value = '';
    		getById("agentPersonalFirstName").value = '';
        }
    	else
    	{
// SHK
    		disableField("agentPersonalCorporateName", false);
    		disableField("agentPersonalLastName", false);
    		disableField("agentPersonalMiddleName", false);
    		disableField("agentPersonalFirstName", false);
// SHK
    	}
    	
    }
 }

function agentPersonalSexCode_changed()
{
   	enableButtons();
   	
	if( getById("masterInd").value != "NONE")
		return;
	
    if (getById("agentPersonalSexCode") == null)
        return;
    var sexCode = getById("agentPersonalSexCode").value
        
    if (sexCode == "E")
    {
// SHK
    	disableField("agentPersonalCorpTaxNumber", false);
		disableField("agentPersonalCorpTaxSuffix", false);
// SHK
		disableField("agentPersonalTaxNumber", false);
		disableField("agentPersonalTaxSuffix", false);
		
    	getById("agentPersonalCorpTaxNumber").value=getById("savedTaxId").value;
    	getById("agentPersonalCorpTaxSuffix").value=getById("savedTaxSuffix").value;
    	getById("agentPersonalTaxNumber").value="";
    	getById("agentPersonalTaxSuffix").value="";
    }else if (sexCode == "F" || sexCode == "M"){
		disableField("agentPersonalCorpTaxNumber", false);
		disableField("agentPersonalCorpTaxSuffix", false);
// SHK
		disableField("agentPersonalTaxNumber", false);
		disableField("agentPersonalTaxSuffix", false);
// SHK
    	getById("agentPersonalTaxNumber").value = getById("savedTaxId").value;
    	getById("agentPersonalTaxSuffix").value=getById("savedTaxSuffix").value;
    	getById("agentPersonalCorpTaxNumber").value="";
    	getById("agentPersonalCorpTaxSuffix").value="";
	}else{
    	getById("agentPersonalTaxNumber").value="";
    	getById("agentPersonalTaxSuffix").value="";
    	getById("agentPersonalCorpTaxNumber").value="";
    	getById("agentPersonalCorpTaxSuffix").value="";
    	getById("agentPersonalCorporateName").value = '';
    	getById("agentPersonalLastName").value = '';
    }
    
    agentPersonalPayNameCode_changed();
}

function isAgentPlanRecordDetailGroupModalDialogRendered()
{
	var commOptionsDisplayMode = getById("commOptionsDisplayMode").value;
	return commOptionsDisplayMode == "A" 
	    || commOptionsDisplayMode == "U";
}

function prepareAgentPlanRecordDetailGroupModalDialogControls()
{
	if (!isRowSelected("AgentPersonalAgentPlan"))
	{
		getById("DeleteCommOptions").disabled = true;
		getById("UpdateCommOptions").disabled = true;
	}
	else
	{
		getById("DeleteCommOptions").disabled = false;
		getById("UpdateCommOptions").disabled = false;
	}

}

/**
 * A callback method invoked by Pay Info index table
 * when a row is selected or unselected.
 */
function onAgentPersonalAgentPlanRowSelection()
{
	prepareAgentPlanRecordDetailGroupModalDialogControls();
}

/**
 * A callback method invoked by Pay Info Detail modal dialog when it is closed.
 */
function onAgentPlanRecordDetailGroupModalDialogClose()
{
	prepareAgentPlanRecordDetailGroupModalDialogControls();
}
		
/**
 * A callback method invoked by Pay Info Detail modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onAgentPlanRecordDetailGroupModalDialogSubmit()
{
}

	
function onAddCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}

function onUpdateCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}

function onDeleteCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}