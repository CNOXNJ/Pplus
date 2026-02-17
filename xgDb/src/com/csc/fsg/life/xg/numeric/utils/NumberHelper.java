package com.csc.fsg.life.xg.numeric.utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/*******************************************************************************
 * This is one of the helper class that * * *
 * 
 * @author Raghu G. *
 * @versions %1% *
 * @create * *
 ******************************************************************************/

public class NumberHelper {
    private static final char[] chartoHex = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };

    /**
     * @return char This method takes in an integer value and returns a
     *         character
     */
    public static char convertToHex(int n) {
        return chartoHex[n];
    }

    /**
     * @return double This method takes in a long and an integer value, In
     *         return, using the first parameter - long value / by the second
     *         parameter - integer value by using the Math.pow(). This method
     *         returns value of the first argument(in this case 10) raised to
     *         the power of the second argument(which is the integer parameter)
     *  *
     */
    public static double insertDecimal(long input, int scale) {
        return (input / (Math.pow(10, scale)));
    }

    //	public static char convertToHex(int n)
    //	{
    //		switch (n)
    //			{
    //			case 0 :
    //				return '0';
    //			case 1 :
    //				return '1';
    //			case 2 :
    //				return '2';
    //			case 3 :
    //				return '3';
    //			case 4 :
    //				return '4';
    //			case 5 :
    //				return '5';
    //			case 6 :
    //				return '6';
    //			case 7 :
    //				return '7';
    //			case 8 :
    //				return '8';
    //			case 9 :
    //				return '9';
    //			case 10 :
    //				return 'A';
    //			case 11 :
    //				return 'B';
    //			case 12 :
    //				return 'C';
    //			case 13 :
    //				return 'D';
    //			case 14 :
    //				return 'E';
    //			case 15 :
    //				return 'F';
    //		}
    //		return 'X';
    //	}
    /**
     * @return String This method takes in a parameter as byte and return it as
     *         a String
     */
    public static String getBinary(byte b) {
        StringBuffer sb = new StringBuffer();

        int temp;

        if (b < 0)
            temp = b + 256;
        else
            temp = b;

        if ((temp & 128) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 64) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 32) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 16) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 8) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 4) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 2) == 0)
            sb.append("0");
        else
            sb.append("1");
        if ((temp & 1) == 0)
            sb.append("0");
        else
            sb.append("1");

        return new String(sb);
    }

    /**
     * @return String This method takes in a byte parameter and return it as a
     *         string format
     *  
     */
    public static String getHex(byte b) {

        StringBuffer sb = new StringBuffer();

        int temp;

        if (b < 0)
            temp = b + 256;
        else
            temp = b;

        //int highbyte = temp / 16;
        int highbyte = (temp & 0x00F0) >> 4;

        //int lowbyte = temp % 16;
        int lowbyte = temp & 0x000F;

        sb.append(convertToHex(highbyte));
        sb.append(convertToHex(lowbyte));

        return sb.toString();

    }

    /**
     * Main method for running/testing this class.
     */

    public static void main(String[] args) {
    	final Log log = LogFactory.getLog(NumberHelper.class);

        byte b = (byte) 223;
        log.info("Binary and Hex of 223 is  " + getBinary(b) + " " + getHex(b));

        b = (byte) 113;
        log.info("Binary and Hex of 113 is  " + getBinary(b) + " " + getHex(b));

        b = (byte) 64;
        log.info("Binary and Hex of 64 is  " + getBinary(b) + " " + getHex(b));

        b = (byte) 255;
        log.info("Binary and Hex of 255 is  " + getBinary(b) + " " + getHex(b));

        try {
            long myInt = Long.parseLong("00ABCDEF87", 16);

            log.info("Integer value of hex 00ABCDEF87 is " + myInt);

            String hexVal = Long.toString(1234567890L, 16);

            log.info("Hex value of 1234567890 is " + hexVal);
        } catch (Exception e) {
            log.error("", e);
        }
    }

    /**
     * @return integer
     * @param This
     *            method convert a char value to an integer value.
     */
    public static int toInt(char ch) {

        switch (ch) {
        case '0':
            return 0;
        case '1':
            return 1;
        case '2':
            return 2;
        case '3':
            return 3;
        case '4':
            return 4;
        case '5':
            return 5;
        case '6':
            return 6;
        case '7':
            return 7;
        case '8':
            return 8;
        case '9':
            return 9;
        case 'A':
            return 10;
        case 'B':
            return 11;
        case 'C':
            return 12;
        case 'D':
            return 13;
        case 'E':
            return 14;
        case 'F':
            return 15;
        case 'a':
            return 10;
        case 'b':
            return 11;
        case 'c':
            return 12;
        case 'd':
            return 13;
        case 'e':
            return 14;
        case 'f':
            return 15;
        }

        return 0;
    }
}
