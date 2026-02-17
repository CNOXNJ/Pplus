/*
 * Created on Jul 21, 2004
 *
 */
package com.csc.fsg.life.tools.xgen2.gen.avm;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValueSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.DataVisitor;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xml.XmlWriter;

/**
 * This class reads existing domains and export the allowables values in xml format
 */
public class AvmRefGenerator extends AbstractCodeGenerator {

	protected AbstractCodeGenerator masterGenerator = null;
	private ArrayList<String> fieldsWithAllowableValues = new ArrayList<String>();
	private HashMap<String, GroupSpec> fieldGroupMap = new HashMap<String, GroupSpec>();
	private HashMap pageGroupMap = new HashMap();

	public void setProps(XGenProperties props) throws GenException {
		super.setProps(props);
	}

	/**
	 **/
	public void generate(UseCaseSpec spec, AbstractCodeGenerator genShell) throws GenException {
		masterGenerator = genShell;

		AvmRefVisitor visitor = new AvmRefVisitor(spec);
		visitor.visit();
		List pages = spec.getPresentationSpec().getPages();
		PageSpec pageSpec = (PageSpec) pages.get(0);

		//		for (Iterator iter = pages.iterator(); iter.hasNext();) {
		//			PageSpec pageSpec = (PageSpec) iter.next();
		//			List pgroupList = pageSpec.getPgroups();
		//			getDataGroup(pgroupList,pageGroupMap,pageSpec);
		//		}
		//

		try {

			// for pplus the reference id is pagetitle
			String lastChangeby = "";
			String applKey = "";
			String applId = "";
			String applDesc = "";
			String exportDesc = "";

			String productCode = spec.getProductCode();
			String refDesc = "";
			String pageId = "";
			String fileName = spec.getUseCaseFileName();

			String project = spec.getProjectPrefix();
			if (project.equalsIgnoreCase("pplus")) {
				lastChangeby = "PPLSIMPORT";
				applKey = "PPLUS";
				applId = "PPLUS";
				applDesc = "Performance Plus";
				exportDesc = "PPlus BASE intial Load";

				//pplus page creation

				refDesc = pageSpec.getName().replace('/', ' ').trim();
				pageId = refDesc.trim();

			} else {
				lastChangeby = "OTAIMPORT";
				applKey = "OTA";
				applId = "OTA";
				applDesc = "Open Transaction Architecture";
				exportDesc = "OTA BASE intial Load";

				//  ota page refernce creation
				int index = fileName.lastIndexOf("/");
				if (index == -1)
					index = fileName.lastIndexOf("\\");
				fileName = fileName.substring(index + 1, fileName.lastIndexOf("."));
				if ((productCode != null) && (productCode.toUpperCase().startsWith("A"))) {
					refDesc = "Annuity " + pageSpec.getName().replace('/', ' ');
					pageId = "A" + fileName;
				} else if ((productCode != null) && (productCode.toUpperCase().startsWith("U"))) {
					refDesc = "UniversalLife " + pageSpec.getName().replace('/', ' ');
					pageId = "U" + fileName;
				} else if ((productCode != null) && (productCode.toUpperCase().startsWith("T"))) {
					refDesc = "Traditional " + pageSpec.getName().replace('/', ' ');
					pageId = "T" + fileName;
				} else {
					refDesc = pageSpec.getName().replace('/', ' ');
					pageId = fileName;
				}

			}

			// generate Page key
			String pageKey = UniqueNumberGenerator.getUniqueNumber("AVPAGE");

			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			Document doc = db.newDocument();
			// create root elemnt
			Element root = doc.createElement("EXPORT");

			//create metadata
			Element metaData = doc.createElement("METADATA");

			Element promotionData = doc.createElement("EXPORTOPTIONDATA");
			promotionData.setAttribute("ApplKey", "INITIAL");
			promotionData.setAttribute("FromEnvKey", "AVENVBASE");
			promotionData.setAttribute("FromEnvId", "INITIALLOAD");
			promotionData.setAttribute("ExportOption", "F");
			promotionData.setAttribute("ExportDesc", "");
			promotionData.setAttribute("ExportChgDate", "");
			promotionData.setAttribute("ExportProject", "");
			promotionData.setAttribute("ToEnvKey", "");
			promotionData.setAttribute("ExportType", "F");

			//add promotion info
			metaData.appendChild(promotionData);

			//add metadata info
			root.appendChild(metaData);

			// create Data section
			Element data = doc.createElement("DATA");
			Element appleData = doc.createElement("APPLDATA");

			// create application Model
			Element avapplModel = doc.createElement("AVAPPLModel");
			avapplModel.setAttribute("applKey", applKey);
			avapplModel.setAttribute("applId", applId);
			avapplModel.setAttribute("applDesc", applDesc);

			avapplModel.setAttribute("lstChangedBy", lastChangeby);
			avapplModel.setAttribute("lstChangeDate", "");
			avapplModel.setAttribute("timeStamp", "");

			//add aplicationinfo
			appleData.appendChild(avapplModel);

			// create Page Model
			Element avpageModel = doc.createElement("AVPAGEModel");
			avpageModel.setAttribute("pageKey", pageKey);

			avpageModel.setAttribute("pageId", pageId);

			avpageModel.setAttribute("pageDesc", refDesc);
			avpageModel.setAttribute("applKey", "");

			avpageModel.setAttribute("lstChangedBy", lastChangeby);
			avpageModel.setAttribute("lstChangeDate", "");
			avpageModel.setAttribute("timeStamp", "");

			//			add page
			appleData.appendChild(avpageModel);

			data.appendChild(appleData);

			//add datainfo
			root.appendChild(data);

			//create filedata
			Element fieldData = doc.createElement("FIELDDATA");

			// create a xml file with all fields and pageId as a refernce
			for (Iterator<String> iter = fieldsWithAllowableValues.iterator(); iter.hasNext();) {
				String element = iter.next();

				//				// getting page title on which this field is
				//				String groupName = ((GroupSpec)fieldGroupMap.get(element)).getName();
				//
				//				String pagename ="";
				//				PageSpec pagespec  = (PageSpec)pageGroupMap.get(groupName);
				//				if(pagespec.getName() != null)
				//					pagename = pagespec.getName().replace('/',' ');
				//				avpageModel.setAttribute("pageDesc", pagename);

				// generate pageKEy

				//create field info
				Element field = doc.createElement("FIELD");

				//create avpfld model
				Element avfldModel = doc.createElement("AVPFLDModel");
				avfldModel.setAttribute("pageKey", pageKey);
				avfldModel.setAttribute("fieldName", element);
				avfldModel.setAttribute("envrnmntKey", "");

				avfldModel.setAttribute("lstChangedBy", lastChangeby);
				avfldModel.setAttribute("lstChangeDate", "");
				avfldModel.setAttribute("timeStamp", "");

				field.appendChild(avfldModel);

				//	create AVAEPModel  model
				Element avaepModel = doc.createElement("AVAEPModel");
				avaepModel.setAttribute("applKey", "");
				avaepModel.setAttribute("envrnmntKey", "");
				avaepModel.setAttribute("pageKey", pageKey);

				avaepModel.setAttribute("lstChangedBy", lastChangeby);
				avaepModel.setAttribute("lstChangeDate", "");
				avaepModel.setAttribute("timeStamp", "");

				field.appendChild(avaepModel);

				fieldData.appendChild(field);
			}

			data.appendChild(fieldData);
			doc.appendChild(root);

			//		write out xml document
			XmlWriter outputter = new XmlWriter(doc);

			//create out dir and file
			File f = new File(".." + File.separator + "AVMRef" + File.separator + pageId + ".xml");

			// make sure the path exists

			if (f.getParentFile() != null)
				f.getParentFile().mkdirs();

			outputter.output(f.getAbsolutePath());

		} catch (Exception e) {
			throw new GenException(e);
		}

		// Handle exceptions if found.
		GenException e = visitor.getException();
		if (e != null)
			throw e;
	}

	public class AvmRefVisitor extends DataVisitor {
		private GenException m_exception;

		public AvmRefVisitor(AbstractCodeSpec obj) {
			super(obj);
		}

		/**
		   Returns any exceptions if available.
		**/
		public GenException getException() {
			return m_exception;
		}

		/**
		   Visit the specified field
		   @return true to continue visiting, false otherwise.
		**/
		public boolean visit(FieldSpec field) {

			if (field.getPresentationOnly())
				return true;

			int controlType = field.getControlType();

			if (!(controlType == FieldSpec.CONTROLTYPE_RADIO)) {

				AllowableValuesSpec avsObj = field.getAllowableValuesSpec();
				String ref = avsObj.getRef();
				GroupSpec dgspec = (GroupSpec) field.getDataGroupParent();

				if (avsObj.hasRef()) {
					fieldsWithAllowableValues.add(ref);
					fieldGroupMap.put(ref, dgspec);
					return true;
				} else {
					List<AllowableValueSpec> avs = avsObj.getAllowableValues();
					if ((avs != null) && (avs.size() > 0)) {
						fieldsWithAllowableValues.add(ref);
						fieldGroupMap.put(ref, dgspec);
						return true;
					}

				}

			}
			return true;

		}
	}

	public void getDataGroup(List presentationspec, HashMap<String, PageSpec> pageGroupMap, PageSpec pageSpec) {
		for (Iterator iter = presentationspec.iterator(); iter.hasNext();) {
			PresentationGroupSpec element = (PresentationGroupSpec) iter.next();
			if (element.getDataGroup() != null) {
				pageGroupMap.put(element.getDataGroup().getName(), pageSpec);
			} else
				getDataGroup(element.getChildren(), pageGroupMap, pageSpec);
		}

	}

}
