function initCustom(){
	getById("detailBtn").disabled = true;
	getById("deletebutton").disabled = true;
	getById("submitbutton").disabled = true;
	getById("cancelbutton").disabled = true;
	modifyOnClickDeleteEvent();
}

function searchType_changed()
{
      if (getById("searchType") == null)
          return;

      var fieldValue = getCheckedRadio(document.getElementsByName("searchType")).value;
      
      if (fieldValue == "A")
      {
     		getById("cancelbutton").disabled = true;
     		getById("searchBtn").disabled = true;
     		resetValues();
          disableFields(true);
          disableField("startDate",true);
          disableField("endDate",true);
          disableField("numberOfDays",true);

          var obj1 = getCheckedRadio(document.getElementsByName("typeOfDate"));
          if(obj1!=null)
			obj1.checked=false;

      }else{
		getById("cancelbutton").disabled = false;
		disableFields(false);
		typeOfDate_changed();
      }
}

function resetValues(){
    if (getById("accountId") != null) {
        getById("accountId").value = '';
    }
    if (getById("originatorCode") != null) {
        getById("originatorCode").value = '';
    }
    if (getById("producerId") != null) {
        getById("producerId").value = '';
    }
    if (getById("errorCd") != null) {
        getById("errorCd").value = '';
    }
    if (getById("eventType") != null) {
        getById("eventType").value = '';
    }
    if (getById("startDate") != null) {
        getById("startDate").value = '';
    }
    if (getById("endDate") != null) {
        getById("endDate").value = '';
    }
    if (getById("numberOfDays") != null) {
        getById("numberOfDays").value = '';
    }
}

function typeOfDate_changed(){
    var fieldValue = getCheckedRadio(document.getElementsByName("typeOfDate"));
    if(fieldValue!=null){
	   	var fieldValue2 = fieldValue.value;
	    if(fieldValue2=="E" || fieldValue2=="P"){
	    	disableField("startDate",false);
	    	disableField("endDate",false);
			disableField("numberOfDays", true);
	    }
	    else{
		    disableField("numberOfDays", false);
		    disableField("startDate", true);
		    disableField("endDate", true);
   		}
    }else{
    	disableField("numberOfDays", true);
		disableField("startDate", true);
		disableField("endDate", true);
    }
}

function disableFields(val){
	disableField("accountId",val);
	disableField("originatorCode",val);
	disableField("producerId",val);	
	disableField("errorCd",val);	
	disableField("eventType",val);
	disableField("typeOfDate",val);
}

function onErrorEventReverrIndexLineRowSelection(tableRow, isSelected)
{	
	var id=tableRow.id;
	var index = new Number(id.indexOf("_"));
	var length = new Number(id.length);
	var rowNo = id.substr(index+1, length-1-index);
	if(isSelected){
		getById("detailBtn").disabled = false;
		getById("deletebutton").disabled = false;

		if(getById("errorEventErrorEventReverrIndexLineDeletedRevisedInd["+rowNo+"]").innerHTML=="D"){
			getById("deletebutton").value = "Undelete";
		}else
			getById("deletebutton").value = "Delete";
	}
	else{
		getById("detailBtn").disabled = true;
		getById("deletebutton").disabled = true;
		getById("deletebutton").value = "Delete";
	}	
}

function onDelete(){
	return true; 
}

function enableButton(obj)
{
	if(obj.id!=null){
		getById("fieldChangeVal").value="true";
	}

	var fieldValue3 = getCheckedRadio(document.getElementsByName("searchType")).value;
	if(fieldValue3=="B"){
		if(getById("fieldChangeVal")!= null && getById("fieldChangeVal").value == "true")
			getById("cancelbutton").disabled = false;
	}
	setFieldChange(false);
}

function onClick(){
	resetValues();
	getById("eventType").value = "**";
}

function modifyOnClickDeleteEvent(){
	var deleteButton = document.getElementById("deletebutton");
	if(!deleteButton)
		return;
	deleteButton.onclick = deleteOnClick_Custom;
}

function deleteOnClick_Custom(){
	var conf;
	if(getById("deletebutton").value == "Undelete")
		conf = confirm("Are you sure you want to undelete this record?");
	else
		conf = confirm("Are you sure you want to delete this record?");
    if (conf == true){
    	document.getElementById('Delete').click();
    	return true;
    }
    else
    	return false;
}