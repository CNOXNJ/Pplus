package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.common.Constants;

/**
 * FlyweightFactory.java The purpose of this class is to create and manage
 * flyweight objects. Ensures that flyweights are shared properly. When a client
 * request a flyweight, the FlyweightFactory obejct supplies an existing
 * instance or creates one, if none exists.
 * 
 * @author Raghu G. Created on December 10, 2001
 */

// This is not a singleton factory as in this case,
// the factory is at a CopyBook Level rather than at the
// application level
// Every copybook tree will have a FlyweightFactory
public class FlyweightFactory implements Serializable {

	private static final long serialVersionUID = 7126181629343714951L;
	// Key : field_name
	// Value : Flyweight
	// Pool for SharedElementFlyweight
	private Map<Integer, SharedElementFlyweight> sElementPool = new Hashtable<Integer, SharedElementFlyweight>();
	// Pool for SharedFillerElementFlyweight
	private Map<Integer, SharedFlyweight> sFillerElementPool = new Hashtable<Integer, SharedFlyweight>();
	// Pool for SharedFillerGroupFlyweight
	private Map<Integer, SharedFillerGroupFlyweight> sFillerGroupPool = new Hashtable<Integer, SharedFillerGroupFlyweight>();
	// Pool for SharedGroupFlyweight
	private Map<Integer, SharedGroupFlyweight> sGroupPool = new Hashtable<Integer, SharedGroupFlyweight>();

	// Used to capture all the O* elements
	// field_id
	private Vector<Integer> occursElement = new Vector<Integer>();

	/* This method returns a FlyweightObject */
	public FlyweightObject getFlyweight(Map<String, Object> key) {
		String field_type = (String) key.get("field_type");
		FlyweightObject fwObject = null;

		if (field_type.equals(Constants.ELEMENT)) {
			fwObject = (occursElement.contains(key.get("parent_field_id"))) ? createOccursElement(key)
					: new UnsharedElementFlyweight(key);
		}
		if (field_type.equals(Constants.GROUP)) {
			fwObject = (occursElement.contains(key.get("parent_field_id"))) ? createOccursGroup(key)
					: new UnsharedGroupFlyweight(key);
		}
		if (field_type.equals(Constants.FILLER_ELEMENT)) {
			fwObject = (occursElement.contains(key.get("parent_field_id"))) ? createFillerOccursElement(key)
					: new UnsharedFillerElementFlyweight(key);
		}
		if (field_type.equals(Constants.FILLER_GROUP)) {
			fwObject = (occursElement.contains(key.get("parent_field_id"))) ? createFillerOccursGroup(key)
					: new UnsharedFillerGroupFlyweight(key);
		}

		if (field_type.equals(Constants.OCCURS_ELEMENT)) {

			fwObject = createOccursElement(key);

		}
		if (field_type.equals(Constants.OCCURS_GROUP)) {

			fwObject = createOccursGroup(key);

		}
		if (field_type.equals(Constants.FILLER_OCCURS_ELEMENT)) {

			fwObject = createFillerOccursElement(key);

		}
		if (field_type.equals(Constants.FILLER_OCCURS_GROUP)) {

			fwObject = createFillerOccursGroup(key);

		}

		return fwObject;
	}

	/**
	 * this method returns a FlyweightObject
	 */

	protected FlyweightObject createFillerOccursElement(
			Map<String, Object> key) {
		Integer field_id = (Integer) key.get("field_id");
		occursElement.add(field_id);
		SharedFillerElementFlyweight sfef = null;

		if ((sfef = (SharedFillerElementFlyweight) sFillerElementPool.get(field_id)) == null) {
			sfef = new SharedFillerElementFlyweight(key);
			sFillerElementPool.put(field_id, sfef);

		}

		return sfef;
	}

	/**
	 * this method returns a FlyweightObject
	 */
	private FlyweightObject createOccursGroup(Map<String, Object> key) {
		Integer field_id = (Integer) key.get("field_id");
		occursElement.add(field_id);
		SharedGroupFlyweight sgf = null;

		if ((sgf = sGroupPool.get(field_id)) == null) {
			sgf = new SharedGroupFlyweight(key);
			sGroupPool.put(field_id, sgf);

		}

		return sgf;
	}

	/**
	 * this method returns a FlyweightObject
	 */
	private FlyweightObject createOccursElement(Map<String, Object> key) {
		Integer field_id = (Integer) key.get("field_id");
		occursElement.add(field_id);

		SharedElementFlyweight sef = null;

		if ((sef = sElementPool.get(field_id)) == null) {
			sef = new SharedElementFlyweight(key);
			sElementPool.put(field_id, sef);

		}
		return sef;

	}

	/**
	 * this method returns a FlyweightObject
	 */
	private FlyweightObject createFillerOccursGroup(Map<String, Object> key) {

		Integer field_id = (Integer) key.get("field_id");
		occursElement.add(field_id);

		SharedFillerGroupFlyweight sfgf = null;

		if ((sfgf = sFillerGroupPool.get(field_id)) == null) {
			sfgf = new SharedFillerGroupFlyweight(key);
			sFillerElementPool.put(field_id, sfgf);

		}

		return sfgf;
	}
}