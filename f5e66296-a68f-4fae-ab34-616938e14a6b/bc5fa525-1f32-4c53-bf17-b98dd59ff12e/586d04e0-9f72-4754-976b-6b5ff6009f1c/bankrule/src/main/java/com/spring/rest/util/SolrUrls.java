/*

package com.spring.rest.util;

public interface SolrUrls {
	public static String protocol="http";
			
	public static String host="solr-service-aed0d49a-775a-4c65-9dd1-1d706ef9f758";
			
	
    public static String port="80";
	public static String context="solr";
							
      public static String baseUrl= protocol+"://"+host+":"+port+"/"+context;
	
  //  public static String APIKEY_URL= protocol+"://"+host+":"+port+"/"+context+"/apiKey";


    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String BANKRULE_URL = baseUrl+"/"+"bankrule";
    public static final String USER_URL = baseUrl+"/"+"user";
}

*/


package com.spring.rest.util;

public interface SolrUrls {
    public static String protocol = "http";
    public static String host = "solr-service-aed0d49a-775a-4c65-9dd1-1d706ef9f758";
    public static String port = "80";
    public static String context = "solr";
							
    public static String baseUrl = protocol + "://" + host + ":" + port + "/" + context;

    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String BANKRULE_URL = baseUrl + "/" + "bankrule";
    public static final String USER_URL = baseUrl + "/" + "user";
}

