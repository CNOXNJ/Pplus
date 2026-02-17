/**
   Method is used to switch search forms
**/
function goButtonOnClick()
{
	document.mainform.target = "_top";
}

/**
   Method is used to switch search forms
**/
function switchSearch(searchType)
{
    var activeSearch = document.getElementById(searchType);
    document.getElementById("searchType").value = searchType;
    
    // hide current form and display desired form
    if (activeSearch.style.visibility != "visible")
    {
    	if(searchType != "alphaSearchDiv" && document.getElementById("alphaSearchDiv").style.visibility == "visible")
    	{ 
    		document.getElementById("alphaSearchDiv").style.visibility = "hidden";
    		document.getElementById("alphaSearchBtn").className = "NavItem1";
    		hideAlphaSearchElements();
    	}
    	if(searchType != "producerSearchDiv" && document.getElementById("producerSearchDiv").style.visibility == "visible")
    	{ 
    		document.getElementById("producerSearchDiv").style.visibility = "hidden";
    		document.getElementById("producerSearchBtn").className = "NavItem1";
    	}
		if(searchType != "taxIDSearchDiv" && document.getElementById("taxIDSearchDiv").style.visibility == "visible")
		{ 
    		document.getElementById("taxIDSearchDiv").style.visibility = "hidden";
    		document.getElementById("taxSearchBtn").className = "NavItem1";
    	} 
    	if(searchType != "accountSearchDiv" && document.getElementById("accountSearchDiv").style.visibility == "visible")
    	{ 
    		document.getElementById("accountSearchDiv").style.visibility = "hidden";
    		document.getElementById("accountSearchBtn").className = "NavItem1";
    		
    	}
    	if(searchType != "officeSearchDiv" && document.getElementById("officeSearchDiv").style.visibility == "visible")
    	{ 
    		document.getElementById("officeSearchDiv").style.visibility = "hidden";
    		document.getElementById("officeSearchBtn").className = "NavItem1";    		
    	}
    		
    	activeSearch.style.visibility = "visible";
    	
    	if(searchType == "alphaSearchDiv")
    	{
    		document.getElementById("alphaSearchBtn").className = "selectedNavSearchItem1";
    		nameSearchTypeChange(getCheckedRadio(document.getElementsByName("classicSearchRequestType")).value);
			getById("searchAction").disabled=false;
    		
		}
    	if(searchType == "producerSearchDiv")
    	{
    		document.getElementById("producerSearchBtn").className = "selectedNavSearchItem1";
    		disableProducerState();
			getById("searchAction").disabled=false;
    		
    	}
    	if(searchType == "taxIDSearchDiv")
    	{
    		document.getElementById("taxSearchBtn").className = "selectedNavSearchItem1";
    		disableTaxState();
    		taxSearchTypeChange();
    		
    		
    	}
    	if(searchType == "accountSearchDiv"){
    		document.getElementById("accountSearchBtn").className = "selectedNavSearchItem1";
			getById("searchAction").disabled=false;
    		
    	}	
    	if(searchType == "officeSearchDiv"){
    		document.getElementById("officeSearchBtn").className = "selectedNavSearchItem1";
			officeTypeOfSearchChanged();
    		}
	}
}

/**
   Called when the page is initially loaded
**/
function init()
{
	document.getElementById("alphaSearchDiv").style.visibility = "hidden";	   
    document.getElementById("producerSearchDiv").style.visibility = "hidden";
    document.getElementById("taxIDSearchDiv").style.visibility = "hidden";
    document.getElementById("accountSearchDiv").style.visibility = "hidden";
    document.getElementById("officeSearchDiv").style.visibility = "hidden";
	switchSearch(document.getElementById("searchType").value);
	producerSearchTypeChange();
    
}


function disableProducerState()
{
	//Disable all the state code dropdown on page load
	if (getById("classicSearchRequestProducerState") != null) {
               getById("classicSearchRequestProducerState").disabled = true;
               // Save the original class name.
               if (getById("classicSearchRequestProducerState").enabledClassName == undefined)
               	   getById("classicSearchRequestProducerState").enabledClassName = getById("classicSearchRequestProducerState").className;
               getById("classicSearchRequestProducerState").className = 'textInputDisabled';
     }
     
}

function disableTaxState()
{
     
     if (getById("classicSearchRequestTaxState") != null) {
               getById("classicSearchRequestTaxState").disabled = true;
               // Save the original class name.
               if (getById("classicSearchRequestTaxState").enabledClassName == undefined)
               	   getById("classicSearchRequestTaxState").enabledClassName = getById("classicSearchRequestTaxState").className;
               getById("classicSearchRequestTaxState").className = 'textInputDisabled';
     }

}

function taxSearchTypeChange()
{	
	if (getById("classicSearchRequestTaxTypeOfSearch") == null)
            return;
        var fieldValue = getById("classicSearchRequestTaxTypeOfSearch").value
        if (fieldValue == "MAKESELECTION")
        {
			var obj = getById("searchAction");
            if (obj != null) {
                obj.disabled = true;
                
            }
        }
		else {
           var obj = getById("searchAction");
            if (obj != null) {
                obj.disabled = false;
                
            }
        } 
	if (getById("classicSearchRequestTaxTypeOfSearch") == null)
            return;
        var fieldValue = getById("classicSearchRequestTaxTypeOfSearch").value
        
        if (fieldValue == "LICENSES" || fieldValue == "APPOINTMENTS" )
        { 
            if (getById("classicSearchRequestTaxState") != null) {
                getById("classicSearchRequestTaxState").disabled = false;
                if (getById("classicSearchRequestTaxState").enabledClassName != undefined)
                    getById("classicSearchRequestTaxState").className = getById("classicSearchRequestTaxState").enabledClassName;
            }
        }
		else {
            if (getById("classicSearchRequestTaxState") != null) {
               getById("classicSearchRequestTaxState").disabled = true;
               // Save the original class name.
               if (getById("classicSearchRequestTaxState").enabledClassName == undefined)
               	   getById("classicSearchRequestTaxState").enabledClassName = getById("classicSearchRequestTaxState").className;
               getById("classicSearchRequestTaxState").className = 'textInputDisabled';
            }
        } 
      
}

function producerSearchTypeChange()
{	
	if (getById("producerTypeOfSearch") == null)
            return;
        var fieldValue = getById("producerTypeOfSearch").value
        if (fieldValue == "LICENSES" || fieldValue == "APPOINTMENTS" )
        { 
            if (getById("classicSearchRequestProducerState") != null) {
                getById("classicSearchRequestProducerState").disabled = false;
                if (getById("classicSearchRequestProducerState").enabledClassName != undefined)
                    getById("classicSearchRequestProducerState").className = getById("classicSearchRequestProducerState").enabledClassName;
            }
        }
		else {
            if (getById("classicSearchRequestProducerState") != null) {
               getById("classicSearchRequestProducerState").disabled = true;
               // Save the original class name.
               if (getById("classicSearchRequestProducerState").enabledClassName == undefined)
               	   getById("classicSearchRequestProducerState").enabledClassName = getById("classicSearchRequestProducerState").className;
               getById("classicSearchRequestProducerState").className = 'textInputDisabled';
            }
        } 
      
}


function nameSearchTypeChange(radioObject)
{	
	if (radioObject == null)
            return;
    if (document.getElementById("classicSearchRequestName") != null) {
    	if(radioObject == "X")					//All
        	{
        		document.getElementById("classicSearchRequestName").style.visibility = "visible";
        		document.getElementById("classicSearchRequestNameLabel").style.visibility = "visible";
        	}
        else
        	{
        		document.getElementById("classicSearchRequestName").style.visibility = "hidden";
        		document.getElementById("classicSearchRequestNameLabel").style.visibility = "hidden";
        	}
     //   if (document.getElementById("classicSearchRequestFirstname").enabledClassName != undefined)
     //       document.getElementById("classicSearchRequestFirstname").className = document.getElementById("classicSearchRequestFirstname").enabledClassName;
    }
      
    if (document.getElementById("classicSearchRequestFirstname") != null) {
    	if(radioObject == "I")			// Individual
        	{
        		document.getElementById("classicSearchRequestFirstname").style.visibility = "visible";
        		document.getElementById("classicSearchRequestFirstnameLabel").style.visibility = "visible";
        	}
        else
        	{
        		document.getElementById("classicSearchRequestFirstname").style.visibility = "hidden";
        		document.getElementById("classicSearchRequestFirstnameLabel").style.visibility = "hidden";
        	}
     //   if (document.getElementById("classicSearchRequestFirstname").enabledClassName != undefined)
     //       document.getElementById("classicSearchRequestFirstname").className = document.getElementById("classicSearchRequestFirstname").enabledClassName;
    }
        
    if (document.getElementById("classicSearchRequestLastname") != null) {
    	if(radioObject == "I")		//Individual
        	{
        		document.getElementById("classicSearchRequestLastname").style.visibility = "visible";
        		document.getElementById("classicSearchRequestLastnameLabel").style.visibility = "visible";
           	}
        else
        	{
				document.getElementById("classicSearchRequestLastname").style.visibility = "hidden";
				document.getElementById("classicSearchRequestLastnameLabel").style.visibility = "hidden";
        	}
      //  if (document.getElementById("classicSearchRequestLastname").enabledClassName != undefined)
       //     document.getElementById("classicSearchRequestLastname").className = document.getElementById("classicSearchRequestLastname").enabledClassName;
    }
    
    if (document.getElementById("classicSearchRequestCorporation") != null) {
    	if(radioObject == "C")		//Corporate
        	{
        		document.getElementById("classicSearchRequestCorporation").style.visibility = "visible";
        		document.getElementById("classicSearchRequestCorporationLabel").style.visibility = "visible";
        	}
        else
        	{
        		document.getElementById("classicSearchRequestCorporation").style.visibility = "hidden";
        		document.getElementById("classicSearchRequestCorporationLabel").style.visibility = "hidden";
        	}
        //if (document.getElementById("classicSearchRequestCorporation").enabledClassName != undefined)
        //    document.getElementById("classicSearchRequestCorporation").className = document.getElementById("classicSearchRequestCorporation").enabledClassName;
       
    }
    
    if (document.getElementById("classicSearchRequestProducerTypeOfSearch") != null) {
    	if(radioObject == "I" || radioObject == "C")
        	{
        		document.getElementById("classicSearchRequestProducerTypeOfSearch").style.visibility = "visible";
        		document.getElementById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "visible";
        	}
        else
        	{
        		document.getElementById("classicSearchRequestProducerTypeOfSearch").style.visibility = "hidden";
        		document.getElementById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "hidden";
        	}
       // if (document.getElementById("classicSearchRequestProducerTypeOfSearch").enabledClassName != undefined)
        //    document.getElementById("classicSearchRequestProducerTypeOfSearch").className = document.getElementById("classicSearchRequestProducerTypeOfSearch").enabledClassName;
    }
    
    if (document.getElementById("classicSearchRequestOffice") != null) {
    	if(radioObject == "A")			//Office
        	{
        		document.getElementById("classicSearchRequestOffice").style.visibility = "visible";
        		document.getElementById("classicSearchRequestOfficeLabel").style.visibility = "visible";
        	}
        else
        	{
        		document.getElementById("classicSearchRequestOffice").style.visibility = "hidden";
        		document.getElementById("classicSearchRequestOfficeLabel").style.visibility = "hidden";
        	}	
        //if (document.getElementById("classicSearchRequestOffice").enabledClassName != undefined)
        //    document.getElementById("classicSearchRequestOffice").className = document.getElementById("classicSearchRequestOffice").enabledClassName;
    }
}

function hideAlphaSearchElements()
{
		document.getElementById("classicSearchRequestName").style.visibility = "hidden";
    	document.getElementById("classicSearchRequestNameLabel").style.visibility = "hidden";
		
		document.getElementById("classicSearchRequestCorporation").style.visibility = "hidden";
		document.getElementById("classicSearchRequestCorporationLabel").style.visibility = "hidden";
		
		document.getElementById("classicSearchRequestFirstname").style.visibility = "hidden";
		document.getElementById("classicSearchRequestFirstnameLabel").style.visibility = "hidden";
		
		document.getElementById("classicSearchRequestLastname").style.visibility = "hidden";
		document.getElementById("classicSearchRequestLastnameLabel").style.visibility = "hidden";
		
		document.getElementById("classicSearchRequestOffice").style.visibility = "hidden";
		document.getElementById("classicSearchRequestOfficeLabel").style.visibility = "hidden";
		
		document.getElementById("classicSearchRequestProducerTypeOfSearch").style.visibility = "hidden";
		document.getElementById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "hidden";
}

function  officeTypeOfSearchChanged(){

	if (getById("classicSearchRequestOfficeTypeOfSearch") == null)
           return;
       var fieldValue = getById("classicSearchRequestOfficeTypeOfSearch").value
       if (fieldValue == "MAKESELECTION")
       {
		var obj = getById("searchAction");
           if (obj != null) {
               obj.disabled = true;
               
           }
       }
	else {
          var obj = getById("searchAction");
           if (obj != null) {
               obj.disabled = false;
               
           }
       } 
}