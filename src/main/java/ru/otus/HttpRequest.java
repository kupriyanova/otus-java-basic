package ru.otus;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {

    private final String rawRequest;
    private String method;
    private String uri;
    private final Map<String, String> params = new HashMap<>();

    public String getUri() {
        return uri;
    }

    public boolean containsParameter(String key) {
        return params.containsKey(key);
    }
    public String getParam(String key) {
        return params.get(key);
    }

    public HttpRequest(String rawRequest) {
        this.rawRequest = rawRequest;
        this.parse();
    }

    public void info(boolean showRawRequest) {
        System.out.println("Method: " + method);
        System.out.println("URI: " + uri);
        System.out.println("Params: " + params);
        if (showRawRequest) System.out.println(rawRequest);
    }

    private void parse() {
        int start = rawRequest.indexOf(' ');
        int end = rawRequest.indexOf(' ', start + 1);
        method = rawRequest.substring(0, start);
        uri = rawRequest.substring(start + 1, end);
        if (uri.contains("?")) {
            String[] tokens = uri.split("[?]");
            uri = tokens[0];
            String[] keysValues = tokens[1].split("&");
            for (String o : keysValues) {
                String[] keyValue = o.split("=");
                params.put(keyValue[0], keyValue[1]);
            }
        }
    }
}
