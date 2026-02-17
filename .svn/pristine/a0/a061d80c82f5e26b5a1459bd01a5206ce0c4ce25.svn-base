function initCustom()
{
	disableStandardButtons(true, false, true)
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, false, false)
	}
	return false 
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}