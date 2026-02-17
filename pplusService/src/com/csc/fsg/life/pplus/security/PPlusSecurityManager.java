package com.csc.fsg.life.pplus.security;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;

public class PPlusSecurityManager extends BaseSecurityManager {
// SHK
	private static boolean filesRead = false;
	private HashMap<String, Map<String, List<String>>> cachePolicies;
// SHK

	public PPlusSecurityManager(String applicationName) {
		super(applicationName);
	}

// SHK
	public boolean hasAddInquiryUpdateAuthority(UserContext context, String functionalIdentifier, String businessEventType) {
		// if we are in demo mode, do not check authorizations
		if (!ldapConfigured) {
			return true;
		}

		// bail if no functional identifier
		if ((functionalIdentifier == null) || (functionalIdentifier.trim().length() == 0)) {
			return true;
		}

		init();

		String subjectsArr[] = createXacmlSubjects(context);
		Map<String, List<String>> policies = cachePolicies.get(subjectsArr[1]);
		if (policies == null) {
			policies = cachePolicies.get(subjectsArr[3]);
		}
		if (policies != null) {
			List<String> policyList = policies.get(functionalIdentifier);
			if (policyList != null) {
				Iterator<String> policy = policyList.iterator();
				while (policy.hasNext()) {
					String s = policy.next();
					if (s.equals(businessEventType)) {
						return true;
					}
				}
			} else {
				System.out.println("PPlusSecurityManager:policy is null:" + functionalIdentifier);
			}
		} else {
			System.out.println("PPlusSecurityManager:policies is null");
		}
		
		// when in doubt, deny
		return false;
	}

	public void init() {
		super.init();

		if (cachePolicies == null) {
			cachePolicies = new HashMap<String, Map<String, List<String>>>();
			PPlusSecurityManager.filesRead = false;
		}

		if (!PPlusSecurityManager.filesRead) {
			//File file = new File("/move/wsphere/pplusfiles/XacmlPolicyRepository/PPLUS/PermissionPolicyFiles");
			File file = new File("/tomcatconfigs/pplusfiles/PPLUS/PermissionPolicyFiles"); //29826
			System.out.println("PPlusSecurityManager:File Read : PermissionPolicyFiles exist :"+file.exists());
			if (!file.exists()) {
				System.out.println("PPlusSecurityManager:File Read : Reading file in CSC");
				file = new File("\\CSC\\PPL-09-10\\pplusDATA\\avmDATA\\XacmlPolicyRepository\\PPLUS\\PermissionPolicyFiles");	
			}
			if (file.exists()) {
				PPlusSecurityManager.filesRead = true;
				try {
					ReadPolicyDirectory(file);
				}
				catch (Exception e) {
					PPlusSecurityManager.filesRead = false;
					System.out.println("PPlusSecurityManager:File read exception");
				}
			} else {
				PPlusSecurityManager.filesRead = false;
				System.out.println("PPlusSecurityManager:File does not exist");
			}
		}
	}

	private void ReadPolicyDirectory(File file) throws Exception {
		String[] files = file.list();
		for (int i = 0; i < files.length; i++) {
			File f = new File(file.getAbsolutePath() + File.separator + files[i]);
			
			if (f.isDirectory()) {
				ReadPolicyDirectory(f);
			} else {
				ReadPolicyFile(f);
			}
		}
	}

	private void ReadPolicyFile(File file) throws Exception {
		Map<String, List<String>> policies = new HashMap<String, List<String>>();
		List<String> policy = new ArrayList<String>();
		String name = file.getName();
		System.out.println("ReadPolicyDirectory:Reading file:"+name);
		name = name.substring(0, name.length() - 4);

		BufferedReader reader = new BufferedReader(new FileReader(file));
		boolean done = false;
		StringTokenizer st = null;

		while (!done) {
			String s = reader.readLine();
			if (s != null) {
				if (s.substring(0, 1).equals(" ")) {
					st = new StringTokenizer(s);
					while (st.hasMoreTokens()) {
						policy.add(st.nextToken());
					}
				} else {
					policy = new ArrayList<String>();
					policies.put(s, policy);
				}
			} else {
				done = true;
			}
		}

		reader.close();
		cachePolicies.put(name, policies);
	}
// SHK
}
