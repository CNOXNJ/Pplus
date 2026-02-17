function initCustom()
{
	var dateSearchTypeOption = document.all.searchTypeOption
	searchTypeOption_changed(getCheckedRadio(dateSearchTypeOption))
}

function searchTypeOption_changed(obj)
{
	setFieldChange(false);
        if (getById("searchTypeOption") == null)
            return;
		if (obj == null)
		    return;

        var fieldValue = obj.value;
        if (fieldValue == "A"){
            if (getById("dateSearchType") != null) {
                var alpha = getCheckedRadio(document.getElementsByName("dateSearchType"))
                if(alpha != null){
                	alpha.checked = false
                }
                dateSearchType_changed()
                disableField('dateSearchType', true)
            }
        }
		else if (fieldValue == "B"){
                disableField('dateSearchType', false)
        }
}

function dateSearchType_changed()
{
	setFieldChange(false);
	if (getById("dateSearchType") != null){
			var alpha = getCheckedRadio(document.getElementsByName("dateSearchType"))
			if(alpha == null){
			if(getById("startDate") != null){
				getById("startDate").value = '';
				disableField('startDate',true)
			}
			if(getById("endDate") != null){
				getById("endDate").value = '';
				disableField('endDate',true)
			}
		}
		else{
			if(getById("startDate") != null){
				disableField('startDate',false)
			}
			if(getById("endDate") != null){
				disableField('endDate',false)
			}
		}
	}
}