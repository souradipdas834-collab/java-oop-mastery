package day2;

import java.util.Map;

public class HttpRequest {
    String url;
    String method;
    Map<String,String> headers;

    public HttpRequest(String url, String method, Map<String, String> headers) {
        this.url = url;
        this.method =  method;
        this.headers = headers;
    }
    public void printBaseDetails(){
        System.out.println("URL:"+url);
        System.out.println("METHOD:"+method);
        System.out.println("HEADER:"+headers);
    }
}
