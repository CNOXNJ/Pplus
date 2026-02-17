function onSubmit(){
	getById("mailingLabelRequestAddAgentAgencyStatus").disabled = false;
	getById("mailingLabelRequestAddStateCode").disabled = false;
	getById("mailingLabelRequestAddAchievementCode").disabled = false;
	getById("setPrintOption").disabled = false;	
	getById("addressOption").disabled = false;
}

function onDelete(){
	getById("mailingLabelRequestAddAgentAgencyStatus").disabled = false;
	getById("mailingLabelRequestAddStateCode").disabled = false;
	getById("mailingLabelRequestAddAchievementCode").disabled = false;
	getById("setPrintOption").disabled = false;	
	getById("addressOption").disabled = false; 
}

function initCustom(){
 	getById("addressOption").checked  = true;
   	getById("addressOption").disabled = true;
}

function disableButtons(cancel, del, sub){ 
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton(){
	if((getById("fieldChangeInd").value == "true") && (getById("operation").value =="ADD"))		
		disableButtons(false,true,false);
	else if ((getById("fieldChangeInd").value == "true") && (getById("operation").value =="UPDATE"))		
		disableButtons(false,false,false);						
	else if(getById("operation").value =="ADD")
		disableButtons(true,true,true);
	else
		disableButtons(true,false,true);
}

function nbrOfLabelsStrChange() {
   if(getById("MailingLabelRequestAddNbrOfLabelsStrR").value == "" || getById("MailingLabelRequestAddNbrOfLabelsStrR").value == "1"){
   	   getById("setPrintOption").checked  = false;
   	   getById("setPrintOption").disabled = true;
   }
   else
   	   getById("setPrintOption").disabled = false;	
}

function distributionOptionDisplayChange(){
	enableButton();
	if(getById("distributionOptionDisplay").value == "4" ||getById("distributionOptionDisplay").value == "5" ||
		getById("distributionOptionDisplay").value == "6" ||getById("distributionOptionDisplay").value == "7" ||
		getById("distributionOptionDisplay").value == "8" )
	{
		for(i=1;i< 73;i++){
			var fieldName = "mailingLabelRequestAddAgentAgencyId" + i ;
			getById(fieldName).value = "";
			getById(fieldName).disabled = true;
		}
	}
	else
	{
		for(i=1;i< 73;i++){
			var fieldName = "mailingLabelRequestAddAgentAgencyId" + i ;
			getById(fieldName).disabled = false;
		}
	}
}