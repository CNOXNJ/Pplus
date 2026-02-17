<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance">

	<xsl:output method="xml" encoding="UTF-8" />

	<xsl:template match="/">
		<TXLife>
			<xsl:attribute name="xsi:schemaLocation">http://ACORD.org/Standards/Life/2 D:/downloads/Acord/TXLife2.8.00.XSD</xsl:attribute>
			<xsl:apply-templates />
		</TXLife>
	</xsl:template>

	<xsl:template match="Clients.Client">
		<xsl:for-each select="ClientPolicyInfo">
			<xsl:for-each select="ClientPolicyInfo.ClientPolicyInfoModel">
				<TXLifeResponse>
				<TransType tc="45">301</TransType>
					<OLifE>
						<Holding>
						<HoldingTypeCode tc="0">2</HoldingTypeCode>
							<Policy>
								<ProductType>
									<xsl:value-of select="@ProductCode" />
								</ProductType>
								<CarrierCode>
									<xsl:value-of select="@CompanyCode" />
								</CarrierCode>
								<ApplicationInfo>
									<SignedDate>
										<xsl:value-of select="@ApplicationDate" />
									</SignedDate>
								</ApplicationInfo>
							</Policy>
						</Holding>
						<Party>
							<xsl:attribute name="id">
								<xsl:value-of select="../../@DirectoryId" />
							</xsl:attribute>
							<GovtID>
								<xsl:value-of select="../../@SsTaxNumber" />
							</GovtID>
							<Person>
								<FirstName>
									<xsl:value-of select="../../@FirstName" />
								</FirstName>
								<LastName>
									<xsl:value-of select="../../@LastName" />
								</LastName>
								<BirthDate>
									<xsl:value-of select="../../@BirthDate" />
								</BirthDate>
							</Person>
							<Organization>
								<DBA>
									<xsl:value-of select="../../@CompanyName" />
								</DBA>
							</Organization>
							<Address>
								<Line1>
									<xsl:value-of select="../../@AddressLine1" />
								</Line1>
								<Line2>
									<xsl:value-of select="../../@AddressLine2" />
								</Line2>
								<Line3>
									<xsl:value-of select="../../@AddressLine3" />
								</Line3>
								<City>
									<xsl:value-of select="../../@City" />
								</City>
								<OLifEExtension>
									<AddressLine4>
										<xsl:value-of select="../../@AddressLine4" />
									</AddressLine4>
								</OLifEExtension>
							</Address>
							<Phone>
								<xsl:for-each select="../../ClientCommInfo">
									<xsl:for-each select="ClientCommInfo.ClientCommInfoModel">
										<PhoneTypeCode>
											<xsl:value-of select="@CommType" />
										</PhoneTypeCode>
										<AreaCode>
											<xsl:value-of select="@CommNum" />
										</AreaCode>
										<DialNumber>
											<xsl:value-of select="@CommNum" />
										</DialNumber>
									</xsl:for-each>
								</xsl:for-each>
							</Phone>
						</Party>
						<Relation>
							<xsl:attribute name="OriginatingObjectID">
								<xsl:value-of select="@PolicyId" />
							</xsl:attribute>
							<xsl:attribute name="RelatedObjectID">
								<xsl:value-of select="../../@PartyId" />
							</xsl:attribute>
							<RelationRoleCode>
								<xsl:value-of select="@RoleCode" />
							</RelationRoleCode>
							<OriginatingObjectType tc="1">4</OriginatingObjectType>
							<RelatedObjectType tc="1">4</RelatedObjectType>
						</Relation>
					</OLifE>
				</TXLifeResponse>
			</xsl:for-each>
		</xsl:for-each>
	</xsl:template>
</xsl:stylesheet>