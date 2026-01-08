package com.app.raghu.Runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.service.ExportExcelService;
import com.app.raghu.service.pdfExportService;
@Component
public class TestObjRunner implements CommandLineRunner {
    
	@Autowired
	private ExportExcelService ex;
	
	@Autowired
	private pdfExportService pdfs;
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println(ex);
		System.out.println(pdfs);

	}

}
