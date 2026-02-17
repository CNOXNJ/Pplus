package com.csc.fsg.life.tools.xgen2.model;

import com.csc.fsg.life.tools.xgen2.common.GenException;

/**
 *
 *
 */
public abstract class AbstractPercentAmountUnitFieldSpec extends PercentFieldSpec {

	/**
	 * Constructor for AbstractPercentAmountUnitFieldSpec.
	 * @param name
	 * @param label
	 */
	public AbstractPercentAmountUnitFieldSpec(String name, String label) {
		super(name, label);
	}

	/**
	 * Constructor for AbstractPercentAmountUnitFieldSpec.
	 * @param name
	 * @param label
	 * @param dataType
	 */
	public AbstractPercentAmountUnitFieldSpec(String name, String label, int dataType) {
		super(name, label, dataType);
	}

	public abstract FieldSpec getController()
		throws GenException;

	public abstract String getFromTrxCode(String setVar,String varName,
								 String trxObject,
								 String jboObject)
		throws GenException;

	public abstract String setToTrxCode(String varName,String jboObject)
		throws GenException;

}
