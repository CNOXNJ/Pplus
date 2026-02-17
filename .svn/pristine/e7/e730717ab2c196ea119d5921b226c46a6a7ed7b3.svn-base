package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;

//TODO: Uncomment and complete all metadata specifications.

//@ServiceMetaData(functionalId = "???")
public interface HighValueDiscoveryService
	extends Service
{
	/**
	 * This method is used to determine actual value of the high-value
	 * character, given Java environment's current file encoding, and target
	 * database's code page.<br>
	 * The high-value character, when written to a CHAR field in the database,
	 * will result in actual value of 0xff.
	 * 
	 * @return The discovered value of the high-value character.
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public char discoverHighValueCharacter(ServiceParam param)
		throws BusinessException;
}
