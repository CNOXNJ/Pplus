
function gotoDetail()
{
	if (!isRowSelected('FullAddresses')) {
        alert("Must select an Address Entry in order to proceed to Detail.");
        return false;
    }
}

