package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * @author mchintal To change this generated comment edit the template variable
 *         "typecomment": Window>Preferences>Java>Templates. To enable and
 *         disable the creation of type comments go to
 *         Window>Preferences>Java>Code Generation.
 */

/* Modifications: ENH961, WMABASEIXI-2812 */

public abstract class ActionPaging extends AbstractAction {

	protected WaitCursor _waitCursor = null;

	protected EnvironmentFrame ef = null;

	protected HttpComm _httpComm = null;

	protected ProductWizardApplet _applet;

	protected int currentPosition = 0;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionPaging
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionPaging(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionPaging
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionPaging(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	private void init(ProductWizardApplet applet) {

		setEnabled(true);
		// setEnabled(false);
		_applet = applet;
		_httpComm = _applet.getHttpComm();
		_waitCursor = _applet.getWaitCursor();
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {
	}

	/**
	 * Method explodeNode
	 */

	protected boolean getRows() {
		CscTreeNode projectNode = null;

		boolean ret = false;

		CscTree _tree = ef.getTree();

		ICscTree _itree = ef.getTreeInterface();
		EnvironmentElement _env = _itree.getEnvironmentElement();
		TreePath path = _tree.getLeadSelectionPath();

		String filter = _itree.getFilterType();
		StringBuffer results = null;
		int rc;
		CscTreeNode node = null;
		CscTable table = null;

		if (path != null) {
			node = (CscTreeNode) path.getLastPathComponent();
		}

		if (path != null) {
			// TT wmA SPR 6165 - include orphan table subsets
			if (node.isAnyTable() || node.isTableSubset() || node.isOrphanTableSubset() ) {

				if ( node.isTableSubset() || node.isOrphanTableSubset() ) {
					try {
						_waitCursor.on();

						CscTreeNode cParent = node
								.getParentNode(CscTreeNode.NODE_COMPANY);
						CscTreeNode pParent = (CscTreeNode) node.getParent();

						// climb the tree to get valid product prefix and
						// company code
						while (pParent.getProductPrefix().trim().length() == 0) {
							pParent = (CscTreeNode) pParent.getParent();
						}

						// if (_itree.isStaticServerDataStream()) {
						// results = new StringBuffer(262144);
						// _httpComm.addFormParameter(
						// "file",
						// node.getName() + ".txt");
						// rc =
						// _httpComm.postForm(
						// "servlet/XmlServlet",
						// results,
						// true);
						// } else {
						if (_tree.is_isPromotionFilter()
								|| _tree.is_isApplyChangesFilter()) {

							results = new StringBuffer(262144);

							String targetSchema = ef.getPromotionTarget();

							CscTreeNode tableNode = (CscTreeNode) (node
									.getParent());
							CscTreeNode productNode = (CscTreeNode) (tableNode
									.getParent());
							CscTreeNode companyNode = (CscTreeNode) (productNode
									.getParent());
							projectNode = (CscTreeNode) (companyNode
									.getParent());

							if (targetSchema != null) {
								_httpComm.addFormParameter("TargetEnv",
										targetSchema);
							}
							_httpComm.addFormParameter("company_code",
									companyNode.getCompanyCode());
							_httpComm.addFormParameter("product_code",
									productNode.getProduct());
							if (!_tree.isChangesOnlyTree())
								_httpComm.addFormParameter("project",
										projectNode.getProjectName());

						} else {

							if (!_tree.is_isEntireTableFilter()) {
								SpecialHandling sh = SpecialHandling
										.getInstance();

								if (sh.isPlanRelatedCombinedTable(node
										.getName())) {
									_httpComm.addFormParameter(
											"product_prefix", pParent
													.getProductPrefix());
								} else {
									String pprx = sh.getProductPrefix(node
											.getName());

									if (pprx != null) {
										_httpComm.addFormParameter(
												"product_prefix", pprx);
									} else {
										_httpComm.addFormParameter(
												"product_prefix", "N");
									}
								}
							}

							_httpComm.addFormParameter("company_code", cParent
									.getCompanyCode());
						}

						_httpComm.addFormParameter("filter", filter);
						_httpComm.addFormParameter("changes", _itree
								.getViewMode());
						_httpComm.addFormParameter("environment", _env
								.getSchema());
						_httpComm.addFormParameter("table", node.getName());
						_httpComm.addFormParameter("table_id", node
								.getTableId());
						_httpComm.addFormParameter("subset", node
								.getTableSubset());
						// WMABASEIXI-2812 - add plan key
						_httpComm.addFormParameter("plan_key", node.getPlanRow().getPlanKey("|"));
						// _httpComm.addFormParameter("plan_key",
						// node.getPlanKey());

						if (_tree.isRulesWithChangesOrChangesOnly()) {
							setProjectsToStream(projectNode);
						}

						_httpComm.addFormParameter(Actions.ACTION,
								Actions.TableFilterAction);

						if (results != null) {
							rc = _httpComm.postForm(results, true);
						} else {
							table = new CscTable(Constants.HTAB, _itree
									.getTableInterface());
							rc = _httpComm.postForm(table, true);
						}

						// }

						if (rc == 200) {
							if (results != null) {
								_itree.buildTable(results, Constants.HTAB);
							} else {
								_itree.setTable(table);
							}
							ret = true;
						} else {
							CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
						}
					} catch (DataException dx) {
						CscModalDialog.showError(dx.getDetails(), dx.getTitle());
					} catch (Exception x) {
						CscModalDialog.showError("Error opening "
								+ node.getName() + " table\n" + x.getMessage(),
								"Communication Error");
					} finally {
						_waitCursor.off();
					}
				} else { // isAnyTable
					try {
						_waitCursor.on();
						CscTreeNode parent = node
								.getParentNode(CscTreeNode.NODE_COMPANY);

						if (!_tree.is_isPromotionFilter()
								&& !_tree.is_isApplyChangesFilter()) {
							_itree.setCurrentCompanyCode(parent
									.getCompanyCode());
						}

						_itree.setCurrentSubsetName(null);

						// if (_itree.isStaticServerDataStream()) {
						// results = new StringBuffer(262144);
						// _httpComm.addFormParameter(
						// "file",
						// node.getName() + ".txt");
						// rc =
						// _httpComm.postForm(
						// "servlet/XmlServlet",
						// results,
						// true);
						// } else {
						CscTreeNode productNode = (CscTreeNode) (node
								.getParent());
						CscTreeNode companyNode = (CscTreeNode) (productNode
								.getParent());
						projectNode = (CscTreeNode) (companyNode.getParent());

						if (_tree.is_isPromotionFilter()
								|| _tree.is_isApplyChangesFilter()) {

							results = new StringBuffer(262144);

							String targetSchema = ef.getPromotionTarget();

							if (targetSchema != null) {
								_httpComm.addFormParameter("TargetEnv",
										targetSchema);
							}

							_httpComm.addFormParameter("company_code",
									companyNode.getCompanyCode());
							_httpComm.addFormParameter("product_code",
									productNode.getProduct());
							if (!_tree.isChangesOnlyTree())
								_httpComm.addFormParameter("project",
										projectNode.getProjectName());
						} else {

							if (!_tree.is_isEntireTableFilter()) {
								SpecialHandling sh = SpecialHandling
										.getInstance();

								if (node.isCommonTable()) {
									_httpComm.addFormParameter(
											"product_prefix", "C");
								} else if (sh.isPlanRelatedCombinedTable(node
										.getName())) {
									CscTreeNode p = node.getParentPlanOrRider();

									_httpComm.addFormParameter(
											"product_prefix", p
													.getProductPrefix());
								} else {
									String pprx = sh.getProductPrefix(node
											.getName());

									if (pprx != null) {
										_httpComm.addFormParameter(
												"product_prefix", pprx);
									} else {
										_httpComm.addFormParameter(
												"product_prefix", "N");
									}
								}
							}

							//_httpComm.addFormParameter("company_code", parent
							//		.getCompanyCode());
							_httpComm.addFormParameter("company_code", node
									.getCompanyCode());
						}

						_httpComm.addFormParameter("environment", _env
								.getSchema());
						_httpComm.addFormParameter("filter", filter);
						_httpComm.addFormParameter("changes", _itree
								.getViewMode());
						_httpComm.addFormParameter("table", node.getName());
						_httpComm.addFormParameter("table_id", node
								.getTableId());

						if (_tree.isRulesWithChangesOrChangesOnly()) {
							// if (!_tree.isChangesOnlyTree())
							setProjectsToStream(projectNode);
						}
						_httpComm.addFormParameter(Actions.ACTION,
								Actions.TableFilterAction);

						if (results != null) {
							rc = _httpComm.postForm(results, true);
						} else {
							table = new CscTable(Constants.HTAB, _itree
									.getTableInterface());
							rc = _httpComm.postForm(table, true);
						}
						// }

						if (rc == 200) {
							if (results != null) {
								_itree.buildTable(results, Constants.HTAB);
							} else {
								_itree.setTable(table);
							}
							ret = true;

						}else{
							CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
						}
					} catch (DataException dx) {
						CscModalDialog.showError(dx.getDetails(), dx.getTitle());
					} catch (Exception x) {
						_log.error(x.getMessage(), x);
						CscModalDialog.showError("Error opening "
								+ node.getName() + " table\n" + x.getMessage(),
								"Communication Error");
					} finally {
						_waitCursor.off();
					}
				}
			}

		}
		return ret;
	}

	// SPR-Ph1-1505 changed signature of method to accept project node
	private void setProjectsToStream(CscTreeNode projectNode) {

		String sProjects = ef.getProjects();

		if (sProjects != null) {
			_httpComm.addFormParameter("projects", sProjects);
		}
		String eProject = ef.getProject();
		// In case of changes only Project Paramter is set from
		// setProjectsToStream method
		if (eProject != null && eProject.length() > 0) {
			_httpComm.addFormParameter("project", eProject);
			ef.setnewProjInCriteriaList(eProject);
		} else {
			if (projectNode != null && projectNode.getProjectName() != null) {
				_httpComm.addFormParameter("project", projectNode
						.getProjectName());
			}
		}
	}
}
// private void setProjectsToStream() {
//
// String sProjects = ef.getProjects();
//
// if (sProjects != null) {
// _httpComm.addFormParameter("projects", sProjects);
// }
// String eProject = ef.getProject();
//
// if (eProject != null) {
// _httpComm.addFormParameter("project", eProject);
// _applet.getCurrentFrame().setnewProjInCriteriaList(eProject);
// }
// }
// }
