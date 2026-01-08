package com.app.raghu.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.app.raghu.service.pdfExportService;

@Configuration
public class AppConfig {
	@Bean
	@Profile({"default","qa"})
	public pdfExportService pdf() {
		pdfExportService p=new pdfExportService();
		p.setFileExp(".pdf");
		p.setFtype("Document-NPDF");
		
		return p;
	}

}
