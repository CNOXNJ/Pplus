package com.csc.fsg.life.webapp.pplus.policy;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;




/**
 * Basic backing bean for the CompensationAccumulators event.
 */
public class CompensationAccumulatorsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object PolhierModel. */
	protected List polhierModel = new ArrayList();

	/** Non-Business Object field for property regCommDetail. */
	protected Double regCommDetail;

	/** Non-Business Object field for property renewRegCommDetail. */
	protected Double renewRegCommDetail;

	/** Non-Business Object field for property regSfeeCommDetail. */
	protected Double regSfeeCommDetail;

	/** Non-Business Object field for property dumpInComm. */
	protected Double dumpInComm;

	/** Non-Business Object field for property renewDumpinComm. */
	protected Double renewDumpinComm;

	/** Non-Business Object field for property sfeeDumpInComm. */
	protected Double sfeeDumpInComm;

	/** Non-Business Object field for property totalFirstYr. */
	protected Double totalFirstYr;

	/** Non-Business Object field for property totRenewal. */
	protected Double totRenewal;

	/** Non-Business Object field for property totalComm. */
	protected Double totalComm;

	/** Non-Business Object field for property cat1Comm. */
	protected Double cat1Comm;

	/** Non-Business Object field for property renewCat1Comm. */
	protected Double renewCat1Comm;

	/** Non-Business Object field for property sfeeCat1Comm. */
	protected Double sfeeCat1Comm;

	/** Non-Business Object field for property cat2Comm. */
	protected Double cat2Comm;

	/** Non-Business Object field for property renewCat2Comm. */
	protected Double renewCat2Comm;

	/** Non-Business Object field for property sfeeCat2Comm. */
	protected Double sfeeCat2Comm;

	/** Non-Business Object field for property cat3Comm. */
	protected Double cat3Comm;

	/** Non-Business Object field for property renewCat3Comm. */
	protected Double renewCat3Comm;

	/** Non-Business Object field for property sfeeCat3Comm. */
	protected Double sfeeCat3Comm;

	/** Non-Business Object field for property totalFirstYrCat. */
	protected Double totalFirstYrCat;

	/** Non-Business Object field for property totalRenewalCat. */
	protected Double totalRenewalCat;

	/** Non-Business Object field for property totalCommCat. */
	protected Double totalCommCat;

	/** Non-Business Object field for property coiCommissions. */
	protected Double coiCommissions;

	/** Non-Business Object field for property assetBasedComm. */
	protected Double assetBasedComm;

	/** Non-Business Object field for property expenseAllowances. */
	protected Double expenseAllowances;

	/** Non-Business Object field for property gtRegComm. */
	protected Double gtRegComm;

	/** Non-Business Object field for property gtRenewRegComm. */
	protected Double gtRenewRegComm;

	/** Non-Business Object field for property gtRegSfeeComm. */
	protected Double gtRegSfeeComm;

	/** Non-Business Object field for property gtDumpInComm. */
	protected Double gtDumpInComm;

	/** Non-Business Object field for property gtRenewDumpInComm. */
	protected Double gtRenewDumpInComm;

	/** Non-Business Object field for property gtSfeeDumpInComm. */
	protected Double gtSfeeDumpInComm;

	/** Non-Business Object field for property gtTotal1Comm. */
	protected Double gtTotal1Comm;

	/** Non-Business Object field for property gtTotal2Comm. */
	protected Double gtTotal2Comm;

	/** Non-Business Object field for property gtTotal3Comm. */
	protected Double gtTotal3Comm;

	/** Non-Business Object field for property gtCat1Comm. */
	protected Double gtCat1Comm;

	/** Non-Business Object field for property gtRenewCat1Comm. */
	protected Double gtRenewCat1Comm;

	/** Non-Business Object field for property gtSfeeCat1Comm. */
	protected Double gtSfeeCat1Comm;

	/** Non-Business Object field for property gtCat2Comm. */
	protected Double gtCat2Comm;

	/** Non-Business Object field for property gtRenewCat2Comm. */
	protected Double gtRenewCat2Comm;

	/** Non-Business Object field for property gtSfeeCat2Comm. */
	protected Double gtSfeeCat2Comm;

	/** Non-Business Object field for property gtCat3Comm. */
	protected Double gtCat3Comm;

	/** Non-Business Object field for property gtRenewCat3Comm. */
	protected Double gtRenewCat3Comm;

	/** Non-Business Object field for property gtSfeeCat3Comm. */
	protected Double gtSfeeCat3Comm;

	/** Non-Business Object field for property gtTotalCatComm. */
	protected Double gtTotalCatComm;

	/** Non-Business Object field for property gtTotalRenewCatComm. */
	protected Double gtTotalRenewCatComm;

	/** Non-Business Object field for property gtTotalSfeeCatComm. */
	protected Double gtTotalSfeeCatComm;

	/** Non-Business Object field for property gtCoiCommissions. */
	protected Double gtCoiCommissions;

	/** Non-Business Object field for property gtAssetbasedComm. */
	protected Double gtAssetbasedComm;

	/** Non-Business Object field for property gtExpenseAllow. */
	protected Double gtExpenseAllow;


	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		

		setInitialized(true);	
	}


	/**
	 * Returns the list of PolhierModel objects. 
	 * @return the list of PolhierModel objects. 
	 */
	public List getPolhierModel()
	{
		return polhierModel;
	}

	/**
	 * Returns the RegCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RegCommDetail presentation only field.
	 * @see #setRegCommDetail
	 */
	public Double getRegCommDetail()
	{
		return regCommDetail;
	}
		
	/**
	 * Sets the RegCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RegCommDetail presentation only field.
	 * @see #getRegCommDetail
	 */
	public void setRegCommDetail(Double value)
	{
		regCommDetail = value;
	}

	/**
	 * Returns the RenewRegCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewRegCommDetail presentation only field.
	 * @see #setRenewRegCommDetail
	 */
	public Double getRenewRegCommDetail()
	{
		return renewRegCommDetail;
	}
		
	/**
	 * Sets the RenewRegCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewRegCommDetail presentation only field.
	 * @see #getRenewRegCommDetail
	 */
	public void setRenewRegCommDetail(Double value)
	{
		renewRegCommDetail = value;
	}

	/**
	 * Returns the RegSfeeCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RegSfeeCommDetail presentation only field.
	 * @see #setRegSfeeCommDetail
	 */
	public Double getRegSfeeCommDetail()
	{
		return regSfeeCommDetail;
	}
		
	/**
	 * Sets the RegSfeeCommDetail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RegSfeeCommDetail presentation only field.
	 * @see #getRegSfeeCommDetail
	 */
	public void setRegSfeeCommDetail(Double value)
	{
		regSfeeCommDetail = value;
	}

	/**
	 * Returns the DumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DumpInComm presentation only field.
	 * @see #setDumpInComm
	 */
	public Double getDumpInComm()
	{
		return dumpInComm;
	}
		
	/**
	 * Sets the DumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DumpInComm presentation only field.
	 * @see #getDumpInComm
	 */
	public void setDumpInComm(Double value)
	{
		dumpInComm = value;
	}

	/**
	 * Returns the RenewDumpinComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewDumpinComm presentation only field.
	 * @see #setRenewDumpinComm
	 */
	public Double getRenewDumpinComm()
	{
		return renewDumpinComm;
	}
		
	/**
	 * Sets the RenewDumpinComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewDumpinComm presentation only field.
	 * @see #getRenewDumpinComm
	 */
	public void setRenewDumpinComm(Double value)
	{
		renewDumpinComm = value;
	}

	/**
	 * Returns the SfeeDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SfeeDumpInComm presentation only field.
	 * @see #setSfeeDumpInComm
	 */
	public Double getSfeeDumpInComm()
	{
		return sfeeDumpInComm;
	}
		
	/**
	 * Sets the SfeeDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SfeeDumpInComm presentation only field.
	 * @see #getSfeeDumpInComm
	 */
	public void setSfeeDumpInComm(Double value)
	{
		sfeeDumpInComm = value;
	}

	/**
	 * Returns the TotalFirstYr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalFirstYr presentation only field.
	 * @see #setTotalFirstYr
	 */
	public Double getTotalFirstYr()
	{
		return totalFirstYr;
	}
		
	/**
	 * Sets the TotalFirstYr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalFirstYr presentation only field.
	 * @see #getTotalFirstYr
	 */
	public void setTotalFirstYr(Double value)
	{
		totalFirstYr = value;
	}

	/**
	 * Returns the TotRenewal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotRenewal presentation only field.
	 * @see #setTotRenewal
	 */
	public Double getTotRenewal()
	{
		return totRenewal;
	}
		
	/**
	 * Sets the TotRenewal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotRenewal presentation only field.
	 * @see #getTotRenewal
	 */
	public void setTotRenewal(Double value)
	{
		totRenewal = value;
	}

	/**
	 * Returns the TotalComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalComm presentation only field.
	 * @see #setTotalComm
	 */
	public Double getTotalComm()
	{
		return totalComm;
	}
		
	/**
	 * Sets the TotalComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalComm presentation only field.
	 * @see #getTotalComm
	 */
	public void setTotalComm(Double value)
	{
		totalComm = value;
	}

	/**
	 * Returns the Cat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat1Comm presentation only field.
	 * @see #setCat1Comm
	 */
	public Double getCat1Comm()
	{
		return cat1Comm;
	}
		
	/**
	 * Sets the Cat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat1Comm presentation only field.
	 * @see #getCat1Comm
	 */
	public void setCat1Comm(Double value)
	{
		cat1Comm = value;
	}

	/**
	 * Returns the RenewCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat1Comm presentation only field.
	 * @see #setRenewCat1Comm
	 */
	public Double getRenewCat1Comm()
	{
		return renewCat1Comm;
	}
		
	/**
	 * Sets the RenewCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat1Comm presentation only field.
	 * @see #getRenewCat1Comm
	 */
	public void setRenewCat1Comm(Double value)
	{
		renewCat1Comm = value;
	}

	/**
	 * Returns the SfeeCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SfeeCat1Comm presentation only field.
	 * @see #setSfeeCat1Comm
	 */
	public Double getSfeeCat1Comm()
	{
		return sfeeCat1Comm;
	}
		
	/**
	 * Sets the SfeeCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SfeeCat1Comm presentation only field.
	 * @see #getSfeeCat1Comm
	 */
	public void setSfeeCat1Comm(Double value)
	{
		sfeeCat1Comm = value;
	}

	/**
	 * Returns the Cat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat2Comm presentation only field.
	 * @see #setCat2Comm
	 */
	public Double getCat2Comm()
	{
		return cat2Comm;
	}
		
	/**
	 * Sets the Cat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat2Comm presentation only field.
	 * @see #getCat2Comm
	 */
	public void setCat2Comm(Double value)
	{
		cat2Comm = value;
	}

	/**
	 * Returns the RenewCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat2Comm presentation only field.
	 * @see #setRenewCat2Comm
	 */
	public Double getRenewCat2Comm()
	{
		return renewCat2Comm;
	}
		
	/**
	 * Sets the RenewCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat2Comm presentation only field.
	 * @see #getRenewCat2Comm
	 */
	public void setRenewCat2Comm(Double value)
	{
		renewCat2Comm = value;
	}

	/**
	 * Returns the SfeeCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SfeeCat2Comm presentation only field.
	 * @see #setSfeeCat2Comm
	 */
	public Double getSfeeCat2Comm()
	{
		return sfeeCat2Comm;
	}
		
	/**
	 * Sets the SfeeCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SfeeCat2Comm presentation only field.
	 * @see #getSfeeCat2Comm
	 */
	public void setSfeeCat2Comm(Double value)
	{
		sfeeCat2Comm = value;
	}

	/**
	 * Returns the Cat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cat3Comm presentation only field.
	 * @see #setCat3Comm
	 */
	public Double getCat3Comm()
	{
		return cat3Comm;
	}
		
	/**
	 * Sets the Cat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cat3Comm presentation only field.
	 * @see #getCat3Comm
	 */
	public void setCat3Comm(Double value)
	{
		cat3Comm = value;
	}

	/**
	 * Returns the RenewCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewCat3Comm presentation only field.
	 * @see #setRenewCat3Comm
	 */
	public Double getRenewCat3Comm()
	{
		return renewCat3Comm;
	}
		
	/**
	 * Sets the RenewCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewCat3Comm presentation only field.
	 * @see #getRenewCat3Comm
	 */
	public void setRenewCat3Comm(Double value)
	{
		renewCat3Comm = value;
	}

	/**
	 * Returns the SfeeCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SfeeCat3Comm presentation only field.
	 * @see #setSfeeCat3Comm
	 */
	public Double getSfeeCat3Comm()
	{
		return sfeeCat3Comm;
	}
		
	/**
	 * Sets the SfeeCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SfeeCat3Comm presentation only field.
	 * @see #getSfeeCat3Comm
	 */
	public void setSfeeCat3Comm(Double value)
	{
		sfeeCat3Comm = value;
	}

	/**
	 * Returns the TotalFirstYrCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalFirstYrCat presentation only field.
	 * @see #setTotalFirstYrCat
	 */
	public Double getTotalFirstYrCat()
	{
		return totalFirstYrCat;
	}
		
	/**
	 * Sets the TotalFirstYrCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalFirstYrCat presentation only field.
	 * @see #getTotalFirstYrCat
	 */
	public void setTotalFirstYrCat(Double value)
	{
		totalFirstYrCat = value;
	}

	/**
	 * Returns the TotalRenewalCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalRenewalCat presentation only field.
	 * @see #setTotalRenewalCat
	 */
	public Double getTotalRenewalCat()
	{
		return totalRenewalCat;
	}
		
	/**
	 * Sets the TotalRenewalCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalRenewalCat presentation only field.
	 * @see #getTotalRenewalCat
	 */
	public void setTotalRenewalCat(Double value)
	{
		totalRenewalCat = value;
	}

	/**
	 * Returns the TotalCommCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalCommCat presentation only field.
	 * @see #setTotalCommCat
	 */
	public Double getTotalCommCat()
	{
		return totalCommCat;
	}
		
	/**
	 * Sets the TotalCommCat presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalCommCat presentation only field.
	 * @see #getTotalCommCat
	 */
	public void setTotalCommCat(Double value)
	{
		totalCommCat = value;
	}

	/**
	 * Returns the CoiCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoiCommissions presentation only field.
	 * @see #setCoiCommissions
	 */
	public Double getCoiCommissions()
	{
		return coiCommissions;
	}
		
	/**
	 * Sets the CoiCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoiCommissions presentation only field.
	 * @see #getCoiCommissions
	 */
	public void setCoiCommissions(Double value)
	{
		coiCommissions = value;
	}

	/**
	 * Returns the AssetBasedComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AssetBasedComm presentation only field.
	 * @see #setAssetBasedComm
	 */
	public Double getAssetBasedComm()
	{
		return assetBasedComm;
	}
		
	/**
	 * Sets the AssetBasedComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AssetBasedComm presentation only field.
	 * @see #getAssetBasedComm
	 */
	public void setAssetBasedComm(Double value)
	{
		assetBasedComm = value;
	}

	/**
	 * Returns the ExpenseAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseAllowances presentation only field.
	 * @see #setExpenseAllowances
	 */
	public Double getExpenseAllowances()
	{
		return expenseAllowances;
	}
		
	/**
	 * Sets the ExpenseAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseAllowances presentation only field.
	 * @see #getExpenseAllowances
	 */
	public void setExpenseAllowances(Double value)
	{
		expenseAllowances = value;
	}

	/**
	 * Returns the GtRegComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRegComm presentation only field.
	 * @see #setGtRegComm
	 */
	public Double getGtRegComm()
	{
		return gtRegComm;
	}
		
	/**
	 * Sets the GtRegComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRegComm presentation only field.
	 * @see #getGtRegComm
	 */
	public void setGtRegComm(Double value)
	{
		gtRegComm = value;
	}

	/**
	 * Returns the GtRenewRegComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRenewRegComm presentation only field.
	 * @see #setGtRenewRegComm
	 */
	public Double getGtRenewRegComm()
	{
		return gtRenewRegComm;
	}
		
	/**
	 * Sets the GtRenewRegComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRenewRegComm presentation only field.
	 * @see #getGtRenewRegComm
	 */
	public void setGtRenewRegComm(Double value)
	{
		gtRenewRegComm = value;
	}

	/**
	 * Returns the GtRegSfeeComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRegSfeeComm presentation only field.
	 * @see #setGtRegSfeeComm
	 */
	public Double getGtRegSfeeComm()
	{
		return gtRegSfeeComm;
	}
		
	/**
	 * Sets the GtRegSfeeComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRegSfeeComm presentation only field.
	 * @see #getGtRegSfeeComm
	 */
	public void setGtRegSfeeComm(Double value)
	{
		gtRegSfeeComm = value;
	}

	/**
	 * Returns the GtDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtDumpInComm presentation only field.
	 * @see #setGtDumpInComm
	 */
	public Double getGtDumpInComm()
	{
		return gtDumpInComm;
	}
		
	/**
	 * Sets the GtDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtDumpInComm presentation only field.
	 * @see #getGtDumpInComm
	 */
	public void setGtDumpInComm(Double value)
	{
		gtDumpInComm = value;
	}

	/**
	 * Returns the GtRenewDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRenewDumpInComm presentation only field.
	 * @see #setGtRenewDumpInComm
	 */
	public Double getGtRenewDumpInComm()
	{
		return gtRenewDumpInComm;
	}
		
	/**
	 * Sets the GtRenewDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRenewDumpInComm presentation only field.
	 * @see #getGtRenewDumpInComm
	 */
	public void setGtRenewDumpInComm(Double value)
	{
		gtRenewDumpInComm = value;
	}

	/**
	 * Returns the GtSfeeDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtSfeeDumpInComm presentation only field.
	 * @see #setGtSfeeDumpInComm
	 */
	public Double getGtSfeeDumpInComm()
	{
		return gtSfeeDumpInComm;
	}
		
	/**
	 * Sets the GtSfeeDumpInComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtSfeeDumpInComm presentation only field.
	 * @see #getGtSfeeDumpInComm
	 */
	public void setGtSfeeDumpInComm(Double value)
	{
		gtSfeeDumpInComm = value;
	}

	/**
	 * Returns the GtTotal1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotal1Comm presentation only field.
	 * @see #setGtTotal1Comm
	 */
	public Double getGtTotal1Comm()
	{
		return gtTotal1Comm;
	}
		
	/**
	 * Sets the GtTotal1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotal1Comm presentation only field.
	 * @see #getGtTotal1Comm
	 */
	public void setGtTotal1Comm(Double value)
	{
		gtTotal1Comm = value;
	}

	/**
	 * Returns the GtTotal2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotal2Comm presentation only field.
	 * @see #setGtTotal2Comm
	 */
	public Double getGtTotal2Comm()
	{
		return gtTotal2Comm;
	}
		
	/**
	 * Sets the GtTotal2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotal2Comm presentation only field.
	 * @see #getGtTotal2Comm
	 */
	public void setGtTotal2Comm(Double value)
	{
		gtTotal2Comm = value;
	}

	/**
	 * Returns the GtTotal3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotal3Comm presentation only field.
	 * @see #setGtTotal3Comm
	 */
	public Double getGtTotal3Comm()
	{
		return gtTotal3Comm;
	}
		
	/**
	 * Sets the GtTotal3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotal3Comm presentation only field.
	 * @see #getGtTotal3Comm
	 */
	public void setGtTotal3Comm(Double value)
	{
		gtTotal3Comm = value;
	}

	/**
	 * Returns the GtCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtCat1Comm presentation only field.
	 * @see #setGtCat1Comm
	 */
	public Double getGtCat1Comm()
	{
		return gtCat1Comm;
	}
		
	/**
	 * Sets the GtCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtCat1Comm presentation only field.
	 * @see #getGtCat1Comm
	 */
	public void setGtCat1Comm(Double value)
	{
		gtCat1Comm = value;
	}

	/**
	 * Returns the GtRenewCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRenewCat1Comm presentation only field.
	 * @see #setGtRenewCat1Comm
	 */
	public Double getGtRenewCat1Comm()
	{
		return gtRenewCat1Comm;
	}
		
	/**
	 * Sets the GtRenewCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRenewCat1Comm presentation only field.
	 * @see #getGtRenewCat1Comm
	 */
	public void setGtRenewCat1Comm(Double value)
	{
		gtRenewCat1Comm = value;
	}

	/**
	 * Returns the GtSfeeCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtSfeeCat1Comm presentation only field.
	 * @see #setGtSfeeCat1Comm
	 */
	public Double getGtSfeeCat1Comm()
	{
		return gtSfeeCat1Comm;
	}
		
	/**
	 * Sets the GtSfeeCat1Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtSfeeCat1Comm presentation only field.
	 * @see #getGtSfeeCat1Comm
	 */
	public void setGtSfeeCat1Comm(Double value)
	{
		gtSfeeCat1Comm = value;
	}

	/**
	 * Returns the GtCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtCat2Comm presentation only field.
	 * @see #setGtCat2Comm
	 */
	public Double getGtCat2Comm()
	{
		return gtCat2Comm;
	}
		
	/**
	 * Sets the GtCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtCat2Comm presentation only field.
	 * @see #getGtCat2Comm
	 */
	public void setGtCat2Comm(Double value)
	{
		gtCat2Comm = value;
	}

	/**
	 * Returns the GtRenewCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRenewCat2Comm presentation only field.
	 * @see #setGtRenewCat2Comm
	 */
	public Double getGtRenewCat2Comm()
	{
		return gtRenewCat2Comm;
	}
		
	/**
	 * Sets the GtRenewCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRenewCat2Comm presentation only field.
	 * @see #getGtRenewCat2Comm
	 */
	public void setGtRenewCat2Comm(Double value)
	{
		gtRenewCat2Comm = value;
	}

	/**
	 * Returns the GtSfeeCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtSfeeCat2Comm presentation only field.
	 * @see #setGtSfeeCat2Comm
	 */
	public Double getGtSfeeCat2Comm()
	{
		return gtSfeeCat2Comm;
	}
		
	/**
	 * Sets the GtSfeeCat2Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtSfeeCat2Comm presentation only field.
	 * @see #getGtSfeeCat2Comm
	 */
	public void setGtSfeeCat2Comm(Double value)
	{
		gtSfeeCat2Comm = value;
	}

	/**
	 * Returns the GtCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtCat3Comm presentation only field.
	 * @see #setGtCat3Comm
	 */
	public Double getGtCat3Comm()
	{
		return gtCat3Comm;
	}
		
	/**
	 * Sets the GtCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtCat3Comm presentation only field.
	 * @see #getGtCat3Comm
	 */
	public void setGtCat3Comm(Double value)
	{
		gtCat3Comm = value;
	}

	/**
	 * Returns the GtRenewCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtRenewCat3Comm presentation only field.
	 * @see #setGtRenewCat3Comm
	 */
	public Double getGtRenewCat3Comm()
	{
		return gtRenewCat3Comm;
	}
		
	/**
	 * Sets the GtRenewCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtRenewCat3Comm presentation only field.
	 * @see #getGtRenewCat3Comm
	 */
	public void setGtRenewCat3Comm(Double value)
	{
		gtRenewCat3Comm = value;
	}

	/**
	 * Returns the GtSfeeCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtSfeeCat3Comm presentation only field.
	 * @see #setGtSfeeCat3Comm
	 */
	public Double getGtSfeeCat3Comm()
	{
		return gtSfeeCat3Comm;
	}
		
	/**
	 * Sets the GtSfeeCat3Comm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtSfeeCat3Comm presentation only field.
	 * @see #getGtSfeeCat3Comm
	 */
	public void setGtSfeeCat3Comm(Double value)
	{
		gtSfeeCat3Comm = value;
	}

	/**
	 * Returns the GtTotalCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotalCatComm presentation only field.
	 * @see #setGtTotalCatComm
	 */
	public Double getGtTotalCatComm()
	{
		return gtTotalCatComm;
	}
		
	/**
	 * Sets the GtTotalCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotalCatComm presentation only field.
	 * @see #getGtTotalCatComm
	 */
	public void setGtTotalCatComm(Double value)
	{
		gtTotalCatComm = value;
	}

	/**
	 * Returns the GtTotalRenewCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotalRenewCatComm presentation only field.
	 * @see #setGtTotalRenewCatComm
	 */
	public Double getGtTotalRenewCatComm()
	{
		return gtTotalRenewCatComm;
	}
		
	/**
	 * Sets the GtTotalRenewCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotalRenewCatComm presentation only field.
	 * @see #getGtTotalRenewCatComm
	 */
	public void setGtTotalRenewCatComm(Double value)
	{
		gtTotalRenewCatComm = value;
	}

	/**
	 * Returns the GtTotalSfeeCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtTotalSfeeCatComm presentation only field.
	 * @see #setGtTotalSfeeCatComm
	 */
	public Double getGtTotalSfeeCatComm()
	{
		return gtTotalSfeeCatComm;
	}
		
	/**
	 * Sets the GtTotalSfeeCatComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtTotalSfeeCatComm presentation only field.
	 * @see #getGtTotalSfeeCatComm
	 */
	public void setGtTotalSfeeCatComm(Double value)
	{
		gtTotalSfeeCatComm = value;
	}

	/**
	 * Returns the GtCoiCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtCoiCommissions presentation only field.
	 * @see #setGtCoiCommissions
	 */
	public Double getGtCoiCommissions()
	{
		return gtCoiCommissions;
	}
		
	/**
	 * Sets the GtCoiCommissions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtCoiCommissions presentation only field.
	 * @see #getGtCoiCommissions
	 */
	public void setGtCoiCommissions(Double value)
	{
		gtCoiCommissions = value;
	}

	/**
	 * Returns the GtAssetbasedComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtAssetbasedComm presentation only field.
	 * @see #setGtAssetbasedComm
	 */
	public Double getGtAssetbasedComm()
	{
		return gtAssetbasedComm;
	}
		
	/**
	 * Sets the GtAssetbasedComm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtAssetbasedComm presentation only field.
	 * @see #getGtAssetbasedComm
	 */
	public void setGtAssetbasedComm(Double value)
	{
		gtAssetbasedComm = value;
	}

	/**
	 * Returns the GtExpenseAllow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GtExpenseAllow presentation only field.
	 * @see #setGtExpenseAllow
	 */
	public Double getGtExpenseAllow()
	{
		return gtExpenseAllow;
	}
		
	/**
	 * Sets the GtExpenseAllow presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GtExpenseAllow presentation only field.
	 * @see #getGtExpenseAllow
	 */
	public void setGtExpenseAllow(Double value)
	{
		gtExpenseAllow = value;
	}



	/**
	 * Selected rows for polhierModel table.
	 */
	private String polhierModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolhierModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolhierModelSelectedRows
	 */
	public String getPolhierModelSelectedRows()
	{
		return polhierModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polhierModelClearSelectedRows(ActionEvent e)	
	{
		polhierModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolhierModel table. 
	 * @param value the new selected rows.
	 * @see #getPolhierModelSelectedRows
	 */
	public void setPolhierModelSelectedRows(String value)
	{
		polhierModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polhierModel.
	 * @return the selected object from table polhierModel.
	 */
	protected PolhierModel getPolhierModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolhierModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolhierModel)polhierModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable polhierModelData;
    
    public HtmlDataTable getPolhierModelData()
    {
        return polhierModelData;
    }
    
    public void setPolhierModelData(HtmlDataTable polhierModelData)
    {
        this.polhierModelData = polhierModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polhierModelDataClearSelectedPage()
    {
    	if (polhierModelData != null)
    	polhierModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller polhierModelDataScroller;
    
    public HtmlDataScroller getPolhierModelDataScroller()
    {
        return polhierModelDataScroller;
    }
    
    public void setPolhierModelDataScroller(HtmlDataScroller polhierModelDataScroller)
    {
        this.polhierModelDataScroller = polhierModelDataScroller;
    }
    
    /**
     *	Set the PolhierModelDataScroller to the last page.
     */
    public void setPolhierModelDataScrollerToLastPage()
    {
		int rows = polhierModelDataScroller.getRows();
		int pageCount = polhierModelDataScroller.getPageCount();
		polhierModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for polhierModel table.
	 */
	protected SortHelper polhierModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolhierModel table.
	 * @return the SortHelper object for the PolhierModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolhierModelSorter()
	{
		return polhierModelSorter;
	}
	
	/**
	 * Data model for polhierModel table.
	 */
	protected List polhierModelTableModel = null;

    /**
	 * Returns the data model for the polhierModel table.
	 * @return the data model for the polhierModel table.
	 */
	public List getPolhierModelTableModel()
	{	
		List valuesBO = getPolhierModel();

		// Build a new list so sorting doesn't affect business object.
		polhierModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polhierModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polhierModelSorter.sort(polhierModelTableModel);

		return polhierModelTableModel;
	}
	


	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}