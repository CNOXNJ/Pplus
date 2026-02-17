function onSubmit(){
	if(getById("selectedPanel").value == "balanceAdjustments")
		onSubmitBalAdj();
	else if(getById("selectedPanel").value == "preCalcAdjustments")
		onSubmitPreCalc();
	else
		onSubmitFinMain();
}

function onDelete(){
	if(getById("selectedPanel").value == "balanceAdjustments")
		onDeleteBalAdj();
	else if(getById("selectedPanel").value == "preCalcAdjustments")
		onDeletePreCalc();
	else
		onDeleteFinMain();
}

function initCustom(){
	if(getById("selectedPanel").value == null || getById("selectedPanel").value =="")
		getById("selectedPanel").value = "preCalcAdjustments";
	
	if(getById("selectedPanel").value == "balanceAdjustments")
		initCustomBalAdj();
	else if(getById("selectedPanel").value == "financialMaintenance")
		initCustomFinMain();
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function leavePanelBarItem(){
	if(getById("fieldChangeInd").value=="false")
		return true;

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		initCustom();
		if(getById("selectedPanel").value == "balanceAdjustments"){
			leaveBalanceAdjustmentsPanelBarItem();
		}else if(getById("selectedPanel").value == "financialMaintenance"){
			leaveFinancialMaintenancePanelBarItem();	
		}else{
			leavePreCalcAdjustmentsPanelBarItem();
		}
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