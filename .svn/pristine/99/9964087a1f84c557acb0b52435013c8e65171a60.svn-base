function initCustom()
{
	if(getById("page").value=="TemplateDistributionIndex"){
		if (isRowSelected('Dists1Model')){
			getById("maintain").disabled = false;
			disableButtons(true,false,true);
		}else{
			getById("maintain").disabled = true;
			disableButtons(true,true,true);
		}
	}
	if(getById("page").value=="TemplateDistributionDetail"){
	getById("backToIndex").value="Back To Index";
	if(getById("detailMode").value=="UPDATE")
	disableButtons(true,false,true);
	else
	disableButtons(true,true,true);
	}
}

function onDists1ModelRowSelection(tableRow, isSelected)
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


function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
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
	disableMainFieldsOnClick();
	}

function onCancel(){
	disableMainFieldsOnClick();
}

function disableMainFieldsOnClick(){
	getById("percentSplit").disabled = true;
	getById("compStartDte").disabled = true;
	getById("compElemntOrGrp").disabled = true;
	getById("productOrGroup").disabled = true;
	getById("compEndDte").disabled = true;
	getById("credtPyeeAgtId").disabled = true;
	getById("credtAgtAcctId").disabled = true;
}

function onSubmit(){
	return true;
}

function onDelete(){
	return true; 
}