package com.study.springboot.learnspringboot;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix="currency-service")

/*
 * @ConfigurationProperties(prefix=”Your Conf name”) ⇒ To create a configuration, 
 * need to use the same name as how it is given in the application.properties
 * Eg: @ConfigurationProperties(prefix=”currency-service”)
 */

@Component 
//To make spring to manage this bean @component annotation is used.
//To map the properties in application.properties, this class is created.
public class CurrencyServiceConfiguration {
	/*
	 * currency-service.url = http://localhost:8080
	 * currency-service.username=defaultUserName 
	 * currency-service.pwd=defaultUserPwd
	 */
	private String username;
	private String pwd;
	private String url;

	public CurrencyServiceConfiguration() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

}
