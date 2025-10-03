/**
 * 
 */
package com.study.springboot.learnspringboot;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 
 */

@RestController
public class CurrencyServiceConfigurationController {

	// /currency-service http://localhost:8080/currency-service
	
	@Autowired
	//if Autowired is used, Spring will automatically link/inject the bean to this class
	private CurrencyServiceConfiguration currencyConf;
	
	@RequestMapping("/currency-service")
	public CurrencyServiceConfiguration currencyServiceCred() {
		return currencyConf;
	}

}
