package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AddrModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Address;
import com.csc.fsg.life.pplus.arch.bo.AddressImpl;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprMprModel;
import com.csc.fsg.life.pplus.arch.bo.AprMprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.arch.dao.AddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AddrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgtccDAO;
import com.csc.fsg.life.pplus.arch.dao.AgtccDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAO;
import com.csc.fsg.life.pplus.arch.dao.AgthistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprMprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContractDAO;
import com.csc.fsg.life.pplus.arch.dao.ContractDAOImpl;


@Service("detailedSearchService")
public class DetailedSearchServiceImpl extends BusinessService
    implements DetailedSearchService
{

	public DetailedSearchServiceImpl() {
		eventId = "E0027";
	}
	/**
	   Find matching Producer.
	**/
	public Producer findProducer(ServiceParam param, Producer request)throws DataAccessException
	{
		
		
		// Setup key fields.
		AprMprModel requestData = new AprMprModelImpl();
		requestData.setCompanyCode(request.getCompanyCode());
		requestData.setAgentId(request.getProducerId());
		
		/**
		 * Get APR and MPR-- JOIN
		 */
		AprMprDAO aprMprDao = new AprMprDAOImpl(param.getUserContext());
		AprMprModel aprMprModel = aprMprDao.selectAgentFromAprMpr(requestData); 

		// Bail if not found.
		if (aprMprModel == null) 
			return null;

		//
		// Get all addresses for this producer.
		//
		AddrModel addrRequestData = new AddrModelImpl();
		addrRequestData.setCompanyCode(aprMprModel.getCompanyCode());
		addrRequestData.setAddressId(aprMprModel.getAgentId());

		// 1 means Agent, 2 Agency .. TODO: handle all types.
		addrRequestData.setRecordType(new Integer(1));
		
		List<AddrModel> addresses = selectListFromADDR(param.getUserContext(), addrRequestData);
		if (addresses == null)
			addresses = new ArrayList<AddrModel>();
		//
		// Get all communication numbers for this producer
		//
		AgtccModel agtccRequestData = new AgtccModelImpl();
		agtccRequestData.setCompanyCode(aprMprModel.getCompanyCode());
		agtccRequestData.setAgentId(aprMprModel.getAgentId());
		List<AgtccModel> numbers = selectListFromAGTCC(param.getUserContext(), agtccRequestData);
		if (numbers == null)
			numbers = new ArrayList<AgtccModel>();
		
		// Build the response.
		Producer responseProducer = new ProducerImpl();
		copyApr(responseProducer, aprMprModel, addresses, numbers);

		return responseProducer;
	}
	
	public List<AgtccModel> selectListFromAGTCC(UserContext context,
			AgtccModel model) {
		return getAgtccDAO(context).selectListFromAGTCC(model);
	}

	private AgtccDAO getAgtccDAO(UserContext context) {
		return (new AgtccDAOImpl(context));
	}

	public List<AddrModel> selectListFromADDR(UserContext context,
			AddrModel model)throws DataAccessException {
		return getAddrDAO(context).selectListFromADDR(model);
	}

	private AddrDAO getAddrDAO(UserContext context) {
		return (new AddrDAOImpl(context));
	}

	/**
	   Copies APR data from AprModel to Producer object.
	**/
	private void copyApr(Producer producer,
						 AprMprModel aprMprModel,						 
						 List<AddrModel> addresses,
						 List<AgtccModel> numbers)
	{
		if (producer == null) return;

		// Copy key fields.
		String companyCode = aprMprModel.getCompanyCode();
		if (companyCode != null)
			producer.setCompanyCode(companyCode.trim());
		producer.setProducerId(aprMprModel.getAgentId());

		// Copy Personal Info
		String firstName = aprMprModel.getFirstName();
		if (firstName != null)
			producer.setFirstName(firstName);
		String middleName = aprMprModel.getMiddleName();
		if (middleName != null)
			producer.setMiddleName(middleName);
		String lastName = aprMprModel.getLastName();
		if (lastName != null)
			producer.setLastName(lastName);
		String nameSuffix = aprMprModel.getNameSuffix();
		if (nameSuffix != null)
			producer.setSuffix(nameSuffix);
		String namePrefix = aprMprModel.getNamePrefix();
		if (namePrefix != null)
			producer.setPrefix(namePrefix);
		String agencyNumber = aprMprModel.getAgencyNumber();
		if(agencyNumber != null)
			producer.setAgencyNumber(agencyNumber);
		String agentStatus = aprMprModel.getAgentStatus();
		if(agentStatus != null)
			producer.setAgentStatus(agentStatus);
		String agentType = aprMprModel.getAgentType();
		if(agentType != null)
			producer.setAgentType(agentType);
		String corporateName = aprMprModel.getCorporateName();
		if (corporateName != null)
			producer.setCorporateName(corporateName);
		producer.setSexCode(aprMprModel.getSexCode());
		String taxId = null;
		String taxSuffix = null;
		if (producer.isCorporation())
		{
			taxId = aprMprModel.getCorpTaxNumber();
			taxSuffix = aprMprModel.getCorpTaxSuffix();
		}
		else
		{
			taxId = aprMprModel.getTaxNumber();
			taxSuffix = aprMprModel.getTaxSuffix();
		}
		producer.setTaxId(taxId);
		producer.setTaxSuffix(taxSuffix);
		String DOB = aprMprModel.getBirthDte();
		if(DOB != null)
			producer.setBirthDate(DateHelper.parseDate(DOB));
		
		String nationalProdNo = aprMprModel.getNationalProdNo();
		if (nationalProdNo != null)
			producer.setNationalProdNo(nationalProdNo);
			
		String mstrAgentId = aprMprModel.getMstrAgentId();
		if (mstrAgentId != null)
			producer.setMstrAgentId(mstrAgentId);
		
		String trxPendingInd = aprMprModel.getTrxPendingInd();
		if (trxPendingInd != null && !trxPendingInd.equals(""))
			producer.setTrxPendingInd(trxPendingInd);
		
		String payNameCode = aprMprModel.getPayNameCode();
		if (payNameCode != null && !payNameCode.equals(""))
			producer.setPayNameCode(payNameCode);
		
		// Copy Addresses.
		List<Address> aList = producer.getAddress();
		for(Iterator<AddrModel> itt = addresses.iterator(); itt.hasNext();)
		{
			AddrModel a = itt.next();
			Address addr = buildAddress(a);
			aList.add(addr);
		}

		// Copy Numbers
		producer.getAgtccModel().addAll(numbers);
	}
	
	private Address buildAddress(AddrModel a)
	{
		AddressImpl addr = new AddressImpl();

		Integer recordType = a.getRecordType();
		if (recordType != null)
			addr.setRecordType(recordType.intValue());
		Integer addressType = a.getAddressType();
		if (addressType != null)
			addr.setAddressType(addressType.intValue());
		addr.setPhysicalRefer(a.getPhysicalRefer());
		addr.setEffectiveDate(a.getEffectiveDate());
		String addressLine1 = a.getAddressLine1();
		if (addressLine1 != null)
			addr.setAddressLine1(addressLine1);
		String addressLine2 = a.getAddressLine2();
		if (addressLine2 != null)
			addr.setAddressLine2(addressLine2);
		String addressLine3 = a.getAddressLine3();
		if (addressLine3 != null)
			addr.setAddressLine3(addressLine3);
		String addressLine4 = a.getAddressLine4();
		if (addressLine4 != null)
			addr.setAddressLine4(addressLine4);

		/*String line5 = a.getAddressLine5();
		if (line5 == null)
			line5 = "";
		else
			line5 = line5.trim();
		if (line5.length() > 30)
		{
			addr.setCity(line5.substring(0, 30).trim());
			addr.setState(line5.substring(30));
		}
		else
		{
			addr.setCity(line5);
		}*/

		if (a.getCityCode() != null)
			addr.setCity(a.getCityCode());
		if (a.getStateCode() != null)
			addr.setState(a.getStateCode());
		
		
		String zip = a.getZipPostalCode();
		if (zip != null)
		{
			addr.setZipPrefix(getZipCode5(zip));
			addr.setZipSuffix(getZipCode4(zip));
		}
		addr.setCountryCode(a.getCountryCode());
		addr.setReferCompCode(a.getReferCompCode());
		addr.setReferAddressId(a.getReferAddressId());
		Integer referRecordType = a.getReferRecordType();
		if (referRecordType != null)
			addr.setReferRecordType(referRecordType.intValue());
		Integer referAddressType = a.getReferAddressType();
		if (referAddressType != null)
			addr.setReferAddressType(referAddressType.intValue());
		
		return addr;
	}

	/**
	   This method returns the 5 digit US zip code.
	   @return the 5 digit US zip code.
	**/
	private String getZipCode5(String zipPostalCode)
	{
		int stop = 0;
		int start = 0;

		if (zipPostalCode != null)
			stop = (zipPostalCode.length() > 5 ? 5 : zipPostalCode.length());

		if (stop > 0)
			return zipPostalCode.substring(start, stop);
		else
			return null;
	}
	
	/**
	 * This method returns the 4 digit US specific zip code.
	 * @return the 4 digit US specific zip code.
	 */
	private String getZipCode4(String zipPostalCode) 
	{
		int stop = 0;
	
		if (zipPostalCode != null)
			stop = (zipPostalCode.length() > 9 ? 9 : zipPostalCode.length());
	
		if (stop > 5)
			return zipPostalCode.substring(5, stop);
		else
			return null;
	}

	public Object findAlphaRecords(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId , this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AlphaSearchService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
	}

	public List<AgthistModel> selectListFromAGTHIST(UserContext userContext,
			AgthistModel model)throws DataAccessException {
		return getAgthistDAO(userContext).selectListFromAGTHIST(model);
	}

	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext,
			AprModel aprModel)throws DataAccessException {
		return getAprDAO(userContext).selectByMstrAgtIdFromAPR(aprModel);
	}

	public List<ContractModel> selectListFromCONTRACT(
			UserContext userContext, ContractModel model)throws DataAccessException {
		return getContractDAO(userContext).selectListFromCONTRACT(model);
	}
    
    // inquire APR By CompanyCode, AgentId
    public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context)
	throws DataAccessException{
		return getAprDAO(context).selectByCompanyCodeAgentId(model);
	}

	public void findSuperiorNameInfo(AprModel aprModel, ServiceParam param)throws DataAccessException {

		AprModel model = inquireAPRByCompanyCodeAgentId(aprModel, param.getUserContext());
		
		if(model != null){
			aprModel.setFirstName(model.getFirstName());
			aprModel.setLastName(model.getLastName());			
		}else{
			aprModel.setFirstName("");
			aprModel.setLastName("");
		}
	}

	public void findTemplateInfo(AprModel aprModel, ServiceParam param) throws DataAccessException{

		AprModel model = inquireAPRByCompanyCodeAgentId(aprModel, param.getUserContext());
		
		if(model != null){
			aprModel.setTemplateId(model.getTemplateId());
			aprModel.setCorporateName(model.getCorporateName());			
		}else{
			aprModel.setTemplateId("");
			aprModel.setCorporateName("");
		}
	}

	public AprModel selectAgentNameFromAPR(AprModel model, UserContext context)
			throws DataAccessException {
		return getAprDAO(context).selectAgentNameFromAPR(model);
	}

	private AprDAO getAprDAO(UserContext userContext) {
		return (new AprDAOImpl(userContext));
	}

	private AgthistDAO getAgthistDAO(UserContext userContext) {
		return (new AgthistDAOImpl(userContext));
	}

	private ContractDAO getContractDAO(UserContext userContext) {
		return (new ContractDAOImpl(userContext));
	}
// SHK 09/13/2011 122540
	public List<AprModel> selectByTaxIdFromAPR(UserContext userContext, AprModel aprModel) throws DataAccessException {
		return getAprDAO(userContext).selectByTaxIdFromAPR(aprModel);
	}
// SHK 09/13/2011 122540
}
