function initCustom() {
	var operation = getById("operation");
	if(operation.value == "" || operation == null)
	{
		getById("maintain").disabled = true;
    	disableStandardButtons(true, true, true);
    	clearSelection("PrcgxPrhiModel");
	}
}

function onPrcgxPrhiModelRowSelection(tableRow, isSelected)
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

function disableStandardButtons(sub , del , cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButton()
{
	var operation = getById("operation");
    
	if(getById("fieldChangeInd").value == "true"){
		if(operation.value == "ADD")
		{
			disableStandardButtons(false, true, false)
		}
		if(operation.value == "UPDATE")
		{
			disableStandardButtons(false, false, false)
		}
	}
}

function initDetailSection()
{
	var operation = getById("operation");
    if(operation.value == "ADD")
	{
		disableStandardButtons(true, true, true)
	}
	if(operation.value == "UPDATE")
	{
		disableStandardButtons(true, false, true)
	}
	
}

function onCancel(){

	getById("compElemntOrGrp").disabled = true;
	getById("productOrGroup").disabled = true;
	
}
