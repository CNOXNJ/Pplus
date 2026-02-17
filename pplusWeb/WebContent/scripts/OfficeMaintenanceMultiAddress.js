function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		getById("cmdGetAddress").disabled=false;
		disableAddrType(false);	
		disableFields(false, false, false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);
		disableAddrType(true);
		getById("cmdGetAddress").disabled=false;			
		disableFields(false, false, false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableAddrType(true);
		disableFields(true, true, true, true);
		disableButtons(true,true,true);
		getById("cmdGetAddress").disabled=true;	
	}
}

function disableAddrType(addressType)
{
	disableField("addressType",addressType);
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
}      

function onSubmit(){
	disableFields( false, false, false, false);
	disableAddrType(false); 
}

function onDelete(){
	disableFields( false, false, false, false);
	disableAddrType(false); 
}

function physicalRefInd_changed()
{
	if(getById("operation").value !="INQUIRY"){
		enableButton();
		var obj=getCheckedRadio(document.getElementsByName("physicalRefer"));
		if(obj!=null){
			if(obj.value=="P"){
				getById("cmdGetAddress").disabled=true;	
				disableFields( false, true, true, false);	
			}else if(obj.value=="R"){
				getById("cmdGetAddress").disabled=false;
				disableFields(false, false, false, true);
			}
		}
	}
}

function onCancel(){
	disableFields(true, true, true, true);
}

function referAddressOnClick(){
	disableField("addressType", false);
	return true;
}