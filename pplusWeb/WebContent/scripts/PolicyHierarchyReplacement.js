function initCustom()
{
	disableField("reverseEvent", true);
	disableField("displayOrigProducers", true);
	disableField("role", true);
	disableButtons(true,true,true);
	
	if(getById("requestedFrom").value == "DataCollect"){
		disableField("displayOrigProducers", false);
		getById("deletebutton").disabled = false;
		if(getById("displayOrigProducers").checked == true)
			{
				getById("removeProducer").disabled = true;
				getById("addProducer").disabled = true;
				getById("refresh").disabled = true;
				disableButtons(true,true,true);
			}
		
	}
	
	if(getById("requestedFrom").value == "History")
		{
			disableFeildsForHistory();
	    }
	
	if(getById("operation").value == "INQUIRY"){
		disableField("agentId", true);
		disableField("commissionRateOr", true);
		disableField("agentProfile", true);
		disableField("tableEntryOr", true);
		getById("addProducer").disabled = false;
		getById("removeProducer").disabled = true;
		getById("refresh").disabled = true;
		disableField("effDate", false);
		if(getById("requestedFrom").value == "DataCollect")
		{
		}
		else{
			disableButtons(true,true,true);
		}
		
	}
	
	if(getById("operation").value == "ADD"){
		disableField("effDate", false);
		disableField("agentId", false);
		disableField("commissionRateOr", false);
		disableField("agentProfile", false);
		disableField("tableEntryOr", false);
		getById("addProducer").disabled = false;
		getById("removeProducer").disabled = true;
		getById("refresh").disabled = false;
		disableButtons(true,true,true);
	}
	
	if(getById("operation").value == "UPDATE"){
		disableField("effDate", false);
		disableField("agentId", false);
		disableField("commissionRateOr", false);
		disableField("agentProfile", false);
		disableField("tableEntryOr", false);
		getById("addProducer").disabled = false;
		getById("removeProducer").disabled = false;
		getById("refresh").disabled = false;
		disableButtons(true,true,true);
	}
	
	if(getById("operation").value == "ADD"){
		if(getById("errorMsg").value == "yes")
			getById("submitbutton").disabled = true;
		else
			getById("submitbutton").disabled = false;
		}
}

function disableButtons(cancel, del, sub)
{
	// Always allow a transaction in Pending Events to be deleted.
	if (getById("requestedFrom").value == "DataCollect")
		del = false;

	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	
}


function checkField(field)
{
	if(field.value != null)
	{
		var y=Number(field.value);
		if(y>0 && y<=100)
		{
			var x = y.toFixed(2);		
			field.value = x;
		}
		else
		{
			alert("Please Enter a numeric value less than 100.0")
		}
	}	
}	

function disableFeildsForHistory()
{		
		if(getById("requestedFrom").value == "History")
		{
			disableField("reverseEvent", false);
			disableField("displayOrigProducers", false);
			disableField("effDate", true);
			disableField("agentId", true);
			disableField("commissionRateOr", true);
			disableField("agentProfile", true);
			disableField("tableEntryOr", true);
			getById("addProducer").disabled = true;
			getById("removeProducer").disabled = true;
			getById("refresh").disabled = true;
			if(getById("reverseEvent").checked)
				disableButtons(true,true,false);
			else	
				disableButtons(true, true, true);
		}
}

function enableButton()
{
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
			getById("cancelbutton").disabled = false;
			if(getById("requestedFrom").value == "DataCollect")
			{
				getById("submitbutton").disabled= false;
			}
			
	}
}

function enableSubButton()
{
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
			{
				getById("submitbutton").disabled= false;
			}
			
	}
}