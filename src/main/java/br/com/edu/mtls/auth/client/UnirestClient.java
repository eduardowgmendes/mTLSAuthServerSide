package br.com.edu.mtls.auth.client;

import kong.unirest.core.JsonNode;
import kong.unirest.core.UnirestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UnirestClient implements BaseClient<JsonNode> {

    @Autowired
    private UnirestInstance unirest;

    @Override
    public JsonNode get(String url) {
        return unirest.get(url)
                .asJson()
                .getBody();
    }

    @Override
    public JsonNode get(String url, Map<String, Object> params) {
        var request = unirest.get(url);
        if (params != null)
            params.forEach(request::queryString);
        return request.asJson().getBody();
    }

    @Override
    public JsonNode post(String url, Map<String, Object> body) {
        return unirest.post(url)
                .body(body)
                .asJson().getBody();
    }

    @Override
    public JsonNode post(String url) {
        return unirest.post(url)
                .asJson()
                .getBody();
    }

    @Override
    public JsonNode patch(String url, Map<String, Object> patchBody) {
        return unirest.patch(url)
                .body(patchBody)
                .asJson()
                .getBody();
    }

    @Override
    public JsonNode put(String url, Map<String, Object> putBody) {
        return unirest.put(url)
                .body(putBody)
                .asJson()
                .getBody();
    }

    @Override
    public void delete(String url, Map<String, Object> params) {
        unirest.delete(url)
                .routeParam(params)
                .asEmpty();
    }
}
