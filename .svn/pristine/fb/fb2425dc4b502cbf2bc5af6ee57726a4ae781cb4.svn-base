package com.csc.fsg.life.xg.servlet.remapper;

import java.io.StringWriter;
import java.io.Writer;
import java.util.Date;
import java.util.Properties;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;

import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.remapper.RemapReportData;

public class RemapReportHelper {
	
	
	private final RemapReportData remapResults;

	public RemapReportHelper(RemapReportData remapResults) {
		this.remapResults = remapResults;
	}

	public StringBuffer getConflictReport() {
		try {
			VelocityEngine ve = new VelocityEngine();
			
			Properties props = new Properties();
			props.put("resource.loader","file");
			props.put("file.resource.loader.class","org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
			
			ve.init(props);
			Template t = ve.getTemplate("com/csc/fsg/life/xg/servlet/remapper/conflict-report.vm");

			VelocityContext ctx = new VelocityContext();
			ctx.put("remapResults", this.remapResults);
			ctx.put("reportDate", new Date());
			if( remapResults.getRemapType().equals(RemapDataSource.COPYBOOK_TO_COPYBOOK))
				ctx.put("resolutionType", "NP");
			else ctx.put("resolutionType", "ED");

			Writer writer = new StringWriter();
			t.merge(ctx, writer);

			StringBuffer buffer = ((StringWriter)writer).getBuffer();
			
//			System.out.println(writer);
			return buffer;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public StringBuffer getApplyReport() {
		try {
			VelocityEngine ve = new VelocityEngine();
			
			Properties props = new Properties();
			props.put("resource.loader","file");
			props.put("file.resource.loader.class","org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
			
			ve.init(props);
			Template t = ve.getTemplate("com/csc/fsg/life/xg/servlet/remapper/remap-apply-report.vm");

			VelocityContext ctx = new VelocityContext();
			ctx.put("remapResults", this.remapResults);
			ctx.put("reportDate", new Date());

			Writer writer = new StringWriter();
			t.merge(ctx, writer);

			StringBuffer buffer = ((StringWriter)writer).getBuffer();
			
//			System.out.println(writer);
			return buffer;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
