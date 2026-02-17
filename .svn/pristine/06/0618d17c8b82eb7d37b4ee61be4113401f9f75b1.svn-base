package  com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;

/**
	Data access class for table MPRFC.
**/
public class PcrxrefDAOImpl
	extends BaseSqlMapSupport
	implements PcrxrefDAO
{

	/**
	   Creates a new MprfcDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PcrxrefDAOImpl(UserContext context)
    {
        super(context);
    }

	/**
	 *	Query MPRFC for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <PcrxrefModel> selectListFromPcrxref(PcrxrefModel model)
	throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPcrxref", model);
	}
}
