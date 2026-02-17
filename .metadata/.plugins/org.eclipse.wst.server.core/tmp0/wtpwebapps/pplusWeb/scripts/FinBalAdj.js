function onSubmitBalAdj(){
	disableBalAdjFields(false);
}

function onDeleteBalAdj(){
	disableBalAdjFields(false);
}

function disableBalAdjFields(check){
	 disableField("balanceAdjustmentBusinessCodeR", check); 
	 disableField("balanceAdjustmentAssigneeTaxNumber", check);
     disableField("balanceAdjustmentOffsetAccountNumber", check);  
     disableField("balanceAdjustmentCheckDate", check);
}

function initCustomBalAdj(){
	if(getById("operationBalAdj").value =="ADD")
		getById("acctgGenerationInd").checked = "true";	
}

function enableBalAdjButton(){
	if(getById("operationBalAdj").value !="HIDE"){
		if((getById("fieldChangeInd").value == "true") && (getById("operationBalAdj").value =="ADD"))		
			disableButtons(false,true,false);
		else if ((getById("fieldChangeInd").value == "true") && (getById("operationBalAdj").value =="UPDATE"))		
			disableButtons(false,false,false);						
		else if(getById("operationBalAdj").value =="ADD")
			disableButtons(true,true,true);
		else
			disableButtons(true,false,true);
	}
}

function processAccountAffectedChange(){
	if(getById("operationBalAdj").value !="HIDE"){
		enableBalAdjButton();
		var accountAffected = getById("balanceAdjustmentAccountAffected").value;
		
		if(accountAffected == "ASSN"){
			//if account affected is equal to "Assignee", enable assignee tax id and decrease taxable income indicator
			disableField("balanceAdjustmentAssigneeTaxNumber", false);
		}
		else if(accountAffected == "PRIM" || accountAffected == "SEC1" || accountAffected == "SEC2" || accountAffected == "DEFR" || accountAffected == " "){
			getById("balanceAdjustmentAssigneeTaxNumber").value = "";
			disableField("balanceAdjustmentAssigneeTaxNumber", true);
		}
	}
}

function showLedgerAccount(){
	if(getById("operationBalAdj").value !="HIDE"){
		enableBalAdjButton();
	   if(getById("acctgGenerationInd").checked ){
	        disableField("balanceAdjustmentOffsetAccountNumber", false);
	   }else{
	   		getById("balanceAdjustmentOffsetAccountNumber").value = "";
	        disableField("balanceAdjustmentOffsetAccountNumber", true);     	
	   }
	}
}

function enableChkDate(){
	if(getById("operationBalAdj").value !="HIDE"){
		enableBalAdjButton();
		if(getById("balanceAdjustmentCheckNumber").value != "" )
			disableField("balanceAdjustmentCheckDate", false);
		else
			disableField("balanceAdjustmentCheckDate", true);
	}
}

function showBalanceAdjustmentsPanelBarItem(){
	getById("selectedPanel").value = "balanceAdjustments"
	enableBalAdjButton();
}

function  leaveBalanceAdjustmentsPanelBarItem(){
	balanceAdjustmentEarningsSourceR_changed();
	enableChkDate();
	processAccountAffectedChange();
	enableBalAdjButton();
	showLedgerAccount();
}