function initCustom()
{
	if(getById("operation").value =="UPDATE"){
		disableButtons(true,false,true);		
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
	if(getById("operation").value =="UPDATE"){
		if(getById("fieldChangeInd").value == "true")
			disableButtons(false,false,false);
		else
			disableButtons(true,false,true);
	}
}

function onSubmit(){
	return true;
}

function onDelete(){
	return true; 
}

function prepareIDChangeTypeGroupModalDialogControls(){

}

function isIDChangeTypeGroupModalDialogRendered(){
	if(getById("idChangeDisplay")!=null)
	{
		if(getById("idChangeDisplay").value=="false"){
			return false;
		}else{
			return true;
		}
	}
}
function onIDChangeTypeGroupModalDialogClose(){

}

function onIDChangeTypeGroupModalDialogSubmit(){

}