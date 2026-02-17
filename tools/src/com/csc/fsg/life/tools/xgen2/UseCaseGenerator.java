package com.csc.fsg.life.tools.xgen2;

import java.io.*;
import java.util.*;

import org.w3c.dom.*;
import org.xml.sax.*;
import javax.xml.parsers.*;

import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.tools.xgen2.parser.*;

/**
 * Main entry point into X-Generator.
 */
public class UseCaseGenerator extends AbstractTagHandler implements
		ErrorHandler {
	// -1 to turn off profiling, the higher the
	// number the more details.
	public static final int PROFILE = -1;
	private static String s_profileLog = "";
	private String m_fileName;
	private DtdFinder m_dtdFinder;
	private XGenProperties m_props;
	private UseCaseSpec useCase;
	private GeneratorOutput m_genout;

	public UseCaseGenerator() {
		m_props = new XGenProperties();
		m_genout = m_props.getGenOutput();

		// Load the properties file.
		if (m_props.loadPropsFile() == false)
			m_props.usage();

		m_dtdFinder = new DtdFinder();
	}

	/**
	 * Constructor for UseCaseGenerator
	 * 
	 * @param argv
	 *            Properties file
	 */
	public UseCaseGenerator(String argv[]) {
		m_props = new XGenProperties();
		m_genout = m_props.getGenOutput();
		CommandLineParser clparser = new CommandLineParser();
		clparser.setCommandLineParserOptionReceiver(m_props);
		if (clparser.parse(argv) == false)
			m_props.usage();

		// Load the properties file.
		if (m_props.loadPropsFile() == false)
			m_props.usage();

		m_dtdFinder = new DtdFinder();
	}

	/**
	 * Gets the root use case directory.
	 */
	public String getUseCaseRoot() {
		// If they specified a use case to use then set it.
		String useCaseRoot = m_props.getUseCaseRoot();
		useCaseRoot += File.separator;
		return useCaseRoot;
	}

	/**
	 * Processes all use cases.
	 */
	public GeneratorOutput process() throws GenException {
		return process(null);
	}

	public boolean isDebug() {
		return (m_props == null) ? false : m_props.isDebug();
	}

	public static void profileLog(int level, String msg) {
		if (PROFILE >= level) {
			for (int i = 0; i < level; i++)
				s_profileLog += "   ";
			s_profileLog += msg;
			s_profileLog += "\n";
		}
	}

	/**
	 * Process either the specified use case, or if null, all usecases specified
	 * via the command line.
	 */
	public GeneratorOutput process(String useCaseFileName) throws GenException {
		int useCaseCount = 0;

		long startT = System.currentTimeMillis();
		long min = 999999;
		long max = 0;
		MasterCodeGenerator codegen = null;
		if (useCaseFileName == null) {
			for (Iterator<String> itt = m_props.getUseCaseInputs(); itt.hasNext();) {
				useCaseCount++;
				String uc = useCasePath(getUseCaseRoot(), itt.next());
				System.out.println(useCaseCount + ". Generating for " + uc);
				long start2 = System.currentTimeMillis();
				codegen = _process(uc, codegen);
				long elapsed2 = System.currentTimeMillis() - start2;
				if (elapsed2 < min)
					min = elapsed2;
				if (elapsed2 > max)
					max = elapsed2;
			}
		} else {
			useCaseCount++;
			codegen = _process(useCaseFileName, codegen);
		}

		TemplateEditor.logProfile();

		if (PROFILE >= 0)
			System.out.println(s_profileLog);

		if ((m_props.getGenerateHtml() == null) && (codegen != null))
			codegen.finish();

		long elapsed = System.currentTimeMillis() - startT;
		if (useCaseFileName != null) {
			min = max = elapsed;
		}

		System.out.println("\nProcessed " + useCaseCount + " usecase(s) in "
				+ elapsed / 1000.0 + " seconds " + "(min:" + min / 1000.0
				+ " max:" + max / 1000.0 + " avg:"
				+ (elapsed / (1000.0 * useCaseCount)) + ")");

		return m_props.getGenOutput();
	}

	private String useCasePath(String root, String path) {
		//
		// prepend root to path, unless it's already in there
		//
		if ((new File(root + path)).exists())
			return root + path;
		else
			return path;
	}

	/**
	 * Processes one use case.
	 */
	private MasterCodeGenerator _process(String filename,
			MasterCodeGenerator codegen) {
		try {
			profileLog(0, filename);
			long startTime = System.currentTimeMillis();

			m_fileName = filename;
			if (isDebug())
				System.out.println("Parsing Use Case for file: " + m_fileName
						+ " ...");

			long startParse = System.currentTimeMillis();

			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			dbf.setValidating(true);
			dbf.setExpandEntityReferences(true);
			DocumentBuilder docBuilder = dbf.newDocumentBuilder();

			docBuilder.setErrorHandler(this);
			docBuilder.setEntityResolver(m_dtdFinder);
			// parser.setFeature("http://xml.org/sax/features/validation",
			// true);

			InputSource input = new InputSource(new FileInputStream(m_fileName));
			Document document = docBuilder.parse(input);

			if (isDebug())
				System.out.println("Evaluating Use Case data ... ");

			Element root = document.getDocumentElement();
			String rootElement = root.getTagName();

			// Set up the project specific properties if the default
			// properties were loaded.
			XGenProperties projProps = m_props;
			if (projProps.areDefaultPropertiesLoaded()) {
				// Create another properties - make sure they use the same
				// output.
				projProps = new XGenProperties(m_props.getGenOutput());
				if (projProps.loadProjectPropsFile(rootElement) == false)
					projProps.usage();

				// Copy necessary properties to project specific props
				projProps.setNoSaveToFiles(m_props.getNoSaveToFiles());
				projProps.setHtmlFile(m_props.getGenerateHtml());
				projProps.setDebugLevel(m_props.getDebugLevel());
			}

			/**
			 * For debugging. System.out.println("\nprops:");
			 * System.out.println(m_props.toString());
			 * System.out.println("\nproj props:");
			 * System.out.println(projProps.toString());
			 */

			useCase = parseUseCase(root, projProps);
			useCase.setUseCaseFileName(filename);

			long endParse = System.currentTimeMillis();
			profileLog(1, "Parse time: " + (endParse - startParse));

			if (codegen == null) {
				codegen = ProjectFactory.getProjectMasterGenerator(root
						.getTagName(), projProps);
			}
			// Debug
			if (isDebug()) {
				useCase.dumpAttributes(m_props.getDebugLevel());
				System.out.println("Root Element: " + root.getTagName());
				System.out.println("Master Gen: "
						+ codegen.getClass().getName());
			}

			// Generate necessary files
			codegen.generate(useCase);

			long endTime = System.currentTimeMillis();
			profileLog(0, "Total Time: " + (endTime - startTime));

			return codegen;
		} catch (ParseExceptions pes) {
			Iterator<Exception> it = pes.getExceptions().iterator();
			while (it.hasNext()) {
				Exception pe = it.next();

				if (isDebug())
					pe.printStackTrace();

				m_genout.addError(pe);
			}
		} catch (Exception e) {
			showStack(e);
			m_genout.addError(e);
		} catch (Error e1) {
			showStack(e1);
			m_genout.addError(e1.getMessage());
		}

		return null;
	}

	private void showStack(Throwable t) {
		if (isDebug())
			t.printStackTrace();
		else
			System.out.println(t);
	}

	/**
	 * Gets the current Version of the UseCaseGenerator
	 * 
	 * @return The Version value
	 */
	public String getVersion() {
		return "0.1";
	}

	/**
	 * CAC: ????? pkg; // dot format w/ no trailing dot, e.g. "com.nitorum.ig"
	 * baseClass = null; Error.
	 * 
	 * @param ex
	 *            Description of Parameter
	 */
	public void error(SAXParseException ex) {
		System.err.println("[Error] " + getLocationString(ex) + ": "
				+ ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError(getLocationString(ex) + ": " + ex.getMessage());
	}

	/**
	 * Fatal error.
	 * 
	 * @param ex
	 *            Description of Parameter
	 * @exception SAXException
	 *                Description of Exception
	 */
	public void fatalError(SAXParseException ex) throws SAXException {
		System.err.println("[Fatal Error] on " + m_fileName
				+ getLocationString(ex) + ": " + ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError(getLocationString(ex) + ": " + ex.getMessage());
		throw ex;
	}

	/**
	 * Warning.
	 * 
	 * @param ex
	 *            Description of Parameter
	 */
	public void warning(SAXParseException ex) {
		System.err.println("[Warning] " + getLocationString(ex) + ": "
				+ ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError(getLocationString(ex) + ": " + ex.getMessage());
	}

	/**
	 * Returns a string of the location.
	 * 
	 * @param ex
	 *            Description of Parameter
	 * @return The LocationString value
	 */
	private String getLocationString(SAXParseException ex) {
		StringBuffer str = new StringBuffer();

		String systemId = ex.getSystemId();
		if (systemId != null) {
			int index = systemId.lastIndexOf('/');
			if (index != -1) {
				systemId = systemId.substring(index + 1);
			}
			str.append(systemId);
		}
		str.append(':');
		str.append(ex.getLineNumber());
		str.append(':');
		str.append(ex.getColumnNumber());

		return str.toString();
	}

	/**
	 * @param root
	 *            Description of Parameter
	 * @return Description of the Returned Value
	 */
	private UseCaseSpec parseUseCase(Element root, XGenProperties props)
			throws GenException {
		boolean isUseCase = false;
		boolean isWMA = false;
		boolean isPPFA = false;
		boolean isPPlus = false;
		boolean isPru = false;
		boolean isRPS = false;
		boolean isXG = false;
		boolean isAVM = false;

		String rootElement = root.getTagName();
		UseCaseSpec useCase = ProjectFactory.getProjectUseCaseSpec(rootElement,
				props);

		// WMA
		if (rootElement.equals("usecase")) {
			isUseCase = true;
			isWMA = true;
			useCase.setProjectPrefix("wma");
		}

		// Product Profile
		else if (rootElement.equals("ppfausecase")) {
			isUseCase = true;
			isPPFA = true;
			useCase.setProjectPrefix("ppfa");
		}

		// PPLus
		else if (rootElement.equals("pplususecase")) {
			isUseCase = true;
			isPPlus = true;
			useCase.setProjectPrefix("pplus");
		}

		// Prudential
		else if (rootElement.equals("pruusecase")) {
			isUseCase = true;
			isPru = true;
		}

		// RPS
		else if (rootElement.equals("rpsusecase")) {
			isUseCase = true;
			isRPS = true;
			useCase.setProjectPrefix("rps");
		}

		// XG
		else if (rootElement.equals("xgusecase")) {
			isUseCase = true;
			isXG = true;
			useCase.setProjectPrefix("xg");
		}

		// AVM
		else if (rootElement.equals("avmusecase")) {
			isUseCase = true;
			isAVM = true;
			useCase.setProjectPrefix("avm");
		}

		String value = getRequiredValue(root, "name");
		useCase.setName(value);

		if (isUseCase) {
			if (isWMA) {
				value = getRequiredValue(root, "productcode");
				useCase.setProductCode(value);
			}

			value = getOptionalValue(root, "actclient");
			if (value == null)
				value = "none";
			useCase.setActClient(getActClientType(value));

			value = getOptionalValue(root, "menuitem");
			useCase.setMenuItem(value);

			value = getOptionalValue(root, "top.level.menu.item");
			useCase.setTopLevelMenuItem(value);

			value = getOptionalValue(root, "trx");
			if (!value.equals(""))
				useCase.setTrxCode(value);

			value = getOptionalValue(root, "functional.area");
			if (value != null)
				useCase.setFunctionalArea(value.trim().replace(" ", ""));
			else
				useCase.setFunctionalArea("");

			value = getOptionalValue(root, "business.event");
			if (value != null)
				useCase.setBusinessEvent(value.trim().replace(" ", ""));
			else
				useCase.setBusinessEvent("");

			value = getOptionalValue(root, "business.function");
			if (value != null)
				useCase.setBusinessFunction(value.trim().replace(" ", ""));
			else
				useCase.setBusinessFunction("");

			value = getOptionalValue(root, "business.event.type");
			if (value != null)
				useCase.setBusinessEventType(value);
			else
				useCase.setBusinessEventType("");

		}

		ParserHandlerFactory parserFactory = ProjectFactory
				.getProjectParserHandler(rootElement, props);
		setParserFactory(parserFactory);

		// Get a special extention handler for the root element and
		// if found call it to handle extra attributes on the root element.
		AbstractTagHandler useCaseHandler = getHandler(rootElement, null, null);
		if (useCaseHandler != null)
			useCaseHandler.handle(root, useCase);

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		if (isUseCase) {
			map.put("docdescription", getHandler(rootElement, "docdescription",
					new DescriptionHandler(parserFactory)));
			map.put("dev.details.uc", getHandler(rootElement, "dev.details.uc",
					new DevDetailsHandler(parserFactory)));
			map.put("presentation", getHandler(rootElement, "presentation",
					new PresentationHandler(parserFactory)));
			map.put("conv.errors", getHandler(rootElement, "conv.errors",
					new DefaultHandler(parserFactory)));
			map.put("specification", getHandler(rootElement, "specification",
					new SpecificationHandler(parserFactory)));
		} else {
			// Fix up the presentation area of the use case to work
			// for display
			PresentationSpec presentation = new PresentationSpec();
			useCase.setPresentationSpec(presentation);

			PageSpec page = new PageSpec("Component Test Page");
			page.setRemoveRestrict(false);
			page.setRemoveSuspend(false);
			page.setInhibitConfirm(false);
			presentation.addPage(page);

			map.put("pgroup", getHandler(rootElement, "pgroup",
					new PresentationGroupHandler(parserFactory, page)));
			map.put("specification", getHandler(rootElement, "specification",
					new DescriptionHandler(parserFactory)));
			map.put("dev.details.component", getHandler(rootElement,
					"dev.details.component", new DevDetailsComponentHandler(
							parserFactory)));
		}
		map.put("revision.history", getHandler(rootElement, "revision.history",
				new RevisionHistoryHandler(parserFactory)));
		map.put("data", getHandler(rootElement, "data", new DataHandler(
				parserFactory, props)));
		ElementChildVisitor visitor = new ElementChildVisitor(root, map,
				useCase);
		visitor.visit();

		return useCase;
	}

	public void handle(Element tag, Object userData) throws ParseException {
		; // Not used in this class.
	}

	/**
	 **/
	public int getActClientType(String actClient) {
		String lc = actClient.toLowerCase();
		if (lc.equals("account"))
			return UseCaseSpec.ACTCLIENT_ACCOUNT;
		else if (lc.equals("client"))
			return UseCaseSpec.ACTCLIENT_CLIENT;
		else if (lc.equals("party"))
			return UseCaseSpec.ACTCLIENT_PARTY;
		else
			return UseCaseSpec.ACTCLIENT_NONE;
	}

	//
	public UseCaseSpec getUseCaseSpec() {
		return useCase;
	}

	/**
	 * @param argv
	 *            Description of Parameter
	 */
	public static void main(String argv[]) throws GenException {
		UseCaseGenerator gen = new UseCaseGenerator(argv);
		GeneratorOutput genout = gen.process();

		if (genout.getHasErrors() || genout.getHasWarnings())
			System.out.println(genout.toString(gen.isDebug()));

		if (genout.getHasErrors())
			System.exit(1);
		else
			System.exit(0); // reqd to shutdown Swing (tab generator)
	}

}
