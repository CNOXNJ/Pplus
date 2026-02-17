function initCustom(){
	if(getById("selectedPanel")==null || getById("selectedPanel").value == "" )
	{
		disableCommNumbrFields(true, true);
		disableButtons(true,true,true);
		disableField("addressType", true);
		disableFields(true, true, true, true);
		getById("GetAddressBtn").disabled=true;	
	}
	else if(getById("selectedPanel").value == "communicationNumber")
	{
		enableCommNumber();
		enableCommNumberButtons();
	}
	else if(getById("selectedPanel").value == "address")
	{
		enableAddress();
	}	
	else if(getById("selectedPanel").value == "masterRecordChange")
	{
		enableButtonMaster();
	}	
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("selectedPanel").value == "communicationNumber")
		{
			checkValue(getById("operationCommNum").value);
		}	
		else if(getById("selectedPanel").value == "address" && getById("operationAddress")!=null)
		{
			checkValue(getById("operationAddress").value);
		}
		else
		{
			disableButtons(false,true,false);
		}
	}
}

function checkValue(val){
	if(val == "UPDATE"){
		disableButtons(false,false,false);
	}else{
		disableButtons(false,true,false);
	}	
}

function disableCommNumbrFields( communicationType,  communicationNum )
{
	disableField("agentPersonalClientCentricDataCommunicationType", communicationType);
	disableField("agentPersonalClientCentricDataCommunicationNum", communicationNum);
}

function onSubmit(){
	disableCommNumbrFields(false, false );
	disableFields( false, false, false, false);
	disableField("addressType", false); 
	disableField("masterRecordChangeBirthDate",false);;
}

function onDelete(){
	disableCommNumbrFields(false, false ); 
	disableFields( false, false, false, false);
	disableField("addressType", false); 
}

function disableFields( physicalRefer,  referRecordType,  referAddressId,  addressDetail)
{
	disableField("physicalRefer",physicalRefer);
	disableField("referRecordType",referRecordType);
	disableField("referAddressId",referAddressId);
	disableField("addressLine1",addressDetail);
	disableField("addressLine2",addressDetail);
	disableField("addressLine3",addressDetail);
	disableField("addressLine4",addressDetail);
	disableField("cityCode",addressDetail);
	disableField("stateCode",addressDetail);
	disableField("countryCode",addressDetail);
	disableField("zipPrefix",addressDetail);
	disableField("zipSuffix",addressDetail);
	disableField("doNotMail",addressDetail);
}

function physicalRefInd_changed()
{
	if(getById("operationAddress")!=null && getById("operationAddress").value!="" && getById("operationAddress").value !="INQUIRY"){
		enableButton();
		if(getCheckedRadio(document.getElementsByName("physicalRefer"))==null)
			return;
		if(getCheckedRadio(document.getElementsByName("physicalRefer")).value=="P")
		{
			getById("GetAddressBtn").disabled=true;	
			disableFields( false, true, true, false);	
		}else if(getCheckedRadio(document.getElementsByName("physicalRefer")).value=="R")
		{
			getById("GetAddressBtn").disabled=false;
			disableFields(false, false, false, true);
		}
	}
}

function masterRecordChangePayNameCode_changed()
{
	enableButtonMaster();
   	
   	var obj = getCheckedRadio(document.getElementsByName("masterRecordChangeSexCode"))
	if(obj==null)
		return;    
    var sexCode = obj.value 
                      
    if(sexCode == "E"){
    	if(getById("masterRecordChangePayNameCode").value =="C"){
    		disableField("masterRecordChangeLastName", true);
    		getById("masterRecordChangeLastName").value = '';
    	}else
    		disableField("masterRecordChangeLastName", false);
    	    disableField("masterRecordChangeCorporateName", false);
    }else{
    	if(getById("masterRecordChangePayNameCode").value=="I"){
    		disableField("masterRecordChangeCorporateName", true);
    		getById("masterRecordChangeCorporateName").value = '';
    		disableField("masterRecordChangeLastName", false)
    	}else if(getById("masterRecordChangePayNameCode").value=="N"){
    		disableField("masterRecordChangeCorporateName", false)
    		disableField("masterRecordChangeLastName", true);
    		getById("masterRecordChangeLastName").value = '';
        }
    }
 }

function processSexCodeChange() {
	var obj = getCheckedRadio(document.getElementsByName("masterRecordChangeSexCode"))
	if(obj==null)
		return;
	
	var sexCodeValue = obj.value;
	
	if( sexCodeValue == "E"){
		if(	getById("mainform:masterRecordChangeCorptaxnum").innerHTML == "" && getById("mainform:masterRecordChangeCorpTaxSuf").innerHTML == ""){	
			getById("mainform:masterRecordChangeCorptaxnum").innerHTML = getById("mainform:masterRecordChangeTaxNumber").innerHTML;		
			getById("mainform:masterRecordChangeCorpTaxSuf").innerHTML = getById("mainform:masterRecordChangeTaxSuffix").innerHTML;		
			getById("mainform:masterRecordChangeTaxNumber").innerHTML = "";
			getById("mainform:masterRecordChangeTaxSuffix").innerHTML = "";
			disableButtons(false,true,false);	
		}
// SHK 10/28/2011 123483
//		if(getById("fieldChangeInd").value == "false")
//			birthdate = "";
//		else if(!getById("masterRecordChangeBirthDate").isDisabled)
//		getById("masterRecordChangeBirthDate").value = "";
		if(getById("masterRecordChangeBirthDate") != null && getById("masterRecordChangeBirthDate").value != "")
			birthdate = getById("masterRecordChangeBirthDate").value;
		disableField("masterRecordChangeBirthDate", false);
// SHK 10/28/2011 123483
	}
	else{
		disableField("masterRecordChangeBirthDate",false);
		if(getById("mainform:masterRecordChangeTaxNumber").innerHTML == "" && getById("mainform:masterRecordChangeTaxSuffix").innerHTML == ""){
			getById("mainform:masterRecordChangeTaxNumber").innerHTML = getById("mainform:masterRecordChangeCorptaxnum").innerHTML;
			getById("mainform:masterRecordChangeTaxSuffix").innerHTML = getById("mainform:masterRecordChangeCorpTaxSuf").innerHTML;
			getById("mainform:masterRecordChangeCorptaxnum").innerHTML = "";
			getById("mainform:masterRecordChangeCorpTaxSuf").innerHTML = "";
			disableButtons(false,true,false);			
		}
		if(getById("masterRecordChangeBirthDate") != null && getById("masterRecordChangeBirthDate").value != "")
			birthdate = getById("masterRecordChangeBirthDate").value;
		getById("masterRecordChangeBirthDate").value = birthdate; 
	}
	masterRecordChangePayNameCode_changed();
}

function enableButtonMaster(){
	if(getById("fieldChangeInd").value == "true")		
		disableButtons(false,true,false);						
	else if(getById("addressDelete").value == "yes"){
		disableButtons(false,false,true);
		getById("addressDelete").value == "no";
	}
	else if(getById("commNumDelete").value == "yes"){
		disableButtons(false,false,true);
		getById("commNumDelete").value == "no";
	}
	else
		disableButtons(true,true,true);
}

function communicationNumberPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "communicationNumber";
	enableCommNumber();
	enableCommNumberButtons();
}

function addressPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "address";
	enableAddress();
}

function masterRecordChangePanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "masterRecordChange";
	enableButtonMaster();
	getById("deletebutton").disabled = true;
}

function onCancel(){
	disableCommNumbrFields(true, true ); 
	disableFields( true, true, true, true);
	disableField("masterRecordChangeSexCode", true);
	disableField("masterRecordChangeNationalProducerNumber", true);
	disableField("masterRecordChangeEntityId", true);
	disableField("masterRecordChangeNamePrefix", true);
	disableField("masterRecordChangeFirstName", true);
	disableField("masterRecordChangeMiddleName", true);
	disableField("masterRecordChangeLastName", true);
	disableField("masterRecordChangeNameSuffix", true);
	disableField("masterRecordChangeCorporateName", true);
	disableField("masterRecordChangeBirthDate", true);
}

function enableCommNumber(){
	if(getById("operationCommNum").value =="ADD"){
		disableCommNumbrFields(false, false);
	}else if(getById("operationCommNum").value =="UPDATE"){
		disableCommNumbrFields(true, false);
	}else if(getById("operationCommNum").value =="INQUIRY"){
		disableCommNumbrFields(true, true);
	}else if(getById("operationCommNum").value =="MAX_REC"){
		disableCommNumbrFields(true, true);
		getById("add").disabled=true;
	}
}

function enableCommNumberButtons(){
	if(getById("operationCommNum").value =="UPDATE")
		disableButtons(false,false,true);	
	else if(getById("operationCommNum").value =="ADD")
		disableButtons(false,true,true);
	else
		disableButtons(true,true,true);
		
	if(getById("operationCommNum").value =="MAX_REC"){
		getById("add").disabled=true;
	}
}

function inquireAddress(){
	disableField("addressType", false);
}

function enableAddress(){
   if(getById("operationAddress")==null || getById("operationAddress").value=="" || getById("operationAddress").value =="INQUIRY"){
		disableField("addressType", true);
		disableFields(true, true, true, true);
		disableButtons(true,true,true);
		getById("GetAddressBtn").disabled=true;	
	}else if(getById("operationAddress").value =="ADD"){
		disableButtons(false,true,true);
		getById("GetAddressBtn").disabled=false;
		disableField("addressType", false);	
		disableFields(false, false, false, false);
		physicalRefInd_changed()
	}else if(getById("operationAddress").value =="UPDATE"){
		disableButtons(false,false,true);
		disableField("addressType", true);
		getById("GetAddressBtn").disabled=false;			
		disableFields(false, false, false, false);
		physicalRefInd_changed();
	}
}

function leavePanelBarItem(){
	if(getById("fieldChangeInd").value=="false")
		return true;

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		var agentPersonalClientCentricData_SelectedRows = getById("AgentPersonalClientCentricData_SelectedRows").value;
		var addressMainAgentAddress_SelectedRows	    = getById("AddressMainAgentAddress_SelectedRows").value;	
		var operationAddress = getById("operationAddress").value;
		var operationCommNum = getById("operationCommNum").value;
		
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		getById("operationMasterRecCh").value = "RESET";

		if(getById("selectedPanel").value == "communicationNumber"){
			getById("operationCommNum").value ="INQUIRY";		
			getById("operationAddress").value = operationAddress;	
		}else if(getById("selectedPanel").value == "address"){
			getById("operationAddress").value ="INQUIRY";
			getById("operationCommNum").value = operationCommNum;
		}
		setTimeout('submitPanel()',10);
	}else{
		return false;
	}
}

function submitPanel(){
	getById("mainform").submit();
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