package com.csc.fsg.life.xg.function.transformations;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public class SubstringNoEnd extends BaseTransformation implements Serializable {

	private static final long serialVersionUID = -7359656424439670430L;

	public SubstringNoEnd() {
	}

	@Override
	public String getName() {
		return "SubstringNoEnd";
	}

	public static Object process(IXGContext ixgcontext, List<?> list)
			throws XGException {
		List<Object> arraylist = new ArrayList<Object>();
		arraylist.add(list.get(0));
		Object obj = LengthOf.process(ixgcontext, arraylist);

		List<Object> arraylist1 = new ArrayList<Object>();
		arraylist1.add(list.get(0));
		arraylist1.add(list.get(1));
		arraylist1.add(obj);
		Object obj1 = Substring.process(ixgcontext, arraylist1);
		return obj1;
	}

	public static Object process(List<?> arraylist) throws Exception {
		int i = 0;
		List<Object> arraylist1 = new ArrayList<Object>();
		arraylist1.add(arraylist.get(i));
		i++;
		arraylist1.add(arraylist.get(i));
		i++;
		List<Object> arraylist2 = new ArrayList<Object>();
		arraylist2.add(arraylist.get(i));
		i++;
		arraylist1.add(LengthOf.process(arraylist2));
		return Substring.process(arraylist1);
	}

	@Override
	public int getParameterCount() {
		return 3;
	}

	@Override
	public int getMaxParameterCount() {
		return 3;
	}

	@Override
	public int getMinParameterCount() {
		return 3;
	}

	@Override
	public int getTransformType() {
		return 4;
	}

	@Override
	public String getReturnType() {
		return (new Substring()).getReturnType();
	}

	@Override
	public int getReturnTypeAsInt() {
		return (new Substring()).getReturnTypeAsInt();
	}

	@Override
	public String[] getParameterNames() {
		List<String> arraylist = new ArrayList<String>();
		arraylist.add("input field");
		arraylist.add("startLocation");
		arraylist.add("input field");
		String as[] = new String[arraylist.size()];
		for (int i = 0; i < arraylist.size(); i++) {
			as[i] = arraylist.get(i);
		}

		return as;
	}

	@Override
	public String[] getParameterTypes() {
		List<String> arraylist = new ArrayList<String>();
		arraylist.add("21");
		arraylist.add("2");
		arraylist.add("21");
		String as[] = new String[arraylist.size()];
		try {
			for (int i = 0; i < arraylist.size(); i++) {
				as[i] = arraylist.get(i);
			}

		} catch (Exception exception) {
		}
		return as;
	}

	@Override
	public int[] getParamTypesAsInt() {
		List<String> arraylist = new ArrayList<String>();
		arraylist.add("21");
		arraylist.add("2");
		arraylist.add("21");
		int ai[] = new int[arraylist.size()];
		try {
			for (int i = 0; i < arraylist.size(); i++) {
				ai[i] = Integer.parseInt(arraylist.get(i));
			}

		} catch (Exception exception) {
		}
		return ai;
	}
}
