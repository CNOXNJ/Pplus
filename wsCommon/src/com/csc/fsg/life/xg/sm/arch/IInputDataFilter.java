package com.csc.fsg.life.xg.sm.arch;

/**
# ENH880 :	Webservice Input Data Filter Support
This enhancement facilitates the ability to define custom data filters. The function of these filters is to omit the unnecessary data 
from the webservice input XML streams.Each webservice can have 0 to 1 filter.
*/

public interface IInputDataFilter {

	public void filterData(org.w3c.dom.Document requestDoc);
}
