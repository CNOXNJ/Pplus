/**
 * NOTE:
 * The code used to facilitate multiple node selection through script-based interaction 
 * with a range of checkboxes does not depend on a published API of RichFaces.  
 * As such, it should be considered implementation-specific, and subject to possible 
 * necessary updates for future releases of the RichFaces framework.
 */

/**
 * Respond to a click on a checkbox in one of nodes of the source hierarchy. If
 * the value of the box is being changed to "checked", and the user is pressing
 * the Shift key, then applicable checkboxes in other nodes will be selected as
 * well. This will facilitate quick selection of a range of nodes.
 */
function onSelectorClick()
{
	var source = event.srcElement;
	if (!source.checked || !event.shiftKey)
		return;

	var allCheckboxes = getAllCheckboxes();

	processDiagonalGroupSelections(source, allCheckboxes);
	processVerticalGroupSelections(source, allCheckboxes);
}

/**
 * Iterate through the collection of all elements in the current document, and
 * identify all checkboxes. Return refernces to these checkboxes packaged into
 * an array.
 */
function getAllCheckboxes()
{
	var checkboxes = new Array();
	var index = 0;

	var e = new Enumerator(document.all);
	for (; !e.atEnd(); e.moveNext())
	{
		obj = e.item();
		if (obj.tagName == "INPUT" && obj.type == "checkbox")
			checkboxes[index++] = obj;
	}

	return checkboxes;
}

/**
 * Identify all checkboxes, which reside in nodes rendered in a diagonal line
 * relative to the checkbox, which received the click event, and which should be
 * automatically checked.<br>
 * Note that the diagonal positioning implies selection of nodes, which are
 * logical ancestors or descendants of that identified as source.<br>
 * The value of each of these checkboxes will then be set to checked.
 */
function processDiagonalGroupSelections(source, allCheckboxes)
{
	// For diagonal selections consider only those end points,
	// which are first children of their parent nodes.
	if (!isFirstChild(source, allCheckboxes))
		return;

	var sourceNames = buildSelectorNamesList(source);

	for ( var i = 0, n = allCheckboxes.length; i < n; i++)
	{
		var checkbox = allCheckboxes[i];
		if (!checkbox.checked)
			continue;

		// For diagonal selections consider only those end points,
		// which are first children of their parent nodes.
		if (!isFirstChild(checkbox, allCheckboxes))
			continue;

		var names = buildSelectorNamesList(checkbox);
		if (sourceNames.length > names.length)
			selectDiagonally(allCheckboxes, names, sourceNames);
		else if (sourceNames.length < names.length)
			selectDiagonally(allCheckboxes, sourceNames, names);
	}
}

/**
 * Return a flag indicating whether the node identified as checkbox is the first
 * child of its parent. Visually this indicates a node in the topmost position
 * among all its siblings.
 */
function isFirstChild(checkbox, allCheckboxes)
{
	var allSiblings = getAllSiblings(checkbox, allCheckboxes);
	return checkbox == allSiblings[0];
}

/**
 * Name of each checkbox in a tree node mirrors the structure of the
 * corresponding instance of org.richfaces.model.ListRowKey in the underlying
 * model, which itself reflects the path to the corresponding node in the tree
 * structure. The relevant segments of that path are loaded into an array in
 * this method, and returned to caller.
 */
function buildSelectorNamesList(selector)
{
	var fullName = selector.name;
	var endIndex = fullName.lastIndexOf(":");
	return fullName.substring(0, endIndex).split(":");
}

/**
 * If ancestorPath is a subset of descendentPath, i.e. the node corresponding to
 * descendantPath is a direct or indirect descendant of the node corresponding
 * to ancestorPath, then check checkboxes in all nodes between ancestor and
 * descendant.
 */
function selectDiagonally(allCheckboxes, ancestorPath, descendantPath)
{
	for ( var i = 0, n = ancestorPath.length; i < n; i++)
		if (ancestorPath[i] != descendantPath[i])
			return;

	// At this point we know that node identified as descendantPath
	// is a direct or indirect descendant of the node identified
	// as ancestorPath.
	var ancestorName = "";
	for ( var i = 0, n = ancestorPath.length; i < n; i++)
		ancestorName += ancestorPath[i] + ":";

	var partialName = ancestorName;
	for ( var i = ancestorPath.length, n = descendantPath.length; i < n; i++)
	{
		partialName += descendantPath[i] + ":";
		var checkbox = getMatchingCheckbox(allCheckboxes, partialName);
		if (checkbox != null)
			checkbox.checked = true;
	}
}

/**
 * Iterate through checkboxes provided in the array allCheckboxes, and return
 * the one, whose name matches the given partialName.
 */
function getMatchingCheckbox(allCheckboxes, partialName)
{
	for ( var i = 0, n = allCheckboxes.length; i < n; i++)
	{
		var checkbox = allCheckboxes[i];
		var name = checkbox.name;
		name = name.substring(0, name.lastIndexOf(":") + 1);

		if (name == partialName)
			return checkbox;
	}

	return null;
}

/**
 * Identify all checkboxes, which reside in nodes rendered in a vertical line
 * relative to the checkbox, which received the click event, and which should be
 * automatically checked.<br>
 * Note that the vertical positioning implies selection of nodes, which are
 * logical siblings of that identified as source.<br>
 * The value of each of these checkboxes will then be set to checked.
 */
function processVerticalGroupSelections(source, allCheckboxes)
{
	var applicableSiblings = new Array();

	var precedingBoxes = getPrecedingCheckboxes(source, allCheckboxes);
	applicableSiblings = applicableSiblings.concat(selectSiblingsUntilCheckedFound(source, precedingBoxes));

	var followingBoxes = getFollowingCheckboxes(source, allCheckboxes);
	applicableSiblings = applicableSiblings.concat(selectSiblingsUntilCheckedFound(source, followingBoxes));

	for ( var i = 0, n = applicableSiblings.length; i < n; i++)
		applicableSiblings[i].checked = true;
}

/**
 * Build a list of checkboxes residing in those tree nodes, which are logical
 * siblings of the one identified as source, and which need to be automatically
 * checked.<br>
 * Each of these nodes must meet two conditions: it must not be checked itself,
 * and it must be on the path ending with a node, which is already checked.<br>
 * If no unchecked siblings are found, or if the endpoint node is not already
 * checked, an empty array is returned.
 */
function selectSiblingsUntilCheckedFound(source, checkboxes)
{
	var siblings = getAllSiblings(source, checkboxes);
	var applicableSiblings = new Array();

	for ( var i = 0, n = siblings.length; i < n; i++)
	{
		var curBox = siblings[i];
		if (curBox.checked)
			break;
		else if (i == n - 1)
			applicableSiblings = new Array();
		else
			applicableSiblings[applicableSiblings.length] = curBox;
	}

	return applicableSiblings;
}

/**
 * Identify those checkboxes in the given array checkboxes, which reside in tree
 * nodes, which share the parent element with the tree node housing the checkbox
 * identified as source.
 */
function getAllSiblings(source, checkboxes)
{
	var siblings = new Array();
	var sourceParentsPartialName = buildPartialNameOfParent(source);

	for ( var i = 0, n = checkboxes.length; i < n; i++)
	{
		var curBox = checkboxes[i];
		var curParentsPartialName = buildPartialNameOfParent(curBox);
		if (curParentsPartialName == sourceParentsPartialName)
			siblings[siblings.length] = curBox;
	}

	return siblings;
}

/**
 * Return an array of checkboxes preceding the checkbox identified as source in
 * the sequence defined in the input array checkboxes.
 */
function getPrecedingCheckboxes(source, checkboxes)
{
	var precedingCheckboxes = new Array();
	var i = 0;

	for (n = checkboxes.length; i < n; i++)
		if (checkboxes[i] == source)
			break;

	for (i--, n = -1; i > n; i--)
		precedingCheckboxes[precedingCheckboxes.length] = checkboxes[i]

	return precedingCheckboxes;
}

/**
 * Return an array of checkboxes following the checkbox identified as source in
 * the sequence defined in the input array checkboxes.
 */
function getFollowingCheckboxes(source, checkboxes)
{
	var followingCheckboxes = new Array();
	var isPastSource = false;

	for ( var i = 0, n = checkboxes.length; i < n; i++)
	{
		var curBox = checkboxes[i];
		if (isPastSource)
			followingCheckboxes[followingCheckboxes.length] = curBox;
		else if (curBox == source)
			isPastSource = true;
	}

	return followingCheckboxes;
}

/**
 * Return a partial name of the given checkbox, i.e. its HTML element name
 * string through the last ":" character.
 */
function buildPartialName(checkbox)
{
	var name = checkbox.name;
	return name.substring(0, name.lastIndexOf(":") + 1);
}

/**
 * Return partial name of the checkbox, which resides in the tree node, which is
 * a parent of the node hosting the given checkbox. The partial name consists of
 * its HTML element name through the last ":" character.
 */
function buildPartialNameOfParent(checkbox)
{
	var parentsPartialName = checkbox.name;
	parentsPartialName = parentsPartialName.substring(0, parentsPartialName.lastIndexOf(":"));
	return parentsPartialName.substring(0, parentsPartialName.lastIndexOf(":") + 1);
}
