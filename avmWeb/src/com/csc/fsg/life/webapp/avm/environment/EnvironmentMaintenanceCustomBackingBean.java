package com.csc.fsg.life.webapp.avm.environment;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.conseco.commStmt.CommStmt;
import com.conseco.commStmt.CommStmtTimer;
import com.conseco.commStmt.PlanDescriptionDAO;
import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/**
   Basic backing bean for the PageMaintenance event.
**/
public class EnvironmentMaintenanceCustomBackingBean 
    extends EnvironmentMaintenanceBackingBean 
    implements LifeInitBean 
{	
	// the mode to use - ADD or UPDATE
	private String mode = null;
	private static String MODE_ADD = "add";
	private static String MODE_UPDATE = "update";
	
	// should the results table be refreshed?
	private boolean refreshResults = true;
// SHK
	private FacesErrorUtil errorUtil = null;
	private static SimpleDateFormat dateFormat = new SimpleDateFormat(" yyyy-MM-dd HH:mm a");
// SHK
   	/**
	   Lifecycle method used to initialize any beans prior to
	   page load.
	   @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (refreshResults)
			viewResults();
		
		if (isInitialized())
			return;
		
		super.init();
// SHK
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.environment.EnvironmentMaintenanceCustom");
// SHK
		clearSummary();
	}
	
	public String viewResults()
	{
		AvenvModel model = (AvenvModel)getBean("avenvModel");	
		environmentIndex = getEnvironmentMaintenanceService().fetchEnvironments(buildServiceParam(), model);
		refreshResults = false;
		// refresh page
		return null;
	}
	
	public boolean isAddMode()
	{
		return mode.equalsIgnoreCase(MODE_ADD);
	}
	
	public boolean isUpdateMode()
	{
		return mode.equalsIgnoreCase(MODE_UPDATE);
	}
	
	public String cancel()
	{
		refreshResults = true;
		return "INDEX";
	}
	
	public String addEnvironment()
	{
		// get new instance of AvenvModel
		avenvModel = (AvenvModel)getBean("avenvModel");
		setEnvironmentIndexSelectedRows("");
		mode = MODE_ADD;
		
		return "ADD";
	}
	
	public String updateEnvironment()
	{
		// get new instance of AvenvModel
		avenvModel = getEnvironmentIndexSelectedObject();
		mode = MODE_UPDATE;
		
		return "UPDATE";
	}
	
	/**
	 * Process button was clicked, so update or insert the Environment.
	 */
	public String process()
	{
		try {
			avenvModel.setLstChangedBy(getUserContext().getUserId8().toUpperCase());
			if (isUpdateMode())
				return update();
			else
				return add();
		} catch(Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		return null;
	}
	
	/**
	 * Add a new Environment.
	 * 
	 * @return String Used for navigation.
	 */
	private String add()
	{
		try	{
			getEnvironmentMaintenanceService().add(buildServiceParam(), avenvModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		return "INDEX";
	}
	
	/**
	 * Add a new Environment.
	 * 
	 * @return String Used for navigation.
	 */
	private String update()
	{
		try	{
			getEnvironmentMaintenanceService().update(buildServiceParam(), avenvModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		return "INDEX";
	}
	
	/**
	 * Delete the Environment.
	 * 
	 * @return String Used for navigation.
	 */
	public String delete()
	{
		try	{
			getEnvironmentMaintenanceService().delete(buildServiceParam(), avenvModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		setEnvironmentIndexSelectedRows("");
		
		return "INDEX";
	}
// SHK
	public String commStmtUtilities() {
		setRunningTxtFile(false);
		setFileNetDirectory(false);
		setItPrintDirectory(false);
		setBizlinkDirectory(false);
		setOutputDirectory(false);
		setInputDirectory(false);
		setInputAML(false);
		setInputPPSDone(false);
		setInputDSSCDone(false);
		setInputDSSSDone(false);
		setInputPPS(false);
		setInputDSSC(false);
		setInputDSSS(false);
		setRenameAMLFiles(false);
		setRunningAML(false);
		setDeleteFlag(false);
		setListFlag(true);
		setCountFlag(false);
		setTimerFlag(false);
		setFilesList("");
		return "COMMSTMT";
	}

	public String processCleanup() {
		boolean noneSelected = true;
		StringBuffer buf = new StringBuffer();

		if (getRunningTxtFile()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getOutputDirectory() + File.separator + "running.txt");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getOutputDirectory() + File.separator + "running.txt", true, false));
			}
			setRunningTxtFile(false);
		}
		if (getFileNetDirectory()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getOutputDirectory() + File.separator + "FileNet");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getOutputDirectory() + File.separator + "FileNet", false, getCountFlag()));
			}
			setFileNetDirectory(false);
		}
		if (getItPrintDirectory()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getOutputDirectory() + File.separator + "ITPrint");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getOutputDirectory() + File.separator + "ITPrint", false, getCountFlag()));
			}
			setItPrintDirectory(false);
		}
		if (getBizlinkDirectory()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getOutputDirectory() + File.separator + "Bizlink");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getOutputDirectory() + File.separator + "Bizlink", false, getCountFlag()));
			}
			setBizlinkDirectory(false);
		}
		if (getOutputDirectory()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getOutputDirectory());
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getOutputDirectory(), false, getCountFlag()));
			}
			setOutputDirectory(false);
		}
		if (getInputDirectory()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory());
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory(), true, false));
			}
			setInputDirectory(false);
		}
		if (getInputAML()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory(), ".aml");
				this.deleteFile(CommStmt.getInputDirectory(), ".xls");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory(), ".aml", true, false));
				buf.append(this.listFiles(CommStmt.getInputDirectory(), ".xls", true, false));
				buf.append(this.listFiles(CommStmt.getInputDirectory() + File.separator + "amlrunning.txt", true, false));
			}
			setInputAML(false);
		}

		if (getInputPPSDone()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory() + File.separator + "pps.done.txt");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory() + File.separator + "pps.done.txt", true, false));
			}
			setInputPPSDone(false);
		}
		if (getInputDSSCDone()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory() + File.separator + "dss.done.txt");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory() + File.separator + "dss.done.txt", true, false));
			}
			setInputDSSCDone(false);
		}
		if (getInputDSSSDone()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory() + File.separator + "dsv.done.txt");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory() + File.separator + "dsv.done.txt", true, false));
			}
			setInputDSSSDone(false);
		}
		if (getInputPPS()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory(), "pps");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory(), "pps", true, false));
			}
			setInputPPS(false);
		}
		if (getInputDSSC()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory(), "dss");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory(), "dss", true, false));
			}
			setInputDSSC(false);
		}
		if (getInputDSSS()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory(), "dsv");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory(), "dsv", true, false));
			}
			setInputDSSS(false);
		}

		if (getRenameAMLFiles()) {
			noneSelected = false;
			this.renameFile(CommStmt.getInputDirectory() + File.separator, "aml", "xls");
			setRenameAMLFiles(false);
		}
		if (getRunningAML()) {
			noneSelected = false;
			if (getDeleteFlag()) {
				this.deleteFile(CommStmt.getInputDirectory() + File.separator + "amlrunning.txt");
			} else if (getListFlag()) {
				buf.append(this.listFiles(CommStmt.getInputDirectory() + File.separator + "amlrunning.txt", true, false));
			}
			setRunningAML(false);
		}
		if (getTimerFlag()) {
			noneSelected = false;
			buf.append("Timer set:");
			buf.append(CommStmtTimer.timerSet());
			buf.append(".");
			setTimerFlag(false);
		}

		if (noneSelected) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("nothing_selected"));
		}

		String fileList = buf.toString();
		if (fileList.length() > 1000) {
			fileList = fileList.substring(0, 990) + "\r\n...";
		}
		setFilesList(fileList);
		return "COMMSTMT";
	}

	public void deleteFile(String fileName) {
		try {
			File file = new File(fileName);
			if (file.exists()) {
				if (file.isDirectory()) {
					String[] fileList = file.list();
					for (int i = 0; i < fileList.length; i++) {
						this.deleteFile(fileName + File.separator + fileList[i]);
					}
				}
				if (!file.delete()) {
					System.out.println("File Delete failed: " + fileName + ".");
				}
			}
		} catch (Throwable t) {
			System.out.println("File Delete abended: " + fileName + ".");
			t.printStackTrace();
		}
	}

	public void deleteFile(String fileName, String fileType) {
		try {
			File file = new File(fileName);
			if (file.exists()) {
				if (file.isDirectory()) {
					String[] fileList = file.list();
					for (int i = 0; i < fileList.length; i++) {
						this.deleteFile(fileName + File.separator + fileList[i], fileType);
					}
				} else {
					String filePrefix = fileName.substring(0, 3);
					try {
						int ix = fileName.lastIndexOf(File.separator);
						if ((ix >= 0) && ((ix + 3) < fileName.length())) {
							filePrefix = fileName.substring(ix + 1, ix + 4);
						}
					} catch (Throwable t) {
						// do nothing as the prefix will have to be used as is
					}
					if (fileName.substring(fileName.length() - 4).equalsIgnoreCase(fileType)
					 || filePrefix.equalsIgnoreCase(fileType)) {
						if (!file.delete()) {
							System.out.println("File Delete failed: " + fileName + ".");
						}
					}
				}
			}
		} catch (Throwable t) {
			System.out.println("File Delete abended: " + fileName + ".");
			t.printStackTrace();
		}
	}

	public void renameFile(String directory, String oldExtension, String newExtension) {
		try {
			File file = new File(directory);
			if ((file.exists()) && (file.isDirectory())) {
				String[] fileList = file.list();
				for (int i = 0; i < fileList.length; i++) {
					int len = fileList[i].length();
					String fileExtension = fileList[i].substring(len - 3, len);
					if (fileExtension.equalsIgnoreCase(oldExtension)) {
						// copy the old file to the new file
						FileChannel in = new FileInputStream(directory + File.separator + fileList[i]).getChannel();
						FileChannel out = new FileOutputStream(directory + File.separator + fileList[i].substring(0, len - 3) + newExtension).getChannel();
						in.transferTo(0, in.size(), out);
						in.close();
						out.close();

						// then delete the old file
						File oldFile = new File(directory + File.separator + fileList[i]);
						oldFile.delete();
					}
				}
			}
		} catch (Throwable t) {
			System.out.println("File List abended: " + directory + ".");
			t.printStackTrace();
		}
	}

	public String listFiles(String fileName, String fileType, boolean dateTime, boolean countFlag) {
		StringBuffer buf = new StringBuffer();

		try {
			File file = new File(fileName);
			if (file.exists()) {
				if (file.isDirectory()) {
					String[] fileList = file.list();
					if (countFlag) {
						buf.append(fileName);
						buf.append(" ");
						buf.append(fileList.length);
						buf.append(".\r\n");
					}

					for (int i = 0; i < fileList.length; i++) {
						if (!countFlag) {
							buf.append("\r\n");
						}
						buf.append(this.listFiles(fileName + File.separator + fileList[i], fileType, dateTime, countFlag));
						if (buf.toString().trim().length() > 1000) {
							break;
						}
					}
				} else {
					String filePrefix = fileName.substring(0, 3);
					try {
						int ix = fileName.lastIndexOf(File.separator);
						if ((ix >= 0) && ((ix + 3) < fileName.length())) {
							filePrefix = fileName.substring(ix + 1, ix + 4);
						}
					} catch (Throwable t) {
						// do nothing as the prefix will have to be used as is
					}
					if (fileName.substring(fileName.length() - 4).equalsIgnoreCase(fileType)
					 || filePrefix.equalsIgnoreCase(fileType)) {
						if (!countFlag) {
							buf.append(fileName);
							if (dateTime) {
								Date date = new Date(file.lastModified());
								buf.append(dateFormat.format(date));
							}
						}
					}
				}
			}
		} catch (Throwable t) {
			System.out.println("File List abended: " + fileName + ".");
			t.printStackTrace();
		}

		return buf.toString().trim();
	}

	public String listFiles(String fileName, boolean dateTime, boolean countFlag) {
		StringBuffer buf = new StringBuffer();

		try {
			File file = new File(fileName);
			if (file.exists()) {
				if (file.isDirectory()) {
					String[] fileList = file.list();
					if (countFlag) {
						buf.append(fileName);
						buf.append(" ");
						buf.append(fileList.length);
						buf.append(".\r\n");
					}

					for (int i = 0; i < fileList.length; i++) {
						if (!countFlag) {
							buf.append("\r\n");
						}
						buf.append(this.listFiles(fileName + File.separator + fileList[i], dateTime, countFlag));
						if (buf.toString().trim().length() > 1000) {
							break;
						}
					}
				} else {
					if (!countFlag) {
						buf.append(fileName);
						if (dateTime) {
							Date date = new Date(file.lastModified());
							buf.append(dateFormat.format(date));
						}
					}
				}
			}
		} catch (Throwable t) {
			System.out.println("File List abended: " + fileName + ".");
			t.printStackTrace();
		}

		return buf.toString().trim();
	}
// SHK
}