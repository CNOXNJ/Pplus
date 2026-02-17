function initCustom()
{
	modifyOnClickDeleteEvent();
	
	if(getById("operation").value=="TERMINATED"){
		disableAllFields();
		disableButtons(true,true,true);
	}
	
	if(getById("operation").value == "UPDATE"){
			disableButtons(true,false,true);
		}
	
	if(getById("operation").value=="INQUIRY"){
		disableAllFields();
		disableButtons(true,true,true);
	}
	
	if(getById("operation").value == "ADD"){
			disableButtons(true,true,true);
		}
	
	disableField("planInfoPlanEffDte", true);
	getById("cancelbutton").disabled = true;
	getById("submitbutton").disabled = true;
}

function disableButtons(cancel, del, sub)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton()
{
	if(getById("operation").value=="TERMINATED" || getById("operation").value=="INQUIRY" || getById("operation").value=="NO_PLAN"){
	getById("cancelbutton").disabled = true;
	getById("submitbutton").disabled = true;
	return true;
	}
	getById("cancelbutton").disabled = false;
	getById("submitbutton").disabled = false;
}

function disableAllFields(){
	disableField("changeEffDate", true);
	disableField("planInfoPlanEffDte", true);
	disableField("planInfoPlanTermDte", true);
	disableField("planInfoCommissionOptionCode", true);
	disableField("planInfoTermReasonCode", true);
	disableField("advanceIndicator", true);
	disableField("preferredProducer", true);
	disableField("specialCaseIndicator", true);
	disableField("billingIndicator", true);
	disableField("planInfoPlanDurDef", true);
	disableField("planInfoGroupParticipantInd", true);
}


function modifyOnClickDeleteEvent(){
	var deleteButton = document.getElementById("deletebutton");
	if(!deleteButton)
		return;
	deleteButton.onclick = deleteOnClick_Custom;
}

function deleteOnClick_Custom(){
	var conf;
	if(getById("planUsedByPcr")!=null && getById("planUsedByPcr").value == "Y"){
		conf = confirm("Case Record has been used to build Account Records(s). Do you still want to delete?");
	}else
		conf = confirm("Are you sure you want to delete this record?");
	if(conf == true){
		document.getElementById('Delete').click();
		return true;
	}else{
		return false;
	}
}
