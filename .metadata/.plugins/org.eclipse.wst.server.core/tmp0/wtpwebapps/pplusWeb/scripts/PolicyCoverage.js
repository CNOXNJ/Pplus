function initCustom(){

	//CNODSS2PPS-78 START
	//CNODSS2PPS-126 
	var savingCompanyCodeForCoverageScreen = getById("savingCompanyCodeForCoverageScreen").value;
	
	if(isRowSelected("PolicyCoverageInqCoverageIoArea")){
		if(savingCompanyCodeForCoverageScreen == "CAF"){
			disableField("policyCoverageInqCoverageIoAreaRnCommFactor", false);
			disableField("policyCoverageInqCoverageIoAreaFyCommFactor", false);
			disableField("policyCoverageInqCoverageIoAreaUnderWritingStatusCode", false);
		    var rnComm = getById("policyCoverageInqCoverageIoAreaRnCommFactor").value;
		    var fyComm = getById("policyCoverageInqCoverageIoAreaFyCommFactor").value;
		    if(rnComm == ""){
				getById("policyCoverageInqCoverageIoAreaRnCommFactor").value = "0.0000";   	
		    }if(fyComm == ""){
		    	getById("policyCoverageInqCoverageIoAreaFyCommFactor").value = "0.0000";
		    }
		}else{
			disableField("policyCoverageInqCoverageIoAreaRnCommFactor", true);
			disableField("policyCoverageInqCoverageIoAreaFyCommFactor", true);
			disableField("policyCoverageInqCoverageIoAreaUnderWritingStatusCode", true);
			
		    
		}
	}else{
		disableField("policyCoverageInqCoverageIoAreaRnCommFactor", true);
		disableField("policyCoverageInqCoverageIoAreaFyCommFactor", true);
		disableField("policyCoverageInqCoverageIoAreaUnderWritingStatusCode", true);
		disableField("policyCoverageInqCoverageIoAreaPremiumClassCode", true);
		getById("policyCoverageInqCoverageIoAreaRnCommFactor").style.display = "none";
		getById("policyCoverageInqCoverageIoAreaFyCommFactor").style.display = "none";
		getById("policyCoverageInqCoverageIoAreaUnderWritingStatusCode").style.display = "none";
		
		
		
		
	}
	//CNODSS2PPS-78
	//CNODSS2PPS-126 END
	
	getById("viewProducerInformation").className="buttonBig";
	getById("viewAdvanceInformation").className="buttonBig";

	if(isRowSelected("PolicyCoverageInqCoverageIoArea")){
		getById("viewProducerInformation").disabled=false;
		getById("viewAdvanceInformation").disabled=false;
	}else{	
		getById("viewProducerInformation").disabled=true;
		getById("viewAdvanceInformation").disabled=true;
	}
}

function onSubmit(){
}

//CNODSS2PPS-78 START
function zeroAdd(){
	var savingCompanyCodeForCoverageScreen = getById("savingCompanyCodeForCoverageScreen").value;
    var rnComm = getById("policyCoverageInqCoverageIoAreaRnCommFactor").value;
    var fyComm = getById("policyCoverageInqCoverageIoAreaFyCommFactor").value;
    
	if(isRowSelected("PolicyCoverageInqCoverageIoArea")){
		if(savingCompanyCodeForCoverageScreen == "CAF"){
		    if(rnComm == ""){
		    	alert("Rn Comm Factor cannot be blank");
				getById("policyCoverageInqCoverageIoAreaRnCommFactor").value = "0.0000";   	
		    }if(fyComm == ""){
		    	alert("Fy Comm Factor cannot be blank");
		    	getById("policyCoverageInqCoverageIoAreaFyCommFactor").value = "0.0000";
		    }
		}
	}
}
//CNODSS2PPS-78 END
