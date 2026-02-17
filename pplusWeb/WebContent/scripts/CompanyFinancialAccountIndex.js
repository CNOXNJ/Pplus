function initCustom()
{
	if(getById("page").value=="CompanyFinancialAccountIndex"){
		disableButtons(true,true,true);
		if (isRowSelected('CompfaModel')){
			getById("maintain").disabled = false;
		}else{
			getById("maintain").disabled = true;
		}
	}else if(getById("page").value=="CompanyFinancialAccountMaintenance"){
		getById("backToIndex").value="Back To Index";
		if(getById("detailMode").value=="UPDATE"){
			disableField("agtAcctId", true);
			disableButtons(true,true,true);
		}else{
			disableButtons(true,true,true);
			disableField("agtAcctId", false);
		}
	}
}

function onCompfaModelRowSelection(tableRow, isSelected)
{	
	if(isSelected)
		getById("maintain").disabled = false;
	else
		getById("maintain").disabled = true;

}

function addOnClick(){
	return true;
}

function maintainOnClick(){
	return true;
}

function onSubmit(){
	getById("agtAcctId").disabled=false;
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

function enableButton(){
	if(getById("fieldChangeInd").value == "true"){
		disableButtons(false,true,false);	
	}
}

function onCancel(){
	disableAllFieldsOnClick();
}

function disableAllFieldsOnClick(){
	getById("agtAcctId").disabled = true;
	getById("acctDescrip").disabled = true;
	getById("acctAbrevDescrip").disabled = true;
	getById("statusCd").disabled = true;
	getById("acctTypeCode").disabled = true;
	getById("processFreqCode").disabled = true;
}

function onBackBtnClick(){
	disableAllFieldsOnClick();
	}