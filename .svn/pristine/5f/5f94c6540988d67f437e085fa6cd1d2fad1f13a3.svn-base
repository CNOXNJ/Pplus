package com.csc.fsg.life.security.authorization;

import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import com.csc.fsg.life.exceptions.WrapperException;
import com.sun.javadoc.*;
import com.sun.xacml.Indenter;
import com.sun.xacml.attr.StringAttribute;
import com.sun.xacml.ctx.Attribute;
import com.sun.xacml.ctx.RequestCtx;
import com.sun.xacml.ctx.ResponseCtx;
import com.sun.xacml.ctx.Result;
import com.sun.xacml.ctx.Subject;

/**
 * This is a helper class that helps in building string attribute requests,
 * evaluating the requests and deciphering the responses for the resource-id
 * attribute.
 */
public class BasePep 
{
	private BasePDP _pdp;

	public static final int DECISION_PERMIT = 0;
	public static final int DECISION_DENY = 1;
	// if there is more then one match this status is returned
	public static final int DECISION_INDETERMINATE = 2;
	// if no match is found then this status is returned
	public static final int DECISION_NOT_APPLICABLE = 3;
	
	public BasePep(BasePDPConfiguration config) 
	{
		_pdp = BasePDPImpl.getInstance(config);
	}

	public boolean isPermitted(String[] subjectsArr, 
							   String[] resourcesArr,
							   String[] actionsArr) {
		try {
			RequestCtx reqCtx = buildRequest(subjectsArr, resourcesArr,
					actionsArr);
			ResponseCtx resCtx = _pdp.evaluate(reqCtx);
			Result result = decipherResponse(resCtx, resourcesArr);
			return result.getDecision() == DECISION_PERMIT;
		} catch (Exception e) {
			throw WrapperException.wrap(e,
					"Unable to determine permission for subject: "
							+ toString(subjectsArr) + " resource: "
							+ toString(resourcesArr) + " action: "
							+ toString(actionsArr));
		}
	}

	/**
	 * This method returns the PDP decision as int ,
	 * 
	 * @see #DECISION_PERMIT
	 * @see #DECISION_DENY
	 * @see #DECISION_INDETERMINATE
	 * @see #DECISION_NOT_APPLICABLE
	 * 
	 * @param subjectsArr
	 * @param resourcesArr
	 * @param actionsArr
	 * @return int
	 */
	public int getSecurityDecision(String[] subjectsArr, 
			               		   String[] resourcesArr,
			               		   String[] actionsArr) {
		try {
			RequestCtx reqCtx = buildRequest(subjectsArr, resourcesArr,
					actionsArr);
			ResponseCtx resCtx = _pdp.evaluate(reqCtx);
			Result result = decipherResponse(resCtx, resourcesArr);
			return result.getDecision();
		} catch (Exception e) {
			throw WrapperException.wrap(e,
					"Unable to determine permission for subject: "
							+ toString(subjectsArr) + " resource: "
							+ toString(resourcesArr) + " action: "
							+ toString(actionsArr));
		}
	}

	private String toString(String[] arr) 
	{
		StringBuffer buf = new StringBuffer("[");
		for (int i = 0; i < arr.length - 1; i++)
			buf.append(arr[i]).append(", ");

		buf.append(arr[arr.length - 1]).append("]");
		return buf.toString();
	}

	private Result decipherResponse(ResponseCtx resCtx, String[] resourcesArr) 
	{
		String resource = findAttributeValue("resource-id", resourcesArr);
		for (Iterator itr = resCtx.getResults().iterator(); itr.hasNext();) {
			Result result = (Result) itr.next();
			if (stringEquals(result.getResource(), resource))
				return result;
		}
		throw new SecurityException(
				"No response available for requested resource: " + resource 
			  + "\nResponse:\n" + squeezeResponse(resCtx, true));
	}

	private boolean stringEquals(String resultRsrc, String srcRsrc) 
	{
		if (resultRsrc != null &&  srcRsrc != null)
			return resultRsrc.equals(srcRsrc);

		if (resultRsrc == null &&  srcRsrc == null)
			return true;

		return false;
	}

	private String squeezeResponse(ResponseCtx resCtx, boolean format) 
	{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		if (format)
			resCtx.encode(baos, new Indenter());
		else
			resCtx.encode(baos);
		return baos.toString();
	}

	private String findAttributeValue(String attrId, String[] attributes) 
	{
		for (int i = 0; i < attributes.length; i += 2)
			if (attributes[i].equals(attrId))
				return attributes[i + 1];

		return null;
	}

	private RequestCtx buildRequest(String[] subjectsArr,
									String[] resourcesArr, 
									String[] actionsArr) 
	{
		Set<Attribute> subAttrs = buildAttrSet("urn:oasis:names:tc:xacml:1.0:subject:",
									subjectsArr);
		Set<Attribute> resources = buildAttrSet("urn:oasis:names:tc:xacml:1.0:resource:",
									 resourcesArr);
		Set<Attribute> actions = buildAttrSet("urn:oasis:names:tc:xacml:1.0:action:",
								   actionsArr);
		Set<Subject> subjects = new HashSet<Subject>();
		subjects.add(new Subject(subAttrs));
		return new RequestCtx(subjects, resources, actions, new HashSet());
	}

	private Set<Attribute> buildAttrSet(String prefix, String[] attributes) 
	{
		Set<Attribute> attrSet = new HashSet<Attribute>();
		for (int i = 0; i < attributes.length; i++) {
			String attrId = attributes[i];
			attrSet.add(newAttribute(prefix + attrId, attributes[++i]));
		}
		return attrSet;
	}

	private Attribute newAttribute(String id, String value) {
		try {
			return new Attribute(new URI(id), null, null, 
					             new StringAttribute(value));
		} catch (URISyntaxException e) {
			throw WrapperException.wrap(e);
		}
	}
}
