package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

/* Modifications:  T0113 */

public class PackageAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String source = getRequestParam(req, "Source");
		String sourceEnvId = getRequestParam(req, "Environment");
		String process = getRequestParam(req, "Process");
		String targetEnvId = getRequestParam(req, "targetEnv");
		String changesOnly = getRequestParam(req, "ChangesOnly");

		if ( sourceEnvId!=null && sourceEnvId.toLowerCase().startsWith(AuditEnvironmentsAction.EXT_AUDIT_PREFIX)) 
			setExtAuditEnvironment(sourceEnvId,reqObj.getUser().getProductSelected());
				
		if ( targetEnvId!=null && targetEnvId.toLowerCase().startsWith(AuditEnvironmentsAction.EXT_AUDIT_PREFIX)) 
			setExtAuditEnvironment(targetEnvId,reqObj.getUser().getProductSelected());
		
		Environment sourceEnvironment = EnvironmentManager.getInstance().getEnvironment(sourceEnvId);
		Environment targetEnvironment = EnvironmentManager.getInstance().getEnvironment(targetEnvId);
				
		PackageBean packageHelper = new PackageBean(sourceEnvironment, targetEnvironment, null);
		packageHelper.setSource(source);
		packageHelper.setProcess(process);
		packageHelper.setChangesOnly(changesOnly);
		out.print(packageHelper.getInitialValues());
	}
	
	
	private void setExtAuditEnvironment(String envId,String product){
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		if (env==null){
			ExternalAuditBean extBean = ProductManager.getInstance().getProduct(product).getExtAuditBean();
			env = new Environment();
			env.setId(envId);
			env.setProps(AppConfig.getEnvProps(envId));
			env.getProps().setApplDatasource(extBean.getDataSource());
			env.getProps().setApplSchema(extBean.getSchema());
			
			//for remote audit logic
		//	env.setBrDatasource(extBean.getDataSource());
		//	env.setSchema(extBean.getSchema());
			
			env.setProductSystem(product);
		//	EnvProperties props = new EnvProperties();
		//	props.setAuditErrorViewLimit(extBean.getViewLimit());
		//	env.setProps(props);
			env.setExtAuditEnv(true);
			env.setTableDescMgr(TableDescriptorManager.getInstance(product));
			EnvironmentManager.getInstance().setEnvironment(envId,env);
// SHK
		} else {
			env.setExtAuditEnv(true);
// SHK
		}
	}
		
	
}
