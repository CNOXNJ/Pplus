function initCustom()
{
	disableStandardButtons(true, true, true);
}

function enableButtons()
{ 
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	}
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function onSubmit(){

}