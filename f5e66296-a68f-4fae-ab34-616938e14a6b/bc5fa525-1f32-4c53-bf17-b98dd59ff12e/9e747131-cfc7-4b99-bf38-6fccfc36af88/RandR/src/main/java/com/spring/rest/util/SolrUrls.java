/*

package com.spring.rest.util;

public interface SolrUrls {
	public static String protocol="http";
			
	public static String host="solr-service-cae52857-2bc4-4ce0-b589-b9e4c8638e3d";
			
	
    public static String port="80";
	public static String context="solr";
							
      public static String baseUrl= protocol+"://"+host+":"+port+"/"+context;
	
  //  public static String APIKEY_URL= protocol+"://"+host+":"+port+"/"+context+"/apiKey";


    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String USERS_URL = baseUrl+"/"+"users";
    public static final String PRODUCTS_URL = baseUrl+"/"+"products";
    public static final String REVIEWS_URL = baseUrl+"/"+"reviews";
    public static final String REVIEW_RESPONSES_URL = baseUrl+"/"+"review_responses";
}

*/


package com.spring.rest.util;

public interface SolrUrls {
    public static String protocol = "http";
    public static String host = "solr-service-cae52857-2bc4-4ce0-b589-b9e4c8638e3d";
    public static String port = "80";
    public static String context = "solr";
							
    public static String baseUrl = protocol + "://" + host + ":" + port + "/" + context;

    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String USERS_URL = baseUrl + "/" + "users";
    public static final String PRODUCTS_URL = baseUrl + "/" + "products";
    public static final String REVIEWS_URL = baseUrl + "/" + "reviews";
    public static final String REVIEW_RESPONSES_URL = baseUrl + "/" + "review_responses";
}

