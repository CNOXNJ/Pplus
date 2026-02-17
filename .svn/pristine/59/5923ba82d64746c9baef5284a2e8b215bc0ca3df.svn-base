/**
	This is a javascript code for our Percent control.
**/
/** 
	Called when the text field of the Percent control is 
	exited.
**/
function blurPercentCurrencyControl(field, controller, percentPicSizeLength, percentPicSizePrecision, amountPicSizeLength, amountPicSizePrecision)
{
	var obj = getCheckedRadio(document.getElementsByName(controller));
	if(obj==null)
		return;
	if(obj.value=="P")		//percent field
	{
		blurPercentControl(field,percentPicSizeLength, percentPicSizePrecision);
	}else							//amount field
	{
		blurCurrencyControl(field, amountPicSizeLength, amountPicSizePrecision);
	}
}

function clearPercentCurrency(id)
{
	var x = document.getElementsByTagName("input");
	for(var i=0;i<x.length;i++){
		if(x[i].controller==id){
			x[i].value="";
		}
	}
}
