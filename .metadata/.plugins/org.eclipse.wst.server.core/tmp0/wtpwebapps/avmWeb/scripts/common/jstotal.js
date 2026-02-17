/**
   Get the number by stripping off the money or percent
   formatting.
**/
function getAmount(formattedAmount)
{
  if (formattedAmount.length > 0) {
    var str = formattedAmount;

    // Rip off the $ sign if found.
    var re = /\$/;
    var newstr = str.replace(re, "");

    // Rip out any commas or pct if found.
    re = /[,%]/g;
    newstr = newstr.replace(re, "");

    return newstr;
  }
  else
    return formattedAmount;
}

/**
   Calculate the total.
   @param prefix The field prefix used in each row and the total field.
   @param totalformat 0 for currency, 1 for percent, 2 for any other.
   @param totaltype 0 for sum, 1 for count, 2 for difference.
   @param maxnum Max number of positions to the left of the decimal.
   @param places Max number of positions to the right of the decimal.
   @param firstRowIndex Optional index of the first row used for total calculations.
   @param initialTotal Optional amount calculation start value, to be used rather than zero.
 **/
function setTotal(prefix, totalformat, totaltype, maxnum, places, firstRowIndex, initialTotal)
{	
	// Count of rows with value.
	var total = 0;
	// Sum of values in rows with value.
	var amount = (initialTotal == null) ? 0 : initialTotal;
	
	// get reference to the total span
	var totalField = getById(prefix + "Total");
	if (totalField == null)
		return;
		
	// Is there a total row?
	var totalRow = -1;
	// What is the desired total we are totaling to.
	var desiredTotal = 100; // Assume 100 for 100% percent if not found.
	var totalRowField = getById(prefix + "TotalRow");
	if (totalRowField != null)
		totalRow = totalRowField.value;

	if (firstRowIndex == null)
		firstRowIndex = 0;

	// loop through the rows until a control with the given row id
	// is not found
	var foundRow = true;
	for(var i = 0; foundRow; i++) {

	    foundRow = false;
		var control = getById(buildIdSuffix(prefix, i + firstRowIndex));
		if (control != null) {

			if (control.value != undefined) {
				var totemp = getAmount(control.value);

				if (totalRow == i) {
					desiredTotal = totemp;
				}
				else if (isNaN(totemp)) {
					return;
				}
				else if (totemp != "") {		
					total+=1;
					amount+=parseFloat(totemp);
				}
		    } else {
				var totemp = getAmount(control.innerHTML);

				if (totalRow == i) {
					desiredTotal = totemp;
				}
				else if (isNaN(totemp)) {
					return;
				}
				else if (totemp != "") {		
					total+=1;
					amount+=parseFloat(totemp);
				}
		    }
		    foundRow = true;
		}
	}		
	
	// Setup the total based on total type.
	var roundedTotal = Math.round(amount*100)/100;
	if (totaltype == 1)
	{
		roundedTotal = total;
	}
	else if (totaltype == 2)
	{
		roundedTotal = Math.round((desiredTotal - roundedTotal)*100)/100;
	}
	var numberTest = new NumberFormat(roundedTotal);

	// Format the total.
	var totalVal = 0;
	if (totalformat == 0) {
		// currency format
		numberTest.setCurrency(true);
		numberTest.setPercent(false);   
		numberTest.setPlaces(places);
		numberTest.setMaxNum(maxnum);   
		totalVal = numberTest.toFormatted(true);
	} else if (totalformat == 1) {
		// percent format
		numberTest.setCurrency(false);
		numberTest.setPercent(true);   
		numberTest.setPlaces(places);
		numberTest.setMaxNum(maxnum);   		
		totalVal = numberTest.toFormatted(true);	   			
		if (numberTest.pctGreater100) 
		    alert("Total Percentage can not be more than 100");
	} else {
		numberTest.setCurrency(false);
		numberTest.setPercent(false);   
		numberTest.setPlaces(places);
		numberTest.setMaxNum(maxnum);   		   			
		totalVal = numberTest.toFormatted();
	}
	
	if ((totaltype == 2) && (roundedTotal < 0.0))
		alert("Total entered is more than target");
	
	// replace the total inner html
	totalField.innerHTML = totalVal;		
}