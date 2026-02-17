package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import org.apache.commons.fileupload.*;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.install.CIFtpDriver;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.*;

/**
 * The Class ManagerServlet.
 */
public class DataSourceServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -5234305254854846350L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/*
	 * (non-Javadoc)
	 * 
     * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#processFormRequest(javax.servlet.http.HttpServletRequest,
     *      javax.servlet.http.HttpServletResponse)
	 */
    public void processFormRequest(HttpServletRequest req, HttpServletResponse res) {

	}

	/*
	 * (non-Javadoc)
	 * 
     * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#processTSVRequest(java.io.BufferedReader,
     *      javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse)
	 */
    public void processTSVRequest(BufferedReader br, HttpServletRequest req, HttpServletResponse res) {

	}

	/*
	 * (non-Javadoc)
	 * 
     * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#doPost(javax.servlet.http.HttpServletRequest,
     *      javax.servlet.http.HttpServletResponse)
	 */
    public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
			DataSourceUtil dsUtil = DataSourceUtil.getInstance(envKey);

			FileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload fileUpload = new ServletFileUpload(factory);
			List list = fileUpload.parseRequest(req);
			Iterator fileItems = list.iterator();
			DataSource model = new DataSource();
			String operation = null;
			String serverFilePath = null;

			String targetDir = null;
			File srcFile = null;
			while (fileItems.hasNext()) {
				FileItem fileItem = (FileItem) fileItems.next();

				String fieldName = fileItem.getFieldName();
				if (fileItem.isFormField()) {
					String value = fileItem.getString();
					if ("system".equals(fieldName)) {
						model.setSystem(value.trim().toUpperCase());
					} else if ("newSystem".equals(fieldName) && value.trim().length() > 0) {
						model.setSystem(value.trim().toUpperCase());
                   } else if ("labelVal".equals(fieldName)) {
						model.setLabel(value);
					} else if ("aliasPath".equals(fieldName)) {
						model.setAliasPath(value);
					} else if ("schemaRoot".equals(fieldName)) {
						model.setSchemaRoot(value);
					} else if ("description".equals(fieldName)) {
						model.setDescription(value);
					} else if ("operation".equals(fieldName)) {
						operation = value;
					}
				} else {
					// Save src copybook file to the Copybooks directory
					String filePath = fileItem.getName();
					String ext = FileUtil.getExtension(filePath);

					// if extension is XSD it is schema otherwise CB
					String dsFileName = FileUtil.getName(filePath);
					String tempDir = null;
					if (Constants.SCHEMA_TYPE.equalsIgnoreCase(ext)) {
						targetDir = env.getSchemasDir() + model.getSystem();
						tempDir = targetDir + File.separator + "temp";
						srcFile = new File(tempDir, dsFileName + Constants.SCHEMA_EXTN);
						model.setDataSource(srcFile.getName());
						model.setType(DataSource.XML_DOC);
					} else {
						targetDir = env.getSourceCopybooksDir() + model.getSystem();
						tempDir = targetDir + File.separator + "temp";
						srcFile = new File(tempDir, dsFileName + Constants.COPYBOOK_EXTN);
						model.setDataSource(dsFileName);
						model.setType(DataSource.COPYBOOK);
					}

					// create dirs if not exist
					FileUtil.createDirs(tempDir);
					fileItem.write(srcFile);
					serverFilePath = srcFile.getAbsolutePath();
				}
			}
			log.debug(model);
            
			String ext = FileUtil.getExtension(serverFilePath);
			boolean isAdd = "Add".equals(operation);
			boolean proceed = false;
			// we need to recreate the actual file name and path of the target DataSource source file.
			String fileExt = null;
			if (Constants.SCHEMA_TYPE.equalsIgnoreCase(ext))
				fileExt = "";
			else
				fileExt = Constants.COPYBOOK_EXTN;
			File existingFile = new File(targetDir, model.getDataSource() + fileExt);

			// in case of adding a DataSource, check that there isn't already another one with the same name
			if (isAdd) {
				if (existingFile.exists())
					res.sendRedirect("../jsp/dataSource.jsp?msg=This Datasource already exists and cannot be added, please use the update option instead.");
				else
					proceed = true;
			}
			// in case of updating a DataSource, check that it is indeed already here
			else {
				if (!existingFile.exists())
					// DataSource is missing, we cannot update it
					res.sendRedirect("../jsp/dataSource.jsp?msg=The new Datasource does not match with the existing Datasource, please add the it instead.");
				else {
					proceed = true;
					// backup the source file prior to the update
					File originalSourceFile = new File(targetDir, model.getDataSource() + fileExt);
					String sourceBackupDir = targetDir + File.separator + "backup";
					FileUtil.createDirs(sourceBackupDir);
					FileUtil.copyTo(originalSourceFile, sourceBackupDir);

					// if this is a copybook, also backup the meta-data file
					if (Constants.COPYBOOK_TYPE.equalsIgnoreCase(ext)) {
						String originalMetaDataDir = env.getCopybookMetaDir() + model.getSystem();
						String metaDataBackupDir = originalMetaDataDir + File.separator + "backup";
						File originalMetaDataFile = new File(originalMetaDataDir, model.getDataSource() + Constants.COPYBOOK_META_EXTN);
						FileUtil.copyTo(originalMetaDataFile, metaDataBackupDir);
					}
				}
			}

			// if all conditions are satisfied, we can go ahead with the add/update
			if (proceed) {
				// If copybook, load it
				if (Constants.COPYBOOK_TYPE.equalsIgnoreCase(ext)) {
					CIFtpDriver driver = new CIFtpDriver(envKey);
					File copybookFile = new File(serverFilePath);
					driver.processCopybookPC(copybookFile, model.getSystem(), model.getLabel(), isAdd);

					String desc = model.getLabel();
					if ((desc == null) || (desc.trim().length() == 0))
						desc = model.getSystem() + "-" + model.getDataSource();
					model.setLabel(desc);
				}
				dsUtil.updateDatasourceXML(model, isAdd);
				FileUtil.copyTo(srcFile, targetDir);
				res.sendRedirect("../jsp/dataSource.jsp?msg=Data source have been loaded successfully.");
			}

		} catch (Throwable e) {
			log.error("Error Adding/Updating datasource", e);
			try {
				res.sendRedirect("../jsp/dataSource.jsp?msg=Error loading data source:" + e.getMessage());
			} catch (IOException e1) {
				log.error("Unable to redirect the request", e1);
			}
		}
	}
}
