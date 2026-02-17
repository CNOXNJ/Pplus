function initCustom()
{
	getById("reverseEvents").className="buttonBig";
	getById("reverseEvents").disabled = true	
	
	if (isRowSelected("PolHistPremiumModel"))
	{		
		var eventValue = getValueOfColumn("PolHistPremiumModel", "polHistPremiumModelTrxCode");
		//CPK, CPW, CHR, CPH 		
		if(eventValue == "CHR" || eventValue == "CPK" || eventValue == "CPH"  ||  eventValue == "CPW" )
				disableField("reverseEvents",false)
	}
	
	var scrollInstruction = getById("scrollInstruction");
	var scrollInstructionValue = scrollInstruction.value;
	if (trim(scrollInstructionValue).length > 0)
		scrollContent(scrollInstructionValue);
	
	scrollInstruction.value = "";
}

function checkRadio()
{
	setFieldChange(false);
	var obj = getCheckedRadio(document.getElementsByName("dateSearchType"));
	if (getById("dateSearchType") == null || obj == null)
	{
		disableField("startDate",true)
        disableField("endDate",true)
        return;
	}

    var fieldValue = obj.value;
    var obj1 = getCheckedRadio(document.getElementsByName("searchType"));
    if(obj1.value == "B")
    {
	    if (fieldValue == "P" || fieldValue == "E")
	    {
	        disableField("startDate",false)
	        disableField("endDate",false)
	    }
	}
	else
	{
	   disableField("startDate",true)
	   disableField("endDate",true)
	}
}

function onShowReversalsChange()
{
	setFieldChange(false);
	// Ignore calls from onLoadMain()
	if (!event.srcElement)
		return;
	
	var policyEventSelection = getById("PolHistPremiumModel_SelectedRows");
	policyEventSelection.value = "";

	var producerEventSelection = getById("AgthistModel_SelectedRows");
	producerEventSelection.value = "";
}