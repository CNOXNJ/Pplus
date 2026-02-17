function initCustom()
{
	getById("showProducers").className = "buttonBig";
	disableField("policyHierarchyRecordhierarchyEffectiveDate", true);
	disableStandardButtons(true, true, true);

	//C55964 START
	var savingCompanyCode = getById("savingCompanyCode").value;
	if (isRowSelected("PolicyHierarchyRecordsPolicyHierarchy"))
	{
		if(savingCompanyCode == "CAF"){
			disableField("policyHierarchyRecordCafOtoCode", false);
		}else{
			disableField("policyHierarchyRecordCafOtoCode", true);
		}
	}else{
		disableField("policyHierarchyRecordCafOtoCode", true);
	}

	//C55964 END
	
	if (!isRowSelected("ProducerGroupRecordsProducerGroupsProducerRecord"))
	{
		getById("modifyProducer").disabled = true;
		getById("modifyHierarchy").disabled = true;
	}
	else
	{
		getById("modifyProducer").disabled = false;
		getById("modifyHierarchy").disabled = false;
	}
		
	if (!isRowSelected("PolicyHierarchyRecordsPolicyHierarchy"))
	{
		getById("replaceProducer").disabled = true;
		getById("viewAdvanceInfo").disabled = true;
		
		disableField("policyHierarchyRecordtableEntryOverride", true);
		disableField("policyHierarchyRecordcommissionRateOverride", true);
	}
	else
	{
		getById("replaceProducer").disabled = false;
		getById("viewAdvanceInfo").disabled = false;
		
		disableField("policyHierarchyRecordtableEntryOverride", false);
		disableField("policyHierarchyRecordcommissionRateOverride", false);
	}
	if(getById("validationInfoModalDialogModalDialogForm:validationInfoModalDialogCancelButton")!=null)
		getById("validationInfoModalDialogModalDialogForm:validationInfoModalDialogCancelButton").style.display = "none";
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function overrideSectionChanged()
{
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false,true,false);
	}
}

function onCancel(){
		disableField("policyHierarchyRecordCommissionRateOverride", true);
		disableField("policyHierarchyRecordTableEntryOverride", true);
		disableField("policyHierarchyRecordHierarchyEffectiveDate", true);
}

function prepareValidationInfoModalDialogControls(){}

function isValidationInfoModalDialogRendered()
{
	if(getById("modalOperation").value =="RENDERED")
		return true;
	else
		return false;
}

function displayValidationInfoModalDialog(){}

function onValidationInfoModalDialogSubmit(){}

function onValidationInfoModalDialogClose(){}
