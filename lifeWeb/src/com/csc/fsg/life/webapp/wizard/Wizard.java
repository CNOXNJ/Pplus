package com.csc.fsg.life.webapp.wizard;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.webapp.util.*;

/* Modifications: ENH860, ENHT0085, ENH855 */

/**
 * This class contains the data required to build and maintain a wizard's state.
 * It contains a list of pages that can be displayed in the wizard's navigation
 * tree. Each one of these pages can be conditionally hidden or disabled.
 */
public class Wizard implements Serializable
{
	/** Constant for navigation to the next page. */
	public static final String NEXT = "NEXT";

	/** Constant for navigation to the previous. */
	public static final String PREVIOUS = "PREVIOUS";

	/** List of pages contained within this wizard. */
	protected List<WizardPage> pages = new ArrayList<WizardPage>();

	/** Currently selected page. */
	protected WizardPage selectedPage = null;

	/**
	 * Each Element in this Map represents a set of child WizardPage objects
	 * subordinate to the WizardPage, whose instance is used as the key. This
	 * mapping supports 0..n children per instance of WizardPage.
	 */
	protected Map<WizardPage, Set<WizardPage>> hierarchyMap = new HashMap<WizardPage, Set<WizardPage>>();

	/**
	 * Adds a page to the wizard's navigation tree.
	 * 
	 * @param id
	 *        Id of the page to add
	 * @param label
	 *        Label to be displayed
	 * @param action
	 *        Action to take when item is clicked
	 * @param active
	 *        Whether or not this item is active
	 * @param disabled
	 *        Whether or not this item is disabled
	 */
	public void addPage(String id, String label, String action, boolean active, boolean disabled)
	{
		addPage(id, false, 0, label, action, active, disabled);
	}

	/**
	 * Adds a page to the wizard's navigation tree.
	 * 
	 * @param id
	 *        Id of the page to add
	 * @param areMultipleInstancesAllowed
	 *        Flag indicating whether the new page is to support multiple
	 *        instances
	 * @param level
	 *        Level of the page in Wizard's navigation tree
	 * @param label
	 *        Label to be displayed
	 * @param action
	 *        Action to take when item is clicked
	 * @param active
	 *        Whether or not this item is active
	 * @param disabled
	 *        Whether or not this item is disabled
	 */
	public void addPage(String id, boolean areMultipleInstancesAllowed, int level, String label, String action, boolean active, boolean disabled)
	{
		int occurrenceNbr;
		if (areMultipleInstancesAllowed)
			occurrenceNbr = 1;
		else
			occurrenceNbr = 0;

		WizardPage newPage = new WizardPage(id, occurrenceNbr, level, label, action, active, disabled);
		if (isValidPage(newPage))
		{
			pages.add(newPage);
			mapPageHierarchy(newPage);
		}
	}

	/**
	 * Build hierarchy relationships between the page provided in the parameter
	 * child, and other pages in the wizard. This method assumes that child is
	 * the last page in the wizard's list of pages, and searches for the nearest
	 * preceding page, whose level is higher than that of child. Once found,
	 * this page is designated a parent of the given page.
	 */
	private void mapPageHierarchy(WizardPage page)
	{
		// Since 0 is the lowest supported level, page of this level
		// cannot be a child.
		if (page.getLevel() == 0)
			return;

		for (int i = pages.size() - 1; i >= 0; i--)
		{
			WizardPage parent = pages.get(i);
			if (parent.getLevel() < page.getLevel())
			{
				// Create mapping in the child hierarchy.
				Set<WizardPage> children = hierarchyMap.get(parent);
				if (children == null)
				{
					children = new HashSet<WizardPage>();
					hierarchyMap.put(parent, children);
				}

				children.add(page);

				// Exit loop.
				break;
			}
		}
	}

	/**
	 * Return the current number of occurrences of the page, whose id matches
	 * the supplied string.
	 * 
	 * @param pageId
	 *        Id of the page whose occurrences are counted.
	 * @return Number of occurrences.
	 */
	public int getPageOccurrenceCount(String pageId)
	{
		int count = 0;
		for (WizardPage page : pages)
			if (page.getId().equals(pageId) && !page.isLogicallyDeleted())
				count++;

		return count;
	}

	/**
	 * Logically add to the wizard a new occurrence of the page corresponding to
	 * the supplied page id. If this occurrence already exists, but has been
	 * logically removed by deactivating it, then reactivate it. Otherwise
	 * create a new page instance and insert it into the wizard.
	 * 
	 * @param pageId
	 *        Id of the page, whose new occurrence is to be constructed.
	 * @return Reference to the new page.
	 */
	public WizardPage incrementPageOccurrences(String pageId)
	{
		WizardPage oldPage = null;
		WizardPage nextPage = null;

		for (int i = pages.size() - 1; i >= 0; i--)
		{
			nextPage = oldPage;
			oldPage = pages.get(i);
			if (oldPage.getId().equals(pageId) && !oldPage.isLogicallyDeleted())
				break;
		}

		if (oldPage == null)
			throw new InvalidWizardPageException("Unable to add wizard page occurrence: page " + pageId + " not found.");
		if (!oldPage.areMultipleInstancesAllowed())
			throw new InvalidWizardPageException("Unable to add wizard page occurrence: page " + pageId + " does not support multiple occurrences.");

		if (nextPage != null && nextPage.getId().equals(pageId))
		{
			// If the page occurrence exists, but has been deactivated, then
			// re-activate it
			nextPage.setLogicallyDeleted(false);
			nextPage.setActive(true);
			return nextPage;
		}
		else
		{
			// If the page occurrence does not exist, then create one
			WizardPage newPage = new WizardPage(oldPage);
			newPage.setOccurrenceNbr(oldPage.getOccurrenceNbr() + 1);
			pages.add(pages.indexOf(oldPage) + 1, newPage);
			return newPage;
		}
	}

	/**
	 * Logically remove from the wizard the occurrence of the page identified by
	 * pageId, whose occurrenceNbr has greatest value of all pages with the
	 * matching Id.
	 * 
	 * @param pageId
	 *        Id of the page, whose new occurrence is to be removed.
	 * @return Reference to the remvoed page.
	 */
	public WizardPage decrementPageOccurrences(String pageId)
	{
		WizardPage page = null;
		for (int i = pages.size() - 1; i >= 0; i--)
		{
			page = pages.get(i);
			if (page.getId().equals(pageId) && !page.isLogicallyDeleted())
				break;
		}

		if (page == null || page.getOccurrenceNbr() < 2)
			throw new InvalidWizardPageException("Unable to remove wizard page occurrence: no dynamic occurrences of page " + pageId + " found.");

		page.setLogicallyDeleted(true);
		return page;
	}

	/**
	 * Edit the new values in the page about to be inserted into the wizard.
	 * 
	 * @return A flag indicating whether newPage is valid, and thus may be
	 *         inserted into the wizard.
	 */
	private boolean isValidPage(WizardPage newPage)
	{
		for (WizardPage page : pages)
		{
			if (page.getId().equals(newPage.getId()))
			{
				// Do not allow insertion of a page with duplicate combination
				// of id and occurrenceNbr
				if (page.getOccurrenceNbr() == newPage.getOccurrenceNbr())
					throw new InvalidWizardPageException("Duplicate instance of Wizard Page " + page.getId() + newPage.getOccurrenceNbr());

				// All pages matching a given Id must consistently either
				// support or not support multiple instances
				if (page.areMultipleInstancesAllowed() != newPage.areMultipleInstancesAllowed())
					throw new InvalidWizardPageException("Inconsistent support for multiple occurrences of Wizard Page " + page.getId());
			}
		}

		return true;
	}

	/**
	 * Get the wizard's navigation tree as a list of pages.
	 * 
	 * @return List of pages
	 */
	public List<WizardPage> getPages()
	{
		return pages;
	}

	/**
	 * Set the page with the given id to selected. Also, mark all others as not
	 * selected.
	 * 
	 * @param id
	 *        id of the page to be selected
	 */
	public void setSelected(String id)
	{
		setSelected(id, 0);
	}

	/**
	 * Set the page with the given id to selected. Also, mark all others as not
	 * selected.
	 * 
	 * @param id
	 *        id of the page to be selected
	 * @param occurrenceNbr
	 *        occurrence of the page to be selected
	 */
	public void setSelected(String id, int occurrenceNbr)
	{
		if (id == null || id.trim().length() == 0)
			setFirstSelected();
		else if (id.equalsIgnoreCase(NEXT))
			setSelectedPage(getNextPage(selectedPage));
		else if (id.equalsIgnoreCase(PREVIOUS))
			setSelectedPage(getPreviousPage(selectedPage));
		else
		{
			WizardPage page = getPage(id, occurrenceNbr);

			// only set the selected page if the chosen page is active/enabled
			if (page == null)
				FacesUtils.addInfoMessage("Cannot find page with id of " + id + " and occurrence of " + occurrenceNbr);
			else if (!page.isRendered() || page.isDisabled())
				FacesUtils.addInfoMessage(page.getLabel() + " is no longer applicable");
			else
				setSelectedPage(page);
		}
	}

	/**
	 * Get the next active page.
	 * 
	 * @return the first active/enabled page after the current page
	 */
	private WizardPage getNextPage(WizardPage currentPage)
	{
		int index = getPageIndex(currentPage);
		for (int i = index + 1; i < pages.size(); i++)
		{
			WizardPage page = pages.get(i);
			if (page.isRendered() && !page.isDisabled())
				return page;
		}

		return null;
	}

	/**
	 * Get the previous active page.
	 * 
	 * @return the last active/enabled page before the current page
	 */
	private WizardPage getPreviousPage(WizardPage currentPage)
	{
		int index = getPageIndex(currentPage);
		for (int i = index - 1; i >= 0; i--)
		{
			WizardPage page = pages.get(i);
			if (page.isRendered() && !page.isDisabled())
				return page;
		}

		return null;
	}

	/**
	 * Get the index of the given page.
	 * 
	 * @param currentPage
	 *        page to get the index for
	 * @return index of the given page
	 */
	public int getPageIndex(WizardPage currentPage)
	{
		for (int i = 0; i < pages.size(); i++)
		{
			WizardPage page = pages.get(i);
			if (page.getId().equals(currentPage.getId()) && page.getOccurrenceNbr() == currentPage.getOccurrenceNbr())
				return i;
		}

		return -1;
	}

	/**
	 * Set the page with the given index to selected. Also, mark all others as
	 * not selected.
	 * 
	 * @param index
	 *        index of the page to be selected
	 */
	public void setSelected(int index)
	{
		setSelectedPage(pages.get(index));
	}

	/**
	 * Get the page that is marked as selected.
	 */
	public WizardPage getSelected()
	{
		return selectedPage;
	}

	/**
	 * Marks the first page as selected.
	 */
	public void setFirstSelected()
	{
		Iterator<WizardPage> pagesItt = pages.iterator();

		while (pagesItt.hasNext())
		{
			WizardPage page = pagesItt.next();
			if (page.isRendered() && !page.isDisabled())
			{
				setSelectedPage(page);
				break;
			}
		}
	}

	/**
	 * Get the page with the given id.
	 * 
	 * @param id
	 *        id of the page to be returned
	 */
	public WizardPage getPage(String id)
	{
		return getPage(id, 0);
	}

	/**
	 * Get the page with the given id and occurrenceNbr.
	 * 
	 * @param id
	 *        id of the page to be returned
	 * @param occurrenceNbr
	 *        occurrenceNbr of the page to be returned
	 */
	public WizardPage getPage(String id, int occurrenceNbr)
	{
		Iterator<WizardPage> pagesItt = pages.iterator();
		while (pagesItt.hasNext())
		{
			WizardPage page = pagesItt.next();
			if (page.getId().equalsIgnoreCase(id) && page.getOccurrenceNbr() == occurrenceNbr)
				return page;
		}

		return null;
	}

	/**
	 * Return a boolean value indicating whether or not the page indicated by
	 * newPageId preceds the currently-selected page of the wizard in the
	 * sequence of all pages. <br>
	 * If no page is currently selected, or newPageId is null, or invalid, this
	 * method will return false.
	 * 
	 * @param newPageId
	 *        id matching the page, whose position is to be compared to the
	 *        current one
	 * 
	 * @param isEqualSameAsBeforeCurrent
	 *        if the page matching newPageId is already selected, the method
	 *        will return this value.
	 * 
	 * @return boolean value of true is returned if a page is currently
	 *         selected, newPageId is a valid id, and the corresponding page
	 *         preceds the current one.<br>
	 *         false is returned otherwise.
	 */
	public boolean isPageBeforeCurrent(String newPageId, boolean isEqualSameAsBeforeCurrent)
	{
		return isPageBeforeCurrent(newPageId, 0, isEqualSameAsBeforeCurrent);
	}

	/**
	 * Return a boolean value indicating whether or not the page indicated by
	 * newPageId preceds the currently-selected page of the wizard in the
	 * sequence of all pages. <br>
	 * If no page is currently selected, or newPageId is null, or invalid, this
	 * method will return false.
	 * 
	 * @param newPageId
	 *        id matching the page, whose position is to be compared to the
	 *        current one
	 * 
	 * @param newPageOccurrenceNbr
	 *        occurrenceNbr matching the page, whose position is to be compared
	 *        to the current one
	 * 
	 * @param isEqualSameAsBeforeCurrent
	 *        if the page matching newPageId is already selected, the method
	 *        will return this value.
	 * 
	 * @return boolean value of true is returned if a page is currently
	 *         selected, newPageId is a valid id, and the corresponding page
	 *         preceds the current one.<br>
	 *         false is returned otherwise.
	 */
	public boolean isPageBeforeCurrent(String newPageId, int newPageOccurrenceNbr, boolean isEqualSameAsBeforeCurrent)
	{
		if (newPageId == null || selectedPage == null)
			return false;

		int newPosition = getPageIndex(newPageId.trim(), newPageOccurrenceNbr);
		int curPosition = getPageIndex(selectedPage.getId(), selectedPage.getOccurrenceNbr());

		if (newPosition < 0 || curPosition < 0)
			return false;

		if (newPosition == curPosition)
			return isEqualSameAsBeforeCurrent;
		else
			return newPosition < curPosition;
	}

	/**
	 * Get index of the page corresponding to pageId, in the list of all pages
	 * in the wizard.
	 */
	private int getPageIndex(String pageId, int pageOccurrenceNbr)
	{
		for (int i = 0; i < pages.size(); i++)
		{
			WizardPage page = pages.get(i);
			String id = page.getId();
			int occurrenceNbr = page.getOccurrenceNbr();
			if (id.equalsIgnoreCase(pageId) && occurrenceNbr == pageOccurrenceNbr)
				return i;
		}

		return -1;
	}

	/**
	 * Set value of selectedPage, and fire the associated event in order to
	 * notify the registered listeners.
	 * 
	 * @param page
	 *        The selected wizard page.
	 */
	private void setSelectedPage(WizardPage page)
	{
		selectedPage = page;
	}

	/**
	 * Set the property <em>active</em> of the page, whose id matches the
	 * parameter pageId, to the supplied value. In case of a page with multiple
	 * occurrences, set the property <em>active</em> for each occurrence,
	 * which has not been logically deleted.
	 * 
	 * @param pageId
	 *        Id of the page to be activated or deactivated
	 * @param isActive
	 *        Flag indicating whether the page is to become active or inactive.
	 */
	public void activatePage(String pageId, boolean isActive)
	{
		for (WizardPage page : pages)
			if (page.getId().equals(pageId))
				page.setActive(isActive);
	}

	/**
	 * This method is invoked to ensure that the <em>rendered</em> attribute
	 * of each page is consistent within the page hierarchy. <br>
	 * Specifically, no page may be displayed unless the entire chain of its
	 * parent pages are visible.
	 */
	public void onActivationComplete()
	{
		// Initially, set value of each page's rendered attribute
		// to match that of active.
		for (WizardPage page : pages)
			page.setRendered(page.isActive());

		// Augment value of the rendered attribute for each page
		// based on the state of page hierarchy.
		for (WizardPage page : pages)
		{
			if (!page.isRendered())
				hideChildren(page);
		}
	}

	/**
	 * If a page is hidden, then make sure that all of it's children are hidden
	 * as well, since no page cannot be displayed unless all of its superior
	 * pages are visible.
	 * 
	 * @param page
	 *        The root page of the subtree of pages, which are being
	 *        deactivated.
	 */
	private void hideChildren(WizardPage page)
	{
		// Do not render any of the occurrences of this page
		String pageId = page.getId();
		for (WizardPage eachPage : pages)
			if (eachPage.getId().equals(pageId))
				page.setRendered(false);

		// Make sure that this page's entire tree of children are not active
		Set<WizardPage> children = hierarchyMap.get(page);
		if (children != null)
			for (WizardPage child : children)
				hideChildren(child);
	}
	
	/**
	 * Use this method to dynamically override default contents of 
	 * the label associated with a wizard page.
	 * 
	 * @param pageId
	 *        Id of the page, whose label is to be
	 *        
	 * @param label
	 *        New label to be displayed for the page indicated 
	 *        by <em>pageId</em>.
	 */
	public void setPageLabel(String pageId, String label)
	{
		for (WizardPage page : pages)
		{
			if (page.getId().equals(pageId))
			{
				page.setLabel(label);
				break;
			}
		}
	}

	/**
	 * Render the wizard navigation tree.
	 */
	public String render()
	{
		StringBuffer sb = new StringBuffer();

		sb.append("<ul>");
		for (int i = 0; i < pages.size(); i++)
		{
			WizardPage page = pages.get(i);

			// make sure page is rendered
			if (!page.isRendered())
				continue;

			// Label corresponding to each child page label will be indented by
			// this number of pixels.
			int pageLevel = page.getLevel();
			int indentSize = 15 * pageLevel;

			// In addition to indentation, use a level-specific bullet
			// character.
			String bullet = "";
			if (pageLevel > 2)
				bullet = "&middot;";
			else if (pageLevel > 1)
				bullet = "&bull;";
			else if (pageLevel > 0)
				bullet = "&rarr;";

			// check to see if this page is selected
			if (page.getId().equalsIgnoreCase(selectedPage.getId()) && page.getOccurrenceNbr() == selectedPage.getOccurrenceNbr())
			{
				sb.append("  <li class=\"selected\"><a href=\"#\" onclick=\"document.getElementById('selectedPageId').value='");
				sb.append(page.getId());
				sb.append("';document.getElementById('selectedPageOccurrenceNbr').value='");
				sb.append(page.getOccurrenceNbr());
				sb.append("';document.getElementById('hiddenWizardLink').click()\">");

				if (pageLevel > 0)
				{
					sb.append("<img src=\"");
					sb.append(FacesUtils.getWebContext());
					sb.append("/images/clearpixel.gif\" width=\"");
					sb.append(indentSize);
					sb.append("px\" height=\"1\" border=\"0\" />");
					sb.append(bullet);
					sb.append("&nbsp;");
				}

				sb.append(page.getLabel());
				sb.append("</a></li>");
			}
			else
			{
				sb.append("  <li><a href=\"#\" onclick=\"document.getElementById('selectedPageId').value='");
				sb.append(page.getId());
				sb.append("';document.getElementById('selectedPageOccurrenceNbr').value='");
				sb.append(page.getOccurrenceNbr());
				sb.append("';document.getElementById('hiddenWizardLink').click()\">");

				if (pageLevel > 0)
				{
					sb.append("<img src=\"");
					sb.append(FacesUtils.getWebContext());
					sb.append("/images/clearpixel.gif\" width=\"");
					sb.append(indentSize);
					sb.append("px\" height=\"1\" border=\"0\" />");
					sb.append(bullet);
					sb.append("&nbsp;");
				}

				sb.append(page.getLabel());
				sb.append("</a></li>");
			}
		}
		sb.append("</ul>");

		return sb.toString();
	}
}
