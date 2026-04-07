package com.qa.tests;

import java.io.IOException;
import java.util.Properties;

import org.apache.http.client.ClientProtocolException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.client.RestAPIClient;

public class GetAPITest extends TestBase {

	Properties prop;
	TestBase testBase;
	String serviceUrl;
	String apiurl;
	String actualurl;
	RestAPIClient restclient;

	@BeforeMethod
	public void setUp() throws ClientProtocolException, IOException {
		testBase = new TestBase();
		serviceUrl = prop.getProperty("URL");
		apiurl = prop.getProperty("ServiceURL");
		actualurl = serviceUrl + apiurl;
	}

	@Test
	public void getAPITest() throws ClientProtocolException, IOException

	{
		 restclient = new RestAPIClient();
		restclient.get(actualurl);
	}
}
