package com.csc.fsg.life.convert;

import java.io.Serializable;

/* Modifications: ENHT0085 */

/**
 * Implementation of the <code>Converter</code> interface.  Converts data from ASCII to
 * EBCDIC before sending to the host system, and vice versa.
 */
public class CICSConverter implements Converter,Serializable
{
    // should Strings be forced to upper case?
    private boolean upperCase = true;
    
    /**
     * Convert the data from ASCII to EBCDIC in preparation for submittal to CICS host
     * system.
     * 
     * @param datatype  type of data
     * @param length    length of the data
     * @param scale     scale/precision
     * @param data      data to be converted
     * @return The data in EBCDIC.
     */
    public byte[] convertToHost(int datatype, int length, int scale, String data)
    {
        switch(datatype) {
        
            case ALPHANUM: {
                if (upperCase && data != null) 
                    data = data.toUpperCase();
                return ASCIIToEBCDICHelper.numericAndAlphaNumeric(datatype, length, scale, data);
            }
	        case MIXEDCASE: {
	        	return ASCIIToEBCDICHelper.numericAndAlphaNumeric(datatype, length, scale, data);
	        }
            case NUMERIC: {
                return ASCIIToEBCDICHelper.numericAndAlphaNumeric(datatype, length, scale, data);
            }
            case SNUMERIC: {
                return ASCIIToEBCDICHelper.handleSignedNumeric(datatype, length, scale, data);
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
                return new byte[0];
        }
    }

    /**
     * Convert the data returned from the CICS host system from EBCDIC to ASCII.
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
        	case ALPHANUM:
        	case MIXEDCASE:
                return EBCDICToASCIIHelper.handleAlphaNumeric(datatype, length, scale, data);
            case NUMERIC:
                return EBCDICToASCIIHelper.handleNumeric(datatype, length, scale, data);
            case SNUMERIC:
                return EBCDICToASCIIHelper.handleSignedNumeric(datatype, length, scale, data);
            case BINARY:
                return EBCDICToASCIIHelper.handleBinary(datatype, length, scale, data);
            case SBINARY:
                return EBCDICToASCIIHelper.handleBinary(datatype, length, scale, data);
            case PACKED:
                return EBCDICToASCIIHelper.handlePacked(datatype, length, scale, data);
            case SPACKED:
                return EBCDICToASCIIHelper.handleSignedPacked(datatype, length, scale, data);
            default:
                return "";
        }
    }

    /**
     * Returns true if the data should be made upper case
     * when converted.
     */
    public boolean isUpperCase()
    {
        return upperCase;
    }
    
    /**
     * Sets whether or not the data should be forced to upper case
     * when converted.
     */
    public void setUpperCase(boolean upperCase)
    {
        this.upperCase = upperCase;
    }
}