
function initCustom(){
	if(getById("operation").value =="ADD"){	
	    
		disableButtons(true,true,true);		
		disableFields(false);
		payeePayeeStatus_changed();
		payeePayCode_changed(getCheckedRadio(document.getElementsByName("payeePayCode")));
		//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
		//payeePayeePaymentMethod_changed(getCheckedRadio(document.getElementsByName("payeePayeePaymentMethod")));
		payeePayeePaymentMethod_changed();
		//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	}else if(getById("operation").value =="UPDATE"){
	      
		disableButtons(false,false,true);		
		disableFields(false);
		payeePayeeStatus_changed();
		payeePayCode_changed(getCheckedRadio(document.getElementsByName("payeePayCode")));
		//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
		//payeePayeePaymentMethod_changed(getCheckedRadio(document.getElementsByName("payeePayeePaymentMethod")));
		payeePayeePaymentMethod_changed();
		//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	}else if(getById("operation").value =="INQUIRY"){	    	    
		disableFields(true);
			
		disableButtons(true,true,true);
	}
	
}

function onAgentPersonalMiscellaneousDeductionsRowSelection(tableRow, isSelected){	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
		
	}
} 

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{    
	if(getById("fieldChangeInd").value == "true")	 
		{	    
		if(getById("operation").value == "UPDATE")
		{		
			disableButtons(false,false,false);
		}else
		{		    
			disableButtons(false,true,false);
		}
	}	
}

function disableFields(isTrue){
	disableField("payeePayeeStatus", isTrue);
	disableField("payeePayCode", isTrue);
	disableField("payeeTaxNumber", isTrue);
	disableField("ssnVerifyInd", isTrue);
	disableField("payeeNamePrefix", isTrue);
	disableField("payeeFirstName", isTrue);
	disableField("payeeLastName", isTrue);
	disableField("payeeNameSuffix", isTrue);
	disableField("payeeCorpName", isTrue);
	disableField("payeeEffectiveDate", isTrue);
	disableField("payeeAddressLine1", isTrue);
	disableField("payeeAddressLine2", isTrue);
	disableField("payeeAddressLine3", isTrue);
	disableField("payeeAddressLine4", isTrue);
	disableField("payeeCityCode", isTrue);
	disableField("payeeStateCode", isTrue);
	disableField("payeeZipPrefix", isTrue);
	disableField("payeeZipSuffix", isTrue);
	disableField("payeeCountryCode", isTrue);
	disableField("payeePayeeDefinitionCode", isTrue);
	disableField("payeePayeeAmount", isTrue);
	disableField("payeeFirstYrRenewCode", isTrue);
	disableField("taxableInd", isTrue);
	disableField("payeeAssgPriorityNumber", isTrue);
	disableField("payeeAssgPaymentFrequency", isTrue);
	disableField("payeeAssgNextPaymentDate", isTrue);
	disableField("payeeAssgMinAmountOverride", isTrue);
	disableField("assgHoldIndicator", isTrue);
	disableField("payeePayeePaymentMethod", isTrue);
	disableField("payeePayeeAccountNumber", isTrue);
	disableField("payeePayeeTransitRouting", isTrue);
	disableField("payeeAssgMinAmountOverride", isTrue);
	disableField("payeeUserArea1", isTrue);
	disableField("accountType", isTrue);
}

function onSubmit(){
	disableFields(false);
}

function onDelete(){
	disableFields(false);
}

function clearPayeeAmtPct(){
	var obj = getCheckedRadio(document.getElementsByName("payeePayeeDefinitionCode"));
	getById("payeePayeeAmount").value="";
}

function onAdd(){
	return true;
}

function payeePayeeStatus_changed()
{
  
   if(getById("operation").value !="INQUIRY"){
        if (getById("payeePayeeStatus").value == null)
            return;
        var fieldValue = getById("payeePayeeStatus").value
        if (fieldValue == "A")
        {
			var obj = getById("payeeAssgNextPaymentDate").value;
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else { 
            var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
               obj.disabled = false;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I" || 
             fieldValue == "T")
        {
            if (getById("payeeAssgNextPaymentDate") != null) {
                getById("payeeAssgNextPaymentDate").value = '12319999';
            }
        }

        if (fieldValue == "I" || 
             fieldValue == "T")
        {
            var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
               obj.disabled = false;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 
	}
}

    
function payeePayCode_changed(obj)
{
	if(getById("operation").value !="INQUIRY"){
        if (getById("payeePayCode") == null)
            return;
		if (obj == null)
		    return;
// SHK 3/6/2012 126671
        var fieldValue = getById("payeePayCode").value;
// SHK 3/6/2012 126671
        if (fieldValue == "I")
        {
            if (getById("payeeCorpName") != null) {
                getById("payeeCorpName").value = '';
            }
        }

        if (fieldValue == "I")
        {
            var obj = getById("payeeCorpName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeCorpName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeFirstName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeFirstName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeLastName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeLastName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeNamePrefix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeNamePrefix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeNameSuffix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeNameSuffix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeFirstName") != null) {
                getById("payeeFirstName").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeLastName") != null) {
                getById("payeeLastName").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeNamePrefix") != null) {
                getById("payeeNamePrefix").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeNameSuffix") != null) {
                getById("payeeNameSuffix").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeFirstName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeFirstName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeLastName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeLastName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeNamePrefix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeNamePrefix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeNameSuffix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeNameSuffix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
			var obj = getById("payeeCorpName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeCorpName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 
	}
}

//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
//function payeePayeePaymentMethod_changed(obj)
function payeePayeePaymentMethod_changed()
{
	var obj = getCheckedRadio(document.getElementsByName("payeePayeePaymentMethod"));
//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	if(getById("operation").value !="INQUIRY"){
        if (getById("payeePayeePaymentMethod") == null)
            return;
		if (obj == null)
		    return;
		    
        var fieldValue = obj.value;
        if (fieldValue == "C")
        {
            if (getById("payeePayeeAccountNumber") != null) {
                getById("payeePayeeAccountNumber").value = '';
            }
        }

        if (fieldValue == "C")
        {
            if (getById("payeePayeeTransitRouting") != null) {
                getById("payeePayeeTransitRouting").value = '';
            }
        }

        if (fieldValue == "C")
        {
            var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C")
        {
            var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "E")
        {
			var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "E")
        {
			var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 
	}
}