/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

abstract public class ComparisonProcessor {

	private transient final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private String m_name = "";

	public ComparisonProcessor(String name) {
		m_name = name;
	}

	public String getName() {
		return m_name;
	}

	public Object process(List<?> parameterList) throws XGException {
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for " + getName() + " function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));

		// XGString doesn't implement comparable, so it needs to be converted to
		// String.
		if (p1 instanceof XGString) {
			p1 = ((XGString) p1).toString();
		}
		if (p2 instanceof XGString) {
			p2 = ((XGString) p2).toString();
		}

		// If both parameters are numeric-value Strings, make them Doubles.
		try {
			Double d1 = null;
			Double d2 = null;
			if (p1 instanceof String && p2 instanceof String) {
				d1 = new Double((String) p1);
				d2 = new Double((String) p2);
				//if (d1 != null && d2 != null) {
				p1 = d1;
				p2 = d2;
				//}
			}
		} catch (NumberFormatException e) {
			log.debug("Ignoring the exception here.");
		}

		// If both parametrs non-null
		if ((p1 != null) && (p2 != null)) {
			// If one param is a number and the other isn't convert it to a
			// number.
			if ((p1 instanceof Number) && (!(p2 instanceof Number))) {
				p2 = convertToNumber((Number) p1, p2.toString());
			} else if ((p2 instanceof Number) && (!(p1 instanceof Number))) {
				p1 = convertToNumber((Number) p2, p1.toString());
			}
		}

		return compare(p1, p2);
	}

	private Number convertToNumber(Number n, String v) {
		if (n instanceof Integer) {
			return new Integer(v);
		} else if (n instanceof Long) {
			return new Long(v);
		} else if (n instanceof Double) {
			return new Double(v);
		}

		// Else - unhandled number type,
		// TODO:
		log.info(" *** Unhandled number type: " + n.getClass().getName()
				+ " in ComparisonProcessor.convertToNumber() ***");
		return null;
	}

	protected boolean isEquals(Object p1, Object p2) {
		// Both null are equals.
		if ((p1 == null) && (p2 == null)) {
			return true;
		}

		// Both non null ...
		if ((p1 != null) && (p2 != null)) {
			return p1.equals(p2);
		}

		// One or the other null, but not both so not equals.
		return false;
	}

	abstract protected Boolean compare(Object p1, Object p2) throws XGException;

	/**
	 * Inner clas for less than comparisons.
	 */
	public static class LessThanProcessor extends ComparisonProcessor {

		public LessThanProcessor(String name) {
			super(name);
		}

		@Override
		protected Boolean compare(Object p1, Object p2) throws XGException {
			if (isEquals(p1, p2)) {
				return Boolean.FALSE;
			}

			// Null is always less than anything.
			if (p1 == null) {
				return Boolean.TRUE;
			}

			if (p2 == null) {
				return Boolean.FALSE;
			}

			// If it implements comparable.
			if (p1 instanceof Comparable) {
				int res = ((Comparable) p1).compareTo(p2);
				if (res < 0) {
					return Boolean.TRUE;
				}
				return Boolean.FALSE;
			}

			throw new XGException("Un-Comparable classes: "
					+ p1.getClass().getName() + " " + p2.getClass().getName());
		}
	}

	/**
	 * Inner clas for greater than comparisons.
	 */
	public static class GreaterThanProcessor extends LessThanProcessor {

		public GreaterThanProcessor(String name) {
			super(name);
		}

		@Override
		protected Boolean compare(Object p1, Object p2) throws XGException {
			// If equal then return false.
			if (isEquals(p1, p2)) {
				return Boolean.FALSE;
			}

			Boolean result = super.compare(p1, p2);
			return (result.equals(Boolean.TRUE) ? Boolean.FALSE : Boolean.TRUE);
		}
	}

	public static class GreaterThanOrEqualsProcessor extends LessThanProcessor {

		public GreaterThanOrEqualsProcessor(String name) {
			super(name);
		}

		@Override
		protected Boolean compare(Object p1, Object p2) throws XGException {
			Boolean result = super.compare(p1, p2);
			return (result.equals(Boolean.TRUE) ? Boolean.FALSE : Boolean.TRUE);
		}
	}

	public static class LessThanOrEqualsProcessor extends GreaterThanProcessor {

		public LessThanOrEqualsProcessor(String name) {
			super(name);
		}

		@Override
		protected Boolean compare(Object p1, Object p2) throws XGException {
			Boolean result = super.compare(p1, p2);
			return (result.equals(Boolean.TRUE) ? Boolean.FALSE : Boolean.TRUE);
		}
	}
}
