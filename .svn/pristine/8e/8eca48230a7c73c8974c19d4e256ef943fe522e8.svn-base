package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * Instances of objects of this class are used to keep track of tree nodes in
 * the process of construction of a tree model.
 */
class HierarchyNodeKey
	implements Serializable
{
	private static final long serialVersionUID = 4678947293848230134L;

	private UUID uid = null;
	private String companyCode = null;
	private String agentId = null;
	private String agentProfile = null;

	/**
	 * Constructor.
	 */
	HierarchyNodeKey(HieruplModel model)
	{
		uid = UUID.randomUUID();

		companyCode = model.getCompanyCode();
		if (companyCode != null)
			companyCode = companyCode.trim();

		agentId = model.getAgentId();
		if (agentId != null)
			agentId = agentId.trim();

		agentProfile = model.getAgentProfile();
		if (agentProfile != null)
			agentProfile = agentProfile.trim();
	}

	/**
	 * Constructor.
	 */
	HierarchyNodeKey(HieruplModel model, boolean isSuperiorProducerKey)
	{
		uid = UUID.randomUUID();

		if (isSuperiorProducerKey)
		{
			companyCode = model.getCompanyCode();
			agentId = model.getSuperiorAgentId();
			agentProfile = model.getSuperiorAgtPro();
		}
		else
		{
			companyCode = model.getCompanyCode();
			agentId = model.getAgentId();
			agentProfile = model.getAgentProfile();
		}
	}

	/**
	 * Copy Constructor.
	 */
	HierarchyNodeKey(HierarchyNodeKey key)
	{
		uid = UUID.randomUUID();
		companyCode = key.getCompanyCode();
		agentId = key.getAgentId();
		agentProfile = key.getAgentProfile();
	}

	/**
	 * @return Current value of the property <em>uid</em>.
	 */
	UUID getUid()
	{
		return uid;
	}

	/**
	 * @return Current value of the property <em>companyCode</em>.
	 */
	String getCompanyCode()
	{
		return companyCode;
	}

	/**
	 * @return Current value of the property <em>agentId</em>.
	 */
	String getAgentId()
	{
		return agentId;
	}

	/**
	 * @return Current value of the property <em>agentProfile</em>.
	 */
	String getAgentProfile()
	{
		return agentProfile;
	}

	/**
	 * @return A flag indicating whether the given <em>key</em> is equal to this
	 *         object at the business level, i.e. ignoring the globally-unique
	 *         value of the property <em>uid</em>.
	 */
	boolean equalsAtBusinessLevel(HierarchyNodeKey key)
	{
		boolean isEqual = true;

		isEqual &= isEqual(companyCode, key.getCompanyCode());
		isEqual &= isEqual(agentId, key.getAgentId());
		isEqual &= isEqual(agentProfile, key.getAgentProfile());

		return isEqual;
	}

	/**
	 * A helper method used to determine whether two strings are equal.
	 */
	private boolean isEqual(String s1, String s2)
	{
		if (s1 == null && s2 == null)
			return true;

		if (s1 == null || s2 == null)
			return false;

		return s1.equals(s2);
	}

	/**
	 * @return A String representation of this key.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();

		buf.append(uid);
		buf.append('.');
		buf.append(companyCode);
		buf.append('.');
		buf.append(agentId);
		buf.append('.');
		buf.append(agentProfile);

		return buf.toString();
	}
}
