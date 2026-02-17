package com.csc.fsg.life.pw.common;

/* Modifications: T0120*/

public interface PolicyConstants {
	String ROLE = "role";

	String RESOURCE_ID = "resource-id";

	String ACTION_ID = "action-id";

	String VIEW = "VIEW";

	String UPDATE = "UPDATE";

	String AUDIT_PURGE = "AUDIT_PURGE";
	
	String PROMOTE = "PROMOTE";
	
	final String[] envActions = { VIEW, UPDATE, AUDIT_PURGE, PROMOTE}; 
	final String[] companyActions = {VIEW, UPDATE };
	final String[] tableActions = { UPDATE };
}
