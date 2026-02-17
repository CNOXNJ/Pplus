package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;


public interface PolicyProducerQTService extends Service
{
	public List findPolicyProducer(PolhierPprModel polhierPprModel, ServiceParam param);
}
