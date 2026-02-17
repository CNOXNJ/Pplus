/* Modifications: CCCV-D973 */
/** 
	Called when the text field of the Percent control is 
	exited.
**/
function blurPercentControl(control,max,decimal)
{
	var newNum = "";
	var num = control.value;
	if (num == "")
		return true;
	
	var isNegative = false;
	var prefix = num.substring(0, 1);
	if (prefix == "(")
		isNegative = true;
		
	for (var i = 0; i < num.length; i++) {
		if (num.charAt(i) == "$" 
			|| num.charAt(i) == "," 
			|| num.charAt(i) == "%" 
			|| num.charAt(i) == "("
			|| num.charAt(i) == ")") {
			continue;
		}
		newNum += num.charAt(i);		
	}
	
	if (isNegative)
		newNum = "-" + newNum;

	if (isNaN(newNum)) {
		alert("Please type a valid number.");
		control.select();
		control.focus();
		return false;
	} else {
   		var numberTest = new NumberFormat(newNum);
   		numberTest.setControl(control);  	
   		numberTest.setPlaces(decimal);
   		numberTest.setMaxNum(max);   
   		numberTest.setCommas(false);   
   		numberTest.setCurrency(false);   
   		numberTest.setPercent(true);   
   		
   		control.value = numberTest.toFormatted(false);
		if (!numberTest.successFlag)
			return false;
   	}
	return true;
}