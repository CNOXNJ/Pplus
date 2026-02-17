function initCustom()
{
	var pageState = getById("operation").value
	
	if(pageState == "DELETE/UPDATE")
	{
		disableButtons(true, false, true);
		disableFields(true, true, false, false);
	}
	if(pageState == "ADD")
	{
		disableButtons(true, true, true);
		disableFields(false, false, false, false);
		enableButton()	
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
	var pageState = getById("operation").value
	
	if(getById("fieldChangeInd").value == "true"){
		if(pageState == "DELETE/UPDATE")
		{
			disableButtons(false,false,false);
		}
		else if(pageState == "ADD")
		{
			disableButtons(false,true,false);
		}	
	}
	
}

function disableFields(effDte, proDate, restrictionCode, reasonMsg)
{
	getById("repositionTrxEffectiveDate").disabled = effDte;
	getById("repositionTrxRepositionTrxTransactionInformationProcessDate").disabled = proDate;
	getById("restrictionCode").disabled = restrictionCode;
	getById("repositionTrxRepositionTrxTransactionInformationReasonMsg").disabled = reasonMsg;
	
}

function onSubmit(){
	disableFields(false, false, false, false);
}

function onDelete(){
	disableFields(false, false, false, false);
}
