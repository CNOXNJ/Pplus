package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH860, ENH855 */

/**
 */
public class PageHandler extends AbstractTagHandler implements TagHandler {

	public PageHandler(ParserHandlerFactory factory) {
		super(factory);
	}

	protected PageSpec createPageSpec(Element tag, PresentationSpec pspec) {
		return new PageSpec(getRequiredValue(tag, "title"));
	}

	public void handle(Element tag, Object userData) throws ParseException {
		PresentationSpec pspec = (PresentationSpec) userData;

		PageSpec page = createPageSpec(tag, pspec);
		page.setHasDynamicTitle(getOptionalBooleanValue(tag, "dynamic.title",
				false));

		// Default page id is usecase id for page1, else "<usecase_id>_page#"
		String ucid = ((UseCaseSpec) pspec.getRoot()).getId();
		int pageNum = pspec.addPage(page);
		String id = getOptionalValue(tag, "id");
		if (id == null || id.equals("")) {
			if (pageNum == 1)
				page.setId(ucid);
			else
				page.setId(ucid + "Page" + pageNum);
		} else
			page.setId(id);

		// page display
		String display = getOptionalValue(tag, "display");
		if (display != null && !display.equals(""))
			page.setDisplay(display);

		// page display trigger
		String displayTrigger = getOptionalValue(tag, "display.trigger");
		if (displayTrigger != null && !displayTrigger.equals("")) {
			if (page.isDisplayConditional())
				page.setDisplayTrigger(displayTrigger);
			else
				System.out.println("   Warning: page " + page.getId()
						+ " has attribute display.trigger, "
						+ "but display is not conditional; "
						+ "display.trigger will be ignored.");
		}
		
		// focus
        String focus = getOptionalValue(tag, "focus");
        if (focus != null && !focus.equals(""))
            page.setFocus(focus);
        
		// page custom init code
		String customInit = getOptionalValue(tag, "custom.init.code");
		if (customInit != null && !customInit.equals(""))
			page.setCustomInitCode(customInit);

		page.setSubmit(getOptionalBooleanValue(tag, "submit", false));
		page.setRepeat(getOptionalBooleanValue(tag, "repeat", false));
		page.setReset(getOptionalBooleanValue(tag, "reset", false));
		page.setOverride(getOptionalBooleanValue(tag, "override", false));
		page.setRealTime(getOptionalBooleanValue(tag, "realtime", false));
		page.setPend(getOptionalBooleanValue(tag, "pend", false));
		page.setRemoveRestrict(getOptionalBooleanValue(tag, "remove.restrict",
				false));

		String suspend = getOptionalValue(tag, "remove.suspend");
		if ((suspend == null) || (suspend.trim().length() == 0)
				|| (suspend.equalsIgnoreCase("n")))
			page.setRemoveSuspend(false);
		else {
			page.setRemoveSuspend(true);
			List codes = page.getRemoveSuspendCode();
			String suspendLc = suspend.toLowerCase();
			if (suspendLc.startsWith("y-if-")) {
				suspend = suspend.substring(suspend.lastIndexOf("-") + 1,
						suspend.length());
				for (int i = 0; i < suspend.length(); i++)
					codes.add("" + suspend.charAt(i));
			}
		}

		page.setInhibitConfirm(getOptionalBooleanValue(tag, "inhibit.confirm",
				false));
		page.setWidth(getOptionalValue(tag, "width"));

		String sLevel = getOptionalValue(tag, "wizard.level"); // 0|1|...|4
		if (sLevel != null) {
			try {
				page.setLevel(Integer.parseInt(sLevel));
			} catch (Exception e) {
			}
		}

		page.setMultipleInstancesAllowed(getOptionalBooleanValue(tag, "multiple.occurrences", false));
		page.setTransferPage(getOptionalBooleanValue(tag, "transfer.page", false));
		
		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("dev.details.page", getHandler(tag.getTagName(),
				"dev.details.page", new PageDevDetailsHandler(
						getParserFactory())));
		map.put("pgroup", getHandler(tag.getTagName(), "pgroup",
				new PresentationGroupHandler(getParserFactory())));
		map.put("pcomponent", getHandler(tag.getTagName(), "pcomponent",
				new PresentationComponentHandler(getParserFactory())));
		map.put("standard.buttons", getHandler(tag.getTagName(),
				"standard.buttons", new StandardButtonHandler(
						getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, page);
		visitor.visit();
	}
}
