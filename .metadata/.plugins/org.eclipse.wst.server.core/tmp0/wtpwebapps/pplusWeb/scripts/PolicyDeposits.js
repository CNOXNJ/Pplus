function initCustom()
{
	var pageState = getById("operation").value
	
	disableStandardButtons(true , true, true)
	
	if(pageState == "ADD")
	{
		disableStandardButtons(true , true, true)
	}
	
	if(pageState == "DELETE/UPDATE")
	{
		if(getById("requestedFromHistory").value == "Y" )
			disableStandardButtons(true , true, true)
		else
			disableStandardButtons(true , false, false)
		
	}
	
}

function operation_changed()
  {
      if (getById("operation") == null)
          return;
      var fieldValue = getById("operation").value
      	
      if (fieldValue == "DELETE/UPDATE")
      {
      	  getById("createDepositAdjustment").checked = true;
      	  
          var obj = getById("createDepositAdjustment");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
          
          var obj = getById("paymentTransactionCoverageSequenceNo");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
          
          var obj = getById("paymentTransactionEffectiveDate");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
          
          var obj = getById("eventType");
          if (obj != null) {
             obj.disabled = true;
             // Save the original class name.
             if (obj.enabledClassName == undefined)
             	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
          }
          
          var obj = getById("paymentTransactionTrxAmount");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
          
          var obj = getById("paymentTransactionFundNumber");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
          
          var obj = getById("paymentTransactionPremiumCategory");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
          
          var obj = getById("paymentTransactionDurationOverride");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
          
          var obj = getById("paymentTransactionTrxDescription");
          if (obj != null) {
              obj.disabled = false;
              if (obj.enabledClassName != undefined)
                  obj.className = obj.enabledClassName;
          }
      }
      else {
		var obj = getById("createDepositAdjustment");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
      	 } 

  }
	  

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		var pageState = getById("operation").value
		if(pageState == "ADD")
		{
			disableStandardButtons(false , true, false)
		}

		if(pageState == "DELETE/UPDATE")
		{
			if(getById("requestedFromHistory").value == "Y" )
				disableStandardButtons(false , true, true)
			else
				disableStandardButtons(false, false, false)
		}
		
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function onSubmit()
{
	enableAllFields()
}

function onDelete()
{
	enableAllFields()
}

function enableAllFields()
{
	   var obj1 = getById("paymentTransactionCoverageSequenceNo");
	   if (obj1 != null) {
	      obj1.disabled = false;
	      // Save the original class name.
	      if (obj1.enabledClassName == undefined)
	      	   obj1.enabledClassName = obj1.className;
	   }
	
	   var obj2 = getById("paymentTransactionEffectiveDate");
	   if (obj2 != null) {
	      obj2.disabled = false;
	      // Save the original class name.
	      if (obj2.enabledClassName == undefined)
	      	   obj2.enabledClassName = obj2.className;
	   }
	
	   var obj3 = getById("eventType");
	   if (obj3 != null) {
	      obj3.disabled = false;
	      // Save the original class name.
	      if (obj3.enabledClassName == undefined)
	      	   obj3.enabledClassName = obj3.className;
	   }

	  var obj4 = getById("paymentTransactionTrxAmount");
      if (obj4 != null) {
          obj4.disabled = false;
          if (obj4.enabledClassName != undefined)
              obj4.className = obj4.enabledClassName;
      }

	  var obj5 = getById("paymentTransactionFundNumber");
      if (obj5 != null) {
          obj5.disabled = false;
          if (obj5.enabledClassName != undefined)
              obj5.className = obj5.enabledClassName;
      }

	  var obj6 = getById("paymentTransactionPremiumCategory");
      if (obj6 != null) {
          obj6.disabled = false;
          if (obj6.enabledClassName != undefined)
              obj6.className = obj6.enabledClassName;
      }

	  var obj7 = getById("paymentTransactionDurationOverride");
      if (obj7 != null) {
          obj7.disabled = false;
          if (obj7.enabledClassName != undefined)
              obj7.className = obj7.enabledClassName;
      }

 
	  var obj8 = getById("paymentTransactionTrxDescription");
      if (obj8 != null) {
          obj8.disabled = false;
          if (obj8.enabledClassName != undefined)
              obj8.className = obj8.enabledClassName;
      }
}