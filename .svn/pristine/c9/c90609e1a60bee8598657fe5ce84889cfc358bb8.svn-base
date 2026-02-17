<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
      xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
      xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
      xmlns:n="http://ACORD.org/Standards/Life/2"
      exclude-result-prefixes="java">

	<xsl:output method="xml" indent="yes" />

	<xsl:template match="n:Party">

	<xsl:variable name="lname">
		<xsl:value-of select="n:Person/n:LastName" />
	</xsl:variable>

	<xsl:variable name="fname">
		<xsl:value-of select="n:Person/n:FirstName" />
	</xsl:variable>

	<xsl:variable name="goctidtc">
		<xsl:choose>
			<xsl:when test="n:GovtIDTC = ''"></xsl:when>
			<xsl:otherwise>
				<xsl:value-of select="n:GovtIDTC" />
			</xsl:otherwise>
		</xsl:choose>
	</xsl:variable>

	<xsl:variable name="dir">
		<xsl:value-of select="n:PartyKey" />
	</xsl:variable>

	<xsl:variable name="govtid">
		<xsl:value-of select="n:GovtID" />
	</xsl:variable>

	<xsl:variable name="gender">
		<xsl:value-of select="n:Gender" />
	</xsl:variable>

	<xsl:variable name="corporatename">
		<xsl:value-of select="n:Organization/DBA" />
	</xsl:variable>

<ClientSearchRequestModel 
    LastName="{$lname}" FirstName="{$fname}" govtdtc="{$goctidtc}"
    class="com.csc.fsg.life.vantage.clientsearch.ClientSearchRequestModel" 
    xsi:noNamespaceSchemaLocation="C:\XMLGateway\schemafiles\client_search_request.xsd" />

	</xsl:template>



</xsl:stylesheet>





