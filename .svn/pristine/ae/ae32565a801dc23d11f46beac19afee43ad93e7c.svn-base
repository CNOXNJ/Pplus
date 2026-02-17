<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:fo="http://www.w3.org/1999/XSL/Format"
	xmlns:xhtml="http://www.w3.org/1999/xhtml"
	xmlns:java="http://xml.apache.org/xslt/java"
	xmlns:xalan="http://xml.apache.org/xalan"
	exclude-result-prefixes="java">

	<xsl:output method="html" />
	<xsl:preserve-space elements="xhtml:* *" />

	<xsl:param name="presentation" select="'none'" />


	<!-- Elements to ignore -->
	<xsl:template
		match="dev.details.uc|presentation|conv.errors|docdescription|shortcuts|label|bookmark|blank">
	</xsl:template>

	<!-- General code to output the word None if there are no children -->
	<xsl:template name="none-or-children">
		<xsl:choose>
			<xsl:when test="*|text()">
				<xsl:apply-templates />
			</xsl:when>
			<xsl:otherwise>None</xsl:otherwise>
		</xsl:choose>
	</xsl:template>

	<!-- Element to change link tag into HTML link -->
	<xsl:template match="LINK">
		<a>
			<xsl:attribute name="href">
				<xsl:value-of select="@src" />
			</xsl:attribute>
			<xsl:value-of select="@name" />
		</a>
		<br />
	</xsl:template>

	<xsl:template match="BOLD">
		<b>
			<xsl:apply-templates />
		</b>
	</xsl:template>

	<xsl:template match="ITALICS">
		<i>
			<xsl:apply-templates />
		</i>
	</xsl:template>

	<!-- Elements to ignore tags on -->
	<xsl:template match="specification|group">
		<xsl:apply-templates />
	</xsl:template>


	<xsl:template match="comment()">
		<xsl:if test="starts-with(., '//javascript')">
			<xsl:copy>
				<xsl:apply-templates select="@*|node()" />
			</xsl:copy>
		</xsl:if>
	</xsl:template>

	<!-- General processing, the identity function.
		Necessary for the page presentation and all
		HTML, because we want to copy that as is.
	-->
	<xsl:template match="@*|*|xhtml:*|text()">
		<xsl:copy>
			<xsl:apply-templates select="@*|node()" />
		</xsl:copy>
	</xsl:template>


	<!-- Methods to deal with HTML from generated page -->
	<xsl:template match="xhtml:html" mode="header">
		<xsl:apply-templates select="child::xhtml:head/xhtml:style" />
		<xsl:apply-templates select="child::xhtml:head//xhtml:script" />
	</xsl:template>

	<xsl:template match="xhtml:html">
		<xsl:apply-templates select="descendant::xhtml:body/node()" />
	</xsl:template>


	<!-- The root eleemnt - this is where it all starts! -->
	<xsl:template match="pplususecase|component">
		<html>
			<head>
				<title>
					<xsl:value-of select="@name" />
				</title>

				<xsl:choose>
					<xsl:when
						test="$presentation = 'generation_failed'">
					</xsl:when>
					<xsl:when test="$presentation = 'none'"></xsl:when>
					<xsl:otherwise>
						<xsl:apply-templates
							select="document($presentation)" mode="header" />
					</xsl:otherwise>
				</xsl:choose>

			</head>

			<body>
				<xsl:if test="/pplususecase/presentation or /component">
					<xsl:attribute name="onload">
						onLoadMain()
					</xsl:attribute>
				</xsl:if>
				<a name="top"></a>

				<!-- Only display the name if there is one. -->
				<p align="center">
					<h1>
						<xsl:choose>
							<xsl:when test="@name != '' ">
								<xsl:value-of select="@name" />
							</xsl:when>
							<xsl:otherwise>
								Please enter the name attribute on the
								usecase element
							</xsl:otherwise>
						</xsl:choose>
					</h1>
				</p>

				<br />
				<br />
				<br />
				<br />
				<br />
				<br />
				<br />

				<TABLE BORDER="1" CELLSPACING="1" CELLPADDING="7"
					WIDTH="654">
					<TR>
						<TD>
							<p ALIGN="JUSTIFY">
								This documentation contains trade
								secrets and confidential information,
								which are proprietary to Computer
								Sciences Corporation. The use,
								reproduction, distribution or disclosure
								of the documentation, in whole or in
								part, without the express written
								permission of Computer Sciences
								Corporation is prohibited. This
								documentation is also an unpublished
								work protected under the copyright laws
								of the United States of America and
								other countries. If this documentation
								becomes published, the following notice
								shall apply:
							</p>
							<p ALIGN="CENTER">
								<B>
									<I>
										COPYRIGHT
										<xsl:text>&#169;</xsl:text>
										2005 Computer Sciences
										Corporation All Rights Reserved.
									</I>
								</B>
							</p>
						</TD>
					</TR>
				</TABLE>

				<br />
				<br />
				<br />
				<br />
				<br />
				<br />
				<br />


				<xsl:apply-templates />

			</body>
		</html>

	</xsl:template>


	<!-- Code to number headers.  This is a little tricky because
		things at different levels are numbered. -->

	<xsl:variable name="PEnumber">6</xsl:variable>

	<xsl:template name="major-number">
		<xsl:number level="any"
			count="business.overview|ota.specific.processing|related.documents|special.considerations|data"
			format="1" />
		<xsl:text>.</xsl:text>
	</xsl:template>

	<xsl:template name="minor-number">
		<xsl:number level="single"
			count="current.mainframe.processing|ota.processing|navigation|fields.added|fields.removed|table.lookup.fields|disqualifying.event.processing|data.collect|common.controls|revolving.error|trx.history|reversals|page.errors|special.user.considerations|special.technical.considerations|customer.responsibilities|issues"
			format="1" />
	</xsl:template>

	<xsl:template name="fieldnum">
		<xsl:number level="any" count="field|button|total|bookmark"
			format="1.1" />
	</xsl:template>



	<xsl:template match="revision.history">
		<h3>Revision History</h3>
		<table border="1" cellspacing="0" width="800">
			<tbody>
				<tr>
					<th width="25%" align="left">Milestone</th>
					<th width="15%" align="left">Date</th>
					<th width="20%" align="left">Author</th>
					<th width="40%" align="left">Comment</th>
				</tr>

				<xsl:for-each select="revision">
					<tr>
						<td>
							<xsl:choose>
								<xsl:when
									test="@ready.type = 'internal'">
									Ready for Internal Inspection
								</xsl:when>
								<xsl:when
									test="@ready.type = 'focus.group'">
									Ready for Focus Group Inspection
								</xsl:when>
								<xsl:when
									test="@ready.type = 'client.sign.off'">
									Ready for Client Sign-Off
								</xsl:when>
								<xsl:when
									test="@ready.type = 'final'">
									Final
								</xsl:when>
							</xsl:choose>
						</td>
						<td>
							<xsl:value-of select="@date" />
						</td>
						<td>
							<xsl:value-of select="@author" />
						</td>
						<td>
							<xsl:apply-templates />
						</td>
					</tr>
				</xsl:for-each>

			</tbody>
		</table>

	</xsl:template>


	<!-- Business overview section -->
	<xsl:template match="business.overview">
		<h2>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Business Overview
		</h2>
		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="current.mainframe.processing">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Current Mainframe Processing
		</h3>
		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="ota.processing">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			OTA Processing
		</h3>
		<xsl:apply-templates />
	</xsl:template>



	<!-- OTA Specific processing -->
	<xsl:template match="ota.specific.processing">
		<h2>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			OTA Specific Processing
		</h2>
		<xsl:apply-templates />
	</xsl:template>


	<xsl:template match="pplususecase" mode="navigation">

		<xsl:choose>
			<!-- If not.on.menus the put out a sentance -->
			<xsl:when test="@top.level.menu.item = 'not.on.menus'">
				This event is not accessible from the menu bar.
			</xsl:when>

			<!-- Otherwise, we create the menu item -->
			<xsl:otherwise>
				<xsl:choose>

					<!-- If we are in the general menu then ... -->
					<xsl:when
						test="starts-with(@top.level.menu.item, 'General')">
						General
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'General.Company'">
								Company
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'General.Suspense'">
								Suspense
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'General.UnitValues'">
								Unit Values
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'General.PDF'">
								PDF
							</xsl:when>
						</xsl:choose>
					</xsl:when>

					<!-- If we are in the account menu then ... -->
					<xsl:when
						test="starts-with(@top.level.menu.item, 'Account')">
						Account
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Account.Rider'">
								Rider
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Account.Information'">
								Account Information
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Account.Benefits'">
								Benefits
							</xsl:when>
						</xsl:choose>
					</xsl:when>
					<xsl:when
						test="starts-with(@top.level.menu.item, 'Policy')">
						Policy
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Policy.info'">
								Information
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Policy.Nonforfeiture'">
								Nonforfeiture
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Policy.values'">
								Values
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Policy.Reproposal'">
								Reproposal
							</xsl:when>
						</xsl:choose>
					</xsl:when>

					<!-- If we are in the billing menu then ... -->
					<xsl:when
						test="starts-with(@top.level.menu.item, 'BillingCollection')">
						Billing &amp; Collection
					</xsl:when>

					<xsl:when
						test="starts-with(@top.level.menu.item, 'Billing')">
						Billing &amp; Payments
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Billing.payments'">
								Payments
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Billing.reinstatement'">
								Reinstatement
							</xsl:when>
						</xsl:choose>
					</xsl:when>


					<!-- If we are in the distributions menu then ... -->
					<xsl:when
						test="starts-with(@top.level.menu.item, 'Distributions')">
						Distributions
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.annuitization'">
								Annuitization
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.SurrenderWithdrawal'">
								Surrender/Withdrawal
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.claims'">
								Claims
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.loan'">
								Loan
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.MRD'">
								Minimum Required Distribution
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.surrender'">
								Surrender
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Distributions.withdrawal'">
								Systematic Withdrawal
							</xsl:when>
						</xsl:choose>
					</xsl:when>

					<!-- If we are in the financials menu then ... -->
					<xsl:when
						test="starts-with(@top.level.menu.item, 'Financials')">
						Financials &amp; Funds
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Financials.dca'">
								Dollar Cost Averaging
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Financials.rebalancing'">
								Rebalancing
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Financials.value'">
								Value Information
							</xsl:when>
						</xsl:choose>
					</xsl:when>

					<xsl:when test="@top.level.menu.item = 'Client'">
						Client
					</xsl:when>

					<xsl:when test="@top.level.menu.item = 'Mass'">
						Mass Processing
					</xsl:when>

					<xsl:when
						test="starts-with(@top.level.menu.item, 'Asset')">
						Asset Account Processing
						<xsl:if
							test="contains(@top.level.menu.item, '.')">
							|
						</xsl:if>
						<xsl:choose>
							<xsl:when
								test="@top.level.menu.item = 'Asset.fees'">
								Fees
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Asset.groupadd'">
								Group Add
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Asset.grouptransactions'">
								Group Transactions
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Asset.inquirychange'">
								Inquiry / Change
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Asset.participantadd'">
								Participant Add
							</xsl:when>
							<xsl:when
								test="@top.level.menu.item = 'Asset.participanttransactions'">
								Participant Transactions
							</xsl:when>
						</xsl:choose>
					</xsl:when>

					<xsl:when
						test="@top.level.menu.item = 'InsuredsCoverages'">
						Insureds Coverages
					</xsl:when>

					<xsl:when
						test="@top.level.menu.item = 'Dividends'">
						Dividends
					</xsl:when>

					<!-- Otherwise fall back to the default behavior -->
					<xsl:otherwise>
						<xsl:value-of
							select="translate(@top.level.menu.item, '.', '|')" />
					</xsl:otherwise>

				</xsl:choose>

				<!-- Always put the menu item on the end. -->
				<xsl:text>|</xsl:text>
				<xsl:value-of select="@menuitem" />

			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>


	<xsl:template match="pplususecase" mode="trx">
		<xsl:value-of select="@trx" />
	</xsl:template>


	<xsl:template match="navigation">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Navigation
		</h3>
		<p>
			<xsl:apply-templates select="ancestor::pplususecase"
				mode="navigation" />
		</p>

		<xsl:apply-templates />

		<xsl:if test="/pplususecase/data/event.disabling.conditions/*">
			<p>
				<b>Event Disabling Conditions</b>
				<xsl:if
					test="/pplususecase/data/event.disabling.conditions/event.policy.cond">
					<H4>Policy Conditions</H4>
					<TABLE border="1">
						<TR>
							<TD>When This Policy Field</TD>
							<TD>Has These Values</TD>
							<TD>Type</TD>
							<TD>Message</TD>
						</TR>
						<xsl:apply-templates
							select="/pplususecase/data/event.disabling.conditions/event.policy.cond" />
					</TABLE>
				</xsl:if>

				<xsl:if
					test="/pplususecase/data/event.disabling.conditions/event.table.cond">
					<H4>Table Conditions</H4>
					<TABLE border="1">
						<TR>
							<TD>Table Number</TD>
							<TD>Table Field</TD>
							<TD>Effective Date From</TD>
							<TD>With These Values</TD>
							<TD>Type</TD>
							<TD>Message</TD>
						</TR>
						<xsl:apply-templates
							select="/pplususecase/data/event.disabling.conditions/event.table.cond" />
					</TABLE>
				</xsl:if>
			</p>
		</xsl:if>

	</xsl:template>

	<xsl:template match="fields.added">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Fields Added To OTA Page
		</h3>


		<xsl:if test="/pplususecase/presentation/pages/page">
			<xsl:for-each select="/pplususecase/presentation/pages/page">
				<xsl:if test="@remove.restrict = 'Y'">
					Remove Restrict
					<br />
				</xsl:if>
				<xsl:if test="@remove.suspend != 'N'">
					Remove Suspend
					<br />
				</xsl:if>
				<xsl:if test="@inhibit.confirm = 'Y'">
					Inhibit Confirm
					<br />
				</xsl:if>
			</xsl:for-each>
		</xsl:if>

		<xsl:choose>
			<xsl:when
				test="/pplususecase/presentation/pages/page[@remove.restrict = 'Y'] or
                     /pplususecase/presentation/pages/page[@remove.suspend != 'N'] or
                     /pplususecase/presentation/pages/page[@inhibit.confirm = 'Y']">
				<xsl:apply-templates />
			</xsl:when>
			<xsl:otherwise>
				<xsl:call-template name="none-or-children" />
			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>

	<xsl:template match="fields.removed">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Fields Not Included in OTA Page
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>

	<xsl:template match="table.lookup.fields">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Business Rules (Table) Fields
		</h3>

		<xsl:for-each select="/pplususecase/data/group/field">
			<xsl:if
				test="default.value/table.default.value or allowable.values/core.table or conditions/table.cond">
				<xsl:value-of select="translate(@name, '_', ' ')" />
				<br />
			</xsl:if>
		</xsl:for-each>

		<xsl:choose>
			<xsl:when
				test="/pplususecase/data/group/field/default.value/table.default.value or /pplususecase/data/group/field/allowable.values/core.table or /pplususecase/data/group/field/conditions/table.cond">
				<xsl:apply-templates />
			</xsl:when>
			<xsl:otherwise>
				<xsl:call-template name="none-or-children" />
			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>

	<xsl:template match="disqualifying.event.processing">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Disqualifying Event Processing
		</h3>

		<xsl:choose>
			<xsl:when test="@applicable = 'Y'">
				<p>
					If this event is backdated over non-auto reversible
					transactions, the Disqualifying Events Page will
					display notifying the user to reverse the
					disqualifying transactions prior to processing the
					event.
				</p>
			</xsl:when>

			<xsl:when test="@applicable = 'N'">
				<xsl:call-template name="none-or-children" />
			</xsl:when>

			<xsl:otherwise>
				<xsl:apply-templates />
			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>


	<xsl:template match="data.collect">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Data Collect
		</h3>

		<xsl:if test="@applicable">
			<TABLE border="0">
				<TR>
					<TD>Transaction(s)</TD>
					<TD>
						:
						<xsl:apply-templates select="/pplususecase"
							mode="trx" />
					</TD>
				</TR>
				<TR>
					<TD>Data Collect File</TD>
					<TD>
						:
						<xsl:value-of select="@applicable" />
					</TD>
				</TR>
				<TR>
					<TD>Updateable</TD>
					<TD>
						:
						<xsl:value-of select="@updateable" />
					</TD>
				</TR>
				<TR>
					<TD>Reversal Updateable</TD>
					<TD>
						:
						<xsl:value-of select="@reversal.updateable" />
					</TD>
				</TR>
			</TABLE>
			<br />
		</xsl:if>

		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="revolving.error">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Revolving Error
		</h3>

		<xsl:if test="@applicable">
			<TABLE border="0">
				<TR>
					<TD>Transaction(s)</TD>
					<TD>
						:
						<xsl:apply-templates select="/pplususecase"
							mode="trx" />
					</TD>
				</TR>
				<TR>
					<TD>Revolving Error File</TD>
					<TD>
						:
						<xsl:value-of select="@applicable" />
					</TD>
				</TR>
				<TR>
					<TD>Updateable</TD>
					<TD>
						:
						<xsl:value-of select="@updateable" />
					</TD>
				</TR>
				<TR>
					<TD>Reversal Updateable</TD>
					<TD>
						:
						<xsl:value-of select="@reversal.updateable" />
					</TD>
				</TR>
			</TABLE>
			<br />
		</xsl:if>

		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="trx.history">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			TRX History
		</h3>

		<xsl:if test="@applicable">
			<TABLE border="0">
				<TR>
					<TD>Transaction(s)</TD>
					<TD>
						:
						<xsl:apply-templates select="/pplususecase"
							mode="trx" />
					</TD>
				</TR>
				<TR>
					<TD>TRX History File</TD>
					<TD>
						:
						<xsl:value-of select="@applicable" />
					</TD>
				</TR>
				<TR>
					<TD>Reversible</TD>
					<TD>
						:
						<xsl:value-of select="@reversable" />
					</TD>
				</TR>
			</TABLE>
			<br />
		</xsl:if>

		<xsl:apply-templates />

	</xsl:template>

	<xsl:template match="reversals">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Reversals
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>

	<xsl:template match="page.errors">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Page Errors
		</h3>
		<xsl:choose>
			<xsl:when test="*|text()">
				<xsl:apply-templates select="description" mode="force" />
				<xsl:apply-templates select="error.codes" />
			</xsl:when>
			<xsl:otherwise>None</xsl:otherwise>
		</xsl:choose>
	</xsl:template>

	<xsl:template match="common.controls">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Common Controls
		</h3>

		<!-- Grab the common controls from each page and display. -->
		<xsl:if test="/pplususecase/presentation/pages/page">
			<TABLE border="1" cellspacing="0">
				<TR>
					<TH>Page</TH>
					<TH>Submit</TH>
					<TH>Realtime</TH>
					<TH>Repeat</TH>
					<TH>Reset</TH>
					<TH>Override</TH>
				</TR>
				<xsl:for-each
					select="/pplususecase/presentation/pages/page">
					<TR>
						<TD>
							<xsl:value-of select="@title" />
						</TD>
						<TD>
							<xsl:value-of select="@submit" />
						</TD>
						<TD>
							<xsl:value-of select="@realtime" />
						</TD>
						<TD>
							<xsl:value-of select="@repeat" />
						</TD>
						<TD>
							<xsl:value-of select="@reset" />
						</TD>
						<TD>
							<xsl:value-of select="@override" />
						</TD>
					</TR>
				</xsl:for-each>
			</TABLE>
		</xsl:if>

		<xsl:apply-templates />
	</xsl:template>



	<!-- Related Documents -->
	<xsl:template match="related.documents">
		<h2>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Related Documents
		</h2>

		<xsl:if test="/pplususecase/presentation/pages/page">
			<xsl:for-each select="/pplususecase/presentation/pages/page">
				<xsl:if
					test="@remove.restrict = 'Y' or @remove.suspend != 'N'">
					<A href="111e.html">
						Remove Suspend and Restrict (111E)
					</A>
					<br />
				</xsl:if>
				<xsl:if test="@inhibit.confirm = 'Y'">
					<A href="111h.html">
						Confirmation Processing (111H)
					</A>
					<br />
				</xsl:if>
			</xsl:for-each>
		</xsl:if>

		<xsl:choose>
			<xsl:when
				test="/pplususecase/presentation/pages/page[@remove.restrict = 'Y'] or
                     /pplususecase/presentation/pages/page[@remove.suspend != 'N'] or
                     /pplususecase/presentation/pages/page[@inhibit.confirm = 'Y']">
				<xsl:apply-templates />
			</xsl:when>
			<xsl:otherwise>
				<xsl:call-template name="none-or-children" />
			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>



	<!-- Special Considerations -->
	<xsl:template match="special.considerations">
		<h2>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Special Considerations
		</h2>
		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="special.user.considerations">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Special User Considerations
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>

	<xsl:template match="special.technical.considerations">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Special Technical Considerations
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>

	<xsl:template match="customer.responsibilities">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Customer Responsibilities
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>

	<xsl:template match="issues">
		<h3>
			<xsl:call-template name="major-number" />
			<xsl:call-template name="minor-number" />
			Issues
		</h3>
		<xsl:call-template name="none-or-children" />
	</xsl:template>



	<!-- Data Section                                         -->
	<!-- Deal with all of the fields, both table and details. -->
	<xsl:template match="data">

		<xsl:if test="/pplususecase/presentation or /component">
			<h2>
				<xsl:call-template name="major-number" />
				Page Presentation
			</h2>

			<!-- Some tricky stuff here.  If the page generation
				failed, we will get a generation failed string 
				passed in so we want to skip processing the 
				document and just show a message that the page
				generation failed. -->

			<xsl:choose>
				<xsl:when test="$presentation = 'generation_failed'">
					<p>Page generation failed.</p>
				</xsl:when>
				<xsl:when test="$presentation = 'none'">
					<p>
						Page generation not hooked up. See a developer
						to hook this up for you.
					</p>
				</xsl:when>
				<xsl:otherwise>
					<TABLE>
						<TR>
							<TD>
								<xsl:apply-templates
									select="document($presentation)" />
							</TD>
						</TR>
					</TABLE>
					<br />
				</xsl:otherwise>
			</xsl:choose>

		</xsl:if>

		<A name="fields"></A>
		<h2>
			<xsl:choose>
				<xsl:when test="/pplususecase/presentation or /component">
					<xsl:value-of select="$PEnumber" />
					.
				</xsl:when>
				<xsl:otherwise>
					<xsl:call-template name="major-number" />
				</xsl:otherwise>
			</xsl:choose>
			Page Element Characteristics
		</h2>

		<p>
			<TABLE border="1">
				<TR>
					<TH>Name</TH>
					<TH>Picsize</TH>
					<TH>Data Type</TH>
					<TH>Control Type</TH>
					<TH>Required</TH>
					<TH>Read Only</TH>
					<TH>Occurrences</TH>
				</TR>
				<xsl:apply-templates mode="table" />
				<xsl:apply-templates mode="table"
					select="ancestor::pplususecase/presentation" />
				<xsl:apply-templates mode="table"
					select="ancestor::component/pgroup" />
			</TABLE>

			<xsl:if test="component.ref">
				<h3>Common Components</h3>
				<TABLE border="1">
					<TR>
						<TD>Name</TD>
						<TD>Refernce Document</TD>
						<TD>Occurrences</TD>
					</TR>
					<xsl:for-each select="component.ref">
						<TR>
							<TD>
								<xsl:value-of select="@name" />
							</TD>
							<TD>
								<A>
									<xsl:attribute name="href">
										<xsl:value-of select="@ref" />
										.html
									</xsl:attribute>
									<xsl:value-of select="@ref" />
								</A>
							</TD>
							<TD>
								<xsl:choose>
									<xsl:when test="@occurrence">
										<xsl:value-of
											select="@occurrence" />
									</xsl:when>
									<xsl:otherwise>1</xsl:otherwise>
								</xsl:choose>
							</TD>
						</TR>
					</xsl:for-each>
				</TABLE>
			</xsl:if>

		</p>
		<xsl:apply-templates mode="details" />
		<xsl:apply-templates mode="details"
			select="ancestor::pplususecase/presentation" />
		<xsl:apply-templates mode="details"
			select="ancestor::component/pgroup" />

	</xsl:template>



	<xsl:template name="print-properties">
		<xsl:if test="@properties = 'required'">Yes</xsl:if>
		<xsl:if test="@properties = 'optional'">No</xsl:if>
		<xsl:if test="@properties = 'conditional'">
			Conditionally
		</xsl:if>
	</xsl:template>

	<xsl:template match="group" mode="print-occurrence">
		<xsl:value-of select="@occurrence" />
	</xsl:template>

	<xsl:template name="print-occurrence">
		<xsl:choose>
			<xsl:when test="parent::group[@occurrence]">
				<xsl:apply-templates select="parent::group[@occurrence]"
					mode="print-occurrence" />
			</xsl:when>
			<xsl:otherwise>1</xsl:otherwise>
		</xsl:choose>
	</xsl:template>



	<xsl:template match="field" mode="table">

		<TR>
			<TD>
				<A>
					<xsl:attribute name="href">
						#
						<xsl:value-of select="@name" />
					</xsl:attribute>
					<xsl:value-of select="@name" />
				</A>
			</TD>
			<TD>
				<xsl:value-of select="@picsize" />
			</TD>
			<TD>
				<xsl:value-of select="@datatype" />
			</TD>
			<TD>
				<xsl:value-of select="@controltype" />
			</TD>
			<TD>
				<xsl:call-template name="print-properties" />
			</TD>
			<TD>
				<xsl:value-of select="@readonly" />
			</TD>
			<TD>
				<xsl:call-template name="print-occurrence" />
			</TD>
		</TR>

	</xsl:template>



	<xsl:template match="field" mode="details">
		<h4>
			<A>
				<xsl:attribute name="name">
					#
					<xsl:value-of select="@name" />
				</xsl:attribute>
				<xsl:value-of select="$PEnumber" />
				.
				<xsl:call-template name="fieldnum" />
				Field:
				<xsl:value-of select="translate(@name, '_', ' ')" />
			</A>
		</h4>

		<TABLE>
			<TR>
				<TD>Label:</TD>
				<TD>
					<xsl:value-of select="@label" />
				</TD>
			</TR>
			<TR>
				<TD>Vantage Label:</TD>
				<TD>
					<xsl:value-of select="@v1label" />
				</TD>
			</TR>
			<TR>
				<TD>Control Type:</TD>
				<TD>
					<xsl:value-of select="@controltype" />
				</TD>
			</TR>
			<TR>
				<TD>Data Type:</TD>
				<TD>
					<xsl:value-of select="@datatype" />
				</TD>
			</TR>
			<TR>
				<TD>Picsize:</TD>
				<TD>
					<xsl:value-of select="@picsize" />
				</TD>
			</TR>
			<xsl:if test="count(allowable.values/@ref) = 0">
				<TR>
					<TD>Default Value:</TD>
					<TD>
						<xsl:apply-templates select="default.value" />
					</TD>
				</TR>
			</xsl:if>
			<TR>
				<TD>Readonly:</TD>
				<TD>
					<xsl:value-of select="@readonly" />
				</TD>
			</TR>
			<TR>
				<TD>Required:</TD>
				<TD>
					<xsl:call-template name="print-properties" />
				</TD>
			</TR>
			<TR>
				<TD>Occurrences:</TD>
				<TD>
					<xsl:call-template name="print-occurrence" />
				</TD>
			</TR>
		</TABLE>

		<p>
			<xsl:apply-templates select="description" />
		</p>

		<H5>Conditions:</H5>
		<xsl:apply-templates select="conditions" />

		<H5>Error Codes:</H5>
		<xsl:apply-templates select="error.codes" />

		<H5>Allowable Values:</H5>
		<xsl:apply-templates select="allowable.values" />

		<H5>Technical Notes:</H5>
		<xsl:apply-templates select="tech.notes" />

		<p>
			<A href="#top">
				<IMG src="top.gif" />
			</A>
			<A href="#fields">
				<IMG src="fields.gif" />
			</A>
		</p>
	</xsl:template>


	<xsl:template match="default.value">
		<xsl:apply-templates />
	</xsl:template>

	<xsl:template match="fixed.default.value">
		<xsl:value-of select="@value" />
	</xsl:template>

	<xsl:template match="policy.default.value">
		Policy field:
		<xsl:value-of select="@policy.field" />
	</xsl:template>

	<xsl:template match="event.policy.cond">
		<TR>
			<TD>
				<xsl:value-of select="@policy.field" />
			</TD>
			<TD>
				<xsl:value-of select="@policy.field.value" />
			</TD>
			<TD>
				<xsl:value-of select="@type" />
			</TD>
			<TD>
				<xsl:value-of select="@message" />
			</TD>
		</TR>
	</xsl:template>

	<xsl:template match="event.table.cond">
		<TR>
			<xsl:apply-templates mode="tablefield.table" />
			<TD>
				<xsl:value-of select="@table.field.value" />
			</TD>
			<TD>
				<xsl:value-of select="@type" />
			</TD>
			<TD>
				<xsl:value-of select="@message" />
			</TD>
		</TR>
	</xsl:template>

	<xsl:template
		match="table.default.value|core.table|display.table">
		<xsl:apply-templates mode="tablefield" />
	</xsl:template>

	<xsl:template match="*" mode="tablefield">
		<b>Table:</b>
		<xsl:value-of select="name(.)" />
		,
		<b>Field:</b>
		<xsl:value-of select="@field" />
		,
		<b>Effective date from:</b>
		<xsl:value-of select="@effective.date" />
	</xsl:template>

	<xsl:template match="*" mode="tablefield.table">
		<TD>
			<xsl:value-of select="name(.)" />
		</TD>
		<TD>
			<xsl:value-of select="@field" />
		</TD>
		<TD>
			<xsl:value-of select="@effective.date" />
		</TD>
	</xsl:template>


	<xsl:template match="allowable.values">

		<xsl:if test="core.table">
			Core values from
			<xsl:apply-templates select="core.table" />
		</xsl:if>

		<xsl:if test="display.table">
			Display values from
			<xsl:apply-templates select="display.table" />
		</xsl:if>

		<xsl:choose>

			<xsl:when test="@ref">

				<p>
					This field uses the common allowable values named:
					<xsl:value-of select="@ref" />.
				</p>

				<xsl:variable name="avs"
					select="java:com.csc.fsg.life.tools.xmlspyhook2.AllowableValuesManager.getAllowableValues(.)" />

				<TABLE border="1">
					<TR>
						<TH>Core Value</TH>
						<TH>Display Value</TH>
						<TH>Is Default</TH>
					</TR>
					<xsl:for-each select="xalan:nodeset($avs)//*">
						<TR>
							<TD>
								<xsl:value-of select="@core" />
								<xsl:text
									disable-output-escaping="yes">
									&amp;nbsp;
								</xsl:text>
							</TD>
							<TD>
								<xsl:value-of select="." />
								<xsl:text
									disable-output-escaping="yes">
									&amp;nbsp;
								</xsl:text>
							</TD>
							<xsl:choose>
								<xsl:when test="@default">
									<TD>
										<xsl:value-of select="@default" />
									</TD>
								</xsl:when>
								<xsl:otherwise>
									<TD>
										<xsl:text
											disable-output-escaping="yes">
											&amp;nbsp;
										</xsl:text>
									</TD>
								</xsl:otherwise>
							</xsl:choose>
						</TR>
					</xsl:for-each>
				</TABLE>

			</xsl:when>

			<xsl:when test="code">
				<TABLE border="1">
					<TR>
						<TH>Core Value</TH>
						<TH>Display Value</TH>
					</TR>
					<xsl:apply-templates />
				</TABLE>
			</xsl:when>

			<xsl:when test="core.table"></xsl:when>

			<xsl:otherwise>
				<p>No allowable values specified on this field.</p>
			</xsl:otherwise>
		</xsl:choose>

	</xsl:template>



	<xsl:template match="error.codes">
		<xsl:choose>

			<xsl:when test="code">

				<TABLE border="1">
					<TR>
						<TD>Code</TD>
						<TD>Type</TD>
						<TD>Description</TD>
					</TR>
					<xsl:apply-templates />
				</TABLE>
			</xsl:when>

			<xsl:otherwise>
				No error codes specified on this field.
			</xsl:otherwise>

		</xsl:choose>

	</xsl:template>

	<xsl:template match="code">
		<TR>
			<TD>
				<xsl:value-of select="@id" />
			</TD>
			<xsl:if test="ancestor::error.codes">
				<TD>
					<xsl:value-of select="@type" />
				</TD>
			</xsl:if>
			<TD>
				<xsl:choose>
					<xsl:when test="ancestor::error.codes">
						<xsl:variable name="msg"
							select="java:com.csc.fsg.life.tools.xmlspyhook2.ErrorCodeManager.getMessage(.)" />
						<xsl:choose>
							<xsl:when test="$msg != ''">
								<xsl:value-of select="$msg" />
							</xsl:when>
							<xsl:otherwise>
								<xsl:apply-templates />
							</xsl:otherwise>
						</xsl:choose>
					</xsl:when>
					<xsl:otherwise>
						<xsl:apply-templates />
					</xsl:otherwise>
				</xsl:choose>
			</TD>
		</TR>
	</xsl:template>



	<!-- Deal with conditions -->

	<xsl:template match="conditions">

		<xsl:if test="cond">
			<TABLE border="1">
				<TR>
					<TH>With These Values</TH>
					<TH>Take This Action</TH>
					<TH>On These Fields</TH>
					<TH>New Value</TH>
				</TR>
				<xsl:apply-templates select="cond" />
			</TABLE>
		</xsl:if>

		<xsl:if test="policy.cond">
			<H6>Policy Conditions</H6>
			<TABLE border="1">
				<TR>
					<TD>When This Policy Field</TD>
					<TD>Has These Values</TD>
					<TD>Take This Action</TD>
					<TD>New Value</TD>
					<TD>Allowable Values</TD>
				</TR>
				<xsl:apply-templates select="policy.cond" />
			</TABLE>
		</xsl:if>

		<xsl:if test="table.cond">
			<H6>Table Conditions</H6>
			<TABLE border="1">
				<TR>
					<TD>Table Number</TD>
					<TD>Table Field</TD>
					<TD>Effective Date From</TD>
					<TD>With These Values</TD>
					<TD>Take This Action</TD>
					<TD>New Value</TD>
					<TD>Allowable Values</TD>
				</TR>
				<xsl:apply-templates select="table.cond" />
			</TABLE>
		</xsl:if>

		<xsl:if test="not(boolean(cond | table.cond | policy.cond))">
			No conditions specified on this field.
		</xsl:if>

	</xsl:template>

	<xsl:template match="cond">
		<TR>
			<TD>
				<xsl:value-of select="@value" />
			</TD>
			<TD>
				<xsl:value-of select="@action" />
			</TD>
			<TD>
				<xsl:value-of select="@field" />
			</TD>
			<TD>
				<xsl:value-of select="@target.value" />
			</TD>
		</TR>
	</xsl:template>

	<xsl:template match="policy.cond">
		<TR>
			<TD>
				<xsl:value-of select="@policy.field" />
			</TD>
			<TD>
				<xsl:value-of select="@policy.field.value" />
			</TD>
			<TD>
				<xsl:value-of select="@action" />
			</TD>
			<TD>
				<xsl:value-of select="@target.value" />
			</TD>
			<TD>
				<xsl:value-of select="@allowable.values" />
			</TD>
		</TR>
	</xsl:template>

	<xsl:template match="table.cond">
		<TR>
			<xsl:apply-templates mode="tablefield.table" />
			<TD>
				<xsl:value-of select="@table.field.value" />
			</TD>
			<TD>
				<xsl:value-of select="@action" />
			</TD>
			<TD>
				<xsl:value-of select="@target.value" />
			</TD>
			<TD>
				<xsl:value-of select="@allowable.values" />
			</TD>
		</TR>
	</xsl:template>


	<xsl:template match="description">
		<xsl:if test="@content = 'correct'">
			<xsl:apply-templates />
		</xsl:if>
	</xsl:template>

	<xsl:template match="description" mode="force">
		<xsl:apply-templates />
	</xsl:template>


	<!-- Whenever a technical note is found output all of 
		its children.  If there are no node() children then 
		output a message indicating no technical notes -->
	<xsl:template match="tech.notes">
		<xsl:choose>
			<xsl:when test="node()">
				<xsl:apply-templates />
			</xsl:when>
			<xsl:otherwise>
				No technical notes specified on this field.
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>


	<xsl:template match="presentation" mode="table">
		<xsl:apply-templates mode="table"
			select="descendant::button | descendant::total | descendant::bookmark" />
	</xsl:template>

	<xsl:template match="presentation" mode="details">
		<xsl:apply-templates mode="details"
			select="descendant::button | descendant::total | descendant::bookmark" />
	</xsl:template>

	<xsl:template match="pgroup" mode="table">
		<xsl:apply-templates mode="table"
			select="descendant::button | descendant::total | descendant::bookmark" />
	</xsl:template>

	<xsl:template match="pgroup" mode="details">
		<xsl:apply-templates mode="details"
			select="descendant::button | descendant::total | descendant::bookmark" />
	</xsl:template>

	<xsl:template match="button|total|bookmark" mode="table">
		<TR>
			<TD>
				<A>
					<xsl:attribute name="href">
						#
						<xsl:value-of select="@name" />
						_link
					</xsl:attribute>
					<xsl:value-of select="@name" />
				</A>
			</TD>
			<TD>
				<xsl:text disable-output-escaping="yes">
					&amp;nbsp;
				</xsl:text>
			</TD>
			<TD>
				<xsl:text disable-output-escaping="yes">
					&amp;nbsp;
				</xsl:text>
			</TD>
			<TD>
				<xsl:value-of select="name(.)" />
			</TD>
			<TD>
				<xsl:text disable-output-escaping="yes">
					&amp;nbsp;
				</xsl:text>
			</TD>
			<TD>
				<xsl:text disable-output-escaping="yes">
					&amp;nbsp;
				</xsl:text>
			</TD>
			<TD>1</TD>
		</TR>
	</xsl:template>



	<xsl:template match="button|total|bookmark" mode="details">
		<h4>
			<A>
				<xsl:attribute name="name">
					#
					<xsl:value-of select="@name" />
					_link
				</xsl:attribute>
				<xsl:value-of select="$PEnumber" />
				.
				<xsl:call-template name="fieldnum" />
				Field:
				<xsl:value-of select="translate(@name, '_', ' ')" />
			</A>
		</h4>

		<TABLE>
			<TR>
				<TD>Label:</TD>
				<TD>
					<xsl:value-of select="@label" />
				</TD>
			</TR>
			<TR>
				<TD>Control Type:</TD>
				<TD>
					<xsl:value-of select="name(.)" />
				</TD>
			</TR>

			<xsl:if test="name(.) = 'total'">
				<TR>
					<TD>Type:</TD>
					<TD>
						<xsl:value-of select="@type" />
					</TD>
				</TR>
			</xsl:if>

			<xsl:if test="name(.) = 'bookmark'">
				<TR>
					<TD>Target:</TD>
					<TD>
						<xsl:value-of select="@target" />
					</TD>
				</TR>
			</xsl:if>

		</TABLE>



		<p>
			<xsl:apply-templates select="description" mode="force" />
		</p>

		<H5>Technical Notes:</H5>
		<xsl:apply-templates select="tech.notes" />

		<p>
			<A href="#top">
				<IMG src="top.gif" />
			</A>
			<A href="#fields">
				<IMG src="fields.gif" />
			</A>
		</p>
	</xsl:template>


</xsl:stylesheet>

