package com.csc.fsg.life.pplus.biz.audit;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.dao.bo.BusinessObjectCommand;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.RegModel;
import com.csc.fsg.life.pplus.arch.bo.RegModelImpl;
import com.csc.fsg.life.pplus.arch.dao.RegDAO;
import com.csc.fsg.life.pplus.arch.dao.RegDAOImpl;

public class AuditManager
{
	
    private static RegDAO dao;
    private static boolean shallAudit = true;
    private static final int RECORD_KEY_LENGTH = 100;
    private static final int RECORD_AREA_LENGTH = 6000;
    private static Map<String, String> modelFileMaintCodes = new HashMap<String, String>();
    public final static SimpleDateFormat LOG_DATE_FORMAT = new SimpleDateFormat("yyyyMMdd");
    public final static SimpleDateFormat LOG_TIME_FORMAT = new SimpleDateFormat("HHmmsss");
    
    static {
        try {

            //File Maintenance Code Table
            modelFileMaintCodes.put("TBLNM", "LCD");
            //modelFileMaintCodes.put("AGACCUM", "LAA");
            //modelFileMaintCodes.put("APRS3", "LPR");
            modelFileMaintCodes.put("CREQ", "LRQ");
            modelFileMaintCodes.put("CREQS1", "LRD");
            modelFileMaintCodes.put("DIST", "LDT");
            modelFileMaintCodes.put("DISTS1", "LDL");
            modelFileMaintCodes.put("PRODFA", "LFA");
            modelFileMaintCodes.put("PRODFP", "LFP");
            modelFileMaintCodes.put("PRODREF", "LRF");
        }
        catch (Exception ce) {
            ce.printStackTrace();
        }
    }
    
    public static void audit(String action, 
                             PPlusBaseBusinessObject model) 
        throws DataAccessException
    {
    	
        if (shallAudit
        &&  modelFileMaintCodes.get(model.getTableName()) != null) {
            String fileMaintTrxCd = (String)modelFileMaintCodes.get(model.getTableName());
        	String imageIndicator = " ";
            if (action.equalsIgnoreCase(BusinessObjectCommand.ACTION_INSERT))
                fileMaintTrxCd = fileMaintTrxCd + "A";
            else if (action.equalsIgnoreCase(BusinessObjectCommand.ACTION_UPDATE)) {
                fileMaintTrxCd = fileMaintTrxCd + "C";
                // ONAT want's both the images before and after.
                //writeRegRec((PPlusBaseBusinessObject) model,fileMaintTrxCd,imageIndicator);
				imageIndicator = "A";                            
            }
            else if (action.equalsIgnoreCase(BusinessObjectCommand.ACTION_DELETE))
                fileMaintTrxCd = fileMaintTrxCd + "D";
            else if (action.equalsIgnoreCase("ORIGINAL"))
                fileMaintTrxCd = fileMaintTrxCd + "C";
            
            writeRegRec(model,fileMaintTrxCd,imageIndicator);
        }
    }
    
    public static void writeRegRec(PPlusBaseBusinessObject model,String fileMaintTrxCd,String imageIndicator) 
        throws DataAccessException
    {
    	dao = new RegDAOImpl(model.getUserContext());
    	RegModel auditModel = new RegModelImpl();
        String username = "UNKNOWN";
        try {
        	
            username =model.getUserContext().getUserId().toUpperCase();
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("username error" + username);
        }
        auditModel.setOriginatorCd(username);
        if(username.length()<4){
        	auditModel.setOperId(DAOUtils.getJustifiedString(username, 3));
        }else{
        	auditModel.setOperId(username.substring(0,3));
        }
        auditModel.setTermId("JDBC");
        auditModel.setFileMaintTrxCd(fileMaintTrxCd);
        auditModel.setImageInd(imageIndicator);
        String recordKey = model.primaryKeysToString();
        if (recordKey.trim().length() <= 0) 
            recordKey = model.requiredFieldsToString();
        auditModel.setRecordKey(truncate(recordKey, RECORD_KEY_LENGTH));
        auditModel.setRecordArea(truncate(model.recordAreaToString(), RECORD_AREA_LENGTH));
        java.util.Date date = new java.util.Date();
        auditModel.setLogTime(new Integer(LOG_TIME_FORMAT.format(date)));
        auditModel.setLogDtR(date);
        
        fillNotNullColumns(auditModel);
        dao.insert(auditModel);
    }
    
    private static void fillNotNullColumns(RegModel model)
    {
        if (model.getRecordKey() == null) {
            model.setRecordKey(" ");
        }
        if (model.getFileMaintTrxCd() == null) {
            model.setFileMaintTrxCd(" ");
        }
        if (model.getImageInd() == null) {
            model.setImageInd(" ");
        }
        if (model.getTermId() == null) {
            model.setTermId(" ");
        }
        if (model.getOperId() == null) {
            model.setOperId(" ");
        }
        if (model.getSyncFileInd() == null) {
            model.setSyncFileInd(" ");
        }
    }
    
    private static String truncate(String str, 
                                   int length)
    {
        str = str.trim();
        if (str.length() > length) {
            str = str.substring(0, length - 1);
        }
        return str;
    }
}
