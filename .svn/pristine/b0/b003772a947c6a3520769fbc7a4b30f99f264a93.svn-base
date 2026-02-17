package com.csc.fsg.life.webapp.sliders;


/**
   Holds data for a single slider.
**/
public class SliderData
{
	private String  name;
	private String  page;
	private String  inImage;
	private String  outImage;
	private String  context = "";
	
	/**
	   Returns the Name property.
	   @return the Name property.
	   @see #setName
	**/
	public String getName() { return name; }

	/**
	   Sets the Name property.
	   @param value the new value for the Name property.
	   @see #getName
	**/
	public void setName(String value) { name = value; }

	/**
	   Returns the Page property.
	   @return the Page property.
	   @see #setPage
	**/
	public String getPage() { return page; }

	/**
	   Sets the Page property.
	   @param value the new value for the Page property.
	   @see #getPage
	**/
	public void setPage(String value) { page = value; }

	/**
	   Returns the InImage property.  The image dispalyed when the slider is in.
	   @return the InImage property.
	   @see #setInImage
	**/
	public String getInImage() { return inImage; }

	/**
	   Sets the InImage property.
	   @param value the new value for the InImage property.
	   @see #getInImage
	**/
	public void setInImage(String value) { inImage = value; }

	/**
	   Returns the OutImage property.  The image displayed when the slider is out.
	   @return the OutImage property.
	   @see #setOutImage
	**/
	public String getOutImage() { return outImage; }

	/**
	   Sets the OutImage property.
	   @param value the new value for the OutImage property.
	   @see #getOutImage
	**/
	public void setOutImage(String value) { outImage = value; }

	/**
	   Contenxt is a comma separated value of valid contexts.
	   Each project may decide it's own valid values.
	   @return the Context property.
	   @see #setContext
	**/
	public String getContext() { return context; }

	/**
	   Sets the Context property.
	   @param value the new value for the Context property.
	   @see #getContext
	**/
	public void setContext(String value)
	{
		if (context == null)
			context = "";
		else
			context = value;
		context = context.toUpperCase();
	}

	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("name: ");
		buf.append(name);
		buf.append(" page: ");
		buf.append(page);
		buf.append(" inImage: ");
		buf.append(inImage);
		buf.append(" outImage: ");
		buf.append(outImage);
		buf.append(" context: ");
		buf.append(context);
		return buf.toString();
	}
}
