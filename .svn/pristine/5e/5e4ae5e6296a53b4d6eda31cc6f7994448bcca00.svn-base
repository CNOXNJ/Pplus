package com.csc.fsg.life.webapp.pplus.batchevent;

import static com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustomBackingBean.*;

import java.util.*;

import org.springframework.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * This class serves as the backing bean used to support the Batch Events Index
 * page.
 */
public class BatchEventsIndexCustomBackingBean
	extends BatchEventsIndexBackingBean
{
	private static final long serialVersionUID = 7489349202934239861L;

	private FacesErrorUtil errorUtil = null;

	/**
	 * Constructor
	 */
	public BatchEventsIndexCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.batchevent.BatchEventsIndexCustom");
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		setInitialized(true);
		inquire();
	}

	/**
	 * Retrieve the list of Batch Events for the current user, and use it to
	 * populate the index table.
	 */
	@SuppressWarnings("unchecked")
	private void inquire()
	{
		batchEventsIndexPresentation.clear();

		ServiceParam param = buildServiceParam();
		BatchEventsIndexService service = getBatchEventsIndexService();

		try
		{
			List<XgreposModel> indexRows = service.getCurrentUsersBatchEvents(param);
			for (XgreposModel indexRow : indexRows)
			{
				int percentageComplete = service.getBatchEventProgressReport(param, new BatchId(indexRow.getMessageKey()));
				batchEventsIndexPresentation.add(new BatchEventsIndexPresentation(indexRow, new Double(percentageComplete)));
			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Respond to a click on the <em>View Details</em> button, by navigating to
	 * the applicable detail page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String viewBatchEventDetails()
	{
		BatchEventsIndexPresentation selectedRow = getBatchEventsIndexPresentationSelectedObject();
		if (selectedRow == null)
		{
			errorUtil.addBundleMessage("row_selection_required");
			return null;
		}

		String batchOrigin = selectedRow.getBatchOrigin();
		if (StringUtils.hasText(batchOrigin))
		{
			if (batchOrigin.trim().equals(CsvImportService.EVENT_ID))
				return navigateToCsvImportPage(selectedRow);
		}

		errorUtil.addBundleMessage("unknown_batch_event");
		return null;
	}

	private String navigateToCsvImportPage(BatchEventsIndexPresentation selectedRow)
	{
		// This parameter map is used to trigger reporting on status of a
		// specific Batch Event.
		Map<String, Object> paramMap = new HashMap<String, Object>();
		paramMap.put(IS_NAVIGATING_DIRECTLY_TO_REPORTS_KEY, Boolean.TRUE);
		paramMap.put(DIRECT_NAVIGATION_EVENT_BATCH_ID_KEY, selectedRow.getBatchId());
		bindParametersMap(paramMap);

		// Activate navigation tab corresponding to the detail page, and
		// navigate there.
		FacesUtils.setRequestAttribute("selectedNavItem", "CsvImport_ID");
		return "CSV_IMPORT_REPORT";
	}

	/**
	 * Respond to a click on the <em>Cancel Event</em> button, canceling the
	 * corresponding Batch Event.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String cancelBatchEvent()
	{
		BatchEventsIndexPresentation selectedRow = getBatchEventsIndexPresentationSelectedObject();
		if (selectedRow == null)
		{
			errorUtil.addBundleMessage("row_selection_required");
			return null;
		}

		ServiceParam param = buildServiceParam();
		BatchEventsIndexService service = getBatchEventsIndexService();

		try
		{
			service.cancelRemainingBatchEvent(param, selectedRow.getBatchId());
			refreshBatchEventList();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}

		return null;
	}

	/**
	 * Respond to a click on the <em>Mark as Received</em> button, by marking
	 * the selected Batch Event as received.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String markBatchEventAsReceived()
	{
		BatchEventsIndexPresentation selectedRow = getBatchEventsIndexPresentationSelectedObject();
		if (selectedRow == null)
		{
			errorUtil.addBundleMessage("row_selection_required");
			return null;
		}

		ServiceParam param = buildServiceParam();
		BatchEventsIndexService service = getBatchEventsIndexService();

		try
		{
			service.indicateBatchEventResponseReceived(param, selectedRow.getBatchId());
			refreshBatchEventList();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}

		return null;
	}

	/**
	 * Respond to a click on the <em>Refresh</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String refreshBatchEventList()
	{
		batchEventsIndexPresentationClearSelectedRows(null);
		getBatchEventsIndexPresentationData().setFirst(0);
		inquire();
		return null;
	}
}