package com.csc.fsg.life.tools.xgen2.model;

import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/**
 * Picsize encapsulates length, precision, and count.
 */
public class PicSize
{
	private int precision;
	private int length;
	private int count;

	public PicSize(String s) throws ParseException
	{
		parse(s);
	}

	public PicSize(int count, int length, int precision)
	{
		this.count = count;
		this.length = length;
		this.precision = precision;
	}

	public String toString()
	{
		StringBuffer sb = new StringBuffer();

		if (count!=1)
			sb.append(count + "x");

		sb.append(length);

		if (precision>=0)
			sb.append("." + precision);

		return sb.toString();
	}

	protected void parse(String s) throws ParseException
	{
		// Set defaults
		count = 1;
		precision = -1;
		length = 10;

		// format is #x#.#, where initial #x is optional
		int ix1 = s.indexOf("x");

		if (ix1 >= 0) {
			count = Integer.parseInt(s.substring(0,ix1));
		}

		int ix2 = s.indexOf(".");

		if (ix2<0)
			length = Integer.parseInt(s.substring(ix1+1));
		else {
			length = Integer.parseInt(s.substring(ix1+1,ix2));
			precision = Integer.parseInt(s.substring(ix2+1));
		}
	}

	public int getPrecision()
	{
		return precision;
	}

	public int getLength()
	{
		return length;
	}

	public int getCount()
	{
		return count;
	}

	public static void main(String args[])
	{
		try {
			PicSize p = new PicSize(args[0]);
			System.out.println("Count " + p.getCount());
			System.out.println("Length " + p.getLength());
			System.out.println("Precision " + p.getPrecision());

			System.out.println( new PicSize(p.getCount(), p.getLength(), p.getPrecision()));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
