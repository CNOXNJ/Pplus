function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		disableFields(false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableFields(true, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableFields(true, true);
		disableButtons(true,true,true);
	}
}

function onNotepadMainNotepadAreaRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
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
	if(getById("fieldChangeInd").value == "true"){
		if(getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}	
	}
}

function disableFields(nType, nData)
{
	disableField("notepadNoteType", nType);
	disableField("notepadData", nData);
}

function onSubmit(){
	disableFields(false, false); 
}

function onDelete(){
	disableFields(false, false); 
}

function onAdd(){
	return true;
}