function init()
{
	enableCancel(false);
	enableDelete(false);
	enableSubmit(false);

	// No need to track field changes on the reports page, since there are no
	// enterable fields.
	if (getById("cmdMarkAsReceived"))
		setFieldChange(false);

	if (getById("cmdDownload"))
	{
		// Turn of display of the "Wait..." frame; it shows inappropriately when
		// downloading import reports.
		getById("mainform").onsubmit = null;

		// Initially disable the Download button.
		onOutputSummaryRowSelection(null, false);
	}
}

function onUploadComplete(uploadControl)
{
	if (uploadControl.name != "")
		enableSubmit(true);
}

function enableCancel(isEnabled)
{
	var button = getById("cancelbutton");
	if (button)
		button.disabled = !isEnabled;
}

function enableDelete(isEnabled)
{
	var button = getById("deletebutton");
	if (button)
		button.disabled = !isEnabled;
}

function enableSubmit(isEnabled)
{
	var button = getById("submitbutton");
	if (button)
		button.disabled = !isEnabled;
}

function onOutputSummaryRowSelection(tableRow, isSelected)
{
	getById("cmdDownload").disabled = !isSelected;
}

function onMarkAsReceivedClick()
{
	var isConfirmed = confirm("Are you sure you want to mark this Batch Event as Received,\nand return to the import file selection page?\n\nYou will no longer be able to see output reports for this Batch Event.");
	if (isConfirmed)
	{
		setFieldChange(false);
		wait();
	}

	return isConfirmed;
}

function onCmdDownloadClick()
{
	if (trim(getById("OutputSummary_SelectedRows").value) == "")
	{
		alert("Please select a row.")
		return false;
	}

	return true;
}
