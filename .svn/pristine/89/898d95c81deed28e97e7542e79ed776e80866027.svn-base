package com.csc.fsg.life.webapp.pplus.financials;

import java.util.List;

import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;

import com.csc.fsg.life.webapp.pplus.producer.ProducerAgreementQTCustomBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;


public class PendingPayDetailCustomBackingBean extends PendingPayDetailBackingBean {

	private FacesErrorUtil errorUtil = null;	
	
	private PendingPayCustomBackingBean	pendingPayBackingBean;
		
	public PendingPayDetailCustomBackingBean()
		{
			errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PendingPayDetailCustom");
		}
		
		public PendingPayCustomBackingBean getPendingPayBackingBean() { return pendingPayBackingBean ; }
		public void setPendingPayBackingBean(PendingPayCustomBackingBean qt) { pendingPayBackingBean = qt; }
		
		
		public void init()throws BusinessException
		{
			if(!isInitialized()){
				super.init();
				
				displayEventDetail(pendingPayBackingBean.getProducerPaymentRecordsApayOccursDataSelectedObject());
								
		}
		}	
		
		private void displayEventDetail(
				ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursDataSelectedObj) throws BusinessObjectException {
		
			this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursDataSelectedObj;
			setEventId(producerPaymentRecordsApayOccursData.getTransId());
			List<SelectItem> events = getTransIdOptions();			
					
			for(SelectItem selectedEvent : events){
				if(selectedEvent.getValue().equals(getEventId())){
					setTransId(selectedEvent.getLabel());
					break;
				}
			}
		}
		
		public String backToPPay(){
			return "PENDINGPAY";
		}
		
			
	}

