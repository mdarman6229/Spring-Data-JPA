package com.app.raghu.DBConn;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties("my.db")
public class MydbConnection {
	
	private String driver;
	private String url;
	private String user;
	private String pwd;

}
