/*
  A Javascript-based frame object used to simulate
  resizable frames.  This is not a generic object
  but used to handle the quick-view content view
  contcept.
**/
function JSFrame()
{
	// Variables used to track status 
	this.quickCurWidth = 0;
	this.contentCurWidth = 0;
	this.curPos = 0; 
	this.newPos = 0; 
	this.mouseStatus = 'up'; 
	this.refreshCount = 0;
	this.quickViewOpen = false;
	
	// Constants used to control behavior
	this.MINIMUM_WIDTH = 25;
	this.DEFAULT_WIDTH = 350;
	this.REFRESH_RATE = 1;
	
	// JSFrame methods
	this.ensureFit = JSFrame_ensureFit;
	this.startResize = JSFrame_startResize;
	this.resize = JSFrame_resize;
	this.finishMove = JSFrame_finishResize;
	this.dump = JSFrame_dump;
	this.openQuickView = JSFrame_openQuickView;
	this.closeQuickView = JSFrame_closeQuickView;
}

/**
   Open the quick view.
   Set quick tab content to visible.
**/
function JSFrame_openQuickView()
{
	document.getElementById("quickdiv").style.visibility = "visible";

	if (this.quickCurWidth > this.MINIMUM_WIDTH)
		document.getElementById("quickdiv").style.width = this.quickCurWidth;
	else
		document.getElementById("quickdiv").style.width = this.DEFAULT_WIDTH;
	
	this.ensureFit();
	this.quickViewOpen = true;
}

/**
   Close the quick view.
   Set the quick view content to hidden.
**/
function JSFrame_closeQuickView()
{
	document.getElementById("quickdiv").style.width = 0;
	document.getElementById("quickdiv").style.visibility = "hidden";

	this.ensureFit();
	this.quickViewOpen = false;
}

/**
   Ensure that the quick view and content view fit in the main
   window - necessary so we don't get scrollbars clipped.
**/
function JSFrame_ensureFit()
{
	// Ensure quick div and content views fit within window
	var winW = document.body.clientWidth;

	// Get current widths and ensure they fit.
	var qWidth = document.getElementById("quicktabsdivtd").offsetWidth;
	var cWidth = document.getElementById("contentdivtd").offsetWidth;

	cWidth = winW - qWidth;
	
	// Reset widths
	document.getElementById("contentdiv").style.width=cWidth+'px';
}

//this function gets the original div width 
function JSFrame_startResize(curevent)
{ 
	//this.dump("startResize");
  
    // do not allow dragging if quick view is closed
  	if (!this.quickViewOpen)
  		return;
  
	// Sets mouse flag as down 
	this.mouseStatus = 'down';
	
	// Gets position of click 
	this.curPos = curevent.clientX;
	
	// Get widths for quick view and content view
	var tempWidth        = document.getElementById("quickdivtd").clientWidth; 
	var contentTempWidth = document.getElementById("contentdivtd").clientWidth;
	
	// Record current quick view and content view current width
	this.quickCurWidth   = parseInt(tempWidth);
	this.contentCurWidth = parseInt(contentTempWidth);
} 

//this changes the width of the div while the mouse button is depressed
function JSFrame_resize(curevent)
{
	this.refreshCount++;
	
	//this.dump("resize");

	// Only resize if the mouse is down
	if ((this.mouseStatus == 'down') &&
		((this.refreshCount % this.REFRESH_RATE) == 0))
	{
		this.refreshCount = 0;
		
		// get new mouse position 
		this.newPos = curevent.clientX;

		// calculate movement in pixels 
		var pxMove = parseInt(this.newPos - this.curPos);
		
		// determine new width 
		var newWidth=parseInt(this.quickCurWidth + pxMove);
		var winW = document.body.offsetWidth;
		
		// don't let quick tab view take more than half of the screen
		if (newWidth > winW / 2) return;
		
		var newContentWidth=parseInt(this.contentCurWidth - pxMove);
		
		// conditional to set minimum width to 2 
		newWidth=(newWidth<2?2:newWidth);
		newContentWidth=(newContentWidth<2?2:newContentWidth);
		
		// Ensure fits within window
		if ((newWidth + newContentWidth) > winW)
			newContentWidth = winW - newWidth;

		// set the new width of the div
		document.getElementById("quickdiv").style.width=newWidth+'px';
		document.getElementById("contentdiv").style.width=newContentWidth+'px';
		if (document.getElementById("controlstd") != null)
			document.getElementById("controlstd").style.width=newContentWidth+'px';
		
		// Move so reset for next time.
		this.curPos = this.newPos;
		this.quickCurWidth = newWidth;
		this.contentCurWidth = newContentWidth;
	} 
} 

/**
   Finish the resize operation.  Triggered by a mouse-up event.
**/
function JSFrame_finishResize(event)
{
	// If we are completing a resize then ensure everything fits.
	if (this.mouseStatus == "down")
	{
		this.ensureFit();
		this.mouseStatus = "up";

		// Update quick tab state.
		if (top.quickFrameState != null)
		{
			var stateForm = top.quickFrameState.document.forms[0];
			stateForm.width.value = this.quickCurWidth;
			stateForm.submit();
		}
	}
}

/**
   Used for testing - dumps position data to the quick div or content div.
**/
var dumpCount = 0;
function JSFrame_dump(f)
{
	dumpCount++;
	var dumpStr = 
		f + "() called: " + dumpCount +
		"<br>quickCurWidth - " + this.quickCurWidth + 
		"<br>contentCurWidth - " + this.contentCurWidth + 
		" curPos - " + this.curPos +
		"<br>newPos - " + this.newPos + 
		"<br>mouseStatus - " + this.mouseStatus;
	
	document.getElementById("contentdiv").innerHTML = dumpStr;
}
