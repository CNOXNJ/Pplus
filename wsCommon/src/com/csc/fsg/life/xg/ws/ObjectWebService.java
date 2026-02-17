/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ws;

import java.io.*;
import java.lang.reflect.*;
import java.util.*;

import javax.xml.rpc.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;
import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.*;

/**
   Performas a object-based web service.
**/
public class ObjectWebService implements ILifeWebService
{
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
    private static ThreadLocal<Map<ObjectFieldRef, List<Class>>> threadAbstractMap = new ThreadLocal<Map<ObjectFieldRef,List<Class>>>();
    private static ThreadLocal<Set<ObjectFieldRef>> threadSkippedSet = new ThreadLocal<Set<ObjectFieldRef>>();

    /**
       Service initialization.
    **/
    public void init(Object ctx)
        throws ServiceException
    {
        // The properties are stored in the config file
        // NOTE: This is AXIS specific - must change if we
        //       decide to use another implementation.
        org.apache.axis.MessageContext context =
            org.apache.axis.MessageContext.getCurrentContext();

    }

    /**
       @param requestDoc Request document in ACCORD format pulled from
       the SOAP message.
       @param con DataBase connection to back-end system.
       @param databaseschema DB Schema for that connection.
       @param data Profile data object.
    **/
    public Document getResponseDoc(BaseXMLGEvent service,
                                   Document       requestDoc,
                                   ServiceParam         serviceParam,
                                   TimeData       data)
        throws XGException
    {
        NamespaceInfo namespaceInfo = (NamespaceInfo) service.getServiceInputField(AcordElements.NAMESPACE_INFO);

        ControllerBean controllerBean = service.getControllerBean();
        // Create the input for the Gateway for the request.
        service.profileLog(data, "Starting " + controllerBean.getServiceName() + " service ...");

        // Map from Accord input to request object.
        Document requestAsObjectDOM =
            (Document)service.map(requestDoc, controllerBean.getRequestMap(), data);

        // Load the meta data file.
        ClassLoader cl = getClass().getClassLoader();
        Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
        Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
        Map<String, List<String>> keyfieldsMap = new HashMap<String, List<String>>();
        // TODO: This is loaded every time - does it make sense to cache it?
        String classMetaData = controllerBean.getClassMetaData();
        if ((classMetaData != null) && (classMetaData.trim().length() > 0))
        {
            InputStream is = cl.getResourceAsStream(classMetaData);
            MetaData meta = new MetaData();
            try
            {
                meta.buildMaps(is, abstractMap, skippedSet, keyfieldsMap);
                threadAbstractMap.set(abstractMap);
                threadSkippedSet.set(skippedSet);
            }
            catch(Exception buildError)
            {
            	log.error("", buildError);
                service.profileLog(data, "MetaData file build error: '" + classMetaData + "'");
                return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, buildError.getMessage());
            }
        }

        Element root = requestAsObjectDOM.getDocumentElement();
        String className = root.getAttribute("class");
        Object serviceObject;
        try
        {
            serviceObject = Class.forName(className).newInstance();
        }
        catch (Exception classError)
        {
        	log.error("", classError);
            service.profileLog(data, "Service class instantiation error");
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, classError.getMessage());
        }

        // Log into host and perform the services
        Object response = null;
        long startServiceTime = System.currentTimeMillis();
        try
        {
            ObjectService osInstance =  (ObjectService)serviceObject;

            response = doService(service, serviceObject, requestDoc, requestAsObjectDOM, keyfieldsMap, cl, data);
        } catch(DebugException debugEx){
            return debugObjectDOM(debugEx.getSource());
        }
        catch (RequestMapException map){
        	return service.mapStatus(map.getMap(), namespaceInfo, data, map.getLinkedCause().getMessage());
        }
        catch(VantageErrorException ve){
            return formatErrorResponse(service, ve.getErrorList(), namespaceInfo, data);
        }
        finally{
            // Log off of the host.
//            ((ObjectService)serviceObject).logoff(null);
            // Record the end of the service time.
            data.serviceTime = (System.currentTimeMillis() - startServiceTime);
        }

        // For debugging.
        //log.info(response.toString());

        // Create the result DOM from the query response object.
        service.profileLog(data, "Transforming Response Object -> XML ...");
        Document responseDoc = null;
        try
        {
            ObjectToXmlTool objectToXmlTool = new ObjectToXmlTool(abstractMap, skippedSet);
            responseDoc = objectToXmlTool.buildDocument(response, null);
        }
        catch(Exception responseMapError)
        {
            service.profileLog(data, "Response object xml build error");
            return service.mapStatus(ObjectService.REQUIRED_DATA_MISSING, namespaceInfo, data, responseMapError.getMessage());
        }

        if ( service.getDebugLevel() == DebugException.DEBUG_ACTUAL_RESPONSE )
        	return responseDoc;

        // Call the Gateway to map the response to ACCORD.
        Document responseAsDOM = (Document)service.map(responseDoc, namespaceInfo, controllerBean.getResponseMap(), data);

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

    public Object doService(BaseXMLGEvent service,
                            Object         serviceObject,
                            Document       requestDoc,
                            Document       requestAsObjectDOM,
                            Map<String, List<String>> keyfieldsMap,
                            ClassLoader    cl,
                            TimeData       data)
                throws DebugException,
                       RequestMapException,
                       VantageErrorException
    {
        // Instantiate existing jbo data and perform other pre-mapping
        // services that might be necessary.
        Object oldObject = null;
        ApplicationEnvironmentBean environmentBean = service.getApplicationEnvironmentBean();
        try
        {
            oldObject = ((ObjectService)serviceObject).preService(environmentBean, requestDoc);
            if( service.getDebugLevel() == DebugException.DEBUG_PREQUERY_RESPONSE )
                throw new DebugException(oldObject);

        }
		catch(BusinessException dve)
		{
			throw new VantageErrorException("", dve.getMessage(), "");
		}

        // Create the actual request object from the DOM.
        service.profileLog(data, "Building Object from request object XML ...");
        XmlToObjectTool tool = new XmlToObjectTool(keyfieldsMap);
        tool.setCustomClassLoader(cl);
        ObjectService requestObj = null;
        try
        {
            requestObj = (ObjectService) tool.buildNode(requestAsObjectDOM, "", oldObject);
        }
		catch(InvocationTargetException ite)
		{
            service.profileLog(data, "Request object build error.");

			// If this was a domain error, then use it.
			Throwable cause = ite.getTargetException();
			if ((cause != null) && (cause instanceof BusinessException))
				throw new VantageErrorException("", cause.getMessage(), "");

            throw new RequestMapException(ObjectService.REQUIRED_DATA_MISSING, ite);
		}
        catch(Exception requestMapException)
        {
        	log.error("", requestMapException);
            service.profileLog(data, "Request object build error.");
            throw new RequestMapException(ObjectService.REQUIRED_DATA_MISSING,requestMapException);
        }

        // Use the request object to do the query.
        service.profileLog(data, "Performing Operation ...");
        try
        {
            if( service.getDebugLevel() == DebugException.DEBUG_ACTUAL_REQUEST )
                throw new DebugException(requestObj);
            return requestObj.service(environmentBean);
        }
        catch(WebServiceException wse)
		{
        	throw new RequestMapException(wse.getMap(), wse);
		}
		catch(BusinessException dve)
		{
			throw new VantageErrorException("", dve.getMessage(), "");
		}
    }

    private Document formatErrorResponse(BaseXMLGEvent service, VantageErrorList vel, NamespaceInfo namespaceInfo, TimeData data)
    {
        ClassLoader cl = getClass().getClassLoader();
        Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
        Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
        Map<String, List<String>> keyfieldsMap = new HashMap<String, List<String>>();
        InputStream is = cl.getResourceAsStream("com/csc/fsg/life/xg/metadata/VantageErrorList.xml");
        MetaData meta = new MetaData();
        Document errorDoc = null;
        Document responseDoc = null;
        try
        {
            meta.buildMaps(is, abstractMap, skippedSet, keyfieldsMap);
            ObjectToXmlTool objectToXmlTool = new ObjectToXmlTool(abstractMap, skippedSet);
            errorDoc = objectToXmlTool.buildDocument(vel, null);
            responseDoc = (Document)service.map(errorDoc, namespaceInfo, ObjectService.VANTAGE_ERROR_RESPONSE, data);
        }
        catch(Exception buildError)
        {
        	log.error("", buildError);
            service.profileLog(data, "Unable to format wmA error details");
        }

        return responseDoc;
    }
}
