function initCustom()
{
	disableStandardButtons(true, true, true)
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, true)
	}
	return false 
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}
