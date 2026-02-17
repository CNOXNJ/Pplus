package com.csc.fsg.life.webapp.pplus.summarybar;

import java.io.IOException;

import javax.faces.context.ResponseWriter;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.pplus.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBar;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;


/**
 */
public class PPlusSummaryBar
	extends SummaryBar
{

	/**
	 * @param writer
	 * @param bean
	 * @exception IOException
	 */
	protected void renderSummaryBar(ResponseWriter writer, SummaryBarBackingBean bean) 
		throws IOException
	{
		StringBuffer buf = new StringBuffer(1024);
		PPlusSummaryBarBackingBean pplusbean = (PPlusSummaryBarBackingBean)bean;
		SummaryBarViewHelper view = pplusbean.getViewHelper();
		PPlusUserContext userContext = (PPlusUserContext)pplusbean.getUserContext();
		
		boolean disabledByNoSession = false;
		String message = "";
		String colSpanStr = "";
		
		if (view == null)
			disabledByNoSession = true;

		if (disabledByNoSession)
			buf.append(renderNoSummaryBar(colSpanStr, message));
		else if(userContext.getMode() == PPlusUserContext.MODE_GENERAL){
			buf.append(renderGeneral(view));
		}
		else if(userContext.getMode() == PPlusUserContext.MODE_MISC)
		{
			if(!(userContext.hasCurrentProducer() || userContext.hasCurrentAgency()))
				buf.append(renderGeneral(view));
			
			else if(userContext.hasCurrentProducer())
				buf.append(renderProducer(view));
			
			else if(userContext.hasCurrentAgency())
				buf.append(renderAgency(view));
		}
		else{
			if (view.getSummaryMode() == SummaryBarViewHelper.MODE_POLICY)
				buf.append(renderPolicy(view));
			else if (view.getSummaryMode() == SummaryBarViewHelper.MODE_CASE)
				buf.append(renderCase(view));
			else if (view.getSummaryMode() == SummaryBarViewHelper.MODE_PRODUCER)
				buf.append(renderProducer(view));
			else if (view.getSummaryMode() == SummaryBarViewHelper.MODE_OFFICE)
				buf.append(renderAgency(view));
			else if (view.getSummaryMode() == SummaryBarViewHelper.MODE_TEMPLATE)
				buf.append(renderTemplate(view));
			else if(view.getSummaryMode() == SummaryBarViewHelper.MODE_TAX)
				buf.append(renderTax(view));
			else if(view.getSummaryMode() == SummaryBarViewHelper.MODE_PRECALC_HISTORY)
				buf.append(renderPreCalcHistory(view));
		}
		
		writer.write(buf.toString());
	}
	
	
	
	private String renderPreCalcHistory(SummaryBarViewHelper view) {
        StringBuffer buf = new StringBuffer(1024);
 		
 		String companyCode = view.getCompanyCode();
 		String id = view.getPolicyID();
 		
	    buf.append("<tr height=\"20px\">");
	    buf.append("<td width=\"100%\" colspan=\"4\">");
	    buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
	    buf.append("  <tr>\n");
	    buf.append("  <td>\n");
	    buf.append("      " + TABLE_START);
	    buf.append("        <tr>\n");

 		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
 		buf.append(renderSBText(renderSBLabel("Policy:", id)));
 		
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
 		
    	 
    	return buf.toString();
	}
	
    private String renderCase(SummaryBarViewHelper view) {
        StringBuffer buf = new StringBuffer(1024);
 		
 		String companyCode = view.getCompanyCode();
 		String caseId = view.getCaseId();
 		
         buf.append("<tr height=\"20px\">");
         buf.append("<td width=\"100%\" colspan=\"4\">");
         buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
 		
         buf.append("  <tr>\n");
         buf.append("  <td>\n");
         buf.append("      " + TABLE_START);
         buf.append("        <tr>\n");

 		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
 		buf.append(renderSBText(renderSBLabel("Case ID:", caseId)));
 		
         buf.append("    </tr>\n");
         buf.append("    </table>\n");
         buf.append("  </td>\n");
         buf.append("  </tr>\n");

         buf.append("</table>");
         buf.append("</td>");
         buf.append("</tr>");
 		
    	 
    	 return buf.toString();
	}

     private String renderTax(SummaryBarViewHelper view) {
         StringBuffer buf = new StringBuffer(1024);
 		
 		String companyCode = view.getCompanyCode();
 		String name = view.getProducerName();
 		String taxId = view.getTaxID();		
 		String npn = view.getNationalProdNo();
 		
         buf.append("<tr height=\"20px\">");
         buf.append("<td width=\"100%\" colspan=\"4\">");
         buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
 		
         buf.append("  <tr>\n");
         buf.append("  <td>\n");
         buf.append("      " + TABLE_START);
         buf.append("        <tr>\n");

 		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
 		if(name != null && !name.trim().equalsIgnoreCase(""))
 			buf.append(renderSBText(renderSBLabel("Producer:", name)));
 		buf.append(renderSBText(renderSBLabel("TaxID:", taxId)));
 		if(npn.equalsIgnoreCase("0")){
 			npn="";
 		    buf.append(renderSBText(renderSBLabel("NPN:", npn)));
 		}else if(!npn.trim().equalsIgnoreCase(""))
 			buf.append(renderSBText(renderSBLabel("NPN:", npn)));	
 		
         buf.append("    </tr>\n");
         buf.append("    </table>\n");
         buf.append("  </td>\n");
         buf.append("  </tr>\n");

         buf.append("</table>");
         buf.append("</td>");
         buf.append("</tr>");
 		
         return buf.toString();
 	}

	private String renderAgency(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String name = view.getAgencyName();
		String id = view.getAgencyNumber();
		
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
		if(name!=null && name.trim().length()>0)
			buf.append(renderSBText(renderSBLabel("Office Name:", name)));
		buf.append(renderSBText(renderSBLabel("Office ID:", id)));

        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }

	private String renderGeneral(SummaryBarViewHelper view) {
    	
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
			
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }	
	
     private String renderTemplate(SummaryBarViewHelper view) {
     	
    	 StringBuffer buf = new StringBuffer(1024);
 		
 		 String companyCode = view.getCompanyCode();
 		 String name = view.getTempateName();
 		 String id = view.getTempateId();
 		
         buf.append("<tr height=\"20px\">");
         buf.append("<td width=\"100%\" colspan=\"4\">");
         buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
 		
         buf.append("  <tr>\n");
         buf.append("  <td>\n");
         buf.append("      " + TABLE_START);
         buf.append("        <tr>\n");

 		 buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
 		 if(name!=null && name.trim().length()>0)
 			 buf.append(renderSBText(renderSBLabel("Template Name:", name)));
 		 buf.append(renderSBText(renderSBLabel("Template ID:", id)));

         buf.append("    </tr>\n");
         buf.append("    </table>\n");
         buf.append("  </td>\n");
         buf.append("  </tr>\n");

         buf.append("</table>");
         buf.append("</td>");
         buf.append("</tr>");
 		
         return buf.toString();
     }
     
     
	/**
     * @return SummaryBarViewHelper
     */
     public SummaryBarViewHelper buildSummaryBar(UserContext userContext,PolicyCommission policyComm) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(policyComm.getCompanyCode()).trim());
        String typeOfSearch = ((PPlusUserContext)userContext).getTypeOfSearch();
        if(typeOfSearch!=null)
        {
        	if(typeOfSearch.equalsIgnoreCase("CASE MAINTENANCE") || typeOfSearch.equalsIgnoreCase("CASE-SIGNING AGENTS") || typeOfSearch.equalsIgnoreCase("CASE ADD")){
            	summaryBar.setCaseId(policyComm.getPlanId());
            }
        }
        
        summaryBar.setPolicyID(DAOUtils.safeString(policyComm.getPolicyNumber()).trim());
        summaryBar.setInsuredLastName(DAOUtils.safeString(policyComm.getInsuredLastName())); 
        summaryBar.setStatCompanyCode(DAOUtils.safeString(policyComm.getStatutoryCompanyCode())); 

        return summaryBar;
    }

    /**
     * @return SummaryBarViewHelper
     */
    public SummaryBarViewHelper buildSummaryBar(UserContext userContext,Producer producer) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(producer.getCompanyCode()).trim());
        summaryBar.setProducerID(DAOUtils.safeString(producer.getProducerId()).trim());
        summaryBar.setProducerName(DAOUtils.safeString(producer.getFullName()).trim());
        summaryBar.setTaxID(DAOUtils.safeString(producer.getMstrAgentId()).trim());        
        summaryBar.setNationalProdNo(DAOUtils.safeString(producer.getNationalProdNo())); 
        return summaryBar;
    }
    
    public SummaryBarViewHelper buildSummaryBar(UserContext userContext,AgentTemplate agentTemplate) 
    {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(agentTemplate.getCompanyCode()).trim());
        summaryBar.setTempateId(DAOUtils.safeString(agentTemplate.getAgentId()).trim());
        summaryBar.setTempateName(DAOUtils.safeString(agentTemplate.getCorporateName()).trim());

        return summaryBar;
    }
    
	private String renderPolicy(SummaryBarViewHelper view)
    {
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String name = view.getInsuredLastName();
		String id = view.getPolicyID();
		String statCompCode = view.getStatCompanyCode();
		
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
		buf.append(renderSBText(renderSBLabel("Stat. Company:", statCompCode)));
		buf.append(renderSBText(renderSBLabel("Name:", name)));
		buf.append(renderSBText(renderSBLabel("Policy:", id)));
		
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }

	private String renderProducer(SummaryBarViewHelper view)
    {
        StringBuffer buf = new StringBuffer(1024);
		
		String companyCode = view.getCompanyCode();
		String name = view.getProducerName();
		String id = view.getProducerID();
		String taxId = view.getTaxID();		
		String npn = view.getNationalProdNo();
		
        buf.append("<tr height=\"20px\">");
        buf.append("<td width=\"100%\" colspan=\"4\">");
        buf.append("<table width=\"100%\" cellspacing=\"0px\" cellpadding=\"0px\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">");
		
        buf.append("  <tr>\n");
        buf.append("  <td>\n");
        buf.append("      " + TABLE_START);
        buf.append("        <tr>\n");

		buf.append(renderSBText(renderSBLabel("Company:", companyCode)));
		if(name != null && !name.trim().equalsIgnoreCase(""))
			buf.append(renderSBText(renderSBLabel("Producer:", name)));
		buf.append(renderSBText(renderSBLabel("Producer ID:", id)));
		buf.append(renderSBText(renderSBLabel("SSN:", taxId)));
		if(npn.equalsIgnoreCase("0")){
			npn="";
		    buf.append(renderSBText(renderSBLabel("NPN:", npn)));
		}
		if(npn!=null && !npn.trim().equalsIgnoreCase(""))
			buf.append(renderSBText(renderSBLabel("NPN:", npn)));	
		
		
        buf.append("    </tr>\n");
        buf.append("    </table>\n");
        buf.append("  </td>\n");
        buf.append("  </tr>\n");

        buf.append("</table>");
        buf.append("</td>");
        buf.append("</tr>");
		
        return buf.toString();
    }

	public SummaryBarViewHelper buildSummaryBar(PPlusUserContext userContext, Agency agency) {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        if (agency!=null){  //To check the case of "Office Add"
        summaryBar.setCompanyCode(DAOUtils.safeString(agency.getCompanyCode()).trim());
        summaryBar.setAgencyNumber(DAOUtils.safeString(agency.getAgencyNumber()).trim());
        if(agency.getAgencyName()!=null)
        	summaryBar.setAgencyName(DAOUtils.safeString(agency.getAgencyName()).trim());
        }
        return summaryBar;
	}
	
	public SummaryBarViewHelper buildSummaryBar(PPlusUserContext userContext) {
        SummaryBarViewHelper summaryBar = new SummaryBarViewHelper();
        summaryBar.setCompanyCode(DAOUtils.safeString(userContext.getCompanyCode()).trim());

        return summaryBar;
	}	
}
