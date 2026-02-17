function initCustom()
{
	getById("maintain").disabled = true;
}

function onProducerListAgtListRowSelection(tableRow, isSelected)
{	
	if(isSelected)
		getById("maintain").disabled = false;
	else
		getById("maintain").disabled = true;

}