package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
 * This node holds all of the field groups, matching the structure of the XML.
 * Back-end generators may walk this node, while front-end generators will walk
 * the presentation branch instead, which contains alternate references to the
 * group contained here.
 */
public class PresentationSpec extends AbstractCodeSpec
{
	protected int style = STYLE_DEFAULT;  // no PagesSpec object, so this is next best place
	public final static int
		STYLE_min = 50,
		STYLE_DEFAULT = 50,
		STYLE_WIZARD1 = 51,
		STYLE_POPUP = 52,
		STYLE_max = 52;

	public void dumpAttributes(int debugLevel)
	{
		System.out.println("\n");
		System.out.println("--------------");
		System.out.println("Presentation: " + getName());
		System.out.println("\tStyle: " + getStyle());
		System.out.println("--------------");

        Iterator iter = getPages().iterator();
		while (iter.hasNext()) {
			PageSpec spec = (PageSpec) iter.next();
			spec.dumpAttributes(debugLevel);
		}
	}

	public PresentationSpec()
	{
	}

	public List<PageSpec> getPages()
	{
		return getChildren();
	}

	public PageSpec getTransferPage()
	{
		//if more than 1 page return the transfer page if defined
		if (getChildren().size() > 1) {
			Iterator<PageSpec> pagesIter = getChildren().iterator();
			while (pagesIter.hasNext()) {
				PageSpec pageSpec = pagesIter.next();
				if (pageSpec.isTransferPage())
					return pageSpec;
			}						
		}

		return (PageSpec)getChildren().get(0);
	}
	
	/**
	 *  Adds a page to the presentation.
	 *
	 * @param  s  The tab spec to add
	 */

	public int addPage(PageSpec page)
	{
		super.addChild(page);
		return getChildren().size();
	}

    public List<LayoutFieldSpec> getAllFieldsWithClientCondtiions()
    {
		List<LayoutFieldSpec> conditions = new ArrayList<LayoutFieldSpec>();
		for(Iterator<PageSpec> itt = getChildren().iterator(); itt.hasNext();)
		{
			PageSpec pageSpec = itt.next();
			conditions.addAll(pageSpec.getAllFieldsWithClientCondtiions());
		}
		return conditions;
	}

	/**
	 * Get the current style setting.
	 *
	 * @return    current style
	 */
	public int getStyle()
	{
		return style;
	}

    /**
     *  Sets the style as indicated.
     *
     * @param  s style desired
     */
    public void setStyle(int s)
    {
        this.style = s;
    }
}