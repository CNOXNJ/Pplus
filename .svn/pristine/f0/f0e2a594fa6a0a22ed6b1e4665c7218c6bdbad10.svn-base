var defaultMenuWidth="150px";

var ie5 = document.all && !window.opera;
var ns6 = document.getElementById;
var opac = 0;

document.write('<div id="popup" class="popup" onMouseover="clearhidemenu();"></div>');

function iecompattest()
{
	return (document.compatMode && document.compatMode.indexOf("CSS")!=-1)? document.documentElement : document.body;
}

function showmenu(e, which, optWidth)
{
	opac = 0;
	clearhidemenu();
	
	menuobj = document.getElementById("popup");
	menuobj.innerHTML = document.getElementById(which).innerHTML;
	menuobj.style.width = (typeof optWidth != "undefined") ? optWidth : defaultMenuWidth;
	menuobj.contentwidth = menuobj.offsetWidth;
	menuobj.contentheight = menuobj.offsetHeight;
	eventX = ie5 ? event.clientX : e.clientX;
	eventY = ie5 ? event.clientY : e.clientY;

	// find out how close the mouse is to the corner of the window
	var rightedge = ie5 ? iecompattest().clientWidth-eventX : window.innerWidth - eventX;
	var bottomedge = ie5 ? iecompattest().clientHeight-eventY : window.innerHeight - eventY;
	
	// if the horizontal distance isn't enough to accomodate the width of the context menu
	if (rightedge < menuobj.contentwidth) {
		// move the horizontal position of the menu to the left by it's width
		var newLeft = ie5 ? iecompattest().scrollLeft+eventX-menuobj.contentwidth : window.pageXOffset+eventX-menuobj.contentwidth;
		
		// make sure we haven't overadjusted
		if (newLeft < 0)
			newLeft = 0;
		menuobj.style.left = newLeft + "px";	
	} else
		// position the horizontal position of the menu where the mouse was clicked
		menuobj.style.left = ie5 ? iecompattest().scrollLeft + eventX + "px" : window.pageXOffset + eventX+"px";
	
	// same concept with the vertical position
	if (bottomedge < menuobj.contentheight) {
		var newTop = ie5 ? iecompattest().scrollTop + eventY-menuobj.contentheight : window.pageYOffset + eventY - menuobj.contentheight;
		
		// make sure we haven't overadjusted
		if (newTop < 0)
			newTop = 0;
		menuobj.style.top = newTop + "px";
	} else
		menuobj.style.top = ie5 ? iecompattest().scrollTop + event.clientY+"px" : window.pageYOffset+eventY+"px";
	
	
	menuobj.style.visibility = "visible";
	
	//fadeIn();
	
	// ie specific bubble canceling
	if (ie5)
		e.cancelBubble = true;
	else
		// standards compliant bubble canceling
		if (e.stopPropagation) 
			e.stopPropagation();
	
	return false;
}

function contains_ns6(a, b) 
{
	// determines if 1 element in contained in another- by Brainjar.com
	while (b.parentNode) {
		if ((b = b.parentNode) == a)
			return true;
	}
	return false;
}

function hidemenu()
{
	if (window.menuobj)
		menuobj.style.visibility="hidden";
}

function dynamichide(e)
{
	if (ie5 && !menuobj.contains(e.toElement))
		hidemenu();
	else if (ns6&&e.currentTarget != e.relatedTarget&& !contains_ns6(e.currentTarget, e.relatedTarget))
		hidemenu();
}

function delayhidemenu()
{
	delayhide = setTimeout("hidemenu()",700);
}

function clearhidemenu()
{
	if (window.delayhide)
		clearTimeout(delayhide);
}

function fadeIn() {
	var popup = document.getElementById('popup');
	
	if (opac != 100) {
		opac += 4;
		if(ie5) popup.filters.alpha.opacity = opac;
		if(ns6) popup.style.MozOpacity = opac/100;
		setTimeout('fadeIn()', 1);
	}
}

document.onclick = hidemenu;