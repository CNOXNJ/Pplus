package com.csc.fsg.life.xg.serverutils;

import java.io.*;

import org.apache.commons.logging.*;

public class ObjectCloner {

	private static final Log log = LogFactory.getLog(ObjectCloner.class);

	// so that nobody can accidentally create an ObjectCloner object
	private ObjectCloner() {
	}

	// returns a deep copy of an object
	static public Object deepCopy(Object oldObj) throws Exception {
		if (oldObj == null)
			return null;
		ObjectOutputStream oos = null;
		ObjectInputStream ois = null;
		try {
			ByteArrayOutputStream bos = new ByteArrayOutputStream(); // A
			oos = new ObjectOutputStream(bos); // B
			// serialize and pass the object
			oos.writeObject(oldObj); // C
			oos.flush(); // D
			ByteArrayInputStream bin = new ByteArrayInputStream(
					bos.toByteArray()); // E
			ois = new ObjectInputStream(bin); // F
			// return the new object

			return ois.readObject(); // G
		} catch (Exception e) {
			log.error("Exception in ObjectCloner", e);
			throw (e);
		} finally {
			FileUtil.safeClose(oos);
			FileUtil.safeClose(ois);
		}
	}
}
