package com.csc.fsg.life.security.authorization;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import com.sun.xacml.*;

/**
 * Simple visitor class to incursively visit policy and policySet defined in given policy
 */
public class XacmlPolicyVisitor {

	private boolean matchPolicy;
	private AbstractPolicy matchPolicySet; 

	/**
	 * default contructor for xacmlPolicyVisitor 
	 */
	public XacmlPolicyVisitor() {

	}

	/**
	 * Walked recursively through policy tree to find matched policy based on idReferrence.  
	 * @param abstractPolicy the policy that is being visited
	 * @param idReference the idreference that will be used to match the applicabel policy
	 */
	public void visit(AbstractPolicy abstractPolicy, URI idReference) {
		
		//get all children
		List children = abstractPolicy.getChildren();
		if (children == null)
			matchPolicy = false;
		for (int i = 0; i < children.size(); i++) {
			if (children.get(i) instanceof AbstractPolicy) {
				AbstractPolicy element = (AbstractPolicy) children.get(i);				
				//if it is policyReference then igore 
				if(!(element instanceof PolicyReference))
					{
					if (element.getId().equals(idReference)) {
						matchPolicy = true;
						matchPolicySet = element;
						break;
					} else {						
						visit(element,idReference);	
						if(matchPolicy)
							break;	
					}
				}		
				else
					continue;
			} else
				continue;
		}
	}

	/**
	 * Returns true if policy is match
	 */
	public boolean isMatchPolicy() {
		return matchPolicy;
	}

	/**
	 * Retruns the matched Policy. 
	 */
	public AbstractPolicy getMatchPolicySet() {
		return matchPolicySet;
	}

}
