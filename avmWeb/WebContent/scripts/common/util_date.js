
/**
	Utility date functions:

   PRE-REQUISITE: You must include util_num.js for
     this to work.
   
   isDay()
   isMonth()
   isYear()
   getDaysInMonth()
   isLeapYear()
   isDate()
   convertDateToString()
   convertStringToDate()
   warnOnInvalidDate()
   
**/

/**
  isDay returns true if string s is a valid 
  day number between 1 and 31.
**/
function isDay(s)
{
  if (isEmpty(s))
    return false; 
  if (s.length > 2)
     return false;
  if (s.charAt(0) == "0")
    s = s.substring(1,2); 
  return isIntegerInRange(s, 1, 31);
}

/**
  isMonth returns true if string s is a valid 
  month number between 1 and 12.
**/
function isMonth(s)
{   
  if (isEmpty(s)) 
    return false;
  if (s.length > 2)
     return false;
  if (s.charAt(0) == "0")
    s = s.substring(1,2);
  return isIntegerInRange(s, 1, 12);
}


/**
  isYear returns true if string s is a valid 
  Year number.  Must be 4 digits only.
 
  For Year 2000 compliance, you are advised
  to use 4-digit year numbers everywhere.

  And yes, this function is not Year 10000 compliant, but 
  because I am giving you 8003 years of advance notice,
  I don't feel very guilty about this ...
 
  For B.C. compliance, write your own function. ;->
**/
function isYear(s)
{   
  if (isEmpty(s)) 
    return false;
  if (!isInteger(s)) 
    return false;
  return (s.length == 4);
}

/**
   Get number of days in month.
**/
function getDaysInMonth(month, year)  
{
  // Array of days in each month.
  var daysArray = new Array(31,28,31,30,31,30,31,31,30,31,30,31);
  if (isLeapYear(year))
    daysArray[1] = 29;
  return daysArray[month-1];
}

/**
  Check to see if year is a leap year.
**/
function isLeapYear(year) 
{
  if (((year % 4)==0) && ((year % 100)!=0) || ((year % 400)==0)) 
  {
    return (true);
  }
  else 
  {
    return (false);
  }
}

/**
   isDate returns true if string arguments year, month, and day 
   form a valid date.
**/
function isDate(year, month, day)
{
   // catch invalid years (not 2- or 4-digit) and invalid months and days.
   if (! (isYear(year) &&
          isMonth(month) &&
          isDay(day)) )
      return false;

    // Explicitly change type to integer to make code work in both
    // JavaScript 1.1 and JavaScript 1.2.
    var intYear = parseInt(year);
    var intMonth = parseInt(month);
    var intDay = parseInt(day);

    // catch invalid days,
    var numDays = getDaysInMonth(intMonth, intYear);
    if (intDay > numDays)
       return false;

    return true;
}


/**
   convertDataToString() will convert the JavaScript Date
   object to a String of the date format pattern
 
   @param date       - JavaScript DateObject
   @param pattern    - Date Formatter String
   
   @return           - String representing date
**/
function convertDateToString(date,pattern) 
{
   if ( ! date.getDate() ) return "Invalid Date";

   var formatedDate = pattern;

   formatedDate = formatedDate.replace(/yyyy/g,zeroFill(date.getFullYear(),4));
   formatedDate = formatedDate.replace(/MM/g,  zeroFill(date.getMonth()+1,2));
   formatedDate = formatedDate.replace(/dd/g,  zeroFill(date.getDate(),2));

   return formatedDate;
}

/**
   Converts a date string to a Javascript Date object.
**/
function convertStringToDate(s)
{
   // If the string is empty return today.
   if (isWhitespace(s))
      return new Date();

   var inMonth = "";
   var inDay = "";
   var inYear = "";
   
   var sep1 = s.indexOf("/");
   if (sep1 == -1)
   {
      // If we have eight characters then try to convert
      // to a real date from all numbers.
      if (s.length == 8)
      {
         if (!isInteger(s)) 
            return null;

         inMonth = s.substring(0,2);
         inDay = s.substring(2,4);
         inYear = s.substring(4,s.length);
      }
      else
         return null;
   }
   else
   {
      var sep2 = s.indexOf("/", sep1+1);
      if (sep2 == -1)
         return null;

      inMonth = s.substring(0,sep1);
      inDay = s.substring(sep1+1,sep2);
      inYear = s.substring(sep2+1,s.length);
   }
   

   if (isDate(inYear, inMonth, inDay))
   {
      var date = new Date();
	  
      date.setYear(inYear);
      if (inMonth.substring(0,1) == "0" && inMonth.length > 1)
         inMonth = inMonth.substring(1,inMonth.length);

      // Set the day to day 1, b/c on the 30 or 31 of month there
      // are problems with setting month to a month with less
      // than 29, 30 or 31 days.   For example, if today is 7/30/2001
      // then when we set the month to february without changing the
      // day, the date control goes to march because there aren't 30
      // days in february.
      date.setDate(1);

      date.setMonth(parseInt(inMonth) - 1);
      if (inDay.substring(0,1) == "0" && inDay.length > 1)
         inDay = inDay.substring(1,inDay.length);
      date.setDate(parseInt(inDay));
      return date;
   }

   return null;
}

/**
   Is the date all niens.
**/
function isAllNines(s)
{
   if ( s == "99999999" || s == "99/99/9999" )
      return true;
   return false;
}

/**
   Warns the user when an invalid date is typed in.
**/
function warnOnInvalidDate(s, allowNines)
{
   if ((allowNines == true) && (isAllNines(s)))
      return true;

   var sObj = convertStringToDate(s);
   if (sObj == null)
   {
      alert("Badly formatted date: " + s + ".  Use the format: mm/dd/yyyy");
      return false;
   }
   
  return true;
}

/**
   Formats the controls value as a readable date.
**/
function formatDate(control)
{
  if (warnOnInvalidDate(control.value, false) == false)
  {
    control.select();
    control.focus();
    return;
  }
  
  if (isWhitespace(control.value))
    return;
  
  control.value = convertDateToString(convertStringToDate(control.value), 'MM/dd/yyyy');
}


