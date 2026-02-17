function initCustom() {
	var selectedPanelId= getById("selectedPanel").value;	
	disableButtons(true,true,true);		
	if(selectedPanelId =="producerFinancialAccountIndex"){
    	getById("maintain").disabled = true;
    	getById("add").disabled = true;
    }else if(selectedPanelId =="producerFinancialAccountMaintenance"){
    	if(getById("operation").value == "ADD")   	
	    	disableButtons(true,true,false);
    }
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function onProdfacompfaModelRowSelection(tableRow, isSelected){  
	if(isSelected){
  		getById("maintain").disabled = false;
  		disableButtons(true,false,true);
  	}
	else{
 		getById("maintain").disabled = true;
 		disableButtons(true,true,true);
 	}
}

function accountIdChanged(){
	if(document.getElementById("addAccountId") != null){
		if(document.getElementById("addAccountId").value == " " )
			getById("add").disabled = true;
		else
			getById("add").disabled = false;
	}
}

function enableButton(){
	
	var selectedPanelId= getById("selectedPanel").value;
	
	if(getById("fieldChangeInd").value == "true"){	
		if(selectedPanelId =="producerFinancialAccountMaintenance" || selectedPanelId =="producerBalances"){
			disableButtons(false,true,false);
		}
	}	
}

function onSubmit(){     
	 return true;
}

function deferralDefinitionChanged(){
	if(getById("fieldChangeInd").value == "true")	
		disableButtons(false,true,false);	
	var radioStatus = getCheckedRadio(document.getElementsByName("deferralDefinition")) ;	
	if (radioStatus == null){
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , true)
		return;
	}
	else
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , false)
		
}

function payoffDefinition1Changed(){
	if(getById("fieldChangeInd").value == "true")	
		disableButtons(false,true,false);		
	var radioStatus = getCheckedRadio(document.getElementsByName("payoffDefinition1")) ;	
	if (radioStatus == null){
		disableField("agentPersonalPayoffAmtPct1" , true)
		return;
	}
	else 
		disableField("agentPersonalPayoffAmtPct1" , false)
            
}

function payoffDefinition2Changed(){
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false,true,false);
		
	var radioStatus = getCheckedRadio(document.getElementsByName("payoffDefinition2")) ;	
	if (radioStatus == null){
		disableField("agentPersonalPayoffAmtPct2" , true)
		return;
	}
	else 
		disableField("agentPersonalPayoffAmtPct2" , false)
            
}

function financialAccountBalanceOnEnter(){
	disableButtons(true ,true, true)
	getById("selectedPanel").value = "producerBalances";
}

function financialAccountIndexOnEnter(){
	accountIdChanged();
	getById("selectedPanel").value = "producerFinancialAccountIndex";
	initCustom();
	disableButtons(true ,true, true)
}

function financialAccountMaintenanceOnEnter(){
	disableButtons(true ,true, true)
}

function onCancel(){

	if(getById("selectedPanel").value == "producerBalances"){	
	    
		disableField("agentPersonalProtectedCommissionLimit" , true)

		disableField("payoffType1" , true)
		disableField("interestRateCode1" , true)
		disableField("frequencyCode1" , true)
		disableField("payoffDefinition1" , true)
		disableField("agentPersonalPayoffAmtPct1" , true)
		disableField("payoffRule1" , true)
		
		disableField("payoffType2" , true)
		disableField("interestRateCode2" , true)
		disableField("frequencyCode2" , true)
		disableField("payoffDefinition2" , true)
		disableField("agentPersonalPayoffAmtPct2" , true)
		disableField("payoffRule2" , true)
		
		disableField("deferralType" , true)
		disableField("interestRateCode" , true)
		disableField("frequencyCode" , true)
		disableField("deferralDefinition" , true)
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , true)
		
		disableField("advanceInterestRateCode" , true)
		disableField("agentPersonalMaximumAdvanceBalance" , true)
				
	}
}

function leavePanelBarItem(){
	if(getById("fieldChangeInd").value=="false")
		return true;

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		if(getById("ProdfacompfaModel_SelectedRows")!=null)
			var prodfacompfaModel_SelectedRows = getById("ProdfacompfaModel_SelectedRows").value;
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		if(getById("ProdfacompfaModel_SelectedRows")!=null){
			getById("ProdfacompfaModel_SelectedRows").value = prodfacompfaModel_SelectedRows;
			clearAllSelections("ProdfacompfaModel");
		}
		
		onLoadMain();
	}else{
		return false;
	}
}

function emptyPanelBar(){
	var objList = getById("mainform");
	for(var i=0;i<objList.length;i++){
		if(objList.elements[i].tagName=="INPUT"){
			var obj = objList.elements[i];
			if(obj.type=="text")
				obj.value="";
			else if(obj.type=="radio" || obj.type=="checkBox")
				obj.checked=false;
		}else if(objList.elements[i].tagName=="SELECT"){
			var obj = objList.elements[i];
			obj.selectedIndex=0;
		}
	}
}