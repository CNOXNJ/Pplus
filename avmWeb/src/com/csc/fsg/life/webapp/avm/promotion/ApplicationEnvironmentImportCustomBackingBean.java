package com.csc.fsg.life.webapp.avm.promotion;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.context.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.tools.xml.simple.*;
import com.csc.fsg.life.webapp.util.*;


/**
 * The custom bean supporting Application/Environment import pages.
 */
public class ApplicationEnvironmentImportCustomBackingBean
	extends ApplicationEnvironmentImportBackingBean
{
	private FacesErrorUtil errorUtil = null;
	private AvmApplicationConfigBean avmApplicationConfigBean;

	/**
	 * Constructor
	 */
	public ApplicationEnvironmentImportCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.promotion.ApplicationEnvironmentImportCustom");
	}

	/**
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();

		UserContext context = getUserContext();
		String environmentKey = context.getAvmEnvironmentKey();
		if (environmentKey != null && environmentKey.equals(BASE_ENV_KEY))
			setIsTargetBaseEnvironment("Y");
		else
			setIsTargetBaseEnvironment("N");
	}

	/**
	 * Set value of avmApplicationConfigBean.
	 * 
	 * @param avmApplicationConfigBean
	 *            The new value of avmApplicationConfigBean.
	 */
	public void setAvmApplicationConfigBean(AvmApplicationConfigBean avmApplicationConfigBean)
	{
		this.avmApplicationConfigBean = avmApplicationConfigBean;
	}

	/**
	 * Return list of options to use for the importFileNameOptions dropdown.
	 * 
	 * @return List The list of options.
	 */
	public List getImportFileNameOptions()
	{
		List importFileNames = new ArrayList();

		String importDirectory = avmApplicationConfigBean.getImportExportLocation();
		if (importDirectory == null || importDirectory.trim().length() == 0)
		{
			errorUtil.addBundleMessage("unknown_import_location");
			return importFileNames;
		}

		importFileNames.add("");

		File importDirectoryFile = new File(importDirectory);
		if (importDirectoryFile.exists())
		{
			File[] availableImportFiles = importDirectoryFile.listFiles();
			for (int i = 0; i < availableImportFiles.length; i++)
			{
				File importFile = availableImportFiles[i];
				if (importFile.isFile())
					importFileNames.add(importFile.getName());
			}
		}

		List options = SelectHelper.setUpSelectItem(importFileNames);
		return options;
	}

	/**
	 * Respond to click on the Review Import button.
	 * 
	 * @return String Used for navigation.
	 */
	public String reviewImport()
	{
		if (importFileName.trim().length() == 0)
		{
			errorUtil.addBundleMessage("unknown_file_name");
			return "FAILURE";
		}

		ApplicationEnvironmentImportModel model = null;
		try
		{
			ServiceParam param = buildServiceParam();

			model = (ApplicationEnvironmentImportModel) getBean("applicationEnvironmentImportModel");
			UserContext context = getUserContext();
			model.setImportLocation(avmApplicationConfigBean.getImportExportLocation());
			model.setApplicationKey(context.getAvmApplicationKey());
			model.setEnvironmentKey(context.getAvmEnvironmentKey());
			model.setImportFileName(importFileName);
			model = getApplicationEnvironmentImportService().reviewImport(param, model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
		}
		catch (SimpleXMLException e)
		{
			errorUtil.addBundleMessage("invalid_file_contents");
		}
		catch (BusinessException e)
		{
			model = (ApplicationEnvironmentImportModel) getBean("applicationEnvironmentImportModel");
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			model = (ApplicationEnvironmentImportModel) getBean("applicationEnvironmentImportModel");
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}
		finally
		{
			setApplicationEnvironmentImportModel(model);
		}

		return "REVIEW_IMPORT";
	}

	/**
	 * Respond to click on the Import button.
	 * 
	 * @return String Used for navigation.
	 */
	public String importValues()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			ApplicationEnvironmentImportModel model = getApplicationEnvironmentImportModel();
			getApplicationEnvironmentImportService().importData(param, model);

			// Import processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (SimpleXMLException e)
		{
			errorUtil.addBundleMessage("invalid_file_contents");
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		return "IMPORT_COMPLETE";
	}

	/**
	 * Respond to click on the Cancel button on the Import Review page.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancelReview()
	{
		return "IMPORT_INFORMATION";
	}
}