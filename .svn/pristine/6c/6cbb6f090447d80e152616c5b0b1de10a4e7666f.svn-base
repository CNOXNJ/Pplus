package com.conseco.commStmt;

import java.util.Iterator;

import javax.faces.model.SelectItem;

import com.csc.fsg.life.avm.context.AvmUserContext;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class PlanDescriptionDAO {
	public static String getPlanDescriptionFromAVM(String planCode) {
		if (planCode.trim().equals("")) {
			return planCode;
		}
		if (planCode.trim().length() > 6) {
			return planCode;
		}

		String planDescription = planCode;
		UserContext context = new AvmUserContext();
		context.setAvmApplicationKey("AVAPPL1514197050");
		context.setAvmEnvironmentKey("AVENV1502479996");
		Iterator<SelectItem> options = SelectHelper.setUpSelectItem(context, "PlanCodes").iterator();
		while (options.hasNext()) {
			SelectItem item = options.next();
			String code = (String) item.getValue();
			if (code.equals(planCode.trim())) {
				planDescription = item.getLabel();
				break;
			}
		}

		int ix2 = planDescription.indexOf(" - ");
		if (ix2 >= 0) {
			planDescription = planDescription.substring(ix2 + 3);
		}
		if (planDescription.trim().equals("")) {
			planDescription = planCode;
		}
		return planDescription;
	}
}
