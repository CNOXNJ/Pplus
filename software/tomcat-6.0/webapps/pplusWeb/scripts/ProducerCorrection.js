function initCustom()
{
	if(getById("eventPE").value == "PendingEvents")
	{
		disableStandardButtons(true, false, true)
	}
	if(getById("eventPE").value == "ErrorEvents")
	{
		disableStandardButtons(true, true, true)
	}	
	disableField("CoverageAddTrxCoverageAddTrxTransactionInformationProducerGroupCode" , true)
	var trxCode = (getById("PolicyAddTrxTrxCode").innerText).toLowerCase()
	if(trxCode == "gs" || trxCode == "gr" || trxCode == "ngs")
	{
		disableField("PolicyAddTrxPolicyAddTrxTransactionInformationServicingAgentProfile" , true)
		disableField("PolicyAddTrxPolicyAddTrxTransactionInformationServicingAgencyCode" , true)
	}
	disableField("prodRecCommSplit1st_Total" , true);
	disableField("prodRecCommSplitRen_Total" , true);
	disableField("prodRecProdSplit1st_Total" , true);
	disableField("prodRecProdSplitRen_Total" , true);
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButtons()
{
	if(getById("fieldChangeInd").value == "true")
	{
		if(getById("eventPE").value == "PendingEvents")
			disableStandardButtons(false, false, false)
		if(getById("eventPE").value == "ErrorEvents")
			disableStandardButtons(false, true, false)
		//disableStandardButtons(false,false,false);
	}
}

function totalSplitCal()
{
	var i,j,k,m,n;
	var commSplit1st_Total = new Number();
	var commSplitRen_Total = new Number();
	var prodSplit1st_Total = new Number();
	var prodSplitRen_Total = new Number();
	
	for( i=1;i<=10;i++)
	{
		var newCommSplit1s = "";
  		var newCommSplitRen = "";
		var newProdSplit1st = "";
		var newProdSplitRen = "";
		
		var commSplit1s = getById("prodRecCommSplit1st"+i).value;
		var commSplitRen = getById("prodRecCommSplitRen"+i).value;
		var prodSplit1st = getById("prodRecProdSplit1st"+i).value;
		var prodSplitRen = getById("prodRecProdSplitRen"+i).value;
		
		for( j=0;j<=commSplit1s.length ;j++)
		{
			if (commSplit1s.charAt(j) == "%") {
				continue;
			}
			newCommSplit1s += commSplit1s.charAt(j);		
		}
		
		for( k=0;k<=commSplitRen.length ;k++)
		{
			if (commSplitRen.charAt(k) == "%") {
				continue;
			}
			newCommSplitRen += commSplitRen.charAt(k);		
		}
		
		for( m=0;m<=prodSplit1st.length ;m++)
		{
			if (prodSplit1st.charAt(m) == "%") {
				continue;
			}
			newProdSplit1st += prodSplit1st.charAt(m);		
		}
		
		for( n=0;n<=prodSplitRen.length ;n++)
		{
			if (prodSplitRen.charAt(n) == "%") {
				continue;
			}
			newProdSplitRen += prodSplitRen.charAt(n);	
		
		}
	
		commSplit1st_Total = Number(commSplit1st_Total) + Number(newCommSplit1s);
		commSplitRen_Total = Number(commSplitRen_Total) + Number(newCommSplitRen);
		prodSplit1st_Total = Number(prodSplit1st_Total) + Number(newProdSplit1st);
		prodSplitRen_Total = Number(prodSplitRen_Total) + Number(newProdSplitRen);
	
	}
	
	getById("prodRecCommSplit1st_Total").value = (commSplit1st_Total.toFixed(2)).toString()+"%";
	getById("prodRecCommSplitRen_Total").value = (commSplitRen_Total.toFixed(2)).toString()+"%";
	getById("prodRecProdSplit1st_Total").value = (prodSplit1st_Total.toFixed(2)).toString()+"%";
	getById("prodRecProdSplitRen_Total").value = (prodSplitRen_Total.toFixed(2)).toString()+"%";
}		

function checkField()
{	
	enableButtons();
	totalSplitCal();
}		
function onSubmit()
{
	disableField("prodRecCommSplit1st_Total" , false);
	disableField("prodRecCommSplitRen_Total" , false);
	disableField("prodRecProdSplit1st_Total" , false);
	disableField("prodRecProdSplitRen_Total" , false);
}