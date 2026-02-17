package com.csc.fsg.life.webapp.csvimport.structure;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.util.*;

import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvAgentCommissionStructuralizer
	implements CsvEntityStructuralizer
{
	private static final long serialVersionUID = -8748502398572934765L;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.csvimport.structure.CsvAgentCommissionStructuralizer");

	/**
	 * Create structural connections between Producer Commission objects stored
	 * in the <em>columnData</em>.
	 * 
	 * @param columnData
	 *        A map of associations between entity types, and lists of
	 *        corresponding import data.
	 * 
	 * @return A map used to associate each new occurrence of an external group
	 *         copy object, added to the copybook representing Agent Commission,
	 *         to corresponding instances of CsvEntity.
	 * 
	 * @exception BusinessException
	 */
	public HashMap<CsvEntityPointer, CsvEntityPointer> structuralize(Map<CsvEntityType, List<CsvEntity>> columnData)
		throws BusinessException
	{
		HashMap<CsvEntityPointer, CsvEntityPointer> structureMap = new HashMap<CsvEntityPointer, CsvEntityPointer>();
		List<CsvEntity> acrList = columnData.get(ACR);

		// Link Commission Rate Overrides with Agent Commission
		List<CsvEntity> commRateOverrides = columnData.get(ACROVR);
		if (commRateOverrides != null)
		{
			for (int i = 0, n = commRateOverrides.size(); i < n; i++)
			{
				CsvEntity rateOverride = commRateOverrides.get(i);
				CsvEntityPointer parentPointer = createLink(acrList, rateOverride, ACROVR);
				if (parentPointer != null)
					structureMap.put(parentPointer, new CsvEntityPointer(ACROVR, new Integer(i)));
			}
		}

		return structureMap;
	}

	/**
	 * Scan the list of potential parent entities <em>potentialParents</em> for
	 * entities, whose keys match the parent entity key of the given
	 * <em>child</em>. If a match is found, establish a link between the two.
	 * Otherwise mark the child entity as pointing to a nonexistent parent.
	 */
	private CsvEntityPointer createLink(List<CsvEntity> potentialParents, CsvEntity child, CsvEntityType childType)
		throws BusinessException
	{
		CsvEntityPointer childPointer = null;

		if (potentialParents == null || potentialParents.isEmpty())
		{
			child.indicateFailure(messages.getString("dangling_reference"));
			return childPointer;
		}

		CsvEntityKey key = child.getParentEntityKey();
		boolean isDanglingReference = true;

		for (int i = 0, n = potentialParents.size(); i < n; i++)
		{
			CsvEntity acr = potentialParents.get(i);
			if (acr.isMatchingParentEntityKey(key))
			{
				isDanglingReference = false;
				CsvParentEntity parent = (CsvParentEntity) acr;
				String childDifferentiator = child.getChildEntityDifferentiator();

				try
				{
					CopyObjectExternalGroupPointer childCopyObjectPointer = parent.addChildEntity(childType, child);
					childPointer = new CsvEntityPointer(ACR, new Integer(i), childCopyObjectPointer);

					if (parent.isStateFailed())
						child.indicateFailure(ACR);
					if (child.isStateFailed())
						parent.indicateFailure(childType, childDifferentiator);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					parent.indicateFailure(childType, childDifferentiator);
					child.indicateFailure(e.getMessage());
				}

				break;
			}
		}

		if (isDanglingReference)
			child.indicateFailure(messages.getString("dangling_reference"));

		return childPointer;
	}
}
