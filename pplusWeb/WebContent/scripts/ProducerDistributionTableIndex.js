function initCustom()
{
	var page= getById("page").value;
	if(page =="ProducerDistributionTableIndex"){
		getById("clone").disabled = true;
		getById("indexAdd").disabled = true;
		dontShowButtons(true);
	}else if(page=="ProducerDistributionIndexMaintenance"){
		getById("indMainDelete").disabled  =true;
		getById("indMainMaintain").disabled=true;
		if(getById("validationDte").innerHTML=="Dec 31, 9999" && getById("indMainDetailMode").value!="ADD"){
			getById("indMainValidate").disabled=false;		
		}
		else
		{
			getById("indMainValidate").disabled=true;
		}		
	}else if(page=="ProducerDistributionMaintenance"){
		modifyOnClickDeleteEvent();
		if (getById("mainDetailMode").value == "UPDATE")
		{
			disableDropDowns(true);
			disableButtons(true, false,true);
		}
		else{
			disableButtons(true, true,true);
		}
	}else if(page=="TemplateSelection"){
		getById("select").disabled=true;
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
		if (getById("mainDetailMode").value == "UPDATE")
		{
			disableButtons(false, false,false);
		}
		else{
			disableButtons(false, true,false);
		}
	}
}

function tableNumberChange(){
	var num= trim(getById("tableNumber").value);
	if(num==""){
		if(getById("indexAdd").disabled==false){
			alert("Table Number must be entered");
		}		
		getById("clone").disabled=true;
		getById("indexAdd").disabled = true;
	}
	else{
		if(num.length<3){
			var i=3-num.length;
			while(i>0){
				num="0"+num;
				i--;
			}
			getById("tableNumber").value=num;
		}
		if(!idAddIsInTable()){
			getById("indexAdd").disabled = false;
		}else{
			getById("indexAdd").disabled = true;
		}
		if(getById("indexMaintain").disabled==false){
			getById("clone").disabled=false;
		}
	}
}

function onDistModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		dontShowButtons(false);
		if(getById("tableNumber").value!=""){
			getById("clone").disabled = false;
		}
	}	
	else{
		dontShowButtons(true);
		getById("clone").disabled = true;
	}

} 

function dontShowButtons(check) 
{
		getById("indexMaintain").disabled = check;
		getById("indexTerminate").disabled = check;
		getById("indexDelete").disabled = check;
}

function cloneOnClick()
{
    if (idCloneIsInTable()){
        alert("Table was already cloned and exists within table.");
        return false;
    }
    else {
        var confirming = confirm("Are you sure you want to Clone this Producer Distribution Table?");
        if (confirming == true) 
        	return true;
        else
        	return false;
    }
}

function idCloneIsInTable() 
{
    for (var i = 2; i < getById("DistModel").rows.length; i++) {
    	 var tableId = buildIdSuffix("distModelDistTableId", i-2);
 		 var tableIdcellValue = getById(tableId).innerHTML;		
 		 var termDate = buildIdSuffix("distModelTerminationDte", i-2);
 		 var termDatecellValue = getById(termDate).innerHTML;		
        if (trim(getById("tableNumber").value.toUpperCase()) == tableIdcellValue.toUpperCase()
        &&  termDatecellValue == "Dec 31, 9999") {
            return true;
        }
    }
    return false;
}

function idAddIsInTable() 
{
	for (var i = 2; i < getById("DistModel").rows.length; i++) {
		var tableId = buildIdSuffix("distModelDistTableId", i-2);
		if(getById(tableId) != null){
			var tableIdcellValue = getById(tableId).innerHTML;		
			if (trim(getById("tableNumber").value.toUpperCase()) == tableIdcellValue.toUpperCase()) {
			     return true;
			}
		}
	}
    return false;
}

function terminateOnClick()
{
	var termDate= getById("terminationDate").value;
	if(termDate){
		var confirming = confirm("Are you sure you want to Terminate/Activate this Producer Distribution Table?");
	    if (confirming == true) {
	    	return true;
	    }else{
	    	return false;
	    }	
	}else{
		alert("Must enter a valid Termination Date in order to perform Terminate/Activate process.");
		return false;
	}
}

function onDelete()
{
	var page= getById("page").value;
	if(page =="ProducerDistributionTableIndex"){
		var confirming = confirm("Are you sure you want to Delete this Producer Distribution Table?");
	    if (confirming == true) {
	    	return true;
	    }else{
	    	return false;
	    }	
	}else if(page =="ProducerDistributionMaintenance"){
	    var confirming = confirm("Are you sure you want to delete this Producer Distribution?");
	    if (confirming == true) {
			disableDropDowns(false);
			document.getElementById('Delete').click();
			return true;
		}else{
			return false;
		}
	}
}

function onDists1ModelRowSelection(tableRow, isSelected)
{	
	if(isSelected)
	{
		getById("indMainDelete").disabled  =false;
		getById("indMainMaintain").disabled=false;
		getById("indMainValidate").disabled=false;
	}	
	else
	{
		getById("indMainDelete").disabled  =true;
		getById("indMainValidate").disabled=true;
		getById("indMainMaintain").disabled=true;
	}
} 

function useTemplateOnClick()
{
	var val = trim(getById("templateId").value);
    if ( val == "" || val ==null){
        alert("Must enter or select a Template Id in order to perform Use Template process.");
        return false;
    }
    else {
        var confirming = confirm("Are you sure you want to create Producer Distribution Table records based on selected Template?");
        if (confirming == true){
            return true;
        }else{
        	return false;
        }
    }
}

function onSubmit()
{
	disableDropDowns(false);
}

function onCancel(){

	var page= getById("page").value;
	if(page =="ProducerDistributionMaintenance"){
		disableField("compElemntOrGrp", true);
		disableField("productOrGroup", true);
		disableField("percentSplit", true);
		disableField("compStartDte", true);
		disableField("compEndDte", true);
		disableField("credtAgtAcctId", true);
		disableField("credtPyeeAgtId", true);
		disableField("compStartDte", true);
	}else{
		disableField("templateId", true);
	}
}

function disableDropDowns(check){
	disableField("compElemntOrGrp", check);
	disableField("productOrGroup", check);
}

/* Remove trailing white spaces from a string */
function trim(stringItem) {
	return stringItem.replace(/\s+$/g, "");
}	// --- end of trim(stringItem)

function onAprModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("select").disabled=false;
	}	
	else{
		getById("select").disabled=true;
	}
} 

function addOnClick(){
	return true;
}

function maintainOnClick(){
	return true;
}

function modifyOnClickDeleteEvent(){
	var deleteButton = document.getElementById("deletebutton");
	if(!deleteButton)
		return;
	deleteButton.onclick = onDelete;
}