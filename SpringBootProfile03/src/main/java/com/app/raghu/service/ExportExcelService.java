package com.app.raghu.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import lombok.ToString;
@Profile({"deafult","qa"})
@ToString
@Component
public class ExportExcelService {
	
	@Value("csv")
	private String extCode;
	
	@Value("#{T(java.util.concurrent.ThreadLocalRandom).current().nextInt(1000)}")
	private Integer formatId;

}
