function disableButtons(cancel, del, ent)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = true;}
	getById("enter").disabled=ent;
}

function enableButtons()
{
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true"){
		disableButtons(false,true,false);
	}else{
		disableButtons(true,true,true);
	}
}