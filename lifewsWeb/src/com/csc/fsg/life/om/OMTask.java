package com.csc.fsg.life.om;
import java.util.TimerTask;

import com.csc.fsg.life.om.dao.model.*;

public class OMTask extends TimerTask{

	private XMINDXModel xmIndx;

	public OMTask(XMINDXModel xmIndx) {
		super();
		this.xmIndx = xmIndx;
	}

	/* (non-Javadoc)
	 * @see java.util.TimerTask#run()
	 */
	public void run() {
		new EventHandler(xmIndx).run();
	}
}
