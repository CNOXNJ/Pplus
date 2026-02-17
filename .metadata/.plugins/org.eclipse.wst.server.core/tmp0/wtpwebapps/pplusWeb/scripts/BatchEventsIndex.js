function init()
{
	if (getById("BatchEventsIndexPresentation_0") == null || trim(getById("BatchEventsIndexPresentation_SelectedRows").value) == "")
	{
		getById("cmdViewDetails").disabled = true;
		getById("cmdCancelEvent").disabled = true;
		getById("cmdMarkAsReceived").disabled = true;
	}
}

function onBatchEventsIndexPresentationRowSelection(tableRow, isSelected)
{
	getById("cmdViewDetails").disabled = !isSelected;
	getById("cmdCancelEvent").disabled = !isSelected;
	getById("cmdMarkAsReceived").disabled = !isSelected;
}

function onCmdViewDetailsClick()
{
	if (trim(getById("BatchEventsIndexPresentation_SelectedRows").value) == "")
	{
		alert("Please select a row.")
		return false;
	}

	return true;
}

function onCmdCancelEventClick()
{
	if (trim(getById("BatchEventsIndexPresentation_SelectedRows").value) == "")
	{
		alert("Please select a row.")
		return false;
	}

	return confirm("Are you sure you want to cancel the remaining portion of this Batch Event?\nTransactions already processed will not be affected by this action.");
}

function onCmdMarkAsReceivedClick()
{
	if (trim(getById("BatchEventsIndexPresentation_SelectedRows").value) == "")
	{
		alert("Please select a row.")
		return false;
	}

	return confirm("Are you sure you want to mark this Batch Event as Received?\nYou will no longer be able to see output reports for this Batch Event.");
}
