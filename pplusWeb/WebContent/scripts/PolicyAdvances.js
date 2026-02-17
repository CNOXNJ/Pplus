function initCustom()
{
	var operation = getById("operation").value
	
	if(operation == "UPDATE")
	{
		if(getById("requestedFromHistory").value == "Y" )
			disableStandardButtons(true, true, true)
		else
			disableStandardButtons(true, false, true)
		document.all.AdvancesRecordDiv.style.display = "none"
		document.all.searchOptions.style.display = "none"
		document.all.bookmark1.style.display = "none"
	}
	else if(operation == "ADD")
	{
		disableStandardButtons(true, true, true)
		document.all.advanceAdjustments.style.display = "none"
		document.all.advanceDetail.style.display = "none"
		document.all.bookmark2.style.display = "none"
		document.all.bookmark3.style.display = "none"
	}
	
	if (isRowSelected("AdvancesRecord"))
	{
		disableStandardButtons(true, true, false)
		document.all.advanceAdjustments.style.display = "block"
		document.all.advanceDetail.style.display = "block"
		document.all.bookmark2.style.display = "block"
		document.all.bookmark3.style.display = "block"
	}
}
function onSearch()
{
	disableField("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdvanceDateAdjustment", true);
	
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButton()
{
	var operation = getById("operation").value
	
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(true, true, false);
		if (isRowSelected("AdvancesRecord")){
			disableStandardButtons(false, true, false);
		}
		if(operation == "UPDATE"){
			if(getById("requestedFromHistory").value == "Y" )
				disableStandardButtons(false, true, true);
			else
				disableStandardButtons(false, false, false);
		}
	}
	
}

function adjustAdvanceEvent_changed()
   {
       if (getById("adjustAdvanceEvent") == null)
           return;
       var fieldValue;
	if (getById("adjustAdvanceEvent").checked)
	    fieldValue = "Y";
    else
	    fieldValue = "N";
       if (fieldValue == "N")
       {
           var obj = getById("trxDebitCredit");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("trxDebitCredit");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 

       if (fieldValue == "N" || getCheckedRadio(document.getElementsByName("trxDebitCredit")).value == "N")
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdjustmentAmount");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {

			var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdjustmentAmount");
	           if (obj != null) {
	               obj.disabled = false;
	               if (obj.enabledClassName != undefined)
	                   obj.className = obj.enabledClassName;
	           }
			
       } 

       if (fieldValue == "N")
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxDescription");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxDescription");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 

       if (fieldValue == "N")
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationAdvanceToDate");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationAdvanceToDate");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 

   } 