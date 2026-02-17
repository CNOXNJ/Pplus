function initCustom()
{
	disableStandardButtons(true, true, true);
	getById("enter").disabled=true;
}

function enableButton()
{ 
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
		getById("enter").disabled=false;
		disableStandardButtons(true, true, false);
	}
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}