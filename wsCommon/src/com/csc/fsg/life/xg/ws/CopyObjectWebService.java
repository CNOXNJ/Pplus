/*
 * Modifications: Technical Enhancement #T0092,#T0106,#T0120
 */

package com.csc.fsg.life.xg.ws;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.rpc.ServiceException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.biz.service.ObjectService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.MetaData;
import com.csc.fsg.life.tools.xml.ObjectToXmlTool;
import com.csc.fsg.life.tools.xml.XmlToObjectTool;
import com.csc.fsg.life.xg.VantageErrorList;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/**
 * Performas a object-based web service.
 */
public class CopyObjectWebService implements ILifeWebService {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
    private static ThreadLocal<Map<ObjectFieldRef, List<Class>>> threadAbstractMap = new ThreadLocal<Map<ObjectFieldRef,List<Class>>>();
    private static ThreadLocal<Set<ObjectFieldRef>> threadSkippedSet = new ThreadLocal<Set<ObjectFieldRef>>();

    /**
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
    public Document getResponseDoc(BaseXMLGEvent service, Document requestDoc, ServiceParam serviceParam,
            TimeData data) throws XGException {
        // Create the input for the Gateway for the request.
        ControllerBean controllerBean = service.getControllerBean();
        service.profileLog(data, "Starting " + controllerBean.getServiceName() + " service ...");

        NamespaceInfo namespaceInfo = (NamespaceInfo) service.getServiceInputField(AcordElements.NAMESPACE_INFO);

        Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
        Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
        Map<String, List<String>> keyfieldsMap = new HashMap<String, List<String>>();
        ClassLoader cl = getClass().getClassLoader();

        // Map from Accord input to request object.
        Document requestAsObjectDOM = (Document) service.map(requestDoc, controllerBean.getRequestMap(), data);

        // Load the meta data file.
        // TODO: This is loaded every time - does it make sense to cache it?
        String classMetaData = controllerBean.getClassMetaData();
        if ((classMetaData != null) && (classMetaData.trim().length() > 0)) {
            InputStream is = cl.getResourceAsStream(classMetaData);
            MetaData meta = new MetaData();
            try {
                meta.buildMaps(is, abstractMap, skippedSet, keyfieldsMap);
                threadAbstractMap.set(abstractMap);
                threadSkippedSet.set(skippedSet);
            } catch (Exception buildError) {
                log.error("", buildError);
                service.profileLog(data, "MetaData file build error: '" + classMetaData + "'");
                return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, buildError.getMessage());
            }
        }
        // Create an instance of the service class
        Object serviceObject = controllerBean.getServiceBean();
        if( serviceObject == null ){
        	String errMessage = "Service class instantiation error";
			service.profileLog(data, errMessage);
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, errMessage);
        }

        // Log into the service's system
        Object response = null;
        long startServiceTime = System.currentTimeMillis();
        try {
            XgObjectService osInstance = (XgObjectService) serviceObject;
            response = doService(service, osInstance, serviceParam, requestDoc, requestAsObjectDOM, keyfieldsMap, cl, data);

            // If no object to map on the way back, then it is a success
            if (response == null)
                return service.mapStatus(ObjectService.ACCORD_SUCCESS, namespaceInfo, data);
        } catch (PreServiceException pre) {
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, pre.getLinkedCause().getMessage());
        } catch (RequestMapException map) {
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, map.getLinkedCause().getMessage());
        } catch (LifeException life) {
            service.profileLog(data, "Life Exception " + life.toString());
            if (life.getLinkedCause() == null) { // in case of successful
                return service.mapStatus(life.getMap(), namespaceInfo, data);
            }
            return service.mapStatus(life.getMap(), namespaceInfo, data, life.getLinkedCause().getMessage());
        } catch (BusinessException be) {
            service.profileLog(data, "Business Exception " + be.toString());

            VantageErrorList vList = new VantageErrorList();
            for (Iterator<BusinessMessage> itt = be.getMessages().iterator(); itt.hasNext();) {
                BusinessMessage nextError = itt.next();
                vList.addError(nextError.getCode(), nextError.getMessage(), "");
            }

            return formatErrorResponse(service, vList, namespaceInfo, data);
        } catch (VantageErrorException ve) {
            return formatErrorResponse(service, ve.getErrorList(), namespaceInfo, data);
        } catch(DebugException debugEx){
            return debugObjectDOM(debugEx.getSource());
        } catch (Throwable e) {
        	// log.error("ServiceObject:" + serviceObject.getClass());
            log.error("", e);
        } finally {
            data.serviceTime = (System.currentTimeMillis() - startServiceTime);
        }

        Object responseObj = null;

        // Create the result DOM from the query response object.
        service.profileLog(data, "Transforming Response Object -> XML ...");
        try {
            ObjectToXmlTool objectToXmlTool = new ObjectToXmlTool(abstractMap, skippedSet);
            objectToXmlTool.setNormalize(false);
            responseObj = objectToXmlTool.buildDocument(response, null);
        } catch (Exception responseMapError) {
            service.profileLog(data, "Response object xml build error");
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, responseMapError.getMessage());
        }

        if ( service.getDebugLevel() == DebugException.DEBUG_ACTUAL_RESPONSE )
            return (Document) responseObj;

        // Call the Gateway to map the response to ACCORD.
        Document responseAsDOM = (Document) service.map(responseObj, namespaceInfo, controllerBean.getResponseMap(), data);

        // Return the result.
        service.profileLog(data, "Returning DOM Response.");
        return responseAsDOM;
    }

    private Document debugObjectDOM(Object object){
        Document domObj = null;
        try {
            Map<ObjectFieldRef, List<Class>> abstractMap = threadAbstractMap.get();
            Set<ObjectFieldRef> skippedSet = threadSkippedSet.get();
            ObjectToXmlTool objectToXmlTool = new ObjectToXmlTool(abstractMap, skippedSet);
            objectToXmlTool.setNormalize(false);
            domObj = objectToXmlTool.buildDocument(object, null);
        } catch (Throwable responseMapError) {
            log.error("", responseMapError);
        }
        return domObj;
    }

    public static final void debugDOM(Document domObj,String fileName){
    	FileOutputStream fos = null;
        try {
            String userDir = System.getProperty("user.dir");
            log.info("Writing Debug file "+fileName+" to "+userDir );
            fos = new FileOutputStream(new File(userDir,fileName));
            BaseXMLGEvent.printDocument(domObj, fos);
            fos.flush();
        } catch (Throwable responseMapError) {
            log.error("", responseMapError);
        } finally {
        	try {
				FileUtil.safeClose(fos);
			} catch (IOException e) {
				log.error("", e);
			}
        }
    }

    public Object doService(BaseXMLGEvent service, XgObjectService serviceObject, ServiceParam param, Document requestDoc, Document requestAsObjectDOM,
            Map<String, List<String>> keyfieldsMap, ClassLoader cl, TimeData data) throws PreServiceException, RequestMapException, LifeException, BusinessException,
            VantageErrorException,DebugException {

        // Allow the service object to do an pre-service work necessary.
        Object oldObject = null;
        try {
            serviceObject.setEventId(service.getControllerBean().getEventId());
            oldObject = serviceObject.preService(param, requestDoc);

            // If no object returned, used the one we already created.
            if (oldObject == null)
                oldObject = serviceObject;
            else{
                if( service.getDebugLevel() == DebugException.DEBUG_PREQUERY_RESPONSE )
                    throw new DebugException(oldObject);

            }
        } catch (BusinessException preServiceError) {
            service.profileLog(data, "Preservice execution error: " + preServiceError.getMessage());
            throw new PreServiceException(ObjectService.REQUIRED_DATA_MISSING, preServiceError);
        }

        XgObjectService requestObj = null;
        // Create the actual request object from the DOM.
        service.profileLog(data, "Building Object from request object XML ...");
        XmlToObjectTool tool = new XmlToObjectTool(keyfieldsMap);
        tool.setCustomClassLoader(cl);
        try {
            requestObj = (XgObjectService) tool.buildNode(requestAsObjectDOM, "", oldObject);
            if( service.getDebugLevel() == DebugException.DEBUG_ACTUAL_REQUEST )
                throw new DebugException(requestObj);

        } catch (InvocationTargetException ite) {
            service.profileLog(data, "Request object build error.");

            // If there was a cause, then use it.
            Throwable cause = ite.getTargetException();
            if (cause != null)
                throw new VantageErrorException("", cause.getMessage(), "");

            throw new RequestMapException(ObjectService.REQUIRED_DATA_MISSING, ite);
        } catch (Exception requestMapException) {
            log.error("", requestMapException);
            service.profileLog(data, "Request object build error.");
            throw new RequestMapException(ObjectService.REQUIRED_DATA_MISSING, requestMapException);
        }


        // Use the request object to do the query.
        service.profileLog(data, "Performing Operation ...");
        try {
            requestObj.setEventId(service.getControllerBean().getEventId());
            return requestObj.service(param);
        } catch (WebServiceException wse) {
            service.profileLog(data, "Web Service Exception " + wse.toString());
            throw new LifeException(wse);
        }
    }

    private Document formatErrorResponse(BaseXMLGEvent service, VantageErrorList vel, NamespaceInfo namespaceInfo, TimeData data) {
        ClassLoader cl = getClass().getClassLoader();
        Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
        Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
        Map<String, List<String>> keyfieldsMap = new HashMap<String, List<String>>();
        InputStream is = cl.getResourceAsStream("com/csc/fsg/life/xg/metadata/VantageErrorList.xml");
        MetaData meta = new MetaData();
        Document errorDoc = null;
        Document responseDoc = null;
        try {
            meta.buildMaps(is, abstractMap, skippedSet, keyfieldsMap);
            ObjectToXmlTool objectToXmlTool = new ObjectToXmlTool(abstractMap, skippedSet);
            objectToXmlTool.setNormalize(false);
            errorDoc = objectToXmlTool.buildDocument(vel, null);
            responseDoc = (Document) service.map(errorDoc, namespaceInfo, ObjectService.VANTAGE_ERROR_RESPONSE, data);
        } catch (Exception buildError) {
            log.error("", buildError);
            service.profileLog(data, "Unable to format Vantage error details");
        }

        return responseDoc;
    }

    public void init(Object ctx) throws ServiceException {
    }
}
