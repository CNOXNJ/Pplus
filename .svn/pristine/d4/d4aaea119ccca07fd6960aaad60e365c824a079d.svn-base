

function Tab(id, name, image, isOpenState)
{
	this.id = id;
	this.name = name;
	this.image = image;
	this.isOpenState = isOpenState;
}

Tab.openTab = null;

Tab.prototype.open = function()
{
	this.isOpenState = true;

	// Set Image to Open Image
	this.image.src = this.image.openSrc;

	Tab.openTab = this;
}

Tab.prototype.close = function()
{
	this.isOpenState = false;

	// Change to closed image for tab
	this.image.src = this.image.closeSrc;

	Tab.openTab = null;
}

Tab.prototype.toggle = function()
{
	// Called the toggle with no state function.
	this.toggleNoState();
	
	// Update the quick tab state
	var activeTab = "";
	if (Tab.openTab != null)
		activeTab = Tab.openTab.name;
	var stateForm = top.quickFrameState.document.forms[0];
	stateForm.activeTab.value = activeTab;
	stateForm.submit();
}

Tab.prototype.toggleNoState = function()
{
	// Record if quick view is open or not.
	var isOpen = (Tab.openTab != null);

	// If a tab is open, close it 
	if (Tab.openTab != null && Tab.openTab != this)
	{
		Tab.openTab.close();
	}

	// If this tab isn't open then ...
	if (!this.isOpenState)
	{
		// Open this tab.
		this.open();

		// If the quick view isn't open, then open it.
		if ( ! isOpen )
		  jsframe.openQuickView();
		
		// Load the quick view
		//view.innerHTML = "<h3>Loading ...</h1>";
		load(this.image.quickaction);
	}
	else
	{
		// This tab is open, so close it.
		this.close();

		// Hide the quick view.
		jsframe.closeQuickView();
	}
}

function closeAllQuickTabs()
{
    for (var tab in tabs) 
    { 
		if (tabs[tab].isOpenState)
		{
			tabs[tab].toggle();
			break;
		}
    } 
}

function load(action)
{
	var frame = document.getElementById("quickFrame");
	//if (frame.src != action)
	frame.src = getUrl(action);
}

function getUrl(url)
{
  if(url.indexOf("?") == -1)
	  return url + "?" + getTime();
  else
	  return url + "&" + getTime();
}

/**
 * getTime() will return an string which can be appended to
 * a URL. Its main purpose is to force the web browser to
 * reload the URL by making it unique.
 */
function getTime()
{
  var date = new Date();
  var time = "time="+date.getSeconds()+date.getMilliseconds();
  return time;
}






