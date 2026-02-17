package com.csc.fsg.life.webapp.csvimport.driver;

import java.io.*;

import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.entity.*;

/**
 * A factory class, which provides a centralized facility for creating instances
 * of <em>CsvEntity</em> subclasses.
 */
class CsvEntityFactory
{
	/**
	 * A factory method used to create and return an instance of a concreate
	 * subclass of <em>CsvEntity</em>, matching the provided value of
	 * <em>CsvEntityType</em>.
	 */
	static CsvEntity getEntityInstance(PPlusUserContext userContext, ManagedBeanFactory beanFactory, CsvEntityType type, String[] headers, String csvInputLine, int csvLineNbr)
		throws IOException
	{
		switch (type)
		{
			case APR:
				return new CsvAgentPersonal(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMOPT:
				return new CsvAgentCommissionOptions(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMNUM:
				return new CsvAgentCommunicationNumber(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ADDR:
				return new CsvAgentAddress(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case TPID:
				return new CsvAgentTradingPartnerId(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACH:
				return new CsvAgentAchievement(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case GOAL:
				return new CsvAgentGoal(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CTRT:
				return new CsvAgentContract(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACR:
				return new CsvAgentCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACROVR:
				return new CsvAgentCommissionRateOverride(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LIC:
				return new CsvAgentLicense(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LICLOA:
				return new CsvAgentLicenseLoa(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case FINRA:
				return new CsvAgentFinraLicense(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APT:
				return new CsvAgentAppointment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APTLOA:
				return new CsvAgentAppointmentLoa(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CONTED:
				return new CsvAgentContinuingEducation(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COUNTY:
				return new CsvAgentCountyAppointment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
// SHK
			case NOTE:
				return new CsvNote(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
// SHK
			case POLADD:
				return new CsvPolicyAdd(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COVADD:
				return new CsvCoverageAdd(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case PAY:
				return new CsvPayment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ADV:
				return new CsvAdvanceCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ABC:
				return new CsvAssetBasedCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case TERM:
				return new CsvTermination(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case POLDEL:
				return new CsvPolicyDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COI:
				return new CsvCostOfInsurance(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
// SHK
			case CAJ:
				return new CsvAgentAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
// SHK
			case RETCOMM:
				return new CsvRetainedCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);

			default:
				return null;
		}
	}
}
