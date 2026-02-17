function initCustom()
{
	if(getById("fieldChangeInd")!=null){
		getById("fieldChangeInd").value = "false";
	}
	enableButton();
}

function onSubmit(){
}

function onCancel(){
}

function disableButtons(cancel, del, sub)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton()
{
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true"){
		disableButtons(false,true,false);
	}else{
		disableButtons(true,true,true);
	}
}