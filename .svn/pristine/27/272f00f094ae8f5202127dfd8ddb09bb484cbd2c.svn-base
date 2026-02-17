package  com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;


public class PrcgxPrhiDAOImpl
	extends BaseSqlMapSupport
	implements PrcgxPrhiDAO
{

	/**
	   Creates a new PrcgxPrhiDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PrcgxPrhiDAOImpl(UserContext context)
    {
        super(context);
    }



	/**
	 *	Query PrcgxPrhi for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrcgxPrhiModel> selectListFromPrcgxPrhi(PrcgxPrhiModel model)throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPrcgxPrhi", model);
	}
	
	
}
