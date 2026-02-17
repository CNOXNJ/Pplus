package com.csc.fsg.life.convert;

/**
 * Implementation of the <code>Converter</code> interface.  Deals solely
 * with ASCII data.
 */
public class ASCIIConverter implements Converter
{
    // should Strings be forced to upper case?
    private boolean upperCase = true;
    
    /**
     * Since this converter only deals with ASCII data, simply pad the given
     * data and return a byte array.
     * 
     * @param datatype  type of data
     * @param length    length of the data
     * @param scale     scale/precision
     * @param data      data to be converted
     * @return The data in ASCII.
     */
    public byte[] convertToHost(int datatype, int length, int scale, String data)
    {
        switch(datatype) {
            
            case ALPHANUM: {
                 if (upperCase && data != null) 
                    data = data.toUpperCase();
                 return FormatHelper.padStringValue(data, length).getBytes();
            }
            case MIXEDCASE: {
                return FormatHelper.padStringValue(data, length).getBytes();
            }
            case NUMERIC: {
                return ASCIIHelper.handleNumeric(datatype, length, scale, data);
            }
            case SNUMERIC: {
                return ASCIIHelper.handleSignedNumeric(datatype, length, scale, data);
            }
            case BINARY: {
                return ASCIIToEBCDICHelper.handleBinary(datatype, length, scale, data);
            }
            case SBINARY: {
                // if the data is positive
                if (data != null && data.charAt(0) != '-')
                    return ASCIIToEBCDICHelper.handleBinary(datatype, length, scale, data);
                else
                    return ASCIIToEBCDICHelper.handleSignedBinary(datatype, length, scale, data);
            }
            case PACKED:
            case SPACKED: {
                return ASCIIToEBCDICHelper.handleCompData(datatype, length, scale, data);
            }
            default:
                 return FormatHelper.padLongValue(data, length).getBytes();
        }
    }

    /**
     * Since this converter only deals with ASCII data, simply create a String
     * using the given byte array.
     * 
     * @param datatype  type of data
     * @param length    length of the data
     * @param scale     scale/precision
     * @param data      data to be converted
     * @return The data in ASCII.
     */
    public String convertFromHost(int datatype, int length, int scale, byte[] data)
    {
    	switch(datatype) {
         	case NUMERIC:
         		return ASCIIHelper.handleNumeric(datatype, length, scale, data);
            case PACKED:
                return EBCDICToASCIIHelper.handlePacked(datatype, length, scale, data);
            case SPACKED:
                return EBCDICToASCIIHelper.handleSignedPacked(datatype, length, scale, data);
            case SNUMERIC:
                return ASCIIHelper.handleSignedNumeric(datatype, length, scale, data);
            case BINARY:
                return EBCDICToASCIIHelper.handleBinary(datatype, length, scale, data);
            case SBINARY:
                return EBCDICToASCIIHelper.handleBinary(datatype, length, scale, data);
         	default:
         		return new String(data);
    	}
	}
    
	/**
	 * Should strings be forced to upper case?
	 * 
	 * @return true if strings are upper cased.
	 * @see #setUpperCase
	 */
    public boolean isUpperCase()
    {
        return upperCase;
    }

	/**
	 * Sets the UpperCase indicator.
	 * 
	 * @param upperCase the new UpperCase value.
	 * @see #isUpperCase
	 */
    public void setUpperCase(boolean upperCase)
    {
        this.upperCase = upperCase;
    }
}
