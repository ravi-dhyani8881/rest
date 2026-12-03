/*

package com.spring.rest.util;

public interface SolrUrls {
	public static String protocol="http";
			
	public static String host="solr-service-3df98dc9-7991-4270-9474-946cde0f97eb";
			
	
    public static String port="80";
	public static String context="solr";
							
      public static String baseUrl= protocol+"://"+host+":"+port+"/"+context;
	
  //  public static String APIKEY_URL= protocol+"://"+host+":"+port+"/"+context+"/apiKey";


    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String CONTENT_URL = baseUrl+"/"+"Content";
    public static final String USER_URL = baseUrl+"/"+"User";
    public static final String REVIEWS_URL = baseUrl+"/"+"Reviews";
    public static final String LIKE_URL = baseUrl+"/"+"LIKE";
    public static final String DISLIKE_URL = baseUrl+"/"+"Dislike";
    public static final String MARK_HELPFULL_URL = baseUrl+"/"+"Mark_helpfull";
    public static final String REPLY_URL = baseUrl+"/"+"Reply";
}

*/


package com.spring.rest.util;

public interface SolrUrls {
    public static String protocol = "http";
    public static String host = "solr-service-3df98dc9-7991-4270-9474-946cde0f97eb";
    public static String port = "80";
    public static String context = "solr";
							
    public static String baseUrl = protocol + "://" + host + ":" + port + "/" + context;

    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String CONTENT_URL = baseUrl + "/" + "Content";
    public static final String USER_URL = baseUrl + "/" + "User";
    public static final String REVIEWS_URL = baseUrl + "/" + "Reviews";
    public static final String LIKE_URL = baseUrl + "/" + "LIKE";
    public static final String DISLIKE_URL = baseUrl + "/" + "Dislike";
    public static final String MARK_HELPFULL_URL = baseUrl + "/" + "Mark_helpfull";
    public static final String REPLY_URL = baseUrl + "/" + "Reply";
}

