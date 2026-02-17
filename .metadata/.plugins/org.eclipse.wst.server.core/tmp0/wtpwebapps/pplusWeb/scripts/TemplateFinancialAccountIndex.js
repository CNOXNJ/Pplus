function initCustom() {
	var P_STATE = getById("operation");
	if(P_STATE.value == "" || P_STATE == null)
	{
		getById("maintain").disabled = true;
    	getById("add").disabled = true;
    	disableStandardButtons(true, true, true);
	}
    if(P_STATE.value == "FA_TEMP_ROW_UNSELECTED")
	{
		onProdfacompfaModelRowSelection(null, true)
	}
	if(P_STATE.value == "FA_TEMP_ROW_SELECTED")
	{
		onProdfacompfaModelRowSelection(null, false)
	}
}

function viewAddBtnOnClick()
{ 	
	 // TODO   
}

function onProdfacompfaModelRowSelection(tableRow, isSelected)
{  
	if(isSelected)
	{
		getById("maintain").disabled = false;
		disableStandardButtons(true, false, true);
	}
	else
	{
 		getById("maintain").disabled = true;
 		disableStandardButtons(true, true, true);
	}
}

function accountIdChanged()
{
	var acctSel = document.getElementById("accountId").value;
    for (var i = 0; i < ProdfacompfaModel_RowCount; i++)
    {
   		 var acctId = buildIdSuffix("prodfacompfaModelAgentAccountId", i);
		 var acctIdcellValue = getById(acctId).innerHTML;
         if (acctSel == acctIdcellValue) {
	         getById("add").disabled = true;
             alert("Account already exists . Please select another account");
             return false;
    	}
    }
	
	if(document.getElementById("accountId").value == "" )
		getById("add").disabled = true;
	else
		getById("add").disabled = false;
		
	return false
}

function onDelete()
{
	
}

function disableStandardButtons(sub , del , cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}


