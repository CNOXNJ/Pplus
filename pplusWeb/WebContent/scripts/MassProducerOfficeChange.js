function initCustom()
{
	var pageState = getById("operation").value
	if(pageState == null || pageState == "")
	{
		disableButton(true, true, true)
		//Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
		getById("typeOfChng").disabled = false;
		//End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
	}
	//Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
	if(getById("operation").value == "UPDATE")
	{
		disableButton(true, false, true)
		getById("typeOfChng").disabled = true;
	}
	//End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
	if(getById("operation").value == "ADD")
	{
		disableButton(true, true, true)
	}
}

function typeOfChngOnChange()
{
       var alpha = document.all.typeOfChng 
       if (alpha == null)
           return;
           
       for (var i=0; i<alpha.length; i++) {
         if (alpha[i].checked) {
         	alpha = alpha[i]
         	var obj = alpha
         }
	   }

	   if (obj == null)
		   return;
 
	   
       var fieldValue = obj.value 
       
	   
	   /*Calculates the current position of the radio button that is selected*/
	   
       var curtop = 0;
       if(obj.offsetParent)
        while(1)
        {
          	curtop += obj.offsetTop;
          	if(!obj.offsetParent)
            	break;
          	obj = obj.offsetParent;
        }
       else if(obj.y)
       		curtop += obj.y;
       
       if (fieldValue == "1")
       {
       		document.all.servicingProducersGroup.style.display = "none"
       		document.all.servicingOfficesGroup.style.display = "none"
       		//document.all.producerAgreementsGroup.style.position="relative"
       		document.all.producerAgreementsGroup.style.display = "block"

       }

      if (fieldValue == "2")
       {
			document.all.servicingOfficesGroup.style.display = "none"
       		document.all.producerAgreementsGroup.style.display = "none"
       		/*document.all.servicingProducersGroup.style.position = "absolute"
       		document.all.servicingProducersGroup.style.top = curtop + 29;
			document.all.servicingProducersGroup.style.left = 210;*/
       		document.all.servicingProducersGroup.style.display = "block"
       		disableField("agentMassChangeAgentMassChangeTransactionInformationAgentRoleCode",true)
       		disableField("agentMassChangeAgentMassChangeTransactionInformationAgentProfile",true)
       }

       if (fieldValue == "3")
       {
			document.all.producerAgreementsGroup.style.display = "none"
       		document.all.servicingProducersGroup.style.display = "none"
       		
       		/*document.all.servicingOfficesGroup.style.position = "absolute"
       		document.all.servicingOfficesGroup.style.top = curtop + 5;
			document.all.servicingOfficesGroup.style.left = 210;*/
       		document.all.servicingOfficesGroup.style.display = "block"
       		disableField("agentMassChangeAgentMassChangeTransactionInformationAgentRoleCode",true)
       		disableField("agentMassChangeAgentMassChangeTransactionInformationAgentProfile",true)
       }
       
}			

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
	//Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
		if(getById("operation").value == "ADD")
		disableButton(false, true, false)
		else if(getById("operation").value == "UPDATE")
		disableButton(false, false, false)
	//End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
	}
}

function disableButton(sub, del, cancl)
{
	getById("submitbutton").disabled = sub
	getById("deletebutton").disabled = del
	getById("cancelbutton").disabled = cancl
}
//Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
function onSubmit()
{
	getById("typeOfChng").disabled = false;
}

function onDelete()
{
	getById("typeOfChng").disabled = false;
}
//End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
function onClickVerify()
{
	getById("typeOfChng").disabled = false;
}
