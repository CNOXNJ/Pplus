package com.csc.fsg.life.webapp.pplus.hierarchy;

import static com.csc.fsg.life.pplus.arch.service.HierarchyManagementService.PROCESS_TYPE_CHANGE;
import static com.csc.fsg.life.pplus.arch.service.HierarchyManagementService.PROCESS_TYPE_REPLACE;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import javax.faces.model.SelectItem;

import org.richfaces.model.TreeNode;
import org.richfaces.model.TreeNodeImpl;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.csc.fsg.life.pplus.arch.bo.HieruplModel;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmNameSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmTaxIdSearchModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.HierarchyManagementService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 * This class serves as the backing bean used to support Hierarchy Management
 * page.
 */
public class HierarchyManagementBackingBean
	extends PPlusBaseBackingBean
	implements HierarchyTreeViewHost, LifeInitBean
{
	private static final long serialVersionUID = -7877843685676271364L;

	private static final String LOCATE_REQUEST_ORIGIN_SOURCE = "SOURCE";
	private static final String LOCATE_REQUEST_ORIGIN_TARGET = "TARGET";

	public static final String INITIAL_SOURCE_PROFILE = "com.csc.fsg.life.webapp.pplus.hierarchy.INITIAL_SOURCE_PROFILE";

	private FacesErrorUtil errorUtil = null;

	private boolean isDirectlyFromAgreements = false;
	private String companyCode = null;
	private Date effectiveDate = null;

	private HierarchyTreeView source = null;
	private HierarchyTreeView target = null;

	private List<HmNameSearchModel> nameSuggestionsData = null;
	private List<String> nameSuggestions = null;
	private int selectedNameSuggestionIndex = -1;

	private String processType = PROCESS_TYPE_CHANGE;

	private String locateRequestOrigin = null;
	private String locateId = null;
	private String locateProfile = null;

	private HierarchyChangeStack allChanges = new HierarchyChangeStack();
	private boolean isChangesProcessingComplete = false;

	private enum ValidationLevel
	{
		TAXID_VALIDATION, NAME_VALIDATION, UPLINE_VALIDATION
	};

	/**
	 * Constructor
	 */
	public HierarchyManagementBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyManagement");

		source = new HierarchyTreeView(this, errorUtil);
		target = new HierarchyTreeView(this, errorUtil);
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();

		setInitialized(true);

		isDirectlyFromAgreements = false;
		companyCode = getUserContext().getCompanyCode();
		effectiveDate = new Date();

		if (isParameterMapPresent())
		{
			isDirectlyFromAgreements = true;
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer currentProducer = context.getCurrentProducer();

			@SuppressWarnings("unchecked")
			Map<String, String> parameters = (Map<String, String>) getParametersMap();
			String initialProfile = parameters.get(INITIAL_SOURCE_PROFILE);

			source.setId(currentProducer.getProducerId().trim());
			source.setProfile(initialProfile.trim());
			uplineSearchSource();
		}

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
// SHK temporary patch
//		((PPlusUserContext)getUserContext()).clearContext();
// SHK temporary patch
	}

	/**
	 * @return Current value of the property <em>companyCode</em>.
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}

	/**
	 * @param companyCode
	 *        New value of the property <em>companyCode</em>.
	 */
	public void setCompanyCode(String companyCode)
	{
		this.companyCode = companyCode;
	}

	/**
	 * Return a list of options for the Company Code dropdown. In order to
	 * optimize the page layout, core values will be displayed in the dropdown.
	 * 
	 * @return A list of options used to populate the Company Code dropdown.
	 */
	public List<SelectItem> getCompanyCodeOptions()
	{
		List<SelectItem> options = SelectHelper.setUpSelectItem(getUserContext(), "companyCode");
		for (SelectItem i : options)
		{
			String value = i.getValue().toString().trim();
			if (value.length() == 0)
				i.setValue(value);

			i.setLabel(value);
		}

		return options;
	}

	/**
	 * @return Current value of the property <em>effectiveDate</em>.
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}

	/**
	 * @param effectiveDate
	 *        New value of the property <em>effectiveDate</em>.
	 */
	public void setEffectiveDate(Date effectiveDate)
	{
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return Current value of the property <em>source</em>.
	 */
	public HierarchyTreeView getSource()
	{
		return source;
	}

	/**
	 * @return Current value of the property <em>target</em>.
	 */
	public HierarchyTreeView getTarget()
	{
		return target;
	}

	/**
	 * @return Current value of the property <em>processType</em>.
	 */
	public String getProcessType()
	{
		return processType;
	}

	/**
	 * @param processType
	 *        New value of the property <em>processType</em>.
	 */
	public void setProcessType(String processType)
	{
		this.processType = processType;
	}

	/**
	 * @return A list of options to populate the <em>Process Type</em> radio
	 *         button.
	 */
	public List<SelectItem> getProcessTypeOptions()
	{
		List<SelectItem> options = new ArrayList<SelectItem>();

		options.add(new SelectItem(PROCESS_TYPE_CHANGE, errorUtil.getMessage("process_type_change")));
		options.add(new SelectItem(PROCESS_TYPE_REPLACE, errorUtil.getMessage("process_type_replace")));

		return options;
	}

	/**
	 * @return Current value of the property <em>locateRequestOrigin</em>.
	 */
	public String getLocateRequestOrigin()
	{
		return locateRequestOrigin;
	}

	/**
	 * @param locateId
	 *        New value of the property <em>locateRequestOrigin</em>.
	 */
	public void setLocateRequestOrigin(String locateRequestOrigin)
	{
		this.locateRequestOrigin = locateRequestOrigin;
	}

	/**
	 * @return Current value of the property <em>locateId</em>.
	 */
	public String getLocateId()
	{
		return locateId;
	}

	/**
	 * @param locateId
	 *        New value of the property <em>locateId</em>.
	 */
	public void setLocateId(String locateId)
	{
		this.locateId = locateId;
	}

	/**
	 * @return Current value of the property <em>locateProfile</em>.
	 */
	public String getLocateProfile()
	{
		return locateProfile;
	}

	/**
	 * @param locateProfile
	 *        New value of the property <em>locateProfile</em>.
	 */
	public void setLocateProfile(String locateProfile)
	{
		this.locateProfile = locateProfile;
	}

	/**
	 * Respond to click on the button triggering search by source producer's tax
	 * id.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String searchSourceProducerByTaxId()
	{
		if (!isUplineSearchInputValid(ValidationLevel.TAXID_VALIDATION, source))
			return null;

		injectAgreementsMatchingTaxId(source);
		return null;
	}

	/**
	 * Respond to click on the button triggering search by target producer's tax
	 * id.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String searchTargetProducerByTaxId()
	{
		if (!isUplineSearchInputValid(ValidationLevel.TAXID_VALIDATION, target))
			return null;

		injectAgreementsMatchingTaxId(target);
		return null;
	}

	/**
	 * Retrieve Producer ID and Profile information related to the given Tax ID,
	 * and inject it into the applicable presentation object in the format,
	 * which will support rendering of Producer ID and Producer Profile dropdown
	 * options.
	 * 
	 * @param view
	 *        The container for data representing a hierarchy tree.
	 */
	private void injectAgreementsMatchingTaxId(HierarchyTreeView view)
	{
		view.setName(null);
		view.setId(null);
		view.setProfile(null);
		view.setMatchingAgreements(null);

		HmTaxIdSearchModel model = (HmTaxIdSearchModel) getBean("hmTaxIdSearchModel");
		model.setEffectiveDate(effectiveDate);
		model.setCompanyCode(companyCode);
		model.setMstrAgentId(view.getTaxId());

		try
		{
			ServiceParam param = buildServiceParam();
			List<HmTaxIdSearchModel> result = getHierarchyManagementService().searchProducersByTaxId(param, model);

			Map<String, List<String>> agreementsMap = new TreeMap<String, List<String>>();
			for (HmTaxIdSearchModel row : result)
			{
				String id = row.getAgentId();
				List<String> profiles = agreementsMap.get(id);
				if (profiles == null)
				{
					profiles = new ArrayList<String>();
					agreementsMap.put(id, profiles);
				}

				profiles.add(row.getAgentProfile());
				view.setMatchingAgreements(agreementsMap);
			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Respond to user input in the <em>Name</em> field, by displaying a
	 * suggestion box filled with matching producer names.
	 */
	public List<String> getProducerNameSuggestions(Object partialName)
	{
		nameSuggestions = new ArrayList<String>();
		if (!isUplineSearchInputValid(ValidationLevel.NAME_VALIDATION, null))
			return nameSuggestions;

		nameSuggestionsData = null;
		HmNameSearchModel model = (HmNameSearchModel) getBean("hmNameSearchModel");
		model.setEffectiveDate(effectiveDate);
		model.setCompanyCode(companyCode);
		model.setName((String) partialName);

		try
		{
			ServiceParam param = buildServiceParam();
			nameSuggestionsData = getHierarchyManagementService().searchProducersByName(param, model);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (nameSuggestionsData != null)
		{
			Set<String> uniqueNameSuggestions = new TreeSet<String>();
			for (HmNameSearchModel row : nameSuggestionsData)
				uniqueNameSuggestions.add(row.getName());

			nameSuggestions.addAll(uniqueNameSuggestions);
		}

		return nameSuggestions;
	}

	/**
	 * Set value of index pointing to the selected row in the list of producer
	 * name suggestions.
	 */
	public void setSelectedNameSuggestionIndex(Integer selectedNameSuggestionIndex)
	{
		if (selectedNameSuggestionIndex == null)
			this.selectedNameSuggestionIndex = -1;
		else
			this.selectedNameSuggestionIndex = selectedNameSuggestionIndex.intValue();
	}

	/**
	 * Respond to selection of the source producer in the suggestion box.
	 */
	public void setSelectedSourceProducer()
	{
		injectAgreementsMatchingName(source);
	}

	/**
	 * Respond to selection of the target producer in the suggestion box.
	 */
	public void setSelectedTargetProducer()
	{
		injectAgreementsMatchingName(target);
	}

	/**
	 * Obtain Producer ID and Profile information related to the selected
	 * producer name, and inject it into the applicable presentation object in
	 * the format, which will support rendering of Producer ID and Producer
	 * Profile dropdown options.
	 * 
	 * @param view
	 *        The container for data representing a hierarchy tree.
	 */
	private void injectAgreementsMatchingName(HierarchyTreeView view)
	{
		view.setTaxId(null);
		view.setId(null);
		view.setProfile(null);
		view.setMatchingAgreements(null);

		if (selectedNameSuggestionIndex >= 0 && selectedNameSuggestionIndex < nameSuggestions.size())
		{
			String selectedName = nameSuggestions.get(selectedNameSuggestionIndex);
			Map<String, List<String>> agreementsMap = new TreeMap<String, List<String>>();
			for (HmNameSearchModel row : nameSuggestionsData)
			{
				if (!row.getName().equals(selectedName))
					continue;

				String id = row.getIdentifier();
				List<String> profiles = agreementsMap.get(id);
				if (profiles == null)
				{
					profiles = new ArrayList<String>();
					agreementsMap.put(id, profiles);
				}

				profiles.add(row.getAgentProfile());
				view.setMatchingAgreements(agreementsMap);
			}
		}
	}

	/**
	 * Respond to the click on the <em>Search</em> button, associated with the
	 * Source Producer.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String uplineSearchSource()
	{
		if (!isUplineSearchInputValid(ValidationLevel.UPLINE_VALIDATION, source))
			return null;

		List<HieruplModel> searchOutcome = uplineSearch(source);
		if (searchOutcome.size() > 0)
		{
			TreeNode<HierarchyNodeData> sourceTree = buildHierarchyTree(searchOutcome);
			source.setTreeModel(sourceTree);
			clearAllTreeInput();
		}

		return null;
	}

	/**
	 * Respond to the click on the <em>Search</em> button, associated with the
	 * Target Producer.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String uplineSearchTarget()
	{
		if (!isUplineSearchInputValid(ValidationLevel.UPLINE_VALIDATION, target))
			return null;

		List<HieruplModel> searchOutcome = uplineSearch(target);
		if (searchOutcome.size() > 0)
		{
			TreeNode<HierarchyNodeData> targetTree = buildHierarchyTree(searchOutcome);
			target.appendTreeModel(targetTree);
		}

		return null;
	}

	/**
	 * Invoke the applicable business service to perform hierarchy upline search
	 * for the indicated producer.
	 * 
	 * @param view
	 *        The container for data representing a hierarchy tree.
	 * 
	 * @return The list of matching Hierarchy Upline table rows.
	 */
	private List<HieruplModel> uplineSearch(HierarchyTreeView view)
	{
		List<HieruplModel> searchOutcome = new ArrayList<HieruplModel>();

		HiermngModel model = (HiermngModel) getBean("hiermngModel");
		model.setCompanyCode(companyCode);
		model.setAgentId(view.getId());
		model.setAgentProfile(view.getProfile());

		Date effDate = new Date();
		model.setEffectiveDate(effDate);
		model.setAcrTermDte(effDate);

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		String userId = context.getUserId8();
		model.setUserId(userId);

		try
		{
			ServiceParam param = buildServiceParam();
			searchOutcome = getHierarchyManagementService().searchHierarchyUpline(param, model);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		view.expandAllNodes();
		return searchOutcome;
	}

	/**
	 * Build a data model used to render a <rich:tree> tag.
	 * 
	 * @param treeData
	 *        A list of HIERUPL rows, which have been created in response to a
	 *        requested search.
	 * 
	 * @return Root node of the tree model reflecting the provided data.
	 */
	private TreeNode<HierarchyNodeData> buildHierarchyTree(List<HieruplModel> treeData)
	{
		TreeNode<HierarchyNodeData> root = new TreeNodeImpl<HierarchyNodeData>();

		HieruplModel companyNodeModel = (HieruplModel) getBean("hieruplModel");
		companyNodeModel.setCompanyCode(companyCode);
		HierarchyNodeKey companyNodeKey = new HierarchyNodeKey(companyNodeModel);
		HierarchyNodeData companyNodeData = new HierarchyNodeData(companyNodeKey, companyNodeModel, HierarchyNodeData.NodeFaceType.COMPANY);
		TreeNode<HierarchyNodeData> companyNode = new TreeNodeImpl<HierarchyNodeData>();
		companyNode.setData(companyNodeData);
		root.addChild(companyNodeData.getNodeKey(), companyNode);

		HierarchyNodeCollection nodeMap = new HierarchyNodeCollection();
		for (HieruplModel row : treeData)
		{
			TreeNode<HierarchyNodeData> node = new TreeNodeImpl<HierarchyNodeData>();
			HierarchyNodeKey key = new HierarchyNodeKey(row);
			HierarchyNodeData data = new HierarchyNodeData(key, row, HierarchyNodeData.NodeFaceType.AGENT);
			node.setData(data);
			nodeMap.add(node);
		}

		for (HieruplModel child : treeData)
		{
			HierarchyNodeKey parentKey = new HierarchyNodeKey(child, true);
			TreeNode<HierarchyNodeData> parentNode = nodeMap.get(parentKey);

			HierarchyNodeKey childKey = new HierarchyNodeKey(child);
			TreeNode<HierarchyNodeData> childNode = nodeMap.get(childKey);

			if (parentNode == null)
			{
				companyNode.addChild(childKey, childNode);
				continue;
			}

			childNode.setParent(parentNode);
			parentNode.addChild(childKey, childNode);
		}

		return root;
	}

	/**
	 * Validate the search input data.<br>
	 * Edits, which are used to check for presence of data in the input fields
	 * have been intentionally placed here, rather than carried out by setting
	 * value of the corresponding attribute <em>required</em> to
	 * <code>true</code>, because that would introduce the following two issues:
	 * <ul>
	 * <li>Inconsistent results when submitting <em>mainform</em> to display the
	 * suggested producer name matches</li>
	 * <li>Complications related to the <em>Clear</em> button, which would then
	 * have to have <em>immediate</em> set to <code>true</code>.
	 * </ul>
	 */
	private boolean isUplineSearchInputValid(ValidationLevel level, HierarchyTreeView view)
	{
		boolean isValid = true;

		if (!StringUtils.hasText(companyCode))
		{
			isValid = false;
			FacesUtils.addErrorMessage(null, errorUtil.getMessage("missing_company_code"));
		}

		if (effectiveDate == null)
		{
			isValid = false;
			FacesUtils.addErrorMessage(null, errorUtil.getMessage("missing_effective_date"));
		}

		if (level == ValidationLevel.TAXID_VALIDATION && view != null)
		{
			String taxId = view.getTaxId();
			if (!StringUtils.hasText(taxId))
			{
				isValid = false;
				FacesUtils.addErrorMessage(null, errorUtil.getMessage("missing_tax_id"));
			}
		}
		else if (level == ValidationLevel.UPLINE_VALIDATION && view != null)
		{
			String producerId = view.getId();
			if (!StringUtils.hasText(producerId))
			{
				isValid = false;
				FacesUtils.addErrorMessage(null, errorUtil.getMessage("missing_producer_id"));
			}

			String profile = view.getProfile();
			if (!StringUtils.hasText(profile))
			{
				isValid = false;
				FacesUtils.addErrorMessage(null, errorUtil.getMessage("missing_profile"));
			}
		}

		return isValid;
	}

	/**
	 * Respond to the click on the <em>Clear</em> button in the source search
	 * panel.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clearSearchSourcePanel()
	{
		companyCode = getUserContext().getCompanyCode();
		effectiveDate = new Date();

		source.setTaxId(null);
		source.setName(null);
		source.setId(null);
		source.setProfile(null);
		source.setMatchingAgreements(null);

		return null;
	}

	/**
	 * Respond to the click on the <em>Clear</em> button in the target search
	 * panel.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clearSearchTargetPanel()
	{
		companyCode = getUserContext().getCompanyCode();
		effectiveDate = new Date();

		target.setTaxId(null);
		target.setName(null);
		target.setId(null);
		target.setProfile(null);
		target.setMatchingAgreements(null);

		return null;
	}

	/**
	 * Perform hierarchy downline search for the node corresponding to the given
	 * <em>producerId</em>, and <em>producerProfile</em>.<br>
	 * Then use the returned data rows to build a list of hierarchy tree nodes,
	 * and attach each of the new nodes to the list of children of
	 * <em>sourceNode</em>.
	 * 
	 * @param sourceNode
	 *        The node in the tree model, which corresponds to the UI element,
	 *        which triggered the search request.
	 * 
	 * @param producerId
	 *        Id of the producer, for whom the search is performed.
	 * 
	 * @param producerProfile
	 *        Profile of the producer, for whom the search is performed.
	 */
	public void downlineSearch(TreeNode sourceNode, String superiorProducerId, String superiorProducerProfile)
	{
		HmDownlineSearchModel model = (HmDownlineSearchModel) getBean("hmDownlineSearchModel");

		model.setCompanyCode(companyCode);
		model.setSuperiorAgentId(superiorProducerId);
		model.setSuperiorAgtPro(superiorProducerProfile);
		model.setEffectiveDate(effectiveDate);

		int numericEffectiveDate = DateHelper.toNumber(effectiveDate).intValue();
		model.setTerminationDate(effectiveDate);
		model.setCompEffectiveDate(99999999 - numericEffectiveDate);

		try
		{
			ServiceParam param = buildServiceParam();
			List<HmDownlineSearchModel> resultNodes = getHierarchyManagementService().searchHierarchyDownline(param, model);
			if (resultNodes == null || resultNodes.size() == 0)
				errorUtil.addBundleMessage("downline_search_empty");
			else
				buildSubordinateBranch(sourceNode, resultNodes);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Build a hierarchy tree branch corresponding to the results of a downline
	 * search.
	 * 
	 * @param sourceNode
	 *        The node in the tree model, which corresponds to the UI element,
	 *        which triggered the search request.
	 * 
	 * @param resultNodes
	 *        A list of data rows produced as a result of downline search.
	 */
	private void buildSubordinateBranch(TreeNode sourceNode, List<HmDownlineSearchModel> resultNodes)
	{
		List<TreeNode> subordinates = new ArrayList<TreeNode>();
		HierarchyNodeCollection existingChildren = new HierarchyNodeCollection();

		// Build a list of nodes corresponding to the returned search results.
		for (HmDownlineSearchModel resultNode : resultNodes)
		{
			TreeNode<HierarchyNodeData> node = new TreeNodeImpl<HierarchyNodeData>();
			HieruplModel nodeModel = (HieruplModel) getBean("hieruplModel");

			nodeModel.setCompanyCode(companyCode);
			nodeModel.setHierarchyLevel(resultNode.getHierarchyLevel());
			nodeModel.setAgentId(resultNode.getAgentId());
			nodeModel.setAgentProfile(resultNode.getAgentProfile());
			nodeModel.setSuperiorAgentId(resultNode.getSuperiorAgentId());
			nodeModel.setSuperiorAgtPro(resultNode.getSuperiorAgtPro());
			nodeModel.setAcrTermDte(resultNode.getAcrTermDate());
			nodeModel.setHindexCmpEffDte(resultNode.getCompEffectiveDate());
			nodeModel.setAcrTimeStamp(resultNode.getAcrTimeStamp());
			nodeModel.setHindexTimeStamp(resultNode.getHindexTimeStamp());
			nodeModel.setContractType(resultNode.getContractTypeCode());
			nodeModel.setLastName(resultNode.getLastName());
			nodeModel.setFirstName(resultNode.getFirstName());
			nodeModel.setCorporateName(resultNode.getCorporateName());

			HierarchyNodeKey nodeKey = new HierarchyNodeKey(nodeModel);
			HierarchyNodeData nodeData = new HierarchyNodeData(nodeKey, nodeModel, HierarchyNodeData.NodeFaceType.AGENT);
			node.setData(nodeData);
			subordinates.add(node);
		}

		// Build a collection of keys corresponding to the existing children of
		// sourceNode.
		@SuppressWarnings("unchecked")
		Iterator<Map.Entry<HierarchyNodeKey, TreeNode<HierarchyNodeData>>> childIterator = sourceNode.getChildren();
		while (childIterator.hasNext())
		{
			TreeNode<HierarchyNodeData> child = childIterator.next().getValue();
			existingChildren.add(child);
		}

		// Attach new tree nodes to sourceNode.
		HierarchyNodeData sourceData = (HierarchyNodeData) sourceNode.getData();
		for (TreeNode<HierarchyNodeData> subordinate : subordinates)
		{
			HierarchyNodeData subordinateData = subordinate.getData();
			HierarchyNodeKey subordinateKey = subordinateData.getNodeKey();

			// Add this child node only if an equal one does not already
			// exist, perhaps as a result of a previous search.
			if (!existingChildren.contains(subordinateKey))
			{
				subordinateData.setMovedOrDescendantOfMoved(sourceData.isMovedOrDescendantOfMoved());
				sourceNode.addChild(subordinateKey, subordinate);
				subordinate.setParent(sourceNode);
			}
		}
	}

	/**
	 * @return The history information associated with move of <em>node</em>
	 *         from source to target hierarchy tree.
	 */
	public HierarchyChange getChangeHistory(TreeNode node)
	{
		HierarchyNodeData inputData = (HierarchyNodeData) node.getData();
		HierarchyNodeKey inputKey = inputData.getNodeKey();

		String inputCompanyCode = inputKey.getCompanyCode();
		String inputAgentId = inputKey.getAgentId();
		String inputProfile = inputKey.getAgentProfile();

		for (HierarchyChange change : allChanges)
		{
			HierarchyNodeData data = (HierarchyNodeData) change.getTargetData();
			HierarchyNodeKey key = data.getNodeKey();

			String companyCode = key.getCompanyCode();
			String agentId = key.getAgentId();
			String profile = key.getAgentProfile();

			if (inputCompanyCode.equals(companyCode) && inputAgentId.equals(agentId) && inputProfile.equals(profile))
				return change;
		}

		return null;
	}

	/**
	 * Respond to user's click on the <em>Locate</em> button.
	 * 
	 * @return String literal used for navigation.
	 */
	public String locate()
	{
		String producerId = locateId.trim().toUpperCase();
		String producerProfile = locateProfile.trim().toUpperCase();

		if (!StringUtils.hasText(producerId) || !StringUtils.hasText(producerProfile))
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("missing_locate_input"));
			return null;
		}

		HieruplModel model = (HieruplModel) getBean("hieruplModel");
		model.setCompanyCode(companyCode.trim().toUpperCase());
		model.setAgentId(producerId);
		model.setAgentProfile(producerProfile);

		HierarchyNodeKey key = new HierarchyNodeKey(model);
		boolean isSuccessfulLocate = false;

		if (locateRequestOrigin.equals(LOCATE_REQUEST_ORIGIN_SOURCE))
			isSuccessfulLocate = source.locate(key);
		else if (locateRequestOrigin.equals(LOCATE_REQUEST_ORIGIN_TARGET))
			isSuccessfulLocate = target.locate(key);

		if (!isSuccessfulLocate)
			FacesUtils.addErrorMessage(errorUtil.getMessage("locate_agreement_not_found"));

		return null;
	}

	/**
	 * @return A Collection containing all nodes in the source hierarchy tree,
	 *         which had their checkboxes checked the last time the
	 *         <em>Copy</em> button was pressed.
	 */
	public Collection<TreeNode> getSourceTreeCheckedNodes()
	{
		return source.getCheckedNodes();
	}

	/**
	 * Clear all user input from both hierarchy trees, by unchecking checkboxes
	 * in all nodes, and clearing any highlights left over from a
	 * <em>Locate</em> operation.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String clearAllTreeInput()
	{
		source.clearCheckboxes();
		clearAllLocationHighlights();
		return null;
	}

	/**
	 * Clear any highlights left over from a <em>Locate</em> operation in both
	 * hierarchy trees.
	 */
	public void clearAllLocationHighlights()
	{
		source.clearLocationHighlights(null);
		target.clearLocationHighlights(null);
	}

	/**
	 * @return The instance of HierarchyManagementService to be used by this
	 *         backing bean.
	 */
	private HierarchyManagementService getHierarchyManagementService()
	{
		return (HierarchyManagementService) getService("hierarchyManagementService");
	}

	/**
	 * @return Current value of the property <em>allChanges</em>.
	 */
	public HierarchyChangeStack getAllChanges()
	{
		return allChanges;
	}

	/**
	 * @return Current number of changes stored in <em>allChanges</em>.
	 */
	public int getAllChangesCount()
	{
		return allChanges.size();
	}

	/**
	 * @return Current value of the property <em>changesProcessingComplete</em>
	 */
	public boolean isChangesProcessingComplete()
	{
		return isChangesProcessingComplete;
	}

	/**
	 * @param isChangesProcessingComplete
	 *        New value of the attribute <em>isChangesProcessingComplete</em>.
	 */
	public void setChangesProcessingComplete(boolean isChangesProcessingComplete)
	{
		this.isChangesProcessingComplete = isChangesProcessingComplete;
	}

	/**
	 * Respond to a click on the <em>Process</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String process()
	{
		if (!isHierarchyChanged(true))
			return null;

		List<HiermngModel> modelList = buildProcessInput();

		try
		{
			ServiceParam param = buildServiceParam();
			List<HiermngModel> statusReport = getHierarchyManagementService().process(param, processType, modelList);
			if (buildOutputStatus(statusReport))
			{
				setSuccessful(true);
				setFieldChangeInd(false);
			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		isChangesProcessingComplete = true;
		return null;
	}

	/**
	 * @return A list of data objects, each representing a row in database table
	 *         HIERMNG, and each representing migration of one producer node
	 *         from source to target hierarchy tree.
	 */
	private List<HiermngModel> buildProcessInput()
	{
		List<HiermngModel> modelList = new ArrayList<HiermngModel>();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		String userId = context.getUserId8();

		for (HierarchyChange change : allChanges)
		{
			HieruplModel sourceModel = change.getSourceData().getModel();
			HieruplModel targetModel = change.getTargetData().getModel();

			HiermngModel model = (HiermngModel) getBean("hiermngModel");
			model.setTaskOrder(new Integer(modelList.size() + 1));
			model.setCompanyCode(sourceModel.getCompanyCode());
			model.setAgentId(sourceModel.getAgentId());
			model.setAgentProfile(sourceModel.getAgentProfile());
			model.setAcrTermDte(sourceModel.getAcrTermDte());
			model.setCmpEffectiveDte(sourceModel.getHindexCmpEffDte());
			model.setFromSupAgentId(sourceModel.getSuperiorAgentId());
			model.setFromSupAgntProf(sourceModel.getSuperiorAgtPro());
			model.setToSupAgentId(targetModel.getSuperiorAgentId());
			model.setToSupAgentProf(targetModel.getSuperiorAgtPro());

			Date effDate = new Date();
			model.setEffectiveDate(effDate);

			model.setAcrTimeStamp(sourceModel.getAcrTimeStamp());
			model.setHindexTimeStamp(sourceModel.getHindexTimeStamp());
			model.setUserId(userId);

			change.setTaskOrder(model.getTaskOrder());
			modelList.add(model);
		}

		return modelList;
	}

	/**
	 * Update each element of <em>allChanges</em> with status code and message
	 * retrieved from HIERMNG following a <em>process</em> request.
	 * 
	 * @param statusReport
	 *        A list of database table rows, each containing status value
	 *        indicating whether the corresponding change was successful.
	 * 
	 * @return A flag indicating whether all changes were processed
	 *         successfully.
	 */
	private boolean buildOutputStatus(List<HiermngModel> statusReport)
	{
		boolean areAllChangesSuccessful = true;

		Map<Integer, HierarchyChange> hierarchyChangeMap = new Hashtable<Integer, HierarchyChange>();
		for (HierarchyChange change : allChanges)
			hierarchyChangeMap.put(change.getTaskOrder(), change);

		for (HiermngModel statusReportRow : statusReport)
		{
			HierarchyChange change = hierarchyChangeMap.get(statusReportRow.getTaskOrder());
			if (change != null)
			{
				change.setMessage(statusReportRow.getMessageArea());
				if (statusReportRow.getStatusCode().equalsIgnoreCase("C"))
				{
					change.setSuccessfullyCompleted(true);
					change.setResult(errorUtil.getMessage("status_success"));
				}
				else
				{
					areAllChangesSuccessful = false;
					change.setResult(errorUtil.getMessage("status_failure"));
				}
			}
		}

		return areAllChangesSuccessful;
	}

	/**
	 * This method is used to check whether the user has made at least one
	 * change in any agent's hierarchy. If not, then an applicable error message
	 * is displayed.
	 * 
	 * @return A flag indicating whether the user has made at least one
	 *         hierarchy change.
	 */
	private boolean isHierarchyChanged(boolean isEdit)
	{
		boolean isChanged = isHierarchyChanged();
		if (!isChanged && isEdit)
			errorUtil.addBundleMessage("hierarchy_change_required");

		return isChanged;
	}

	/**
	 * @return A flag indicating whether the user has made at least one
	 *         hierarchy change, i.e. copied at least one hierarchy tree node
	 *         from source tree to the target tree.
	 */
	public boolean isHierarchyChanged()
	{
		return !allChanges.isEmpty();
	}

	/**
	 * This method does not set an actual value; it is required for proper
	 * interaction with the corresponding JSF element.
	 */
	public void setHierarchyChanged(boolean isHierarchyChanged)
	{
		assert isHierarchyChanged == !allChanges.isEmpty();
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	@Override
	public String cancel()
	{
		companyCode = getUserContext().getCompanyCode();
		effectiveDate = new Date();
		processType = PROCESS_TYPE_CHANGE;

		source.clearView();
		target.clearView();

		fieldChangeInd = false;
		return null;
	}

	/**
	 * @return A flag indicating whether the Exit button should be rendered.
	 */
	public boolean isExitButtonRendered()
	{
// SHK temporary patch
		return false;
//		return isDirectlyFromAgreements;
// SHK temporary patch
	}

	/**
	 * Save the given <em>change</em> to be used later to support functions
	 * associated with <em>Undo</em>, <em>Show All Moves</em>, and
	 * <em>Process</em> buttons.
	 * 
	 * @param change
	 *        The change to be saved.
	 */
	public void saveChange(HierarchyChange change)
	{
		allChanges.push(change);
	}

	/**
	 * Respond to a click on the <em>Undo</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String undo()
	{
		if (!isHierarchyChanged(true))
			return null;

		try
		{
			HierarchyChange change = allChanges.pop();
			change.rollback();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}

		return null;
	}

	/**
	 * Respond to a click on the <em>Show All Moves</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String showAllChanges()
	{
		isHierarchyChanged(true);
		return null;
	}

	/**
	 * Remove from history those changes, which have been successfully
	 * processed.
	 */
	public void clearProcessedChanges()
	{
		Collection<HierarchyChange> processedChanges = new ArrayList<HierarchyChange>();
		for (HierarchyChange change : allChanges)
			if (change.isSuccessfullyCompleted())
				processedChanges.add(change);

		allChanges.removeAll(processedChanges);
		isChangesProcessingComplete = false;
	}
}
