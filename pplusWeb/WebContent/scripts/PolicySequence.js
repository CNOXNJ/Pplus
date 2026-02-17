function initCustom(){

	getById("viewProducerInformation").className="buttonBig";
	getById("viewAdvanceInformation").className="buttonBig";

	if(isRowSelected("PolicySequenceCustom")){
		getById("viewProducerInformation").disabled=false;
		getById("viewAdvanceInformation").disabled=false;
	}else{	
		getById("viewProducerInformation").disabled=true;
		getById("viewAdvanceInformation").disabled=true;
	}
}