package day2;

import java.util.Map;

public class PostRequest extends HttpRequest{
    String jsonBody;

    public PostRequest(String url, Map<String, String> headers, String jsonBody) {
        super(url, "POST", headers);
        this.jsonBody = jsonBody;
    }

}
