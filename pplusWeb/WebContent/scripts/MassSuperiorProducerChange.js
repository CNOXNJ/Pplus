function initCustom(){
}
function enableButton(){
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true"){
		if(getById("operation")!=null && getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}	
	}else if(getById("operation")!=null && getById("operation").value == "UPDATE"){
		disableButtons(true,false,true);
	}else{
		disableButtons(true,true,true);
	}
}

function disableButtons(cancel, del, sub)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}