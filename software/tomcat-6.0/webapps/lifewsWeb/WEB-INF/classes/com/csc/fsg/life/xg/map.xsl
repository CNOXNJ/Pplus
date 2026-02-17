<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
      xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
      xmlns:fo="http://www.w3.org/1999/XSL/Format" 
      xmlns:xhtml="http://www.w3.org/1999/xhtml" 
      xmlns:java="http://xml.apache.org/xslt/java"
      exclude-result-prefixes="java">

<xsl:output method="html" indent="yes"/>

<xsl:template match="map">

<html>
<head>
</head>
<body>
  <div align="center">
    <H1>Map <xsl:value-of select="@name"/> Report </H1>
  </div>
  <xsl:apply-templates/>
</body>
</html>

</xsl:template>

<xsl:template match="mapping_tree">
<H2>Mappings</H2>
<table border="0" cellspacing="0" cellpadding="0">
<xsl:apply-templates/>
</table>
</xsl:template>

<xsl:template match="MapTreeNode">
<tr>
<td>
  <table>
  <tr>
    <td>
      <div style="white-space: nowrap">
      <xsl:for-each select="ancestor::MapTreeNode">
         <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text>
         <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text>
         <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text>
         <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text>
      </xsl:for-each>
      </div>
    </td>
    <td>
     <table>
     <tr>
     <td>
       <xsl:value-of select="@name"/>
       (Level: <xsl:value-of select="count(ancestor::MapTreeNode)"/>)
     </td>
     </tr><tr>
     <td>
       <xsl:if test="@filter">
       <b>Filter Rule:</b> 
       <a><xsl:attribute name="href">#<xsl:value-of select="@filter"/>Rule</xsl:attribute>     
          <xsl:value-of select="@filter"/> </a>
       </xsl:if>

       <xsl:if test="@occurSpecific">
       <b>OccurSpecific:</b>
       <xsl:value-of select="@occurSpecific"/>
       </xsl:if>

       <xsl:if test="@primary">
       <b>Primary:</b>
       <xsl:value-of select="@primary"/><xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text>
       </xsl:if>
     </td>
     </tr><tr> 
     <td>
       <xsl:apply-templates select="mappings"/>
     </td></tr>
     </table>
    </td>
  </tr>
  </table>
</td>
</tr>
<xsl:apply-templates select="MapTreeNode"/>
</xsl:template>

<xsl:template match="mappings">
<table border="1" cellspacing="1" cellpadding="1">
<tr>
<th>Id</th>
<th>Source/Target</th>
<th>Attributes</th>
</tr>
<xsl:apply-templates/>
</table>
</xsl:template>

<xsl:template match="mapping">
<tr>
<td> <a><xsl:attribute name="name"><xsl:value-of select="@id"/>Map</xsl:attribute>
     </a>
     <xsl:value-of select="@id"/> </td>
<td> 
<span style="font-size: 10pt"> <b>Source:</b> <xsl:value-of select="@source"/> </span><br/>
<span style="font-size: 10pt"> <b>Target:</b> <xsl:value-of select="@target"/> </span> </td>
<td>
   <xsl:if test="@sourcerule">
     <div style="white-space: nowrap; font-size: 10pt">
     <b>Src Rule:</b>
     <a><xsl:attribute name="href">#<xsl:value-of select="@sourcerule"/>Rule</xsl:attribute>     
          <xsl:value-of select="@sourcerule"/> </a>
     </div>
   </xsl:if>
   
   <xsl:if test="@rule">
     <div style="white-space: nowrap; font-size: 10pt">
     <b>Tgt Rule:</b>
     <a><xsl:attribute name="href">#<xsl:value-of select="@rule"/>Rule</xsl:attribute>     
          <xsl:value-of select="@rule"/> </a>
     </div>
   </xsl:if>

   <xsl:if test="@sourcefunction">
     <div style="white-space: nowrap; font-size: 10pt">
     <b>Src Func:</b>
      <a><xsl:attribute name="href">#<xsl:value-of select="@sourcefunction"/>Func</xsl:attribute>     
          <xsl:value-of select="@sourcefunction"/></a>
     </div>
   </xsl:if>

   <xsl:if test="@function">
     <div style="white-space: nowrap; font-size: 10pt">
     <b>Tgt Func:</b>
      <a><xsl:attribute name="href">#<xsl:value-of select="@function"/>Func</xsl:attribute>     
          <xsl:value-of select="@function"/></a>
     </div>
   </xsl:if>

   <div style="white-space: nowrap; font-size: 10pt">
   <b>Required:</b>
   <xsl:value-of select="@required"/> 
   </div>
</td>
</tr>
</xsl:template>

<xsl:template match="rules">
<H2>Rules</H2>
<table border="1" cellspacing="1" cellpadding="1">
<tr>
<th>Id</th>
<!-- <th>Label</th> -->
<th>Handler</th>
<th>Level</th>
<th>Complex</th>
<th>Used by Mappings</th>
</tr>
<xsl:apply-templates/>
</table>
</xsl:template>

<xsl:template match="rule">
<tr>
<td> <a><xsl:attribute name="name"><xsl:value-of select="@id"/>Rule</xsl:attribute>
     </a>
     <xsl:value-of select="@id"/> </td>
<!-- <td> <xsl:value-of select="@label"/> </td> -->
<td> <a><xsl:attribute name="href">/lifews/RuleDecompiler?rule=<xsl:value-of select="@handler"/></xsl:attribute> 
        <xsl:value-of select="@handler"/></a> </td>
<td> <xsl:value-of select="@level"/> <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text></td>
<td> <xsl:value-of select="@complex"/> </td>
<td> 
    <xsl:variable name="ruleid">
	<xsl:value-of select="@id" />
    </xsl:variable>
    <xsl:for-each select="//mapping[@rule = $ruleid] | //mapping[@sourcerule = $ruleid]">
        <a><xsl:attribute name="href">#<xsl:value-of select="@id"/>Map</xsl:attribute>
           <xsl:value-of select="@id"/>, </a>
    </xsl:for-each>
</td>
</tr>
</xsl:template>


<xsl:template match="functions">
<H2>Functions</H2>
<table border="1" cellspacing="1" cellpadding="1">
<tr>
<th>Id</th>
<!-- <th>Label</th> -->
<th>Handler</th>
<th>Level</th>
<th>Complex</th>
<th>Used by mappings</th>
</tr>
<xsl:apply-templates/>
</table>
</xsl:template>

<xsl:template match="function">
<tr>
<td> <a><xsl:attribute name="name"><xsl:value-of select="@id"/>Func</xsl:attribute>
     </a>
     <xsl:value-of select="@id"/> </td>
<!-- <td> <xsl:value-of select="@label"/> </td> -->
<td>  <a><xsl:attribute name="href">/lifews/RuleDecompiler?rule=<xsl:value-of select="@handler"/></xsl:attribute> 
        <xsl:value-of select="@handler"/></a> </td>
<td> <xsl:value-of select="@level"/> <xsl:text disable-output-escaping="yes">&amp;nbsp;</xsl:text></td>
<td> <xsl:value-of select="@complex"/> </td>
<td>
    <xsl:variable name="funcid">
	<xsl:value-of select="@id" />
    </xsl:variable>
    <xsl:for-each select="//mapping[@function = $funcid] | //mapping[@sourcefunction = $funcid]">
        <a><xsl:attribute name="href">#<xsl:value-of select="@id"/>Map</xsl:attribute>
           <xsl:value-of select="@id"/>, </a>
    </xsl:for-each>

</td>
</tr>
</xsl:template>

</xsl:stylesheet>
