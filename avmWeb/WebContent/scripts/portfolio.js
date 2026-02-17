
function ContractProfileOnClick()
{
	if (!isRowSelected('PortfolioPolicyCandidate')) {
        alert("Must select a Contract in order to proceed to Contract Profile.");
        return false;
    } else if (getNumofRowsSelected('PortfolioPolicyCandidate') > 1) {
        alert("Must select a single Contract in order to proceed to Contract Profile.");
        return false;
    }
}

function ClientProfileOnClick()
{
	if (!isRowSelected('PortfolioPolicyCandidate')) {
        alert("Must select a Client in order to proceed to Client Profile.");
        return false;
    } else if (getNumofRowsSelected('PortfolioPolicyCandidate') > 1) {
        alert("Must select a single Client in order to proceed to Client Profile.");
        return false;
    }
}

function PartyProfileOnClick()
{
	if (!isRowSelected('PortfolioPolicyCandidate')) {
        alert("Must select a Directory Id in order to proceed to Party Profile.");
        return false;
    } else if (getNumofRowsSelected('PortfolioPolicyCandidate') > 1) {
        alert("Must select a single Directory Id in order to proceed to Party Profile.");
        return false;
    }
}

function AnnuitizeOnClick()
{
	if (!isRowSelected('PortfolioPolicyCandidate')) {
        alert("Must select a Contract in order to proceed to Annuitization Selection.");
        return false;
    }
}