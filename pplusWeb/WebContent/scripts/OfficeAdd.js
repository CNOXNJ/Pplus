function initCustom()
{
	disableButtons(true,true,true,true);
	//TB5487
	var savedCompanyCodeForOfficeAdd = getById("savedCompanyCodeForOfficeAdd").value;
	if(savedCompanyCodeForOfficeAdd == "230"){
		disableField("agencyCBEnrollmentPlatform", false);
	}else{
		disableField("agencyCBEnrollmentPlatform", true);
	}
}

function disableButtons(cancel, del, sub, offIdChg)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	getById("officeIdChange").disabled = offIdChg;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false,true,false,true);
	else
		disableButtons(true,true,true,true);
}

function onSubmit(){
	return true;
}

function onVerify(){
	if(getById("agencyCBEffectiveDate").value=="")
		disableField("agencyCBEffectiveDate",true);
	if(getById("agencyCBAgencyName").value=="")
		disableField("agencyCBAgencyName",true);
	if(getById("agencyCBAddressLine1").value=="")
		disableField("agencyCBAddressLine1",true);
	if(getById("agencyCBCityCode").value=="")
		disableField("agencyCBCityCode",true);
	if(getById("agencyCBZipPrefix").value=="")
		disableField("agencyCBZipPrefix",true);	
}