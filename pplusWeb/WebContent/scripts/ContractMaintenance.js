function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableFields(false, true, false, false, true, true, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);
		disableFields(true, false, false, false, false, false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableFields(true, true, true, true, true, true, true);
		disableButtons(true,true,true);
	}
	//C55964 START
	disableField("contractsReplacementContractType", true);
	var savedCompanyCodeContract = getById("savedCompanyCodeContract").value;
	if(isRowSelected("ContractModel")){
		if(savedCompanyCodeContract == "CAF"){
			disableField("contractsReplacementContractType", false);
		}else{
			disableField("contractsReplacementContractType", true);
		}

	}else{
		if(getById("operation").value =="ADD"){
			if(savedCompanyCodeContract == "CAF"){
				disableField("contractsReplacementContractType", false);
			}else{
				disableField("contractsReplacementContractType", true);
			}	
		}
	}
	//C55964 END
}

function vestRuleChanged(){
	contractsVestingRule_changed();
    contractsCommissionVestingCode_changed();
    contractsServiceFeeVestingCode_changed();
    contractsExpAllowanceVestingCode_changed();
    contractsAbcVestingCode_changed();
    enableButton();
}

function onContractModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
	}
} 

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}	
	}
}

function disableFields(contractsContractType,  contractsStatusCode,  contractsEffectiveDate,  contractsAbcQualifier,  abcFactor1,  abcFactor,  contractsVestingRule)
{
	disableField("contractsContractType",contractsContractType);
	disableField("contractsStatusCode",contractsStatusCode);
	disableField("contractsEffectiveDate",contractsEffectiveDate);
	disableField("contractsAbcQualifier",contractsAbcQualifier);
	disableField("abcFactor1",abcFactor1);
	disableField("abcFactor",abcFactor);
	disableField("contractsVestingRule",contractsVestingRule);
}   
function onSubmit(){
	disableFields(false, false, false, false, false, false, false); 
}

function onDelete(){
	disableFields(false, false, false, false, false, false, false); 
}

function contractsVestingRule_changed()
{
   if (getById("contractsVestingRule") == null)
       return;
   var fieldValue = getById("contractsVestingRule").value
   if (fieldValue == "1" || 
        fieldValue == "2" || 
        fieldValue == "3" || 
         fieldValue == " ")
    {
        if (getById("contractsCommissionVestingCode") != null) {
            getById("contractsCommissionVestingCode").value = 'N';
        }
    }

    if (fieldValue == "1" || 
         fieldValue == "2" || 
         fieldValue == "3" || 
         fieldValue == " ")
    {
        if (getById("contractsServiceFeeVestingCode") != null) {
            getById("contractsServiceFeeVestingCode").value = 'N';
        }
    }

    if (fieldValue == "1" || 
           fieldValue == "2" || 
           fieldValue == "3" || 
           fieldValue == " ")
      {
          if (getById("contractsExpAllowanceVestingCode") != null) {
              getById("contractsExpAllowanceVestingCode").value = 'N';
          }
      }

    if (fieldValue == "1" || 
           fieldValue == "2" || 
           fieldValue == "3" || 
           fieldValue == " ")
      {
          if (getById("contractsAbcVestingCode") != null) {
              getById("contractsAbcVestingCode").value = 'N';
          }
      }

      if (fieldValue == "4")
      {
	var obj = getById("contractsCommissionVestingCode");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("contractsCommissionVestingCode");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 

      if (fieldValue == "4")
      {
	var obj = getById("contractsServiceFeeVestingCode");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("contractsServiceFeeVestingCode");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 

      if (fieldValue == "4")
      {
	var obj = getById("contractsExpAllowanceVestingCode");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("contractsExpAllowanceVestingCode");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 

      if (fieldValue == "4")
      {
	var obj = getById("contractsAbcVestingCode");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("contractsAbcVestingCode");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 

  }

  
function contractsCommissionVestingCode_changed()
{
      if (getById("contractsCommissionVestingCode") == null)
          return;
      var fieldValue = getById("contractsCommissionVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("commissionVestingDuration") != null) {
              getById("commissionVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          var obj = getById("commissionVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      }
	else {
	var obj = getById("commissionVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      } 

      if (fieldValue == "C" || 
           fieldValue == "P")
      {
	var obj = getById("commissionVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("commissionVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 

	enableButton();
}

  
function contractsServiceFeeVestingCode_changed()
{
      if (getById("contractsServiceFeeVestingCode") == null)
          return;
      var fieldValue = getById("contractsServiceFeeVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("serviceFeeVestingDuration") != null) {
              getById("serviceFeeVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          var obj = getById("serviceFeeVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      }
	else {
	var obj = getById("serviceFeeVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      } 

      if (fieldValue == "C" || 
           fieldValue == "P")
      {
	var obj = getById("serviceFeeVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("serviceFeeVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 
	enableButton();
}

  
function contractsExpAllowanceVestingCode_changed()
{
      if (getById("contractsExpAllowanceVestingCode") == null)
          return;
      var fieldValue = getById("contractsExpAllowanceVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("expAllowanceVestingDuration") != null) {
              getById("expAllowanceVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          var obj = getById("expAllowanceVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      }
	else {
	var obj = getById("expAllowanceVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      } 

      if (fieldValue == "C" || 
           fieldValue == "P")
      {
	var obj = getById("expAllowanceVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("expAllowanceVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 
	enableButton();
  }

  
function contractsAbcVestingCode_changed()
{
      if (getById("contractsAbcVestingCode") == null)
          return;
      var fieldValue = getById("contractsAbcVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("abcVestingDuration") != null) {
              getById("abcVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          var obj = getById("abcVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      }
	else {
	var obj = getById("abcVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      } 

      if (fieldValue == "C" || 
           fieldValue == "P")
      {
	var obj = getById("abcVestingDuration");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
	else {
          var obj = getById("abcVestingDuration");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
      } 
	enableButton();
}
