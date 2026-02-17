package com.csc.fsg.life.pplus.sm.service;

import java.sql.Date;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.copyobject.AddressDetailCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class ProducerAddressesUpdateObjectService extends XgObjectService{

	protected AddressTemplateMaintenanceService service;
		
		public Object internalService(ServiceParam param) throws BusinessException {
			
			CopybookData cdata = (CopybookData) getCopybookData().get(0);
			CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
			
			AddressDetail addressDetail =(AddressDetailCopyObject)copyObject;
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			service.update(param, addressDetail);
				
			Object obj = new Object();
			return obj ;
		}

		/**
		 * Gets the service.
		 * 
		 * @return the service
		 */
		public AddressTemplateMaintenanceService getService() {

			return service;
		}

		/**
		 * Sets the service.
		 * 
		 * @param service the new service
		 */
		public void setService(AddressTemplateMaintenanceService service) {

			this.service = service;
		}
	}
