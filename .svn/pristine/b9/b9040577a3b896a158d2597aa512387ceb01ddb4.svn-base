function searchType_changed()
{
	setFieldChange(false);
	if (getById("searchType") == null)
		return;

	var fieldValue = getCheckedRadio(document.getElementsByName("searchType")).value;
	if (fieldValue == "A"){
		disableField("accountName",true);
		var obj1 = getCheckedRadio(document.getElementsByName("dateSearchType"));
		if(obj1!=null)
			obj1.checked=false;            	
		disableField("dateSearchType",true);
		disableField("startDate",true);
		disableField("endDate", true);

		if (getById("accountName") != null) {
			getById("accountName").value = '';
		}
		if (getById("startDate") != null) {
			getById("startDate").value = '';
		}
		if (getById("endDate") != null) {
			getById("endDate").value = '';
		}
	}
	else {	
		disableField("accountName",false);
		disableField("dateSearchType",false);
		date_Changed();
	}
}

function date_Changed(){
	setFieldChange(false);
    var fieldValue2 = getCheckedRadio(document.getElementsByName("dateSearchType"));
    if(fieldValue2!=null){
		disableField("startDate",false);
		disableField("endDate", false);
    }
    else{
		disableField("startDate",true);
		disableField("endDate", true);
    }
}    