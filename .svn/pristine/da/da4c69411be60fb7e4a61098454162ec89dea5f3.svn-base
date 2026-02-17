package com.csc.fsg.life.tools.xgen2.parser;

import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import com.csc.fsg.life.tools.xgen2.DtdFinder;
import com.csc.fsg.life.tools.xgen2.common.GeneratorOutput;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.model.Component;
import com.csc.fsg.life.tools.xgen2.model.ConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.DataVisitor;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;


/**
 */
public class ComponentParser
	extends AbstractTagHandler
	implements ErrorHandler
{
	private XGenProperties m_props;
	private String m_fileName;

	public ComponentParser(ParserHandlerFactory factory, XGenProperties props)
	{
		super(factory);
		m_props = props;
	}

	public void handle(Element tag, Object userData) throws ParseException
	{
		; // Not used in this class.
	}

	/**
	   Parses the specified component.
	**/
	public Component parse(String componentName)
	{
		GeneratorOutput genout = m_props.getGenOutput();

		try
		{
			// Add .xml and look for in the common directory.
			ClassLoader cl = getClass().getClassLoader();
			String componentFile = "common/" + componentName + ".xml";
			m_fileName = componentFile;
			URL url = cl.getResource(componentFile);
			if (url == null)
				throw new ParseException("Component: " + componentFile + " not found in resource path on XGen server.");

			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			dbf.setValidating(true);
			dbf.setExpandEntityReferences(true);
			DocumentBuilder parser = dbf.newDocumentBuilder();
			parser.setErrorHandler(this);

			DtdFinder dtdFinder = new DtdFinder();
			
			parser.setEntityResolver(dtdFinder);
			InputSource input =
				new InputSource(cl.getResourceAsStream(componentFile));
			Document document = parser.parse(input);

			System.out.println("   Evaluating component[" + componentFile + "] ... ");

			Element root = document.getDocumentElement();

			// Visit the children and gather info ...
			Component comp = new Component();
			comp.setProps(m_props);
			comp.setName(componentName);

			boolean merge =
				getOptionalBooleanValue(root, "merge", false);
			comp.setMerged(merge);

			HashMap map = new HashMap();
			map.put("specification",
					getHandler(root.getTagName(), "specification",
							   new DescriptionHandler(getParserFactory())));
			map.put("dev.details.component",
					getHandler(root.getTagName(), "dev.details.component",
							   new DevDetailsComponentHandler(getParserFactory())));
			map.put("revision.history",
					getHandler(root.getTagName(), "revision.history",
							   new DescriptionHandler(getParserFactory())));
			map.put("data",
					getHandler(root.getTagName(), "data",
							   new DataHandler(getParserFactory(), m_props)));
			map.put("pgroup",
					getHandler(root.getTagName(), "pgroup",
							   new PresentationGroupHandler(getParserFactory())));
			ElementChildVisitor visitor =
				new ElementChildVisitor(root, map, comp);
			visitor.visit();

			// Now resolve targets for all conditions.
			TargetResolver tr = new TargetResolver(comp);
			tr.visit();
			if (tr.getException() != null)
			{
				genout.addError(tr.getException());
				return null;
			}

			return comp;
		}
		catch (ParseExceptions pes) {
			Iterator<Exception> it = pes.getExceptions().iterator();
			while (it.hasNext()) {
				Exception pe = it.next();
				//System.out.println("ParseException " + pe.getMessage());
				genout.addError(pe);
			}
		}
		catch (Exception e)
		{
			showStack(e);
			genout.addError(e);
		}
		catch(Error e1)
		{
			showStack(e1);
			genout.addError(e1.getMessage());
		}
		return null;
	}

	private void showStack(Throwable t)
	{
		if (m_props.isDebug())
			t.printStackTrace();
		else
			System.out.println(t);
	}


	/**
	 *  CAC: ????? pkg; // dot format w/ no trailing dot, e.g. "com.nitorum.ig"
	 *  baseClass = null; Error.
	 *
	 * @param  ex  Description of Parameter
	 */
	public void error(SAXParseException ex)
	{
		System.err.println("[Error] " +
			getLocationString(ex) + ": " + ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError(getLocationString(ex) + ": " + ex.getMessage());
	}

	/**
	 *  Fatal error.
	 *
	 * @param  ex                Description of Parameter
	 * @exception  SAXException  Description of Exception
	 */
	public void fatalError(SAXParseException ex)
			 throws SAXException
	{
		System.err.println("[Fatal Error] on " +
			m_fileName + getLocationString(ex) + ": " + ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError(getLocationString(ex) + ": " +	ex.getMessage());
		throw ex;
	}

	/**
	 *  Warning.
	 *
	 * @param  ex  Description of Parameter
	 */
	public void warning(SAXParseException ex)
	{
		System.err.println("[Warning] " +
			getLocationString(ex) + ": " + ex.getMessage());
		GeneratorOutput genout = m_props.getGenOutput();
		genout.addError( getLocationString(ex) + ": " +	ex.getMessage());
	}


	/**
	 *  Returns a string of the location.
	 *
	 * @param  ex  Description of Parameter
	 * @return     The LocationString value
	 */
	private String getLocationString(SAXParseException ex)
	{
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


	public class TargetResolver
		extends DataVisitor
	{
		private ParseException e = null;

		public TargetResolver(Component c)
		{
			super(c);
		}

		public ParseException getException()
		{
			return e;
		}

		/**
		   Visit the specified field and resolve and
		   condiiton targets.
		   @return true
		**/
		public boolean visit(FieldSpec field)
		{
			if (field.hasConditions() == false)
				return true;

			List<Object> conds = field.getConditions();
			for(Iterator<Object> itt = conds.iterator(); itt.hasNext();)
			{
				Object nextCond = itt.next();
				if (nextCond instanceof ConditionSpec)
				{
					// This will resolve all targets.
					ConditionSpec c = (ConditionSpec)nextCond;
					try
					{
						List<Object> resolvedTargets = c.getTargets();
					}
					catch(ParseException pe)
					{
						e = pe;
						return false;
					}
				}
			}

			return true;
		}
	}

}
