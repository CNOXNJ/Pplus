/**
   Call this to show progross before submitting to the server.
**/
var isAjaxSubmit = false;
function wait()
{
	// Do not show the hidden division if called as a result of
	// an Ajax communication with the server.
	if (isAjaxSubmit)
	{
		isAjaxSubmit = false;
		return false;
	}

   	var waitDiv = window.document.createElement("div");
	waitDiv.id = "waitFloat";
	waitDiv.style.height = "200px"; 
	waitDiv.style.width = "300px";
	waitDiv.style.position = "absolute";
	waitDiv.style.overflow = "hidden";
	waitDiv.style.left = (document.body.offsetWidth - 300) / 2;
    waitDiv.style.top = (document.body.offsetHeight - 300) / 2;
	waitDiv.style.zIndex = 10000;
	var waitFrame = document.createElement("<iframe id=\"waitFrame\" src=\"" + context + "/wait.jsf\" frameborder=\"0\" style=\"z-index: 100000 \"/>");
	waitDiv.appendChild(waitFrame);
	document.body.appendChild(waitDiv);	
	waitFrame.src = waitFrame.src;

	return false;
}


function displayPopup(query)
{
	window.open(query, "PPLUS","LEFT=100,TOP=20,WIDTH=600,HEIGHT=650,STATUS,resizable,scrollbars");
}


/**
   Used for shortcuts to scroll within the content div.
**/
function scrollContent(anchor)
{
    var obj = document.getElementById(anchor);
    var cd = document.getElementById("contentdiv");
    var scrollPos = obj.offsetTop - 30;
    if (scrollPos < 0)
        scrollPos = 0;
    cd.scrollTop = scrollPos;
}

/**
   Function to reposition tabs to wrap properly in their container.
**/
function reposTabs()
{
	var navRow = document.getElementById("navRow2");
	if (navRow == null)
	  return;

	// Assume all the same width
	var itemWidth = document.getElementById("row2item1").clientWidth;
	var numPerRow = Math.floor(navRow.clientWidth / itemWidth);
	for(var i = 1; true; i++)
	{
		var item = document.getElementById("row2item" + i);
		if (item == null)
			break;
		
		// Set the left position - 0 based.
		var numInRow = ( (i-1) % numPerRow);
		var offset = (numInRow * -10);

		// Set offset.
		item.style.left=offset;
	}
}

/**
   Used to set the field change indicator hidden field.  This
   indicator is used to determine whether any field has changed
   on the page.
**/
function setFieldChange(val)
{
	document.getElementById("fieldChangeInd").value = val;
}

/**
   Hack function until forceId() works universally on myFaces.
**/
function getById(id)
{
	var obj = document.getElementById(id);
	if (obj != null)
		return obj;

	// Try the mainform:  version
	return document.getElementById("mainform:" + id);
}

/**
   Determines the option in the radio group that
   is checked and returns that option.
**/
function getCheckedRadio(radioName)
{	
    for (var i=0; i<radioName.length; i++) {
        if (radioName[i].checked == true)
            return radioName[i];
    }
    return null;
}

/**
   Sets the appropriate radio button in the radio group 
   as checked.
**/
function setRadioButtonChecked(radioName, checkedValue)
{	
    for (var i=0; i<radioName.length; i++) {
        if (radioName[i].value == checkedValue)
            radioName[i].checked = true;
        else
            radioName[i].checked = false;
    }
}

/**
   If any field's value on the page has changed, show a
   confirmation box.
**/
function confirmCancel()
{
    var fieldChanged = document.getElementById("fieldChangeInd").value;
    if (fieldChanged == "false")
        return true;
    else
        return confirm("Are you sure you want to cancel your changes?");
}

function dynamicNavigationHandler(id)
{
	var selectedId = getById("selectedNavItem");
	selectedId.value = id;

	var navControl = getById("hiddenNavLink");
	navControl.onclick();
}


function showTabMenu(id)
{
	hide();
	
	var tab = document.getElementById(id);
	var tabMenu = document.getElementById(id + "_menu");
	if (!tabMenu) return;

	var menuDiv = tabMenu.cloneNode(true);
	menuDiv.id = "menu";
	menuDiv.style.display = "block";
	menuDiv.style.position = "absolute";
	menuDiv.style.zIndex = 10000;
	menuDiv.className = "tabmenu";
	
	var x = tab.offsetLeft;
	var y = tab.offsetTop + tab.offsetHeight;

	while (tab.offsetParent != null)
	{
		tab = tab.offsetParent;
		x += tab.offsetLeft;
		y += tab.offsetTop;
	}
	menuDiv.style.left = x;
    menuDiv.style.top = y;
	
    // hack used to detect browsers other than IE6
    if (!window.XMLHttpRequest)
    	hideAllDropdowns();
	
	document.body.appendChild(menuDiv);
	menuDiv.onmouseover = clearMenuTimeout;
	menuDiv.onmouseleave = hideTabMenu;
}

var menuTimer = 0;

function clearMenuTimeout()
{
	clearTimeout(menuTimer);
}

function hide()
{
	clearMenuTimeout()
	
	if (document.getElementById("menu")) {
		document.body.removeChild(document.getElementById("menu"));
		
		// hack used to detect browsers other than IE6
	    if (!window.XMLHttpRequest)
	    	showAllDropdowns();
	}	
}

function hideTabMenu(e)
{
	menuTimer = setTimeout("hide()", 1000);
}

function showAllDropdowns()
{
	// looping through all forms on the page
	for (f = 0; f < document.forms.length; f++)
	{
	    var elements = document.forms[f].elements;
	    
	    // looping through all elements on certain form
	    for (e = 0; e < elements.length; e++)
	    {
	        if (elements[e].type == "select-one" || elements[e].type == "select-multiple")
	            elements[e].style.visibility = '';
		}
	}
}

function hideAllDropdowns()
{
	// looping through all forms on the page
	for (f = 0; f < document.forms.length; f++)
	{
	    var elements = document.forms[f].elements;
	    
	    // looping through all elements on certain form
	    for (e = 0; e < elements.length; e++)
	    {
	        if (elements[e].type == "select-one" || elements[e].type == "select-multiple")
	            elements[e].style.visibility = 'hidden';
		}
	}
}

function disableField(id, value)
{
	if (value)
	{
		var obj = getById(id);
        if (obj != null) 
        {
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}
	else
	{
		var obj = getById(id);
        if (obj != null) 
        {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	}

	// If tag <t:inputCalendar> is used to render field indicated
	// by id, then hide or show the calendar button, as applicable.
	var calendarButton = getById(id + "CalendarButton");
	if (calendarButton != null)
		calendarButton.style.visibility = value ? "hidden" : "visible";
}

function buildIdSuffix(id, idx)
{
	return id + "[" + idx + "]";
}

/**
 * Indicate that an asynchronous communication with the server 
 * is about to take place, by setting cursor style to "Wait".  
 */
function onAjaxSubmit()
{
	isAjaxSubmit = true;
	document.body.style.cursor = "Wait";
	
	var e = new Enumerator(document.all);
  	for (; !e.atEnd(); e.moveNext())
  	{
      	obj = e.item();
  		var tagName = obj.tagName;
  		if (tagName == "INPUT" || tagName == "SELECT" || tagName == "BUTTON")
			obj.style.cursor = "Wait";
	}
}

/**
 * Indicate that the asynchronous communication with the server 
 * has been completed, by resetting cursor style.  
 */
function onAjaxComplete()
{
	document.body.style.cursor = "default";
	
	var e = new Enumerator(document.all);
  	for (; !e.atEnd(); e.moveNext())
  	{
      	obj = e.item();
  		var tagName = obj.tagName;
  		if (tagName == "INPUT" || tagName == "SELECT" || tagName == "BUTTON")
			obj.style.cursor = "default";
	}
}
