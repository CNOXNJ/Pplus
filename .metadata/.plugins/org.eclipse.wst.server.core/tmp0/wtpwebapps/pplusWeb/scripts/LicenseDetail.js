function initCustom(){
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		disableLicFields(false, false, false, false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableLicFields(true, false, true, true, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableLicFields(true, true, true, true, true);
		disableButtons(false,true,true);
	}
	
	if(getById("countyLicenseDisplayMode")!=null){
		if(getById("countyLicenseDisplayMode").value=="U")
			disableField("countyCode",true);
		else
			disableField("countyCode",false);
		}
	if(getById("licenseLicenseType").value== "S" || getById("licenseLicenseType").value== "N"){
		disableField("licenseLicRenewalDate", true);
	}
}

function onLicenseMainLicenseSegDataRowSelection(tableRow, isSelected){	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
	}
	
} 

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}	
	}
	
	if(getById("operation").value == "UPDATE"){	
		var selStateVal = getValueOfColumn("LicenseMainLicenseSegData" , "licenseMainLicenseMainLicenseSegDataStateCode");
		var selLicTypeVal = getValueOfColumn("LicenseMainLicenseSegData" , "licenseMainLicenseMainLicenseSegDataLicenseType");
		if(selLicTypeVal == "FINRA" && selStateVal != "United States")
			disableField("licenseLicenseNumber",true);
		else
			disableField("licenseLicenseNumber",false);
	}
}

function disableLicFields(licenseStateCode,  licenseLicenseStatus,  licenseStatutoryCompanyCode,  licenseLicenseType,  value)
{

	disableField("licenseStateCode",licenseStateCode);
	disableField("licenseLicenseStatus",licenseLicenseStatus);
	disableField("licenseStatutoryCompanyCode",licenseStatutoryCompanyCode);
	disableField("licenseLicenseType",licenseLicenseType);

	disableField("licenseLicenseEffectiveDate",value);
	disableField("licenseLicenseNumber",value);
	disableField("licenseLicRenewalDate",value);
	disableField("residentInd",value);
	disableField("licenseContinuingEducationCode",value);
	disableField("licenseCountryCode",value);
	disableField("licenseRenewalCompanyCode",value);
	disableField("licenseUserArea1",value);
}    

function onSubmit(){
	disableLicFields(false, false, false, false, false);
	if(getById("licenseLicenseType").value== "S" || getById("licenseLicenseType").value== "N"){
		disableField("licenseLicRenewalDate", true);
	}
}

function onDelete(){
	disableLicFields(false, false, false, false, false); 
}

function licenseLicenseType_changed()
{
	if (getById("licenseLicenseType") == null)
		return;

	var fieldValue = getById("licenseLicenseType").value
	if (fieldValue == "S")
	{
		var obj = getById("licenseCorporateAgentId");
		if (obj != null)
		{
			obj.disabled = false;
			if (obj.enabledClassName != undefined)
				obj.className = obj.enabledClassName;
		}
		
		disableField("licenseLicRenewalDate", true);
	}
	else
	{
		var obj = getById("licenseCorporateAgentId");
		if (obj != null)
		{
			obj.disabled = true;
			// Save the original class name.
			if (obj.enabledClassName == undefined)
				obj.enabledClassName = obj.className;
			obj.className = 'textInputDisabled';
		}
	}

	if (fieldValue == "N")
	{
		var obj = getById("licenseNasdSeriesCodeRedef");
		if (obj != null)
		{
			obj.disabled = false;
			if (obj.enabledClassName != undefined)
				obj.className = obj.enabledClassName;
		}
		
		disableField("licenseLicRenewalDate", true);
		if (getById("operation").value == "ADD")
			getById("licenseLicRenewalDate").value = getById("defaultFinraLicenseDate").value;
	}
	else
	{
		var obj = getById("licenseNasdSeriesCodeRedef");
		if (obj != null)
		{
			obj.disabled = true;
			// Save the original class name.
			if (obj.enabledClassName == undefined)
				obj.enabledClassName = obj.className;

			obj.className = 'textInputDisabled';
		}
	}

	if (fieldValue == "N" ||
		fieldValue == " ")
	{
		var obj = getById("residentInd");
		if (obj != null)
		{
			obj.disabled = true;
			// Save the original class name.
			if (obj.enabledClassName == undefined)
				obj.enabledClassName = obj.className;

			obj.className = 'textInputDisabled';
		}
	}
	else
	{
		var obj = getById("residentInd");
		if (obj != null)
		{
			obj.disabled = false;
			if (obj.enabledClassName != undefined)
				obj.className = obj.enabledClassName;
		}
	}

	if (fieldValue == "N" ||
		fieldValue == " ")
	{
		var obj = getById("licenseContinuingEducationCode");
		if (obj != null)
		{
			obj.disabled = true;
			// Save the original class name.
			if (obj.enabledClassName == undefined)
				obj.enabledClassName = obj.className;

			obj.className = 'textInputDisabled';
		}
	}
	else
	{
		var obj = getById("licenseContinuingEducationCode");
		if (obj != null)
		{
			obj.disabled = false;
			if (obj.enabledClassName != undefined)
				obj.className = obj.enabledClassName;
		}
	}

	if (fieldValue == "B" ||
		fieldValue == "C" ||
		fieldValue == "F" ||
		fieldValue == "G" ||
		fieldValue == "H" ||
		fieldValue == "I")
	{
		disableField("licenseLicRenewalDate",false);
	}

	if(getById("operation").value !="UPDATE")
	{
		if (fieldValue == "N")
		{
			if (getById("licenseContinuingEducationCode") != null)
			{
				getById("licenseContinuingEducationCode").value = 'N';
			}
		}

		if (fieldValue == "B" ||
			fieldValue == "C" ||
			fieldValue == "F" ||
			fieldValue == "G" ||
			fieldValue == "H" ||
			fieldValue == "I" ||
			fieldValue == "S" ||
			fieldValue == " ")
		{
			if (getById("licenseNasdSeriesCodeRedef") != null)
			{
				getById("licenseNasdSeriesCodeRedef").value = ' ';
			}
		}

		if (fieldValue == "B" ||
			fieldValue == "C" ||
			fieldValue == "F" ||
			fieldValue == "G" ||
			fieldValue == "H" ||
			fieldValue == "I" ||
			fieldValue == "S" ||
			fieldValue == " ")
		{
			getById("residentInd").checked = false;
		}

		if (fieldValue == "B" ||
			fieldValue == "C" ||
			fieldValue == "F" ||
			fieldValue == "G" ||
			fieldValue == "H" ||
			fieldValue == "I" ||
			fieldValue == "N")
		{
			if (getById("licenseCorporateAgentId") != null)
			{
				getById("licenseCorporateAgentId").value = '';
			}
		}
	}

	enableButton()
}

function isCountyDetailModalDialogRendered()
{
	var countyLicenseDisplayMode = getById("countyLicenseDisplayMode").value;
	return countyLicenseDisplayMode == "A" 
	    || countyLicenseDisplayMode == "U";
}

function displayCountyLicenseModalDialog()
{
	
}

function prepareCountyDetailModalDialogControls()
{
	if (!isRowSelected("LicenseCtyStrmData"))
	{	
		getById("cmdCountyLicenseDelete").disabled = true;
		getById("cmdCountyLicenseUpdate").disabled = true;
	}
	else
	{	
		getById("cmdCountyLicenseDelete").disabled = false;
		getById("cmdCountyLicenseUpdate").disabled = false;
	}
}
/**
 * A callback method invoked by County License index table
 * when a row is selected or unselected.
 */
function onLicenseCtyStrmDataRowSelection(a,  b)
{
	prepareCountyDetailModalDialogControls();
}

/**
 * A callback method invoked by County License modal dialog when it is closed.
 */
function onCountyDetailModalDialogClose()
{
	prepareCountyDetailModalDialogControls();
}
		
/**
 * A callback method invoked by County License modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onCountyDetailModalDialogSubmit()
{
	disableField("countyCode",false);
}
//Begin ** SPR 171 ** VA ** 8/5/2008 ** Rel 8.02
function onAddCounty()
{
disableLicFields(false, false, false, false, false); 
}

function onUpdateCounty()
{
disableLicFields(false, false, false, false, false); 
}

function onDeleteCounty()
{
disableLicFields(false, false, false, false, false); 
}
//End ** SPR 171 ** VA ** 8/5/2008 ** Rel 8.02

function addOnClick(){
disableLicFields(true, true, true, true, true);
}

function countyLicnStatus_changed()
    {
        if (getById("countyLicnStatus") == null)
            return;
        var fieldValue = getById("countyLicnStatus").value
        if (fieldValue == "T")
        {
			var obj = getById("countyDetailModalDialogModalDialogForm:countyLicnTermDate");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("countyDetailModalDialogModalDialogForm:countyLicnTermDate");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "T")
        {
			var obj = getById("countyLicnTermReason");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("countyLicnTermReason");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "A" || 
             fieldValue == "P")
        {
            if (getById("countyDetailModalDialogModalDialogForm:countyLicnTermDate") != null) {
                getById("countyDetailModalDialogModalDialogForm:countyLicnTermDate").value = '';
            }
        }

        if (fieldValue == "A" || 
             fieldValue == "P")
        {
            if (getById("countyLicnTermReason") != null) {
                getById("countyLicnTermReason").value = ' ';
            }
        }

    }
