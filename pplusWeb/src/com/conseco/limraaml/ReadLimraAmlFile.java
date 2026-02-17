package com.conseco.limraaml;

import java.io.BufferedReader;
import java.io.FileReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

public class ReadLimraAmlFile {
    private int insertCount = 0, updateCount = 0, sameDataCount = 0;

    public void readExcelFile(String fileName, String path) throws Throwable {
    	BufferedReader wb = null;
		try {
			/*InputStream file = new FileInputStream(fileName);
			Workbook wb = Workbook.getWorkbook(file);
			Sheet sheet = wb.getSheet(0);
			Cell[] row;*/
			wb=new BufferedReader(new FileReader(fileName));
			
			String line;
			int currentRow=0;
		    String limraId, taxId1, taxId2, courseId;
		    Date statusDate;
		    int readCount = 0, skipDateCount = 0, skipCourseCount = 0, skipAgentCount = 0, writeCount = 0, writeCount1 = 0, writeCount2 = 0;

			// skip the first row as it is a header and read all of the remaining rows
		    while((line=wb.readLine())!=null){
		    	if(currentRow==0){
		    		currentRow++;
		    		continue;
		    	}
			//for (int rowIx = 1; rowIx < sheet.getRows(); rowIx++) {
		    	currentRow++;
				//row = sheet.getRow(rowIx);
		    	String[] row=line.split(",");
				readCount++;

			    /*limraId = row[6].getContents().toUpperCase();
			    taxId1 = row[7].getContents().toUpperCase();
			    taxId2 = row[8].getContents().toUpperCase();
			    courseId = row[13].getContents();*/
			    limraId = row[6].toUpperCase();//;login id
			    System.out.println("limraId: "+limraId);
			    taxId1 = row[7].toUpperCase();//optioal1
			    System.out.println("taxId1/optioal1: "+taxId1);
			    taxId2 = row[8].toUpperCase();//optional2
			    System.out.println("taxId2/optioal1: "+taxId2);
			    courseId = row[13];//37321 change- course id index changed  from 11 to 13 //progress status
			    System.out.println("courseId/progress status: "+courseId);
			    try {
				    //statusDate = ((DateCell) row[14]).getDate();
			    	statusDate = getCurrDate(row[14]);//37321 change- Status Date index changed  from 12 to 14 //status date
			    	System.out.println("statusDate: "+statusDate);
			    }
			    catch (Throwable t) {
			    	// default to skip the record if there is no last access date
			    	statusDate = null;
			    	skipDateCount++;
			    }
				if (statusDate != null) {
					int ix = courseId.indexOf("Completed");//37321 change- course id value changed to contain only Completed string
					if (ix < 0) {
						skipCourseCount++;
					} else {
						try {
							if (writeableTaxId(taxId1)) {
								writeLimraRecord(limraId, taxId1, statusDate);
								writeCount1++;
							} else {
								skipAgentCount++;
							}
							if (writeableTaxId(taxId2)) {
								writeLimraRecord(limraId, taxId2, statusDate);
								writeCount2++;
							} else {
								skipAgentCount++;
							}
							writeCount++;
						}
					    catch (Throwable t) {
							System.err.println("LimraAml: error writing to database:" + t.getMessage());
							t.printStackTrace();
							throw new Exception("LimraAml: error writing to database.");
					    }
					}
				}
			}
			//file.close();

			System.out.println("LimraAml: records read: " + readCount + ".");
			System.out.println("LimraAml: records skipped Date: " + skipDateCount + ".");
			System.out.println("LimraAml: records skipped Course: " + skipCourseCount + ".");
			System.out.println("LimraAml: records skipped Agent: " + skipAgentCount + ".");
			System.out.println("LimraAml: records write: " + writeCount + ".");
			System.out.println("LimraAml.");
			System.out.println("LimraAml: records write tax-id 1: " + writeCount1 + ".");
			System.out.println("LimraAml: records write tax-id 2: " + writeCount2 + ".");
			System.out.println("LimraAml.");
			System.out.println("LimraAml: records inserted: " + insertCount + ".");
			System.out.println("LimraAml: records updated: " + updateCount + ".");
			System.out.println("LimraAml: records same data: " + sameDataCount + ".");
		}
		catch (Throwable t) {
			System.err.println("LimraAml: file read error:" + fileName + ".");
			System.err.println("LimraAml: " + t.getMessage() + ".");
			t.printStackTrace();
		}finally{
			if(wb!=null){
				wb.close();
			}
		}
	}

	private void writeLimraRecord(String limraId, String taxId, Date statusDate) throws Throwable {
		UserContext context = this.initUserContext();
		LimraAmlDAO dao = new LimraAmlDAOImpl(context);
		LimraAmlModel model = new LimraAmlModelImpl();
		model.init(context);
		model.setTaxAgentId(taxId);
		model.setCourseNumber(limraId);
		model.setLastChangeDate(statusDate);

		// read the record and if not found, do an insert
		LimraAmlModel result = dao.selectByPrimaryKey(model);
		if (result == null) {
			dao.insertLIMRAAML(model);
			insertCount++;
		} else if (result.getLastChangeDate().before(model.getLastChangeDate())) {
			// if found, update only if the status date is newer
			dao.deleteLIMRAAML(result);
			dao.insertLIMRAAML(model);
			updateCount++; 
		} else {
			sameDataCount++;
		}
	}

	private UserContext initUserContext() {
		UserContext context = new PPlusUserContext();
		CommonApplicationConfigBean appConfigContext = CommonApplicationConfigBean.getInstance();
		context.setApplicationEnvironmentBean(appConfigContext.getEnvironment("PPLDEVA"));
		context.setLoggedInEnvironment("PPLDEVA");
		context.setCompanyCode("001");
		return context;
	}

	private boolean writeableTaxId(String taxId) {
		String taxIdTrim = taxId.trim();
		if (taxIdTrim.equals("")) {
			return false;
		}
		if (taxIdTrim.length() < 9) {
			return false;
		}
		return true;
	}
	public Date getCurrDate(String inDate) throws ParseException {
		  String defaultFormat = "yyyy-MM-dd";
		  SimpleDateFormat formatter = new SimpleDateFormat(defaultFormat);
		  return formatter.parse(inDate);
	  }
}
