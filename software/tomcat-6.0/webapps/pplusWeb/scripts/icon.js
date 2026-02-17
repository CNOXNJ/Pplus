function nameSearch()
{
	window.document.attachEvent("onclick", hideSearchFloat);
	window.attachEvent("onresize", positionSearchFloat);
	
	searchDiv = window.document.createElement("div");
	searchDiv.id = "searchFloat";
	searchDiv.style.border = "3px solid #94AAAE"; 
	searchDiv.style.position = "absolute";
	searchDiv.style.zIndex = 10000;
	//searchDiv.style.overflow = "hidden";
	simpleSearchFrame = document.createElement("iframe");
	simpleSearchFrame.id = "simpleSearchFrame";
	simpleSearchFrame.style.overflow="hidden";
	simpleSearchFrame.scrolling="no"
	simpleSearchFrame.style.zIndex = 10000;
	searchDiv.appendChild(simpleSearchFrame);
	document.body.appendChild(searchDiv);
	
	positionSearchFloat();	
	simpleSearchFrame.src = context + "/pages/search/SimpleSearch.jsf";		
	searchDiv.style.width = "220px";
	searchDiv.style.height = "200px";
	simpleSearchFrame.style.width = "235px";
	simpleSearchFrame.style.height = "230px";	
	return false;
}

function showTools()
{
	window.document.attachEvent("onclick", hideToolsFloat);
	window.attachEvent("onresize", positionToolsFloat);
	
	toolsDiv = window.document.createElement("div");
	toolsDiv.id = "toolsFloat";
	toolsDiv.style.border = "3px solid #94AAAE"; 
	toolsDiv.style.height = "135px"; 
	toolsDiv.style.width = "265px";
	toolsDiv.style.position = "absolute";
	toolsDiv.style.overflow = "hidden";
	toolsDiv.style.zIndex = 10000;
	toolsFrame = document.createElement("iframe");
	toolsFrame.id = "toolsFrame";
	toolsFrame.style.overflow = "hidden";
	toolsFrame.style.zIndex = 10000;
	toolsDiv.appendChild(toolsFrame);
	document.body.appendChild(toolsDiv);	

	positionToolsFloat();
	toolsFrame.src = context + "/Tools.jsf";
	
	return false;
}


function positionSearchFloat()
{
	// Position relative to the Simple Search icon
	var referenceElement = document.getElementById("IconBar_SimpleSearch");

	// If clipping rectangle is used, coordinates must be offset by position
	// of the clipping rectangle (see style of searchFloat in IconBarRenderer);
	var x = 0;
	var y = 0;

	x += referenceElement.offsetLeft;
	y += referenceElement.offsetTop + referenceElement.offsetHeight;

	while (referenceElement.offsetParent != null)
	{
		referenceElement = referenceElement.offsetParent;
		x += referenceElement.offsetLeft;
		y += referenceElement.offsetTop;
	}

	var searchFloat = document.getElementById("searchFloat");
	searchFloat.style.left = x-50;
	searchFloat.style.top = y;
}

function hideSearchFloat()
{
	if (window.event.srcElement.id == "IconBar_SimpleSearch")
		return;

	sf = document.getElementById("searchFloat");
	document.body.removeChild(sf);
	window.detachEvent("onresize", positionSearchFloat);
	window.document.detachEvent("onclick", hideSearchFloat);
}

function positionToolsFloat()
{
	// Position relative to the Tools icon
	var referenceElement = document.getElementById("IconBar_SimpleSearch");

	// If clipping rectangle is used, coordinates must be offset by position
	// of the clipping rectangle (see style of toolsFloat in IconBarRenderer);
	var x = 0;
	var y = 0;

	x += referenceElement.offsetLeft;
	y += referenceElement.offsetTop + referenceElement.offsetHeight;

	while (referenceElement.offsetParent != null)
	{
		referenceElement = referenceElement.offsetParent;
		x += referenceElement.offsetLeft;
		y += referenceElement.offsetTop;
	}

	toolsFloat.style.left = x-100;
	toolsFloat.style.top = y;
}

function hideToolsFloat()
{
   if (window.event && window.event.srcElement.id == "IconBar_Tools")
		return;

	tf = document.getElementById("toolsFloat");
	document.body.removeChild(tf);
	
	window.detachEvent("onresize", positionToolsFloat);
	window.document.detachEvent("onclick", hideToolsFloat);
}