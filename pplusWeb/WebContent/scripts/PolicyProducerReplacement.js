function initCustom()
{  	
	enableButton();
if (getById("operation").value == "UPDATE")
	disableButtons(true,false,true);
}

function onSubmit(){
}

function onDelete(){

}

function disableButtons(cancel, del, sub)
{
	// Always allow a transaction in Pending Events to be deleted.
	if (getById("operation").value == "UPDATE")
		del = false;
	
	
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton()
{
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true")
	{
		if(getById("operation")!=null && getById("operation").value == "U")
		{
			if(getById("requestedFromHistory").value == "true")
			{
				getById("reversalCode").disabled = false;
				getById("agentChangeTransactionEffectiveDate").disabled = true; 
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId").disabled = true; 
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile").disabled = true;
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentHierarchyLevel").disabled = true;
				getById("GetProfileBtn").disabled = true;
				if(getById("reversalCode").checked)
					disableButtons(true,true,false);
				else					
					disableButtons(true, true, true);
			}
			else
			{
				
				disableButtons(false,false,false);
			}
		}
		else
		{
			
			disableButtons(false,false,false);
		}	
	}
	else if(getById("operation")!=null && getById("operation").value == "U")
	{
		if(getById("requestedFromHistory").value == "true")
			{
				getById("reversalCode").disabled = false;
				getById("agentChangeTransactionEffectiveDate").disabled = true; 
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId").disabled = true; 
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile").disabled = true;
				getById("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentHierarchyLevel").disabled = true;
				getById("GetProfileBtn").disabled = true;
				if(getById("reversalCode").checked)
												
					disableButtons(true,true,false);
				else					
					disableButtons(true, true, true);
			}
			else
			{
				disableButtons(false,false,true);
			}
	}
	else
	{
		
		disableButtons(true,true,true);
	}
}