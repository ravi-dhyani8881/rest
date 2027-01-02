/*

package com.spring.rest.util;

public interface SolrUrls {
	public static String protocol="http";
			
	public static String host="solr-service-d1c12de6-0f9d-407b-a997-88435fe4a514";
			
	
    public static String port="80";
	public static String context="solr";
							
      public static String baseUrl= protocol+"://"+host+":"+port+"/"+context;
	
  //  public static String APIKEY_URL= protocol+"://"+host+":"+port+"/"+context+"/apiKey";


    public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

    public static final String CONTENT_URL = baseUrl+"/"+"content";
    public static final String USER_URL = baseUrl+"/"+"user";
    public static final String REVIEW_URL = baseUrl+"/"+"review";
    public static final String LIKE_URL = baseUrl+"/"+"like";
    public static final String HELPFULL_URL = baseUrl+"/"+"helpfull";
    public static final String DISLIKE_URL = baseUrl+"/"+"dislike";
    public static final String REPLY_URL = baseUrl+"/"+"reply";
    public static final String RAVI_URL = baseUrl+"/"+"ravi";
}

*/


package com.spring.rest.util;

public interface SolrUrls {
	public static String protocol="http";
	public static String host="solr-service-960b496b-3406-4e6d-906f-bf3c5a876d2b";
    public static String port="80";
	public static String context="solr";

 
    public static String baseUrl = buildBaseUrl(protocol, host, port, context);

 //   public static String APIKEY_URL = baseUrl + "/apiKey";

        public static String APIKEY_URL = protocol + "://" + host + ":" + port + "/" + context + "/apiKey";

        public static final String CONTENT_URL = baseUrl + "/" + "content";
        public static final String USER_URL = baseUrl + "/" + "user";
        public static final String REVIEW_URL = baseUrl + "/" + "review";
        public static final String LIKE_URL = baseUrl + "/" + "like";
        public static final String HELPFULL_URL = baseUrl + "/" + "helpfull";
        public static final String DISLIKE_URL = baseUrl + "/" + "dislike";
        public static final String REPLY_URL = baseUrl + "/" + "reply";
        public static final String RAVI_URL = baseUrl + "/" + "ravi";

    static String buildBaseUrl(String proto, String h, String p, String ctx) {
        String cleanProto = (proto == null || proto.isBlank()) ? "http" : proto.trim();
        String cleanHost = (h == null ? "" : h.trim()).replaceAll("/+$", "");
        String cleanPort = (p == null ? "" : p.trim());
        String cleanCtx = (ctx == null ? "" : ctx.trim()).replaceAll("^/+|/+$", "");

        String authority = cleanPort.isEmpty() ? cleanHost : cleanHost + ":" + cleanPort;
        return cleanCtx.isEmpty()
                ? cleanProto + "://" + authority
                : cleanProto + "://" + authority + "/" + cleanCtx;
    }
}
