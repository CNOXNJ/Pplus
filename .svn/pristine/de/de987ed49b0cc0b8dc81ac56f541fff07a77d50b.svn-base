package com.csc.fsg.life.webapp.csvimport.structure;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.util.*;

import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvAgentPersonalStructuralizer
	implements CsvEntityStructuralizer
{
	private static final long serialVersionUID = -7784393802451274044L;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.csvimport.structure.CsvAgentPersonalStructuralizer");

	/**
	 * Create structural connections between Producer Add objects stored in the
	 * <em>columnData</em>.
	 * 
	 * @param columnData
	 *        A map of associations between entity types, and lists of
	 *        corresponding import data.
	 * 
	 * @return A map used to associate each new occurrence of an external group
	 *         copy object, added to the copybook representing Agent Personal,
	 *         to corresponding instances of CsvEntity.
	 * 
	 * @exception BusinessException
	 */
	public HashMap<CsvEntityPointer, CsvEntityPointer> structuralize(Map<CsvEntityType, List<CsvEntity>> columnData)
		throws BusinessException
	{
		HashMap<CsvEntityPointer, CsvEntityPointer> structureMap = new HashMap<CsvEntityPointer, CsvEntityPointer>();
		List<CsvEntity> aprList = columnData.get(APR);

		// Link Commission Options with Agent Personal
		List<CsvEntity> commOptions = columnData.get(COMOPT);
		if (commOptions != null)
		{
			for (int i = 0, n = commOptions.size(); i < n; i++)
			{
				CsvEntity commOption = commOptions.get(i);
				CsvEntityPointer parentPointer = createLink(aprList, commOption, COMOPT);
				if (parentPointer != null)
					structureMap.put(parentPointer, new CsvEntityPointer(COMOPT, new Integer(i)));
			}
		}

		// Link Communication Numbers with Agent Personal
		List<CsvEntity> commNumbers = columnData.get(COMNUM);
		if (commNumbers != null)
		{
			for (int i = 0, n = commNumbers.size(); i < n; i++)
			{
				CsvEntity commNumber = commNumbers.get(i);
				CsvEntityPointer parentPointer = createLink(aprList, commNumber, COMNUM);
				if (parentPointer != null)
					structureMap.put(parentPointer, new CsvEntityPointer(COMNUM, new Integer(i)));
			}
		}

		// Link Trading Partners with Agent Personal
		List<CsvEntity> tradingPartners = columnData.get(TPID);
		if (tradingPartners != null)
		{
			for (int i = 0, n = tradingPartners.size(); i < n; i++)
			{
				CsvEntity tradingPartner = tradingPartners.get(i);
				CsvEntityPointer parentPointer = createLink(aprList, tradingPartner, TPID);
				if (parentPointer != null)
					structureMap.put(parentPointer, new CsvEntityPointer(TPID, new Integer(i)));
			}
		}

		// Link Achievements with Agent Personal
		List<CsvEntity> achievements = columnData.get(ACH);
		if (achievements != null)
		{
			for (int i = 0, n = achievements.size(); i < n; i++)
			{
				CsvEntity achievement = achievements.get(i);
				CsvEntityPointer parentPointer = createLink(aprList, achievement, ACH);
				if (parentPointer != null)
					structureMap.put(parentPointer, new CsvEntityPointer(ACH, new Integer(i)));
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
			CsvEntity apr = potentialParents.get(i);
			if (apr.isMatchingParentEntityKey(key))
			{
				isDanglingReference = false;
				CsvParentEntity parent = (CsvParentEntity) apr;
				String childDifferentiator = child.getChildEntityDifferentiator();

				try
				{
					CopyObjectExternalGroupPointer childCopyObjectPointer = parent.addChildEntity(childType, child);
					childPointer = new CsvEntityPointer(APR, new Integer(i), childCopyObjectPointer);

					if (parent.isStateFailed())
						child.indicateFailure(APR);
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
