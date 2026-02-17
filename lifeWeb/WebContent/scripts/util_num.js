
/**

   Utility functions:

   isEmpty()
   lTrim();
   rTrim();
   trim();

   isWhitespace()
   isDigit()
   isInteger()
   isIntegerInRange()
   zeroFill()
   getAmount()
   
**/


   
/**
  Check whether string s is empty.
**/
function isEmpty(s)
{
  return ((s == null) || (s.length == 0))
}

/**
   Removes white space from left end of a string.
**/
function lTrim(str)
{
   var i=0;
   for(; i < str.length && str.charAt(i)==" "; i++);
   return str.substring(i,str.length)
}

/**
   Removes white space from right end of a string.
**/
function rTrim(str)
{
   var i=str.length-1;
   for(; i >=0 && str.charAt(i)==" "; i--);
   return str.substring(0,i+1)
}

/**
Potentially faster version of trim to try later:

var trimRegEx = /^\s*(.*[\S])\s*$/;
function trim(str)
{
   var trimResults = trimRegEx.exec(str);
   if (trimResults != null)
     return trimResults[1];
   else
     return "";
}
**/

function trim(s)
{
  if (isEmpty(s))
    return s;
  
  var trimmed =lTrim(s);
  trimmed = rTrim(trimmed);
  return trimmed;
}


/**
   Returns true if string s is empty orwhitespace characters only.
**/
function isWhitespace(s)
{
   var i;
   var whitespace = " \t\n\r";

   // Is s empty?
   if (isEmpty(s)) return true;

   // Search through string's characters one by one
   // until we find a non-whitespace character.
   // When we do, return false; if we don't, return true.
   for (i = 0; i < s.length; i++)
   {   
      // Check that current character isn't whitespace.
      var c = s.charAt(i);

      if (whitespace.indexOf(c) == -1) return false;
   }

   // All characters are whitespace.
   return true;
}

/**
  Returns true if character c is a digit 
 (0 .. 9).
**/
function isDigit(c)
{
  return ((c >= "0") && (c <= "9"))
}

/**
  Returns true if all characters in string s are numbers.

  Accepts non-signed integers only. Does not accept floating 
  point, exponential notation, etc.

  I don't use parseInt because that would accept a string
  with trailing non-numeric characters.

  EXAMPLE FUNCTION CALL:     RESULT:
  isInteger ("5")            true 
  isInteger ("-5")           false
  isInteger ("")             false
**/
function isInteger(s)
{
  if (isEmpty(s)) 
    return false;

  // Search through string's characters one by one
  // until we find a non-numeric character.
  // When we do, return false; if we don't, return true.
  for (var i = 0; i < s.length; i++)
  {   
    // Check that current character is number.
    var c = s.charAt(i);
    if (!isDigit(c)) return false;
  }

  // All characters are numbers.
  return true;
}

/**
  isIntegerInRange returns true if string s is an integer 
  within the range of integer arguments a and b, inclusive.
**/
function isIntegerInRange(s, a, b)
{
  if (isEmpty(s)) 
    return false;

  // Catch non-integer strings to avoid creating a NaN below,
  // which isn't available on JavaScript 1.0 for Windows.
  if (!isInteger(s, false)) return false;

  // Now, explicitly change the type to integer via parseInt
  // so that the comparison code below will work both on 
  // JavaScript 1.2 (which typechecks in equality comparisons)
  // and JavaScript 1.1 and before (which doesn't).
  var num = parseInt(s);
  return ((num >= a) && (num <= b));
}

/**
   zero fills a string
 
   @param str     - string to fill
   @param size    - size to make it
   @param ch      - char to fill with
 
   @return        - filled string
**/
function zeroFill(str,size,ch)
{
   if ( ! ch ) ch = '0';
 
   str = '' + str;
   if ( str.length < size )
   {
      var count = size - str.length;
      var extra = '';

      for(var i=0;i<count;i++) extra += ch;
      return extra + str;
   }

   return str;
}


/**
   Get the number by strinpping off the money or percent
   formatting.
**/
function getAmount(formattedAmount)
{
  if (formattedAmount.length > 0) 
  {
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
