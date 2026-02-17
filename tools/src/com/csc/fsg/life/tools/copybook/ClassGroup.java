package com.csc.fsg.life.tools.copybook;

import java.util.*;

import com.csc.fsg.life.tools.copybook.model.ClassData;
import com.csc.fsg.life.tools.copybook.model.FieldData;


/**
   Helper class to group common classes for base class purposes.
**/
public class ClassGroup
{
	// List of classes (ClassData objects) that should have a common base class. 
	public List<ClassData> classes = new ArrayList<ClassData>();
	
	// Fields that are common among these classes.
	public List<FieldData> commonFields = new ArrayList<FieldData>();

	/**
	   Loop over all classes in the ClassGroup object and find common sub-classes
	   recursively.
	**/
	public List<ClassData> findClassGroups() { return findClassGroups("    "); }
	public List<ClassData> findClassGroups(String indent)
	{
		// Next walk down each root comparing at each level.
		ClassData firstObject = (ClassData)classes.get(0);
		if (classes.size() < 2) {
			return new ArrayList<ClassData>();
		}

		// Add all children of the first object to the candidate list
		List<ClassGroup> candidates = new ArrayList<ClassGroup>();
		for(Iterator<ClassData> firstItt = firstObject.getChildren().iterator(); firstItt.hasNext();) {
			ClassGroup nextCandClassGroup = new ClassGroup();
			nextCandClassGroup.classes.add(firstItt.next());
			candidates.add(nextCandClassGroup);
		}

		// Loop over the other objects looking for matching candidates.
		for(int objCount = 1; objCount < classes.size(); objCount++) {
			ClassData nextObject = (ClassData)classes.get(objCount);

			// For each candidate, look for a similar candidate in 
			// this next class.  If a candidate is not found then 
			// remove from candidate list.
			for(Iterator<ClassGroup> candidateItt = candidates.iterator(); candidateItt.hasNext();) {
				ClassGroup nextCandClassGroup = candidateItt.next();
				ClassData nextCandidate = (ClassData)nextCandClassGroup.classes.get(0);

				boolean foundMatch = false;
				for(ClassData cd : nextObject.getChildren()) {
					// If their names match then add to matching list and break.
					if (cd.getNameLeaf().equalsIgnoreCase(nextCandidate.getNameLeaf())) {
						nextCandClassGroup.classes.add(cd);
						foundMatch = true;
						break;
					}
				}

				// If a corresponding candidate was not found in this object
				// then remove it from the candidate list.
				if (!foundMatch)
					candidateItt.remove();
			}
		}

		// Recurse on any candidates
		List allCandidates = new ArrayList();
		allCandidates.addAll(candidates);
		for(Iterator cdItt = candidates.iterator(); cdItt.hasNext();){
			ClassGroup nextClassGroup = (ClassGroup)cdItt.next();
			List<ClassData> subCandidates = nextClassGroup.findClassGroups(indent + "    ");
			allCandidates.addAll(subCandidates);
		}

		return allCandidates;
	}
}
