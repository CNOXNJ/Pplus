package com.csc.fsg.life.pplus.arch.bo;

import static com.csc.fsg.life.dbutils.ibatis.StringHighValuesTypeHandler.WILD_CARD_CHARACTER;

import java.util.Arrays;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 * The base class of models used to access business rules tables. It provides
 * common functionality required to facilitate support for wild card matching in
 * SQL maps.
 */
public abstract class BusinessRuleModelImpl
	extends BaseBusinessObject
{
	private static final long serialVersionUID = 1583063746556724761L;

	private static String WILD_CARD_1 = null;
	private static String WILD_CARD_2 = null;
	private static String WILD_CARD_3 = null;
	private static String WILD_CARD_4 = null;
	private static String WILD_CARD_5 = null;
	private static String WILD_CARD_6 = null;

	static
	{
		// Construct strings used wild-card key matching
		char[] wildCharacters = new char[6];
		Arrays.fill(wildCharacters, WILD_CARD_CHARACTER);

		WILD_CARD_1 = new String(wildCharacters, 0, 1);
		WILD_CARD_2 = new String(wildCharacters, 0, 2);
		WILD_CARD_3 = new String(wildCharacters, 0, 3);
		WILD_CARD_4 = new String(wildCharacters, 0, 4);
		WILD_CARD_5 = new String(wildCharacters, 0, 5);
		WILD_CARD_6 = new String(wildCharacters, 0, 6);
	}

	/**
	 * Default constructor.
	 */
	public BusinessRuleModelImpl()
	{
		super();
	}

	/**
	 * @return If both <em>variationCode1</em>, or <em>variationCode2</em> have
	 *         values, then return concatenation of these two properties.
	 *         Otherwise return <code>null</code>.
	 */
	public String getProductCode()
	{
		StringBuffer buf = new StringBuffer();

		String vc1 = getVariationCode1();
		if (StringUtils.hasText(vc1))
			buf.append(vc1);

		String vc2 = getVariationCode2();
		if (StringUtils.hasText(vc2))
			buf.append(vc2);

		return buf.toString().trim();
	}

	/**
	 * This method is intended to be overridden by any applicable subclass. The
	 * default implementation presented here will indicate an error, if this
	 * method is invoked for a model, which does not have property
	 * <em>variationCode1</em>.
	 * 
	 * @return The current value of the property <em>variationCode1</em>.
	 */
	public String getVariationCode1()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * This method is intended to be overridden by any applicable subclass. The
	 * default implementation presented here will indicate an error, if this
	 * method is invoked for a model, which does not have property
	 * <em>variationCode2</em>.
	 * 
	 * @return The current value of the property <em>variationCode2</em>.
	 */
	public String getVariationCode2()
	{
		throw new UnsupportedOperationException();
	}

	/**
	 * @return One-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_1()
	{
		return WILD_CARD_1;
	}

	/**
	 * @return Two-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_2()
	{
		return WILD_CARD_2;
	}

	/**
	 * @return Three-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_3()
	{
		return WILD_CARD_3;
	}

	/**
	 * @return Four-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_4()
	{
		return WILD_CARD_4;
	}

	/**
	 * @return Five-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_5()
	{
		return WILD_CARD_5;
	}

	/**
	 * @return Six-character string composed entirely of wild-card characters
	 *         translated to applicable high-values.
	 */
	public String getWildCard_6()
	{
		return WILD_CARD_6;
	}
}
