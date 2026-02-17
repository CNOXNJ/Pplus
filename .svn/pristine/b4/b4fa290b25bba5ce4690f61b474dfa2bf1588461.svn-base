package com.csc.fsg.life.tools.xgen2.parser;

import com.csc.fsg.life.common.util.ObjectFieldRef;

import java.util.HashMap;

public class PolicyFieldMap {	

	private HashMap m_policyFieldMap = new HashMap();						
	
	public PolicyFieldMap()
	{
		m_policyFieldMap.put("status",new ObjectFieldRef("policyStatus","PolicySummary"));
		m_policyFieldMap.put("mrd.indicator",new ObjectFieldRef("mrdIndicator","PolicySummary"));
		m_policyFieldMap.put("disablility.claim",new ObjectFieldRef("disabilityClaim","PolicySummary"));
		m_policyFieldMap.put("joint.indicator",new ObjectFieldRef("jointIndicator","UlPolicySummary"));
		m_policyFieldMap.put("bill.option.code",new ObjectFieldRef("billOptionCode","Billing"));
		m_policyFieldMap.put("premium.waiver.type",new ObjectFieldRef("pwType","AnnuitySummary"));
		m_policyFieldMap.put("product.code",new ObjectFieldRef("productCode","PolicySummary"));
		m_policyFieldMap.put("tefra.Indicator",new ObjectFieldRef("tefraIndicator","PolicySummary"));
		m_policyFieldMap.put("next.risk.purchase.date", new ObjectFieldRef("nextRiskPurchaseDate", "WholeLife"));
		m_policyFieldMap.put("total.coverage.units", new ObjectFieldRef("policyCvgUnits", "WholeLife"));
		m_policyFieldMap.put("abr.indicator", new ObjectFieldRef("abrInd", "UlPolicySummary"));
		m_policyFieldMap.put("plan.rider.type.code", new ObjectFieldRef("planRiderTypeCode", "TraditionalSummary"));
		m_policyFieldMap.put("policy.type", new ObjectFieldRef("policyType", "UniversalLife"));
		m_policyFieldMap.put("rebalance.seg", new ObjectFieldRef("rebalancingIndicator", "AnnuitySummary"));
		m_policyFieldMap.put("pdf.Indicator", new ObjectFieldRef("depositFundInd", "PolicySummary"));
		m_policyFieldMap.put("eoi.Indicator", new ObjectFieldRef("eOIInd", "UniversalLife"));
		m_policyFieldMap.put("ul.rebalance.Indicator", new ObjectFieldRef("rebalanceInd", "UniversalLife"));
		m_policyFieldMap.put("trd.joint.Indicator", new ObjectFieldRef("plnRdrTypeCd", "TraditionalPolicySummary"));
        m_policyFieldMap.put("participation.indicator",new ObjectFieldRef("parNonParInd", "TraditionalPolicySummary"));
		m_policyFieldMap.put("segmented.pua.ind", new ObjectFieldRef("segmentedPuaInd", "TraditionalPolicySummary"));
		m_policyFieldMap.put("trd.eoi.Indicator", new ObjectFieldRef("eoiIndicator", "TraditionalPolicySummary"));
	}
	
	public ObjectFieldRef getPolicyFieldRef(String policyField)
		throws ParseException
	{
		ObjectFieldRef ref =
			(ObjectFieldRef)m_policyFieldMap.get(policyField);
		if (ref == null)
			throw new ParseException("Unmapped policy field in PolicyFieldMap: " + policyField);
		return ref;
	}
}

