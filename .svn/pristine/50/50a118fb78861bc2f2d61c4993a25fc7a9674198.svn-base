package  com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;

/**
	Data access class for table MPRFC.
**/
public class ProdfacompfaDAOImpl
	extends BaseSqlMapSupport
	implements ProdfacompfaDAO
{

	/**
	   Creates a new MprfcDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ProdfacompfaDAOImpl(UserContext context)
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
	public List <ProdfacompfaModel> selectListFromProdfacompfa(ProdfacompfaModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromProdfacompfa", model);
	}
	
	/**
	 *	Query MPRFC for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model)
	throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectProdFinancialAccAddIndexValues", model);
	}
}
