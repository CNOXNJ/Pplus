/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.exceptions.*;

/**
 * @author mgandham
 */
public class XMLGEvent extends BaseXMLGEvent {

	public static void main(String[] args) {

	}
	private Map<String, String> headers = null;
	private XMLGEventRequest context;
	public XMLGEvent(Map<String, String> headers,XMLGEventRequest context){
		controllerBean = new ControllerBean(context);
		this.headers = headers;
		this.context = context;
	}

	public Map<String, String> getHeaders() {
		return headers;
	}

	public Document service(Document requestDoc) {

		TimeData data = new TimeData();

		String guidValue = "";
		String typeValue = "";
		String subTypeValue = "";
		try {
			// Get namespace data so that it can be sent back in the returned
			// document (if both are xml).
			Element docElem = requestDoc.getDocumentElement();
			NamespaceInfo nsInfo = getNamespaceInfo(docElem);

			// Get TransRefGuid so that it can be sent back in the returned
			// document.
			Element reqElem = (Element) findChild(docElem, "TXLifeRequest");
			if (reqElem != null) {
				Element guidElem = (Element) findChild(reqElem, "TransRefGUID");
				if (guidElem != null) {
					Node n = guidElem.getFirstChild();
					if (n != null) {
						String s = n.getNodeValue();
						if (s != null) {
							guidValue = s;
						}
					}
				}
				Element typeElem = (Element) findChild(reqElem, "TransType");
				if (typeElem != null) {
					typeValue = typeElem.getAttribute("tc");
				}

				Element subTypeElem = (Element) findChild(reqElem, "TransSubType");
				if (subTypeElem != null) {
					subTypeValue = subTypeElem.getAttribute("tc");
				}
			}

			controllerBean.setRequestDocument(requestDoc);
			ConfigurationWrapper.getInstance().updateControllerBean(controllerBean);

			// Perform the service in the derived class.

			// Apply configuration overrides from the headers
            if (headers.containsKey("mroindicator"))
            {
                String attr = headers.get("mroindicator");
                if (attr != null && !attr.trim().equals(""))
                    controllerBean.setMroIndicator(attr);
            }
            if (headers.containsKey("mrocontrolregion"))
            {
                String attr = headers.get("mrocontrolregion");
                if (attr != null && !attr.trim().equals(""))
                    controllerBean.setMroControlRegion(attr);
            }

			ILifeWebService iService = (ILifeWebService) Class.forName(controllerBean.getServiceClassName()).newInstance();
			iService.init(context);
            ServiceParam serviceParam = new ServiceParam();
            //TODO need to initialize the user context somehow
			Document resultDoc = iService.getResponseDoc(this, requestDoc, serviceParam, data);

			// If this is an ACORD response, add in GUIID, Date, and Time.
			if (acordService)
				updateAcordDoc(resultDoc, guidValue, typeValue, subTypeValue, serviceParam.getUserContext());


			// Return the result document.
			profileLog(data, "Service Completed.");
			return resultDoc;
		} catch (XGException xge) {
			xge.printStackTrace();
			return buildAcordErrorDoc(xge, guidValue, typeValue);
		}
		// TODO: What error in this case.
		catch (Throwable e) {
			profileLog(data, "Error in processing or replying to a message");
			log.error("", e);
			return null;
		}
	}

    public ApplicationEnvironmentBean getApplicationEnvironmentBean() {
        return null;
    }

    public Object getServiceInputField(String fieldName) {
        return null;
    }
}
