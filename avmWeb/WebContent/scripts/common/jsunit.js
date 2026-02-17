/**
	This is a javascript code for our Unit control.
**/
/**  
	Called when the text field of the Unit control is 
	exited.
**/
function blurUnitControl(control,max,decimal)
{	
	var newNum="";
	var num = control.value;
	if (num == "")
		return true;
		
	for ( var i=0; i<num.length; i++ ) {
		if ( num.charAt(i) == "$" || num.charAt(i) == "," || num.charAt(i) == "%" ) {
			continue;
		}
		newNum += num.charAt(i);		
	}	
	if( isNaN( newNum ) ){
		   	alert(  "Please type a valid number. ");
		   	control.select();
		   	control.focus();
		   	return false;
	}//end if
	if(decimal==-1){
		for ( var i=0; i<num.length; i++ ) {
			if ( num.charAt(i) == "." || num.charAt(i) == "$" || num.charAt(i) == "," || num.charAt(i) == "%") {
			   	alert(  "Please type a valid number. ");
			   	control.select();
			   	control.focus();
			   	return false;
			}
		}
	}
	else
	{
   		var numberTest = new NumberFormat(newNum);
   		numberTest.setControl(control);  	
   		numberTest.setPlaces(decimal);
   		numberTest.setCurrency(false);
   		numberTest.setMaxNum(max);   
   		numberTest.setCommas(false);
   		control.value = numberTest.toFormatted(false);
		if (!numberTest.successFlag)
			return false;
   	}
	return true;
}