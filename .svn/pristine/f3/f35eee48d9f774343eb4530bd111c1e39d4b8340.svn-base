<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
      xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
      xmlns:fo="http://www.w3.org/1999/XSL/Format" 
      xmlns:xhtml="http://www.w3.org/1999/xhtml" 
      xmlns:java="http://xml.apache.org/xslt/java"
      exclude-result-prefixes="java">

<xsl:output method="html" indent="yes"/>

<xsl:template match="EXPORT">
<html>
<head>
</head>
<body>
  <div align="center">
    <H1>AVM Export Report </H1>
  </div>
  <H2>File Name: <xsl:value-of select="@FileName"/>.xml </H2>
  <xsl:apply-templates/>
</body>
</html>
</xsl:template>

<xsl:template match="METADATA">
<xsl:apply-templates/>
</xsl:template>

<xsl:template match="EXPORTOPTIONDATA">
<H2>Export Options:</H2>
<table border="0" cellspacing="0" cellpadding="10">
  <div align="left">
    <tr>
      <td colspan="3"><b>Export Description: </b><xsl:value-of select="@ExportDesc"/> </td>
    </tr>
    <tr>
      <td><b>Application Id: </b><xsl:value-of select="@ApplId"/> </td>
      <td><b>Application Key: </b><xsl:value-of select="@ApplKey"/> </td>
    </tr>
    <tr>
      <td><b>Environment Id: </b><xsl:value-of select="@FromEnvId"/> </td>
      <td><b>Environment Key: </b><xsl:value-of select="@FromEnvKey"/> </td>
    </tr>
    <tr>
      <xsl:choose>
        <xsl:when test="@ExportOption = 'D'">
          <td><b>Export Option: </b>All Changes After Date</td>
          <td><b>Export Chg Date: </b><xsl:value-of select="@ExportChgDate"/> </td>
        </xsl:when>
        <xsl:when test="@ExportOption = 'P'">
          <td><b>Export Option: </b>All Changes For Project</td>
          <td><b>Export Project: </b><xsl:value-of select="@ExportProject"/> </td>
        </xsl:when>
        <xsl:when test="@ExportOption = 'C'">
          <td><b>Export Option: </b>Changes Since Last Promotion </td>
        </xsl:when>
        <xsl:when test="@ExportOption = 'F'">
          <td><b>Export Option: </b>Full Promotion/Export </td>
        </xsl:when>
      </xsl:choose>
    </tr>
  </div>
</table>
</xsl:template>

<xsl:template match="DATA">
<xsl:apply-templates/>
</xsl:template>

<xsl:template match="APPLDATA">
<xsl:apply-templates/>

  <H2>Project Information:</H2>
  <table border="1" cellspacing="0" width="800">
  <tbody>
    <tr bgcolor="#CCCC99">
      <th width="23%" align="center">Project Id</th>
      <th width="35%" align="center">Description</th>
      <th width="8%" align="center">Status</th>
      <th width="17%" align="center">Last Changed By</th>
      <th width="17%" align="center">Last Change Date</th>
    </tr>
    
    <xsl:for-each select="AVPROJModel">
       <tr>
         <td><xsl:value-of select="@projectId"/> </td>
         <td><xsl:value-of select="@projectDesc"/> </td>
         <xsl:choose>
           <xsl:when test="@statusInd= 'A'">
             <td>Active </td>
           </xsl:when>
           <xsl:when test="@statusInd= 'D'">
             <td>Disabled </td>
           </xsl:when>
         </xsl:choose>
         <td><xsl:value-of select="@lstChangedBy"/> </td>
         <td><xsl:value-of select="@lstChangeDate"/> </td>
      </tr>
    </xsl:for-each>
  </tbody>
  </table>

  <H2>Page Information:</H2>
  <table border="1" cellspacing="0" width="800">
  <tbody>
    <tr bgcolor="#CCCC99">
      <th width="21%" align="center">Page Id</th>
      <th width="28%" align="center">Description</th>
      <th width="15%" align="center">Key</th>
      <th width="17%" align="center">Last Changed By</th>
      <th width="19%" align="center">Last Change Date</th>
    </tr>
    
    <xsl:for-each select="AVPAGEModel">
       <tr>
         <td><xsl:value-of select="@pageId"/> </td>
         <td><xsl:value-of select="@pageDesc"/> </td>
         <td><xsl:value-of select="@pageKey"/> </td>
         <td><xsl:value-of select="@lstChangedBy"/> </td>
         <td><xsl:value-of select="@lstChangeDate"/> </td>
      </tr>
    </xsl:for-each>
  </tbody>
  </table>
</xsl:template>

<xsl:template match="AVAPPLModel">
<H2>Application Information:</H2>
<table border="0" cellspacing="0" cellpadding="10">
  <div align="left">
    <tr>
      <td><b>Id: </b><xsl:value-of select="@applId"/> </td>
      <td><b>Key: </b><xsl:value-of select="@applKey"/> </td>
    </tr>
    <tr>
      <td><b>Description: </b><xsl:value-of select="@applDesc"/> </td>
      <td><b>Last Changed By: </b><xsl:value-of select="@lstChangedBy"/> </td>
      <td><b>Last Changed Date: </b><xsl:value-of select="@lstChangeDate"/> </td>
    </tr>
  </div>
</table>
</xsl:template>

<xsl:template match="FIELDDATA">
<H2>Field Information:</H2>
<xsl:apply-templates/>
</xsl:template>

<xsl:template match="FIELD">
<xsl:apply-templates/>
  <table border="1" cellspacing="0" width="700">
  <tbody>
  
    <xsl:if test="AVVALModel">
    <H4> List Allowable Value Information:</H4>
    <tr bgcolor="#CCCC99">
      <th width="25%" align="center">Core Value</th>
      <th width="45%" align="center">Display Value</th>
      <th width="20%" align="center">Project</th>
      <th width="10%" align="center">Status</th>
    </tr>
    </xsl:if>
    
    <xsl:for-each select="AVVALModel">
       <tr>
         <xsl:choose>
           <xsl:when test="@coreValue= ' '">
             <td> Space</td>
           </xsl:when>
           <xsl:otherwise>
             <td><xsl:value-of select="@coreValue"/> </td>
           </xsl:otherwise>
         </xsl:choose>
         <xsl:choose>
           <xsl:when test="@displayValue= ' '">
             <td> Space</td>
           </xsl:when>
           <xsl:otherwise>
             <td><xsl:value-of select="@displayValue"/> </td>
           </xsl:otherwise>
         </xsl:choose>
         <xsl:choose>
           <xsl:when test="@allvalProject= ''">
             <td> N/A</td>
           </xsl:when>
           <xsl:otherwise>
             <td><xsl:value-of select="@allvalProject"/> </td>
           </xsl:otherwise>
         </xsl:choose>
         <xsl:choose>
           <xsl:when test="@allvalStatus= 'A'">
             <td>Active </td>
           </xsl:when>
           <xsl:when test="@allvalStatus= 'D'">
             <td>Deleted </td>
           </xsl:when>
         </xsl:choose>
      </tr>
    </xsl:for-each>
  </tbody>
  </table>

  <table border="1" cellspacing="0" width="700">
  <tbody>
    <xsl:if test="AVRNGModel">
    <H4> Range Allowable Value Information:</H4>
    <tr bgcolor="#CCCC99">
      <th width="25%" align="center">Min Value</th>
      <th width="45%" align="center">Max Value</th>
      <th width="20%" align="center">Project</th>
      <th width="10%" align="center">Status</th>
    </tr>
    </xsl:if>
    
    <xsl:for-each select="AVRNGModel">
       <tr>
         <td><xsl:value-of select="@minValue"/> </td>
         <td><xsl:value-of select="@maxValue"/> </td>
         <xsl:choose>
           <xsl:when test="@allrngProject= ''">
             <td> N/A</td>
           </xsl:when>
           <xsl:otherwise>
             <td><xsl:value-of select="@allrngProject"/> </td>
           </xsl:otherwise>
         </xsl:choose>
         <xsl:choose>
           <xsl:when test="@allrngStatus= 'A'">
             <td>Active </td>
           </xsl:when>
           <xsl:when test="@allrngStatus= 'D'">
             <td>Deleted </td>
           </xsl:when>
         </xsl:choose>
      </tr>
    </xsl:for-each>
  </tbody>
  </table>

  <table border="1" cellspacing="0" width="350">
  <tbody>
    <xsl:if test="AVPFLDModel">
    <H4> Field/Page Attachment Information:</H4>
    <tr bgcolor="#CCCC99">
      <th width="100%" align="center">Page Key</th>
    </tr>
    </xsl:if>
    
    <xsl:for-each select="AVPFLDModel">
       <tr>
         <td><xsl:value-of select="@pageKey"/> </td>
      </tr>
    </xsl:for-each>
  </tbody>
  </table>

</xsl:template>

<xsl:template match="AVFLDModel">
<H3>Field: <xsl:value-of select="@fieldName"/></H3>
<table border="0" cellspacing="0" cellpadding="10">
  <div align="left">
    <tr>
      <td><b>Description: </b><xsl:value-of select="@fieldDesc"/> </td>
      <xsl:choose>
        <xsl:when test="@fieldType= 'L'">
          <td><b>Field Type: </b>List </td>
          <xsl:if test="@listDefault != ''">
            <td><b>Default Value: </b><xsl:value-of select="@listDefault"/> </td>
          </xsl:if>
        </xsl:when>
        <xsl:when test="@fieldType= 'R'">
          <td><b>Field Type: </b>Range </td>
          <xsl:if test="@rangeDefault != ''">
            <td><b>Default Value: </b><xsl:value-of select="@rangeDefault"/> </td>
          </xsl:if>
        </xsl:when>
      </xsl:choose>
      <td><b>Key: </b><xsl:value-of select="@fieldKey"/> </td>
    </tr>
  </div>
</table>
</xsl:template>

<xsl:template match="AVALFLDModel">
<H4>Access Key Information:</H4>
<table border="0" cellspacing="0" cellpadding="10">
  <div align="left">
    <tr>
      <td><b>Page Key: </b><xsl:value-of select="@pageKey"/> </td>
      <td><b>Company Key: </b><xsl:value-of select="@companyKey"/> </td>
      <td><b>Product Key: </b><xsl:value-of select="@product"/> </td>
      <td><b>Trx Code Key: </b><xsl:value-of select="@trxCode"/> </td>
    </tr>
    <tr>
       <xsl:choose>
         <xsl:when test="@fieldStatus= 'A'">
           <td><b>Status: </b>Active </td>
         </xsl:when>
         <xsl:when test="@fieldStatus= 'D'">
           <td><b>Status: </b>Deleted </td>
         </xsl:when>
       </xsl:choose>
       <xsl:if test="@fieldProject != ''">
         <td><b>ProjectTag: </b><xsl:value-of select="@fieldProject"/> </td>
       </xsl:if>
   </tr>
  </div>
</table>
</xsl:template>

</xsl:stylesheet>
