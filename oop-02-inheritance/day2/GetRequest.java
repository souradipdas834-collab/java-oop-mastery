package day2;

import java.util.Map;

public class GetRequest extends HttpRequest{
    Map<String, String> queryParams;
    GetRequest(String url, Map<String, String> headers, Map<String, String> queryParams){
        super(url, "GET", headers );
        this.queryParams = queryParams;
    }
}
