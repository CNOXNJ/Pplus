function viewPolicyBtnOnClick()
{
	if (!isRowSelected('AccountItem')) {
        alert("Must select a Policy in order to proceed to Policy General screen.");
        return false;
    }
}