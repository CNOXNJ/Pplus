/*
 * Modifications: Technical Enhancement #T0092,#T0106,#T0120
 */
package com.csc.fsg.life.xg.ws;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.xml.rpc.ServiceException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.csc.fsg.life.biz.bo.XgErrorArea;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ObjectService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.sm.arch.XgCopyobjectService;

/**
 **/
public class ServiceManagerWebService implements ILifeWebService {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
    private int debugLevel = 0;

    /**
     * Perform a CICS Transaction.
     *
     * @param requestDoc
     *            Request document in ACCORD format pulled from the SOAP
     *            message.
     * @param con
     *            DataBase connection to back-end system.
     * @param databaseschema
     *            DB Schema for that connection.
     * @param data
     *            Profile data object.
     */
    public Document getResponseDoc(BaseXMLGEvent service, Document requestDoc, ServiceParam serviceParam, TimeData data) throws XGException {
        debugLevel = service.getDebugLevel();
        // Create the input for the Gateway for the request.
        long startServiceTime = System.currentTimeMillis();
        ControllerBean controllerBean = service.getControllerBean();
        service.profileLog(data, "CICS " + controllerBean.getServiceName() + " service ...");

        NamespaceInfo namespaceInfo = (NamespaceInfo) service.getServiceInputField(AcordElements.NAMESPACE_INFO);

        XgCopyobjectService serviceObject = controllerBean.getServiceBean();
        if( serviceObject == null){
            String errMessage = "Unable to create ServiceObject(preQuery)";
			service.profileLog(data, errMessage);
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, errMessage);
        }

        List<CopybookData> copybookData = null;
        if (controllerBean.getCopybookChange() != null && controllerBean.getCopybookChange().equals("Y")) {
            List<CopybookData> oldCopybooks = null;
            try {
                oldCopybooks = doPreService(service, requestDoc, namespaceInfo, data, serviceObject, serviceParam);

                if( debugLevel == DebugException.DEBUG_PREQUERY_RESPONSE )
                    return MapWebService.buildResponseXML(oldCopybooks);
            } catch (BusinessServiceException be) {
                service.profileLog(data, "Business Exception " + be.toString());
                return formatErrorResponse(service, be.getServiceManagerResult(), namespaceInfo, data);
            } catch (ServiceManagerException e) {
                service.profileLog(data, "Transaction failed on prequery");
                return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, e.getMessage());
            } catch (BusinessException e) {
                log.error("", e);
                service.profileLog(data, "Transaction failed on prequery");
                return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, e.getMessage());
            }
            copybookData = (List<CopybookData>) service.map(requestDoc, namespaceInfo, controllerBean.getRequestMap(), oldCopybooks, data);
        } else {
            copybookData = (List<CopybookData>) service.map(requestDoc, controllerBean.getRequestMap(), data);
        }

        return  doService(service, serviceObject, serviceParam, copybookData, namespaceInfo, data, startServiceTime);

    }

    private List doPreService(BaseXMLGEvent service, Document requestDoc,
                              NamespaceInfo namespaceInfo, TimeData data,
                              XgCopyobjectService serviceObject, ServiceParam param)
                              throws BusinessServiceException,ServiceManagerException,BusinessException {

    	serviceObject.setEventId(service.getControllerBean().getEventId()+"I");
    	Object preServiceResult = serviceObject.preService(param, requestDoc);
        List oldCopybooks = buildMapInput(preServiceResult);
        if (oldCopybooks == null || oldCopybooks.isEmpty())
            throw new ServiceManagerException("Invalid preService response");

        return oldCopybooks;
    }

    private Document doService(BaseXMLGEvent service, XgCopyobjectService serviceObject,
                               ServiceParam param, List<CopybookData> copybookData,
                               NamespaceInfo namespaceInfo, TimeData data, long startServiceTime)
                               throws XGException {

        if( debugLevel == DebugException.DEBUG_ACTUAL_REQUEST )
            return MapWebService.buildResponseXML(copybookData);

        // ACTUAL SERVICE
        try {
            ControllerBean controllerBean = service.getControllerBean();
            serviceObject.setCopybookData(copybookData);
            serviceObject.setEventId(controllerBean.getEventId());

            Object serviceResult = serviceObject.internalService(param);

            if (controllerBean.getResponseMap() == null) {
                // NO ERROR AND NO RESPONSE MAP... SUCCESS !!!
                service.profileLog(data, "Transaction Success.");
                data.serviceTime = (System.currentTimeMillis() - startServiceTime);
                return service.mapStatus(ObjectService.ACCORD_SUCCESS, namespaceInfo, data);
            }

            // verify that we have a result
            List returnObjects = buildMapInput(serviceResult);

            if( debugLevel == DebugException.DEBUG_ACTUAL_RESPONSE )
                return MapWebService.buildResponseXML(returnObjects);

            if( returnObjects == null || returnObjects.isEmpty() )
                throw new ServiceManagerException("Invalid service response");

            // Call the Gateway to map the response to ACCORD.
            Document responseAsDOM = (Document) service.map(returnObjects, namespaceInfo, controllerBean.getResponseMap(), data);

            // Return the result.
            service.profileLog(data, "Returning DOM Response.");
            data.serviceTime = (System.currentTimeMillis() - startServiceTime);
            return responseAsDOM;
        } catch (BusinessServiceException be) {
            service.profileLog(data, "Business Exception " + be.toString());
            return formatErrorResponse(service, be.getServiceManagerResult(), namespaceInfo, data);
        } catch (ServiceManagerException e) {
            service.profileLog(data, "ServiceException:" + e.getMessage());
            log.error("", e);
            return service.mapStatus(ObjectService.SYSTEM_NOT_AVAILABLE, namespaceInfo, data, e.getMessage());
        } catch (BusinessException e) {
            service.profileLog(data, "ServiceException:" + e.getMessage());
            log.error("", e);
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, e.getMessage());
        }
    }

    protected List buildMapInput(Object returnObject) {
        if( returnObject == null ) return null;
        List<CopybookData> copybookList = new ArrayList<CopybookData>();

        if (returnObject instanceof List ){
            List returnObjList = (List) returnObject;
            Iterator iter = returnObjList.iterator();
            int i = 0;
            while (iter.hasNext()) {
                CopyObject copyObject = (CopyObject) iter.next();
                CopybookData copybookData = getCopybookDataObject(copyObject);
                copybookData.setSequenceNumber(i);
                i++;
                copybookList.add(copybookData);
            }
        }
        else{
            CopyObject copyObject = (CopyObject) returnObject;
            CopybookData copybookData = getCopybookDataObject(copyObject);
            copybookData.setSequenceNumber(0);
            copybookList.add(copybookData);
        }

        return copybookList;
    }

    private CopybookData getCopybookDataObject(CopyObject copyObject) {
        CopybookData returnedData = null;
        try {
            returnedData = new CopybookData();
            returnedData.setByteArray(copyObject.toBytes());
            returnedData.setName(copyObject.getCopybookName());
        } catch (Exception ex) {
            log.error("", ex);
        }
        return returnedData;
    }

    public static final void storeMapperOutput(List dataList, String strFileName) {
        if (dataList == null || dataList.isEmpty()) {
            log.info("Unable to write DEBUG data...CopybookData List is Empty " + strFileName);
            return;
        }
        Iterator iter = dataList.iterator();

        String strDir = System.getProperty("user.dir");
        strDir = strDir + File.separator + strFileName;

        FileOutputStream writer = null;
        try {
            log.info("Saving output to: " + strDir);
            writer = new FileOutputStream(strDir, false);

            while (iter.hasNext()) {
                Object element = iter.next();
                if (!(element instanceof CopybookData))
                    return;
                CopybookData data = (CopybookData) element;
                writer.write(data.getAsciiTree().toString().getBytes());
				writer.write("\r\n".getBytes());
            }
            writer.flush();
        } catch (FileNotFoundException e1) {
        	log.error("", e1);
        } catch (IOException e2) {
        	log.error("", e2);
        } finally {
            try {
                FileUtil.safeClose(writer);
            } catch (Exception e) {
            	log.error("", e);
            }
        }
    }

    private Document formatErrorResponse(BaseXMLGEvent service, ServiceManagerResult serviceManagerResult, NamespaceInfo namespaceInfo, TimeData data) {
        List<XgErrorArea> statusRecords = new ArrayList<XgErrorArea>();
        Document responseDoc = null;
        try {
        	statusRecords.addAll(serviceManagerResult.getStatusRecords());
        	List mapInput = buildMapInput(statusRecords);
            responseDoc = (Document) service.map(mapInput, namespaceInfo, ObjectService.ERROR_RESPONSE, data);
        } catch (Exception buildError) {
            log.error("", buildError);
            service.profileLog(data, "Unable to format error details");
        }
        return responseDoc;
    }

    public void init(Object ctx) throws ServiceException {
    }
}
