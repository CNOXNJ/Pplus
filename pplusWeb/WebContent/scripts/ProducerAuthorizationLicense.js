function initCustom(){
	
	if(getById("operation").value=="INQUIRY")
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,true,true,true,true);
		disableButtons(false, true, false);
	}
	
}

function onLicenseIndexRowSelection(tableRow, isSelected){	
	if(isSelected){
		disableLicFields(false,false,false,false,false,false,false,false,false,false,false,false,false,false);
	}	
	
} 
function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("operation").value =="ADD")
	{
		if(getById("fieldChangeInd").value == "true"){
			disableButtons(false , true, false)
	}	
	}
	
	if(getById("operation").value =="UPDATE")
	{
		if(getById("fieldChangeInd").value == "true"){
			disableButtons(false , false, false)
	}	
	}
}

function disableLicFields(stateCode,  licenseType,  licenseLoa,  licLoaEffDate,  licExpirationDate,  licenseNumber,  licenseLoaStatus,  residentInd,  countryCode,  licUserArea,  loaUserArea,termDate,termReason,corpAgentId)
{
	disableField("producerLicenseSegmentStateCode",stateCode);
	disableField("producerLicenseSegmentLicenseType",licenseType);
	disableField("producerLicenseLoaSegmentLicenseLoa",licenseLoa);
	disableField("producerLicenseLoaSegmentLicLoaEffDate",licLoaEffDate);
	disableField("producerLicenseSegmentLicExpirationDate",licExpirationDate);
	disableField("producerLicenseSegmentLicenseNumber",licenseNumber);
	disableField("producerLicenseLoaSegmentLicenseLoaStatus",licenseLoaStatus);
	disableField("residentInd",residentInd);
	disableField("producerLicenseSegmentCountryCode",countryCode);
	disableField("producerLicenseSegmentUserArea",licUserArea);
	disableField("producerLicenseLoaSegmentUserArea",loaUserArea);
	disableField("producerLicenseLoaSegmentLicLoaTermDate",termDate);
	disableField("producerLicenseLoaSegmentLoaTermReason",termReason);
	disableField("producerLicenseSegmentCorporateAgentId",corpAgentId);
}

function disableSpecFields(termDate,termReason,corpAgentId)
{
	disableField("producerLicenseLoaSegmentLicLoaTermDate",termDate);
	disableField("producerLicenseLoaSegmentLoaTermReason",termReason);
	disableField("producerLicenseSegmentCorporateAgentId",corpAgentId);
}

function onSubmit(){
	disableLicFields(false,false,false,false,false,false,false,false,false,false,false,false,false,false);//
	if(getById("actionfield").value =="8" ||getById("actionfield").value =="9")
	{
			var answer=confirm("Are you sure you want to delete this record");
			if(answer)
				getById("confirm").value ="yes";
			else
				getById("confirm").value ="no";
	}
}

function onDelete(){
	
}

function onChangeActionField()
{
	if(getById("actionfield").value ==" ")//all loa 
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,true,true,true,true);
		getById("addLOA").disabled = true
		disableButtons(false, true, true);
		return;
	}
	
	var row=getById("LicenseIndex_SelectedRows").value;
	var index=getSelectedRowIndex("LicenseIndex");
	if (isRowSelected('LicenseIndex')) 
	{
		if(getById("licenseIndexLicenseType["+index+"]").innerHTML=="SUBSIDIARY")
		{
			if(getById("actionfield").value=="3"||getById("actionfield").value=="4" ||getById("actionfield").value=="6"
			||getById("actionfield").value=="7"||getById("actionfield").value=="9"){
				disableLicFields(true, true, true, true, true, true, true, true, true, true, true,true,true,true);//
			return;
			}
		}
	}
	if(getById("actionfield").value=="2" &&getById("producerLicenseSegmentLicenseType").value=="S")
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,true,true,true,true);
		return;
	}
	if(getById("actionfield").value=="5" &&getById("licenseIndexLicenseType["+index+"]").innerHTML=="SUBSIDIARY")
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,false,false,false,false,true);
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
		return;
	}
		if(getById("actionfield").value =="1")//all loa
	{
		disableLicFields(false,false,true,false,false,false,false,false,false,false,false,true,true,true)
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="2")//specific loa
	{
		disableLicFields(false,false,true,false,false,false,true,false,false,false,true,true,true,true)
		getById("addLOA").disabled = false
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="3")//update license
	{
// SHK
		disableLicFields(true,true,true,true,false,false,true,false,false,false,true,true,true,true)
// SHK
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="4")//update loa
	{
// SHK
		disableLicFields(true,true,true,false,true,true,false,true,true,true,false,true,true,true)
// SHK
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="5")//Terminate license
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,false,false,false,false,true)
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="6")//Terminate loa
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,false,false,false,true)
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="7")//Add loa record
	{
		disableLicFields(true,true,false,false,true,true,false,true,true,true,false,true,true,true)
		getById("addLOA").disabled = false
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="8")//Delete license
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,true,true,true,true)
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
	if(getById("actionfield").value =="9")//delete loa
	{
		disableLicFields(true,true,true,true,true,true,true,true,true,true,true,true,true,true)
		getById("addLOA").disabled = true
		disableButtons(false, true, false);
	}
}

function onAddLOA()
{
	disableLicFields(false,false,false,false,false,false,false,false,false,false,false,false,false,false);
}
function prepareLoaDetailModalDialogControls()
{
}
function displayLoaDetailModalDialog()
{
}
function isLoaDetailModalDialogRendered(){
	if(getById("operation").value =="ADDLOA")
		return true;
	else
		return false;
}

function onLoaDetailModalDialogSubmit()
{
	
}

function onLoaDetailModalDialogClose()
{
	
}

function onStatusChange()
{
	disableField("loaDetailModalDialogModalDialogForm:loaTerminationDate", true)
	disableField("loaTermReason", true)
}