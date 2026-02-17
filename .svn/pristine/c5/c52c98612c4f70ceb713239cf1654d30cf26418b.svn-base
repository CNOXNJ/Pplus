package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * This interface provides a standard access to methods, which facilitate
 * elimination of obsolete business rules, through identification of rules,
 * where all key fields other than effective date are identical, and then
 * eliminating the superseded one.
 */
public interface BusinessRuleModelKeyView
{
	/**
	 * @return The current value of the effective date.
	 */
	public Date getEffectiveDate();

	/**
	 * @return The string representation of all applicable key fields, except
	 *         the effective date.
	 */
	public String getKeyStringWithNoEffectiveDate();
}
