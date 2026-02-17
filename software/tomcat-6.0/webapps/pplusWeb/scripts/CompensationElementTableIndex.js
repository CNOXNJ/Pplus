function initCustom()
{
	if(getById("page").value=="CompanyCompensationElementEventIndex"){
		disableButtons(true,true,true);
		if (isRowSelected('CgrpModel')){
			getById("maintain").disabled = false;
		}else{
			getById("maintain").disabled = true;
		}
	}else if(getById("page").value=="CompensationElementTableIndexMaintenance"){
		getById("backToIndex").value="Back To Index";
		if(getById("detailMode").value=="UPDATE"){
			getById("detailGroupInd").disabled=false;
			var rbt_value= getCheckedRadio(document.getElementsByName("detailGroupInd")).value;
			getById("detailGroupInd").disabled=true;
			
			if(rbt_value=="D"){
			disableMainButtons(false, false, true);
			}else{
			disableMainButtons(true, false, true);
			}
			getById("compElement2").disabled=true;
			getById("detailGroupInd").disabled=true;
			disableButtons(false,false,true);
		}else if (getById("detailMode").value=="ADD"){
			disableButtons(false,true,true);
			getById("compElement2").disabled=false;
			getById("detailGroupInd").disabled=false;
			disableMainButtons(true, false, true);
		}
/*	if (isRowSelected('Cgrps1Model')){
		disableMainButtons(false, false, false);
	} else {
		disableMainButtons(false, false, true);
	} */
	}else if(getById("page").value == "CompensationElementTableIndexMaintenanceGroup"){
		getById("backToIndex1").value="Back To Index";
		if (getById("mainDetailMode").value == "UPDATE"){
			disableButtons(true,false,true);
		}else{
			getById("groupPriority").disabled = false;
			disableButtons(true,true,true);
		}
	}
}
function onCgrpModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("maintain").disabled = false;
		getById("deletebutton").disabled = false;
	}
	else {
		getById("maintain").disabled = true;
		getById("deletebutton").disabled = true;
	}
}

function onCgrps1ModelRowSelection(tableRow, isSelected)
{	
	if(isSelected)
		getById("maintain1").disabled = false;
	else
		getById("maintain1").disabled = true;

}

function onSubmit(){
	if(getById("page").value=="CompensationElementTableIndexMaintenance"){
			getById("compElement2").disabled=false;
			getById("detailGroupInd").disabled=false;
			getById("nonDistAcctId").disabled=false;
	}
	else if(getById("page").value == "CompensationElementTableIndexMaintenanceGroup"){
			getById("groupPriority").disabled = false;
	}		
	return true;
}

function onDelete(){
	return true;
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function disableMainButtons(cancel, del, sub){
	getById("add1").disabled = cancel;
	getById("cancel").disabled = del;
	getById("maintain1").disabled = sub;
}

function enableButton(){
	if(getById("fieldChangeInd").value == "true"){
		disableSubmit(false, false);	
	}
}

function disableSubmit(sub, can){
	getById("submitbutton").disabled = sub;
	getById("cancelbutton").disabled = sub;
}

function onBackBtnClick(){
	if(getById("page").value=="CompensationElementTableIndexMaintenance")
	disableMainFieldsOnClick();
	if(getById("page").value == "CompensationElementTableIndexMaintenanceGroup")
	disableGroupFieldsOnClick();
	}

function onCancel(){
	if(getById("page").value=="CompensationElementTableIndexMaintenance")
	disableMainFieldsOnClick();
	if(getById("page").value == "CompensationElementTableIndexMaintenanceGroup")
	disableGroupFieldsOnClick();
}

function disableMainFieldsOnClick(){
	getById("compElement2").disabled = true;
	getById("compEleShrtDesc").disabled = true;
	getById("compElementDesc").disabled = true;
	getById("detailGroupInd").disabled = true;
	getById("distributableInd").disabled = true;
	getById("nonDistAcctId").disabled = true;
}

function disableGroupFieldsOnClick(){
	getById("distGroup").disabled = true;
	getById("groupPriority").disabled = true;
	
}