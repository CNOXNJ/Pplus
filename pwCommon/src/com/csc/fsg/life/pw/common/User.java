
package com.csc.fsg.life.pw.common;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.security.authentication.*;

/* Modifications: T0091,T0120, WMABASEIXI-4515, WMABASEIXI-4584 */
// WMABASEIXI-4515 - trim company names in resource keys


public class User implements PolicyConstants, Serializable {

	private Map<String, List<EnvironmentElement>> envMap = new TreeMap<String, List<EnvironmentElement>>();	
	private Map<String, Boolean> auth = new HashMap<String, Boolean>();
	
	private transient Pep _pep;
		
	private UserPrincipal _user;
	private Set<String> _userRoles;
	private String[] _subjects;
	
	private String appKey;
	private String productSelected;
	
	private static final String DELIM = "\t";
	private static final String END_OF_USER = "<END-OF-USER>";
	private static final String END_OF_ENV = "<END-OF-ENV>";
	private static final String END_OF_ENVS = "<END-OF-ENVS>";

	
	
	public User(UserPrincipal user, Set<String> roles, Pep pep, Set<EnvironmentElement> envs) {
		_user = user;
		_userRoles = roles;
		_pep = pep;
		loadEnvs(envs);
	}

	private void loadEnvs(Set<EnvironmentElement> envs) {
		for (String action : envActions) {
			List<EnvironmentElement> list = new ArrayList<EnvironmentElement>();
			for (EnvironmentElement env : envs) {  //check in only viewable envs-???
				if ( checkPermission(env.getSchema(), null, null, action) )
					list.add(env);
			}
			
			Collections.sort(list, new EnvElementComparator());
			envMap.put(action, list);
		}
	}
	
	private String[] getSubjects() {
		if (_subjects != null)
			return _subjects;

		List<String> roles = new ArrayList<String>();
		for (String role : _userRoles) {
			roles.add(ROLE);
			roles.add(role.replaceAll("[ \t]", "").toLowerCase());
		}
		_subjects = roles.toArray(new String[roles.size()]);
		return _subjects;
	}
	

	
	
	public String toTabbedString() 
	{
		StringBuffer sb = new StringBuffer();

		sb.append(_user.getName()).append(DELIM);
		for (Object userId: _user.getUserIds())
			sb.append(userId).append(DELIM);
		sb.append(END_OF_USER);
		
		for (EnvironmentElement env : envMap.get(VIEW))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(UPDATE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(AUDIT_PURGE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(PROMOTE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		return sb.toString();
	}
	
	public User(String userStr)throws Exception {
		String[] userParts = userStr.split(END_OF_USER);
		buildUserPrincipal(userParts[0]);
		userParts = userParts[1].split(END_OF_ENVS);
		buildEnvironments(userParts[0],VIEW);
		buildEnvironments(userParts[1],UPDATE);
		buildEnvironments(userParts[2],AUDIT_PURGE);
		buildEnvironments(userParts[3],PROMOTE);
	}


	private void buildEnvironments(String envs,String action) throws Exception{
		List<EnvironmentElement> list = new ArrayList<EnvironmentElement>();
		if ( envs.trim().length() > 0 ) {
			String[] envParts = envs.split(END_OF_ENV);
	
			for (String envPart : envParts) 
				list.add(buildEnvironment(envPart));
		}
// SHK
		if (action.equals(VIEW) && list.isEmpty()) {
			list.add(new EnvironmentElement(0, "BASEA", "BASEA", null, null, ""));
		}
// SHK
		envMap.put(action, list);
	}

	private EnvironmentElement buildEnvironment(String envStr) throws Exception{
		
		if (envStr==null || envStr.trim().length()==0)
			throw new Exception(" No Authorized Environments for "+getUserId());
			
		String[] envAttrs = envStr.split(DELIM);
		String spSchema = null; 
		if (envAttrs.length>2)
			spSchema = envAttrs[2];
		return new EnvironmentElement(0, envAttrs[0], envAttrs[1], null, null,
				spSchema);
	}

	private void buildUserPrincipal(String principal) {
		String[] prinParts = principal.split(DELIM);
		_user = new UserPrincipal(prinParts[0], buildUserIds(prinParts));
	}

	private List<String> buildUserIds(String[] prinParts) {
		List<String> userIds = new ArrayList<String>();
		for (int i = 1; i < prinParts.length; i++)
			userIds.add(prinParts[i]);
		return userIds;
	}

	public void setPep(Pep pep) {
		_pep = pep;
	}
	
	public String getUserId() {
		// WMABASEIXI-4584 - upper case user id
		return _user.getName().toUpperCase();
	}


	class EnvElementComparator implements java.util.Comparator<EnvironmentElement> {
		public int compare(EnvironmentElement o1, EnvironmentElement o2) {
			EnvironmentElement ee1 = o1;
			EnvironmentElement ee2 = o2;
			return ee1.getEnvironmentName().compareTo(ee2.getEnvironmentName());
		}
	}

	public int getHighestAuthority() {
		return 0;
	}

	
	private boolean checkPermission(String env, String comp, String resource, String action){
		
		if (_pep.isPermitted(getSubjects(), getResources(env), getAction(action))) {
			if (comp == null){
				auth.put(env + "."+ action, Boolean.TRUE);
				return true;
			}
			comp = comp.trim();
			if ( _pep.isPermitted(getSubjects(), getResources(env, comp), getAction(action))) {
				if (resource==null){
					auth.put(env + "." + comp + "." + action, Boolean.TRUE);
					return true;
				}
				if (_pep.isPermitted(getSubjects(),getResources(env, comp, resource), getAction(action))){
					auth.put(env + "." + comp + "."+ resource + "." + action,Boolean.TRUE);
					return true;
				}else{
					auth.put(env + "." + comp + "."+ resource + "." + action,Boolean.FALSE);
				}
			}else{
				auth.put(env + "." + comp + "." + action, Boolean.FALSE);
			}
		}else{
			auth.put(env + "."+ action, Boolean.FALSE);
		}
		return Boolean.FALSE;
	}
	
	public boolean isPermitted(String env, String comp, String resource, String action) {
		
		StringBuffer key = new StringBuffer(env);
		comp = comp.trim();
		key.append(".").append(comp).append(".").append(resource).append(".").append(action);
		
		Boolean bool = auth.get(key.toString());
		if (bool!=null){
			return bool.booleanValue();
		}
		else{
			return checkPermission(env, comp, resource, action);
		}
	}

	public boolean isPermitted(String env, String comp, String action) {
		
		StringBuffer key = new StringBuffer(env);
		if (comp!=null) {
			comp = comp.trim();
			key.append(".").append(comp);
		}
		key.append(".").append(action);
		
		Boolean bool = auth.get(key.toString());
		if (bool!=null){
			return bool.booleanValue();
		}
		return checkPermission(env, comp, null, action);
	}

	private String[] getAction(String action) {
		return new String[] { PolicyConstants.ACTION_ID, action != null?action.toUpperCase():action };
	}

	private String[] getResources(String env, String comp, String resource) {
		return new String[] {PolicyConstants.RESOURCE_ID, env+"."+comp+"."+resource };
	}
	
	private String[] getResources(String env, String comp) {
        return new String[] {PolicyConstants.RESOURCE_ID, env+"."+comp};
    }
	
	private String[] getResources(String env) {
        return new String[] {PolicyConstants.RESOURCE_ID, env};
    }

	public String getAppKey() {
		return appKey;
	}
	public void setAppKey(String appKey) {
		this.appKey = appKey;
	}
	public String getProductSelected() {
		return productSelected;
	}
	public void setProductSelected(String productSelected) {
		this.productSelected = productSelected;
	}
	public Map<String, List<EnvironmentElement>> getEnvMap() {
		return envMap;
	}

	public void setEnvMap(Map<String, List<EnvironmentElement>> envMap) {
		this.envMap = envMap;
	}
	
	public boolean hasEnvPermission(String envId, String action) {
		List<EnvironmentElement> envs = getEnvMap().get(action);
		if ( envs != null ) {
			for ( EnvironmentElement env : envs ) {
				if ( env.getSchema().equals(envId) )
					return true;
			}
		}
		return false;
	}
}
