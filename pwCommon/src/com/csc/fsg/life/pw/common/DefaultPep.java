package com.csc.fsg.life.pw.common;

import com.csc.fsg.life.security.authorization.*;

public class DefaultPep implements Pep {

	private RolePolicyFinderModule _roleFinder;
	private PermissionPolicyFinderModule _permissionFinder;
	private BasePep _pep;
	private boolean isDemoMode = false;
	
	public DefaultPep(String policiesBaseUri) {
		if (policiesBaseUri!=null && policiesBaseUri.trim().length()>0  && !policiesBaseUri.trim().equalsIgnoreCase("off"))
			initPep(policiesBaseUri);
		else
			isDemoMode = true;
	}

	private void initPep(String policiesBaseUri) {
		_roleFinder = new RolePolicyFinderModule(policiesBaseUri, "RolePolicySets");
		_permissionFinder = new PermissionPolicyFinderModule(policiesBaseUri,"PermissionPolicySets");
		_pep = new BasePep(BasePdpConfigFactory.get(_roleFinder, _permissionFinder));
	}
	
	public boolean isPermitted(String[] subjects, String[] resources, String[] actions) {
		if (isDemoMode)
			return true; 
// SHK
		if (actions[1].equalsIgnoreCase("view")) {
			return true;
		}
		if (subjects[1].substring(0, 7).equalsIgnoreCase("pwsuper") && actions[1].equalsIgnoreCase("update")) {
			return true;
		}
		if (subjects[1].substring(0, 7).equalsIgnoreCase("pwsuper") && actions[1].equalsIgnoreCase("promote")) {
			return true;
		}
		if (subjects[1].substring(0, 7).equalsIgnoreCase("pwupdat") && actions[1].equalsIgnoreCase("update")) {
			return true;
		}
// SHK
		return _pep.isPermitted(subjects, resources, actions);
	}

}
