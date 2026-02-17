package com.csc.fsg.life.avm.arch.service;

import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldValidationModel;
import com.csc.fsg.life.avm.arch.bo.AvcacheModel;
import com.csc.fsg.life.avm.arch.bo.AvrngModel;
import com.csc.fsg.life.avm.arch.bo.AvvalModel;
import com.csc.fsg.life.avm.arch.bo.AvvalPresentationModelImpl;
import com.csc.fsg.life.avm.arch.dao.AvalfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvrngDAO;
import com.csc.fsg.life.avm.arch.dao.AvvalDAO;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;

public class FieldMaintenanceServiceImpl 
	extends AvmBusinessService 
	implements FieldMaintenanceService 
{
    // data access objects
    private AvfldDAO avfldDAO = null;
	private AvalfldDAO avalfldDAO = null;
	private AvvalDAO avvalDAO = null;
    private AvrngDAO avrngDAO = null;
    private CacheManager cacheManager = null;
	
    /**
     * Fetch the list of Fields based on the given criteria.
     */
	public List fetchFields(ServiceParam param, AvFieldIndexModel avFieldIndexModel) {

		// set company, product and trx code to null if it is "ALL"
		if (avFieldIndexModel.getCompanyKey() != null && 
				avFieldIndexModel.getCompanyKey().equals(ALL_COMPANY_KEY))
			avFieldIndexModel.setCompanyKey(null);
		if (avFieldIndexModel.getProductKey() != null &&
				avFieldIndexModel.getProductKey().equals(ALL_PRODUCT_KEY))
			avFieldIndexModel.setProductKey(null);
		if (avFieldIndexModel.getTrxCodeKey() != null &&
				avFieldIndexModel.getTrxCodeKey().equals(ALL_TRX_CODE_KEY))
			avFieldIndexModel.setTrxCodeKey(null);

		return avalfldDAO.fetchAvailableFields(avFieldIndexModel);
	}
	
    /**
     * Fetch the list of Allowable Values for the given field key.
     */
	public List fetchAllowableValuesForField(ServiceParam param, String fieldKey) {
		
		AvvalModel avvalModel = (AvvalModel)getBean("avvalModel");
		avvalModel.setFieldKey(fieldKey);
		
		return avvalDAO.selectListFromAVVAL(avvalModel);
	}
    
    /**
     * Fetch the list of Allowable Ranges for the given field key.
     */
    public List fetchAllowableRangesForField(ServiceParam param, String fieldKey) {
        
        AvrngModel avrngModel = (AvrngModel)getBean("avrngModel");
        avrngModel.setFieldKey(fieldKey);
        
        return avrngDAO.selectListFromAVRNG(avrngModel);
    }
	
    /**
     * Fetch the list of fields used for validation of a field add or update.
     */
    public List fetchFieldValidationData(ServiceParam param, AvalfldValidationModel validationModel)
    {
    	return avalfldDAO.selectListForFieldValidation(validationModel);
    }
    
    /**
     * Add a Field to the database.
     */
    public void add(ServiceParam param, AvFieldIndexModel avFieldIndexModel) {
        UserContext userContext = param.getUserContext();
        
        // generate unique key and insert into AVFLD
        String avfldKey = UniqueNumberGenerator.getUniqueNumber("AVFLD");
        avFieldIndexModel.setFieldKey(avfldKey);
        avFieldIndexModel.setLstChangedBy(userContext.getUserId8().toUpperCase());
        avfldDAO.insertAVFLD(avFieldIndexModel);
        
        // build avalfld model and insert into AVALFLD
        AvalfldModel avalfldModel = buildAvalfldModel(avFieldIndexModel);
        avalfldDAO.insertAVALFLD(avalfldModel);
               
        String project = avFieldIndexModel.getProjectId();
        if (avFieldIndexModel.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
            // allowable values - List
            List allowableValues = avFieldIndexModel.getAllowableValues();
            
            for (Iterator itt = allowableValues.iterator();itt.hasNext();) {
                AvvalPresentationModelImpl presModel = (AvvalPresentationModelImpl)itt.next();
                AvvalModel avvalModel = presModel.getAvvalModel();
                String avvalKey = UniqueNumberGenerator.getUniqueNumber("AVVAL");
                avvalModel.setAllvalKey(avvalKey);
                avvalModel.setAllvalProject(project);
                avvalModel.setFieldKey(avFieldIndexModel.getFieldKey());
                avvalModel.setLstChangedBy(userContext.getUserId8().toUpperCase());
                avvalDAO.insertAVVAL(avvalModel);
            }
        } else {
            // allowable values - Range
            List allowableRanges = avFieldIndexModel.getAllowableRanges();
            
            for (Iterator itt = allowableRanges.iterator();itt.hasNext();) {
                AvrngModel avrngModel = (AvrngModel)itt.next();
                String avrngKey = UniqueNumberGenerator.getUniqueNumber("AVRNG");
                avrngModel.setAllrngKey(avrngKey);
                avrngModel.setAllrngProject(project);
                avrngModel.setFieldKey(avFieldIndexModel.getFieldKey());
                avrngModel.setLstChangedBy(userContext.getUserId8().toUpperCase());
                avrngDAO.insertAVRNG(avrngModel);
            }
        }
    }
    
    /**
     * Update the given Field.
     */
    public void update(ServiceParam param, AvFieldIndexModel avFieldIndexModel)
    {
        UserContext userContext = param.getUserContext();
        
        //access cache indicator value
        AvcacheModel avcacheModel = (AvcacheModel)getBean("avcacheModel");
		avcacheModel.setApplKey(AVM_APPL_KEY);
        Integer cacheind = Integer.valueOf(cacheManager.accessNextValue(avcacheModel).toString());
        
        
        // if the model has changed, update both AVFLD and AVALFLD
        if (avFieldIndexModel.hasChanged()) {
            avfldDAO.updateAVFLD(avFieldIndexModel);
            
            AvalfldModel avalfldModel = buildAvalfldModel(avFieldIndexModel);
            avalfldModel.setCacheind(cacheind);
            avalfldDAO.updateAVALFLD(avalfldModel);
        }
        
        String project = avFieldIndexModel.getProjectId();
        if (avFieldIndexModel.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
            // allowable values - List
            List allowableValues = avFieldIndexModel.getAllowableValues();
            for (Iterator itt = allowableValues.iterator();itt.hasNext();) {
                AvvalPresentationModelImpl presModel = (AvvalPresentationModelImpl)itt.next();
                AvvalModel avvalModel = presModel.getAvvalModel();
                
                // determine if an update or insert is needed
                if (avvalModel.hasChanged()) {
                    avvalModel.setAllvalProject(project);
                    avvalModel.setCacheind(cacheind);
                    avvalDAO.updateAVVAL(avvalModel);
                } else if (!avvalModel.isReadFromDB()) {
                    String avvalKey = UniqueNumberGenerator.getUniqueNumber("AVVAL");
                    avvalModel.setAllvalKey(avvalKey);
                    avvalModel.setAllvalProject(project);
                    avvalModel.setCacheind(cacheind);
                    avvalModel.setFieldKey(avFieldIndexModel.getFieldKey());
                    avvalModel.setLstChangedBy(userContext.getUserId8().toUpperCase());
                    avvalDAO.insertAVVAL(avvalModel);
                }
            }
        } else {
            // allowable values - Range
            List allowableRanges = avFieldIndexModel.getAllowableRanges();
            for (Iterator itt = allowableRanges.iterator();itt.hasNext();) {
                AvrngModel avrngModel = (AvrngModel)itt.next();
                // determine if an update or insert is needed
                if (avrngModel.hasChanged()) {
                    avrngModel.setAllrngProject(project);
            		avrngModel.setCacheind(cacheind);
                    avrngDAO.updateAVRNG(avrngModel);
                } else if (!avrngModel.isReadFromDB()) {
                    String avrngKey = UniqueNumberGenerator.getUniqueNumber("AVRNG");
                    avrngModel.setAllrngKey(avrngKey);
                    avrngModel.setAllrngProject(project);
                    avrngModel.setCacheind(cacheind);
                    avrngModel.setFieldKey(avFieldIndexModel.getFieldKey());
                    avrngModel.setLstChangedBy(userContext.getUserId8().toUpperCase());
                    avrngDAO.insertAVRNG(avrngModel);
                }
            }
        }
    }
    
    /**
     * Builds an AvalfldModel object by using the data in the given
     * AvFieldIndexModel object.
     */
    private AvalfldModel buildAvalfldModel(AvFieldIndexModel avFieldIndexModel)
    {
        AvalfldModel avalfldModel = (AvalfldModel)getBean("avalfldModel");
        
        avalfldModel.setApplKey(avFieldIndexModel.getApplKey());
        avalfldModel.setCompanyKey(avFieldIndexModel.getCompanyKey());
        avalfldModel.setEnvrnmntKey(avFieldIndexModel.getEnvrnmntKey());
        avalfldModel.setFieldKey(avFieldIndexModel.getFieldKey());
        avalfldModel.setFieldProject(avFieldIndexModel.getProjectId());
        avalfldModel.setFieldStatus(avFieldIndexModel.getFieldStatus());
        avalfldModel.setLstChangedBy(avFieldIndexModel.getLstChangedBy());
        avalfldModel.setPageKey(avFieldIndexModel.getPageKey());
        avalfldModel.setProduct(avFieldIndexModel.getProductKey());
        avalfldModel.setTrxCode(avFieldIndexModel.getTrxCodeKey());
        
        return avalfldModel;
    }
    
    /**
     * Delete the given Field.
     */
    public void delete(ServiceParam param, AvFieldIndexModel avFieldIndexModel) {
        avfldDAO.deleteAVFLD(avFieldIndexModel);
    }
    
    public void setAvfldDAO(AvfldDAO avfldDAO) {
        this.avfldDAO = avfldDAO;
    }
    
	public void setAvalfldDAO(AvalfldDAO avalfldDAO) {
		this.avalfldDAO = avalfldDAO;
	}
	
	public void setAvvalDAO(AvvalDAO avvalDAO) {
		this.avvalDAO = avvalDAO;
	}

    public void setAvrngDAO(AvrngDAO avrngDAO) {
        this.avrngDAO = avrngDAO;
    }

    public void setCacheManager(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }
}