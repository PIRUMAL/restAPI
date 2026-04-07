package com.qa.client;

import java.io.IOException;
import java.util.HashMap;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.http.Header;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

public class RestAPIClient {

	// GET Method
	public void get(String url) throws ClientProtocolException, IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpGet httpget = new HttpGet(url);// http get request
		CloseableHttpResponse closeablehttpresponse = httpClient.execute((HttpUriRequest) httpget);// hit the GET url
		
		
		//a.Status Code
		int statuscode = closeablehttpresponse.getStatusLine().getStatusCode(); // url
		System.out.println("Status Code---->" + statuscode);
    
		
		
		//b.JSON String
		String responseString = EntityUtils.toString(closeablehttpresponse.getEntity(), "UTF-8");

		JSONObject responseJSON = new JSONObject(responseString);
		System.out.println("Response JSON from API---->" + responseJSON);
		
		
		
		//c.All Headers

		Header[] headersArray = closeablehttpresponse.getAllHeaders();

		HashMap<String, String> allHeaders = new HashMap<String, String>();

		for (Header header : headersArray) {
			allHeaders.put(header.getName(), header.getValue());
		}

		System.out.println("Headers Array---->" + allHeaders);

	}

}
