

function nameTypeChange()
{
	// Label HTML Obj.
	var labelObj = getById("searchRequestNameLabel");
	
	// Radio value
	var nameType = getCheckedRadio(document.mainform.searchRequestNameType).value;
	if (nameType == "A")
	{
		labelObj.innerHTML = "Office:";
	}
	else if (nameType == "C")
	{
		labelObj.innerHTML = "Corporation:";
	}
	else if (nameType == "X")
	{
		labelObj.innerHTML = "Name:";
	}
	else if (nameType == "I")
	{
		labelObj.innerHTML = "Last Name:";
	}
}
