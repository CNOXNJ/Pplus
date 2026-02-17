package com.csc.fsg.life.xg.dbtable;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.SAXException;

public class ExpressionTester {

	private static final Log log = LogFactory.getLog(ExpressionTester.class);

	public static void main(String[] args) {
		try {
			expressionTest();
		} catch (SAXException e) {
			log.error("", e);
		} catch (IOException e) {
			log.error("", e);
		} catch (ParserConfigurationException e) {
			log.error("", e);
		}
	}

	/**
	 * Unit Test Driver.
	 * 
	 * @throws ParserConfigurationException
	 * @throws IOException
	 * @throws SAXException
	 */
	public static void expressionTest() throws SAXException, IOException,
			ParserConfigurationException {
		Expression e5 = buildSampleExpression();

		log.info("Starting with ...");
		String e5XML = e5.toXML();
		log.info(e5XML);

		log.info("Re-Parsed to:");
		Expression e = Expression.parse(e5XML);
		log.info(e.toXML());

		log.info("Code: ");
		log.info(e.toCode(false));

		log.info("Display: ");
		log.info(e.toDisplayString(" |--"));
	}

	public static void expressionFormatTest(String argv[]) {

		Expression e = buildSampleExpression();

		log.info("\nHTML Display: ");
		ExpressionFormatter ef = new ExpressionFormatter();

		if (argv.length < 2) {
			log.error("Usage: <pathLen> <format>");
			return;
		}

		// Set options.
		ef.setPathLength(Integer.parseInt(argv[0]));
		if (argv[1].equalsIgnoreCase("HTML"))
			ef.setFormat(ExpressionFormatter.HTML);

		log.info(ef.toString(e));
	}

	public static Expression buildSampleExpression() {
		Expression e1 = new Expression("LengthOf");
		Parameter p1 = new Parameter(true,
				"CXGERREC(00)/ERROR-HEADER-AREA/TRX-IDENTIFICATION");
		e1.addParam(p1);

		Expression e2 = new Expression("*");
		p1 = new Parameter(e1);
		e2.addParam(p1);
		Parameter p2 = new Parameter(false, "7");
		e2.addParam(p2);

		Expression e3 = new Expression("==");
		p1 = new Parameter(e2);
		e3.addParam(p1);
		p2 = new Parameter(false, "49");
		e3.addParam(p2);

		Expression e4 = new Expression("Contains");
		p1 = new Parameter(true, "CXGERREC(00)/ERROR-HEADER-AREA/TRX-STATUS");
		e4.addParam(p1);
		p2 = new Parameter(true,
				"CXGERREC(00)/ERROR-HEADER-AREA/NUMBER-OF-ERRORS-RETURNED");
		e4.addParam(p2);

		Expression e5 = new Expression("AND");
		p1 = new Parameter(e3);
		e5.addParam(p1);
		p2 = new Parameter(e4);
		e5.addParam(p2);
		return e5;
	}
}
