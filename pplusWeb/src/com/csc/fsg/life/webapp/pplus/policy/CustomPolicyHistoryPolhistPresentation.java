package com.csc.fsg.life.webapp.pplus.policy;

import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.pplus.policy.bo.*;
import com.csc.fsg.life.pplus.policy.copyobject.*;

/**
 * This class extends the copy object used to represent a Policy History envent,
 * in order to provide display support not afforded by the original copy object.
 */
public class CustomPolicyHistoryPolhistPresentation
	extends PolicyHistoryPolhistIndexLineCopyObject
{
	private static final long serialVersionUID = -1374709818369384090L;

	/**
	 * Default constructor.
	 */
	public CustomPolicyHistoryPolhistPresentation()
		throws CopyObjectException
	{
		super();
	}

	/**
	 * This constructor is intended for use from a backing bean.
	 * <p>
	 * Note, that this constructor creates a deep copy of the original object
	 * object, and therefore is not suitable for pages, where it might represent
	 * updateable data.
	 */
	public CustomPolicyHistoryPolhistPresentation(UserContext userContext, PolicyHistoryPolhistIndexLine wrappedObject)
		throws CopyObjectException
	{
		this();
		assert (wrappedObject instanceof PolicyHistoryPolhistIndexLineCopyObject) 
		     : "Invalid initialization of CustomPolicyHistoryPolhistPresentation";

		PolicyHistoryPolhistIndexLineCopyObject wrappedCopyObject = (PolicyHistoryPolhistIndexLineCopyObject) wrappedObject;
		init(userContext, wrappedCopyObject.toBytes());
	}

	/**
	 * This override is provided in order to blank out display of Trx Amount,
	 * unless the copy object represents an actual event.
	 */
	@Override
	public Double getTrxAmount()
	{
		if (getCompanyCode().length() > 0 && getPolicyNumber().length() > 0)
			return super.getTrxAmount();
		else
			return null;
	}

	/**
	 * This override is provided in order to blank out display of Basis Amount,
	 * unless the copy object represents an actual event.
	 */
	@Override
	public Double getBasisAmount()
	{
		if (getCompanyCode().length() > 0 && getPolicyNumber().length() > 0)
			return super.getBasisAmount();
		else
			return null;
	}

	/**
	 * This override is provided in order to blank out display of Number of
	 * Lives, unless the copy object represents an actual event.
	 */
	@Override
	public Long getNumberOfLives()
	{
		Long nbr = super.getNumberOfLives();
		
		if (nbr.intValue() > 0)
			return nbr;
		else
			return null;
	}

	/**
	 * This method is provided in order to blank out display of Reversal Code,
	 * unless the copy object represents an actual event.
	 */
	public Boolean getBooleanReversalCode()
	{
		Boolean isReversal = null;

		if (getCompanyCode().length() > 0 && getPolicyNumber().length() > 0)
		{
			if (getReversalCode().length() > 0)
				isReversal = Boolean.TRUE;
			else
				isReversal = Boolean.FALSE;
		}

		return isReversal;
	}

	/**
	 * This method combines contents of three copybook fields:
	 * COMM-RATE-VAR-CD-A, COMM-RATE-VAR-CD-B, and COMM-RATE-VAR-CD-C into one
	 * display field. The individual values are separated for display purposes
	 * by the ',' character.
	 */
	public String getAddInCommVar()
	{
		StringBuffer buf = new StringBuffer(getCommRateVarCdA());

		String rateB = getCommRateVarCdB();
		if (rateB.length() > 0)
		{
			if (buf.length() > 0)
				buf.append(',');

			buf.append(rateB);
		}

		String rateC = getCommRateVarCdC();
		if (rateC.length() > 0)
		{
			if (buf.length() > 0)
				buf.append(',');

			buf.append(rateC);
		}

		return buf.toString();
	}
}
