function onSubmitPreCalc(){
	disablePreCalcFields(false);
}

function onDeletePreCalc(){
	disablePreCalcFields(false);
}

function disablePreCalcFields(check){
	disableField("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber", check);
	disableField("updateCheckAmtInd", check);
	disableField("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataBusinessCodeR", check);
}

function enablePreCalcButton(){
	if(getById("operationPreCalc").value !="HIDE"){
		if((getById("fieldChangeInd").value == "true") && (getById("operationPreCalc").value =="ADD"))		
			disableButtons(false,true,false);
		else if ((getById("fieldChangeInd").value == "true") && (getById("operationPreCalc").value =="UPDATE"))		
			disableButtons(false,false,false);						
		else if(getById("operationPreCalc").value =="ADD")
			disableButtons(true,true,true);
		else
			disableButtons(true,false,true);
	}
}


function showAccountNo(){
	if(getById("operationPreCalc").value !="HIDE"){
		enablePreCalcButton();
	   	if(getById("accountGenerationInd").checked ){
	        disableField("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber", false);
	   	}else{
	   		getById("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber").value = "";
	        disableField("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber", true);     	
		}
	}
}

function statementIndicatorChange(){
	if(getById("operationPreCalc").value !="HIDE"){
		enablePreCalcButton();
	    if(getById("statementIndicator").checked ){
	        disableField("updateCheckAmtInd", false);
	    }else{
	   		getById("updateCheckAmtInd").checked = false;
	        disableField("updateCheckAmtInd", true);     	
	    }
	}
}

function showPreCalcAdjustmentsPanelBarItem(){
	getById("selectedPanel").value = "preCalcAdjustments";
	enablePreCalcButton();
}

function leavePreCalcAdjustmentsPanelBarItem(){
	preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR_changed();
	showAccountNo();
    enablePreCalcButton();
    statementIndicatorChange();
}