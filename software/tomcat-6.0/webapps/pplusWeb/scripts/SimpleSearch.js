var count = 0;

function init()
{
	// An event handler for these two events is required by the quick view decorator
	//top.onMouseMove = defaultEventResponse;
	//top.onMouseUp = defaultEventResponse;

	// Prevent the simple search form from being scrolled with the mouse wheel
	for (var i = 0; i < document.all.length; i++)
	{
		var element = document.all(i);
		element.onmousewheel = cancelEvent;
	}

	document.mainform.simpleSearchRequestName.focus();
	//document.mainform.onsubmit = processSubmit;
}

/*
 * Event handler attached to events required by the quick view decorator
 */
function defaultEventResponse()
{
	return true;
}

/*
 * Event handler attached to events, which are to be canceled, such as onmousewheel.
 */
function cancelEvent()
{
	return false;
}

function onClickSearch()
{
	// Make sure that when submitting by Enter key, the action of "Search" which is
	// bound to a method in the backing bean, is submitted
	for (var i = 0; i < document.all.length; i++)
	{
		var element = document.all(i);
		if (element.value == "Search")
		{
			document.mainform.action = document.mainform.action + "?" + element.name + "=Search";
			break;
		}
	}

	// Make the result display in the main window
	document.mainform.target = "_top";

	// Hide the simple page div, and show the "Please, wait" message in the main window
	parent.searchFloat.style.visibility = "hidden"
	parent.wait();

	// Proceed to submit
	return true;
}

function searchType_changed(){
	if(count!=0){
		getById("simpleSearchRequestName").value="";
		getById("search").disabled=true;
	}
	
	if(getCheckedRadio(document.getElementsByName("simpleSearchRequestSearchType")).value=='A')
		getById("simpleSearchRequestName").maxLength=15;
	else if(getCheckedRadio(document.getElementsByName("simpleSearchRequestSearchType")).value=='O')
		getById("simpleSearchRequestName").maxLength=6;
	else if(getCheckedRadio(document.getElementsByName("simpleSearchRequestSearchType")).value=='P')
		getById("simpleSearchRequestName").maxLength=10;
	else if(getCheckedRadio(document.getElementsByName("simpleSearchRequestSearchType")).value=='T')
		getById("simpleSearchRequestName").maxLength=10;
	
	getById("simpleSearchRequestName").focus();
	count++;
}

function name_changed(){
	if(getById("simpleSearchRequestName").value=="")
		getById("search").disabled=true;
	else
		getById("search").disabled=false;
}