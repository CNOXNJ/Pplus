
var flag = "true";
var doubleCheckFlag = "false";

function initCustom()
{    
	getById("reverseEvent").disabled = true;
	getById("role").disabled = true;
	getById("prodRecCommSplit1st_Total").disabled = true;
	getById("prodRecCommSplitRen_Total").disabled = true;
	getById("prodRecProdSplit1st_Total").disabled = true;
	getById("prodRecProdSplitRen_Total").disabled = true;
	if(getById("displayOrigProducers_Pending").checked == true){
		doubleCheckFlag = "true";
		getById("displayOrigProducers_Pending").disabled = false;
	}else 
		getById("displayOrigProducers_Pending").disabled = true;
	if(getById("operation").value == "ADD")
	{	
		if(getById("prodRecAgentId1").value == "")
		{		
			disableButtons(true, true, true);
			disableFields();		
		}
		else
		{
			disableButtons(false, true, false);
			enableFields()
		}
	}
	
	else if(getById("operation").value == "DELETE/UPDATE")
	{
		getById("displayOrigProducers_Pending").disabled = false;
		if(getById("requestedFromHistory").value == "true")
		{
			disableFeildsForHistory();
	    }
		else
		{
			if(getById("writingAgentChangeTransactionReversalCode").innerHTML == "R")
				getById("reverseEvent").checked = true;
				
			if(getById("fieldChangeInd").value == "true")
			{
				disableButtons(false,false,false);
			}
			else 
			{
				disableButtons(true,false,true);
			}	
		}
	}	
}	
	

function onProducerGroupRecordsProducerGroupsProducerRecordRowSelection(tableRow, isSelected)
{	
	if(isSelected)
	{
		enableFields();
		disableButtons(false,true,false);
		getById("role").disabled = false;
	}	
	else
	{
		enableFields();
		getById("role").disabled = false;
	}
	
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	
}

function enableButtons()
{
	
	if(getById("operation").value == "DELETE/UPDATE")
	{
		if(getById("requestedFromHistory").value == "true")
		{
			if(getById("reverseEvent").checked)
				disableButtons(true,true,false);
			else	
				disableButtons(true, true, true);
		}else{
			if(getById("fieldChangeInd").value == "true")
			{
				disableButtons(false,false,false);
				if(flag == "true"){
					doubleCheckFlag = "true";
					getById("displayOrigProducers_Pending").disabled = false;
				}else{
					getById("displayOrigProducers_Pending").disabled = true;
					flag = "true";
				}
			}
		}
	}
	if(getById("operation").value == "ADD")
	{
		if(getById("fieldChangeInd").value == "true")
		{
			if(flag == "true"){
				doubleCheckFlag = "true";
				getById("displayOrigProducers_Pending").disabled = false;
			}else{
				getById("displayOrigProducers_Pending").disabled = true;
				flag = "true";
			}
			disableButtons(false,true,false);
		}else{
			getById("displayOrigProducers_Pending").disabled = true;
			flag = "true";
			disableButtons(false,true,true);
		}	
	}
}

function disableFields()
{ 
	for( var i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = true; 
		getById("prodRecAgentProfile"+i).disabled = true;
		getById("prodRecAgentName"+i).disabled = true;
		getById("prodRecCommSplit1st"+i).disabled = true;
		getById("prodRecCommSplitRen"+i).disabled = true;
		getById("prodRecProdSplit1st"+i).disabled = true;
		getById("prodRecProdSplitRen"+i).disabled = true;
		getById("replaceHierarchy"+i).disabled = true;
	}
}

function enableFields()
{
	for( i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = false; 
		getById("prodRecAgentProfile"+i).disabled = false;
		getById("prodRecAgentName"+i).disabled = false;
		getById("prodRecCommSplit1st"+i).disabled = false;
		getById("prodRecCommSplitRen"+i).disabled = false;
		getById("prodRecProdSplit1st"+i).disabled = false;
		getById("prodRecProdSplitRen"+i).disabled = false;
		getById("replaceHierarchy"+i).disabled = false;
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

function checkField(field)
{	
	enableButtons();
	totalSplitCal();
}		

function disableFeildsForHistory()
{
			getById("reverseEvent").disabled = false;
			getById("displayOrigProducers_Pending").disabled = true;
			getById("WritingAgentChangeTransactionEffectiveDate").disabled = true;
			getById("restrictAccount").disabled = true;
			getById("role").disabled = true;
			getById("prodRecCommSplit1st_Total").disabled = true;
			getById("prodRecCommSplitRen_Total").disabled = true;
			getById("prodRecProdSplit1st_Total").disabled = true;
			getById("prodRecProdSplitRen_Total").disabled = true;
			disableFields();
			if(getById("reverseEvent").checked)
				disableButtons(true,true,false);
			else	
				disableButtons(true, true, true);
}
function onSubmit()
{
	getById("WritingAgentChangeTransactionEffectiveDate").disabled = false;
	getById("prodRecCommSplit1st_Total").disabled = false;
	getById("prodRecCommSplitRen_Total").disabled = false;
	getById("prodRecProdSplit1st_Total").disabled = false;
	getById("prodRecProdSplitRen_Total").disabled = false;
	getById("role").disabled = false;
}


function enableButtons1(){
	if(doubleCheckFlag == "false"){
		flag = "false";
	}
	enableButtons();
}