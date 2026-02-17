function initCustom(){
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		disableDedFields(false, false, false, false, false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableDedFields(true, false, false, false, false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableDedFields(true, true, true, true, true, true);
		disableButtons(true,true,true);
	}else if(getById("operation").value =="MaxDeductions"){
		disableDedFields(true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("add").disabled=true;
	}
}

function onAgentPersonalMiscellaneousDeductionsRowSelection(tableRow, isSelected){	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
	}
} 

function disableButtons(cancel, del, sub){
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

function disableDedFields( agentPersonalMiscellaneousDeductionsDeductionType,  agentPersonalMiscellaneousDeductionsFrequencyCode,  agentPersonalMiscellaneousDeductionsDeductionAmount,  agentPersonalMiscellaneousDeductionsBeginDeductionDate,  agentPersonalMiscellaneousDeductionsEndDeductionDate,  agentPersonalMiscellaneousDeductionsDeductionDescription )
{
	if(agentPersonalMiscellaneousDeductionsDeductionType==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsDeductionType");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsDeductionType");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalMiscellaneousDeductionsFrequencyCode==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsFrequencyCode");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsFrequencyCode");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalMiscellaneousDeductionsDeductionAmount==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsDeductionAmount");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsDeductionAmount");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalMiscellaneousDeductionsBeginDeductionDate==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsBeginDeductionDate");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsBeginDeductionDate");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalMiscellaneousDeductionsEndDeductionDate==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsEndDeductionDate");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsEndDeductionDate");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalMiscellaneousDeductionsDeductionDescription==true)
	{
	    var obj = getById("agentPersonalMiscellaneousDeductionsDeductionDescription");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalMiscellaneousDeductionsDeductionDescription");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
}

function onSubmit(){
	disableDedFields(false, false, false, false, false, false);
}

function onDelete(){
	disableDedFields(false, false, false, false, false, false); 
}