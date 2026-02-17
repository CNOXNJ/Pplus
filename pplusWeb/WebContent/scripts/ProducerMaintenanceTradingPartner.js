function initCustom(){
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableTradPtnrFields(false, false, false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(true,false,true);		
		disableTradPtnrFields(true, false, false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableTradPtnrFields(true, true, true, true);
		disableButtons(true,true,true);
	}
}

function onAgentPersonalBrokerDealerDataRowSelection(tableRow, isSelected){	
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


function disableTradPtnrFields( agentPersonalBrokerDealerDataClearinghouseName,  agentPersonalBrokerDealerDataTradePartnerIdNum,  agentPersonalBrokerDealerDataStartDate,  agentPersonalBrokerDealerDataEendDate )
{
	if(agentPersonalBrokerDealerDataClearinghouseName==true)
	{
	    var obj = getById("agentPersonalBrokerDealerDataClearinghouseName");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalBrokerDealerDataClearinghouseName");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalBrokerDealerDataTradePartnerIdNum==true)
	{
	    var obj = getById("agentPersonalBrokerDealerDataTradePartnerIdNum");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalBrokerDealerDataTradePartnerIdNum");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalBrokerDealerDataStartDate==true)
	{
	    var obj = getById("agentPersonalBrokerDealerDataStartDate");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalBrokerDealerDataStartDate");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
	if(agentPersonalBrokerDealerDataEendDate==true)
	{
	    var obj = getById("agentPersonalBrokerDealerDataEendDate");
        if (obj != null) {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById("agentPersonalBrokerDealerDataEendDate");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	
	}
}

function onSubmit(){
	disableTradPtnrFields(false, false, false, false);
}

function onDelete(){
	disableTradPtnrFields(false, false, false, false); 
}

function tradingPartner_OnAdd(){ 
	var obj = getById("agentPersonalBrokerDealerDataClearinghouseName");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
}

