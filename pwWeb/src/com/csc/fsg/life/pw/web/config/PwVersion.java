package com.csc.fsg.life.pw.web.config;

import java.io.Serializable;

import com.csc.fsg.life.pw.common.util.ProductWizardVersion;

/** 
 * Class that exposes the PW version. Fetches the Implementation-Version
 * manifest attribute from the pplusService jar file.
 * SHK 07/10/2014 136543
*/
public class PwVersion implements Serializable {
	private static final long serialVersionUID = 8723424438284209025L;

	public PwVersion() {
	}

	public static String getImplementationVersion() {
		return ProductWizardVersion.getBuildTime();
	}

	public void init() {
	}
}
