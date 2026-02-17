function initCustom(){
	getById("deletebutton").disabled = true ;
	if(getById("operation").value!="INITIALIZED"){
		getById("cancelbutton").disabled = false;
		disableContractTable(true);
	}
	else{
		getById("displayAgreements").disabled=true;
		selectAllContracts(getById("contractsSelected"));
		getById("cancelbutton").disabled = true;
	}
	if(getById("operation").value!="AGREEMENTS")
		getById("AgreementCustom_SelectedRows").value = "";
	
	if(AgreementCustom_RowCount == 0)
		disableField("agreementsSelected", true);
	if(ContractCustom_RowCount == 0)
		disableField("contractsSelected", true);
}

function selectAllContracts(checkbox){
	if(checkbox.id==null)
		return;
	
	getById("cancelbutton").disabled = false;
	if(ContractCustom_RowCount>0){
		if(checkbox.checked){
			for(var i = 0;i<ContractCustom_RowCount;i++){
				if(!getById("contractCustomIsSelected["+i+"]").checked)
					selectContract(getById("contractCustomIsSelected["+i+"]"))
			}
			getById("displayAgreements").disabled=false;
		}else{
			for(var i = 0;i<ContractCustom_RowCount;i++){
				if(getById("contractCustomIsSelected["+i+"]").checked)
					selectContract(getById("contractCustomIsSelected["+i+"]"))
			}
			
			getById("displayAgreements").disabled=true;
		}
	}else
		disableField(checkbox.id, true);
}

function selectContract(checkbox){
	if(checkbox.id==null)
		return;
	
	getById("cancelbutton").disabled = false;
	getById("ContractCustom_"+getIndex(checkbox.id)).click();
	if(!checkbox.checked){
		getById("contractsSelected").checked=false;
	}
}

function selectAllAgreements(checkbox){
	if(checkbox.id==null)
		return;

	if(AgreementCustom_RowCount>0){
		if(checkbox.checked){
			for(var i = 0;i<AgreementCustom_RowCount;i++){
				if(!getById("agreementCustomIsSelected["+i+"]").checked)
					selectAgreement(getById("agreementCustomIsSelected["+i+"]"))
			}
		}else{
			for(var i = 0;i<AgreementCustom_RowCount;i++){
				if(getById("agreementCustomIsSelected["+i+"]").checked)
					selectAgreement(getById("agreementCustomIsSelected["+i+"]"))
			}
		}
	}else
		disableField(checkbox.id, true);
}

function selectAgreement(checkbox){
	if(checkbox.id==null)
		return;
	
	getById("operation").value="AGREEMENTS";
	getById("AgreementCustom_"+getIndex(checkbox.id)).click();
	if(!checkbox.checked)
		getById("agreementsSelected").checked=false;
}

function onContractCustomRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("contractCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked=true;
		
		if(getById("operation").value!="INITIALIZED")
			getById("displayAgreements").disabled=true;
		else
			getById("displayAgreements").disabled=false;
			
		setFieldChange(true);
		getById("cancelbutton").disabled = false;
	}else{
		getById("contractCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked=false;
		if(!getById("contractCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked){
			getById("contractsSelected").checked=false;
		}
	}
}

function onAgreementCustomRowSelection(tableRow, isSelected)
{
	if(isSelected){
		getById("agreementCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked=true;
		setFieldChange(true);
	}else{
		getById("agreementCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked=false;
		if(!getById("agreementCustomIsSelected["+getRowIndex(tableRow.id)+"]").checked)
			getById("agreementsSelected").checked=false;
	}
}

function onSubmit(){
	if(getById("operation").value!="INITIALIZED"){
		disableContractTable(false);
	}
}

function getRowIndex(id){
	var lastUnderScoreIndex = id.lastIndexOf("_");
	return id.substr(lastUnderScoreIndex + 1);
}

function getIndex(id){
	var firstBracesIndex = id.indexOf("[")
	var lastBracesIndex = id.indexOf("]");
	return id.substring(firstBracesIndex + 1,lastBracesIndex);
}

function onLoadSelect(tableId)
{
	// Build array of currently selected.
	var selectedIdsObj = document.getElementById(tableId + "_SelectedRows");
	var selectedIdsStr = selectedIdsObj.value;
	var selectedIds = selectedIdsStr.split(",");
	var newSelectedIdsStr = "";
	var numSelected = 0;
	for(var i = 0; i < selectedIds.length; i++)
	{
		// If empty, then skip
		if (selectedIds[i].length == 0)
			continue;

		// Get row and select it.
		var rowObj = document.getElementById(selectedIds[i]);
		if (rowObj != null)
		{
			rowObj.notSelectedClass = rowObj.className;
			rowObj.className = "highlight";
			if(tableId=="ContractCustom")
				onContractCustomRowSelection(rowObj,true);
			else
				onAgreementCustomRowSelection(rowObj,true);
				
			if (numSelected == 0)
				newSelectedIdsStr = selectedIds[i];
			else
				newSelectedIdsStr += ("," + selectedIds[i]);
			numSelected++;
		}
	}

	// Reset the hidden field to maintain the selected state.
	selectedIdsObj.value = newSelectedIdsStr;
}

function disableContractTable(val){
	disableField("contractsSelected", val);
	for(var i=0;i<ContractCustom_RowCount;i++){
		getById("ContractCustom_"+i).disabled = val;
	}
}