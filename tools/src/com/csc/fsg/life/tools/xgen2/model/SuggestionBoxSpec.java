package com.csc.fsg.life.tools.xgen2.model;

public class SuggestionBoxSpec
{
	/**
	 * A data item in the use case, whose attribute <em>occurrence</em> has
	 * value greater than 1; contents of this item are used as data model
	 * driving display of the suggestion box.
	 */
	private String listOfSuggestions = null;

	/**
	 * Method binding pointing at a column in <em>contentsTable</em>, whose
	 * value corresponding to the selected row will be used to populate the text
	 * input control this suggestion box is associated with.<br>
	 * Value of this field is used to build the attribute
	 * <code>fetchValue</code> of the element
	 * <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private String fetchValue = null;

	/**
	 * Single id, or a comma-separated list of ids of components, to be rendered
	 * in response to Ajax Request originating from this suggestion box.
	 */
	private String reRender = null;

	/**
	 * Index of the first row number to be displayed.<br>
	 * Value of this field is used to build the attribute <code>first</code> of
	 * the element <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private Integer first = null;

	/**
	 * Minimal number of chars in input to activate suggestion pop-up.<br>
	 * Value of this field is used to build the attribute <code>minChars</code>
	 * of the element <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private Integer minChars = null;

	/**
	 * Number of milliseconds, that the request will be wait in the queue before
	 * it is ready to send.<br>
	 * Value of this field is used to build the attribute
	 * <code>requestDelay</code> of the element
	 * <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private Integer requestDelay = null;

	/**
	 * Width of the pop-up window in pixels.<br>
	 * Value of this field is used to build the attribute <code>width</code> of
	 * the element <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private Integer width = null;

	/**
	 * Height of the pop-up window in pixels.<br>
	 * Value of this field is used to build the attribute <code>height</code> of
	 * the element <code>&lt;rich:suggestionbox&gt;</code>.
	 */
	private Integer height = null;

	/**
	 * @return Current value of the attribute <em>listOfSuggestions</em>.
	 * 
	 * @see #listOfSuggestions
	 */
	public String getListOfSuggestions()
	{
		return listOfSuggestions;
	}

	/**
	 * @param listOfSuggestions
	 *        New value of the attribute <em>listOfSuggestions</em>.
	 * 
	 * @see #listOfSuggestions
	 */
	public void setListOfSuggestions(String listOfSuggestions)
	{
		this.listOfSuggestions = listOfSuggestions;
	}

	/**
	 * @return Current value of the attribute <em>fetchValue</em>.
	 * 
	 * @see #fetchValue
	 */
	public String getFetchValue()
	{
		return fetchValue;
	}

	/**
	 * @param fetchValue
	 *        New value of the attribute <em>fetchValue</em>.
	 * 
	 * @see #fetchValue
	 */
	public void setFetchValue(String fetchValue)
	{
		this.fetchValue = fetchValue;
	}

	/**
	 * @return Current value of the attribute <em>reRender</em>.
	 * 
	 * @see #reRender
	 */
	public String getReRender()
	{
		return reRender;
	}

	/**
	 * @param rerender
	 *        New value of the attribute <em>reRender</em>.
	 * 
	 * @see #reRender
	 */
	public void setReRender(String reRender)
	{
		this.reRender = reRender;
	}

	/**
	 * @return Current value of the attribute <em>first</em>.
	 * 
	 * @see #first
	 */
	public Integer getFirst()
	{
		return first;
	}

	/**
	 * @param first
	 *        New value of the attribute <em>first</em>.
	 * 
	 * @see #first
	 */
	public void setFirst(Integer first)
	{
		this.first = first;
	}

	/**
	 * @return Current value of the attribute <em>minChars</em>.
	 * 
	 * @see #minChars
	 */
	public Integer getMinChars()
	{
		return minChars;
	}

	/**
	 * @param minChars
	 *        New value of the attribute <em>minChars</em>.
	 * 
	 * @see #minChars
	 */
	public void setMinChars(Integer minChars)
	{
		this.minChars = minChars;
	}

	/**
	 * @return Current value of the attribute <em>requestDelay</em>.
	 * 
	 * @see #requestDelay
	 */
	public Integer getRequestDelay()
	{
		return requestDelay;
	}

	/**
	 * @param requestDelay
	 *        New value of the attribute <em>requestDelay</em>.
	 * 
	 * @see #requestDelay
	 */
	public void setRequestDelay(Integer requestDelay)
	{
		this.requestDelay = requestDelay;
	}

	/**
	 * @return Current value of the attribute <em>width</em>.
	 * 
	 * @see #width
	 */
	public Integer getWidth()
	{
		return width;
	}

	/**
	 * @param width
	 *        New value of the attribute <em>width</em>.
	 * 
	 * @see #width
	 */
	public void setWidth(Integer width)
	{
		this.width = width;
	}

	/**
	 * @return Current value of the attribute <em>height</em>.
	 * 
	 * @see #height
	 */
	public Integer getHeight()
	{
		return height;
	}

	/**
	 * @param height
	 *        New value of the attribute <em>height</em>.
	 * 
	 * @see #height
	 */
	public void setHeight(Integer height)
	{
		this.height = height;
	}
}
