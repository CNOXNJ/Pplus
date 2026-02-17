// IE specific hack to stop background-image flicker
try { document.execCommand( "BackgroundImageCache", false, true); } catch(e) {};
    
/**
   Call this to show progress before submitting to the server.
**/
function wait()
{
	showWait();
}

/**
   Build the floating wait div.
**/
function showWait()
{
	var waitDiv = window.document.createElement("div");
	waitDiv.id = "waitFloat";
	waitDiv.style.height = "200px"; 
	waitDiv.style.width = "300px";
	waitDiv.style.position = "absolute";
	waitDiv.style.overflow = "hidden";
	waitDiv.style.left = (document.body.offsetWidth - 300) / 2;
    waitDiv.style.top = (document.body.offsetHeight - 300) / 2;
	waitDiv.style.zIndex = 10000;
	var waitFrame = document.createElement("iframe");
	waitFrame.id = "waitFrame";
	waitFrame.style.overflow = "hidden";
	waitFrame.style.zIndex = 10000;
	waitDiv.appendChild(waitFrame);
	document.body.appendChild(waitDiv);	
	waitFrame.src = context + "/wait.jsf";

	return false;
}

/**
   Used for shortcuts to scroll within the content div.
**/
function scrollContent(anchor)
{
    var obj = document.getElementById(anchor);
    var cd = document.getElementById("contentdiv");
    var scrollPos = obj.offsetHeight - 15;
    if (scrollPos < 0)
        scrollPos = 0;
    cd.scrollTop = scrollPos;
}

/**
   Called to manage a dynamic tabs.
**/
function dynamicNavigationHandler(id)
{
	// No need to call onsubmit() here because the onclick() on the link will call it.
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
	        if (elements[e].type == "select-one")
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
	        if (elements[e].type == "select-one")
	            elements[e].style.visibility = 'hidden';
		}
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
   Gets the suffix of an id.
   @param id - The id to work with.
   @param basedid - The prefix to remove from id.
**/
function getIdSuffix(id, baseid)
{
	var idIdx = id.indexOf(baseid);
	var suffix = id.substr(idIdx + baseid.length);
	return suffix;
}

/**
   Built specifically for MyFaces dataTable ID's.
   This may need to change for other JSF implementations.
**/
function buildIdSuffix(id, idx)
{
	return id + "[" + idx + "]";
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
   Show a page in a popup.
**/
function displayPopup(query)
{
	window.open(query, "WMA","LEFT=100,TOP=20,WIDTH=600,HEIGHT=650,STATUS,resizable,scrollbars");
}

function cancelPopup()
{
	window.close();
}

function disableAllElements()
{
    for (i = 0; i < document.mainform.elements.length; i++) {
        if (document.mainform.elements[i].type == "button"
          || document.mainform.elements[i].type == "submit") {
			// Method isElementToRemainEnabled in custom script may be used to prevent
			// an element from being disabled here.  This can be used to preserve
			// navigation between index and detail pages, even if all functionality
			// remains otherwise disabled.
			var isForcedEnabled = false;
			if (typeof(isElementToRemainEnabled) == "function")
				isForcedEnabled = isElementToRemainEnabled(document.mainform.elements[i]);
				
      		document.mainform.elements[i].disabled = !isForcedEnabled;
        }
        else if (document.mainform.elements[i].type == "radio") {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].className = "radioDisabled";
		}
        else if (document.mainform.elements[i].type == "checkbox") {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].onclick = function(){return false;};
            document.mainform.elements[i].className = "checkBoxDisabled";
		}
        else if (document.mainform.elements[i].type == "select-one") {
            document.mainform.elements[i].className = "textInputDisabled";
        }
        else {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].className = "textInputDisabled";
        }
    }

    // common controls
    if (document.getElementById('submitbutton') != null)
		document.getElementById('submitbutton').disabled = true;
	if (document.getElementById('cancelbutton') != null)
		document.getElementById('cancelbutton').disabled = true;
	if (document.getElementById('overridebox') != null)
		document.getElementById("overridebox").disabled = true;
	if (document.getElementById('realtimebox') != null)
	    document.getElementById("realtimebox").disabled = true;
}
