function initCustom()
{
	
	//CNODSS2PPS-126 START
	var savingCompanyCodeForSummaryScreen = getById("savingCompanyCodeForSummaryScreen").value;
	
		if(savingCompanyCodeForSummaryScreen == "CAF")
			{
				disableField("policyCommissionParticipationCode", false);
			}
			else
			{			
				disableField("policyCommissionParticipationCode", true);		
			}
	//CNODSS2PPS-126 END
	
	getById("verifyOfficeProducer").className="buttonBig";
	var pageState = getById("pageState").value 
	getById("verifyOfficeProducer").disabled = true;
	if(pageState == "PAGE_INITIAL")
	{
		disableButton(true, true, true);
	}
	if(pageState == "PAGE_CHANGED")
	{
		disableButton(false, true, false);
	}
	
}

function onSubmit()
{
	getById("policyCommissionNetCommEligibilityDate").disabled = false;
	getById("policyCommissionMaximumAdvanceAmount").disabled = false;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		disableButton(false, true, false)
	}
	if(getById("policyCommissionServicingAgent") != null && getById("policyCommissionServicingAgencyCode") != null){
	 if( getById("policyCommissionServicingAgent").value !="" ||getById("policyCommissionServicingAgencyCode").value !="")
		getById("verifyOfficeProducer").disabled = false;
	 else
		getById("verifyOfficeProducer").disabled = true;
	}
}

function disableButton(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}