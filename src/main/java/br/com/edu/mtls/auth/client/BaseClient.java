package br.com.edu.mtls.auth.client;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public interface BaseClient<T> {
    T get(String url);

    T get(String url, Map<String, Object> params);

    T post(String url, Map<String, Object> body);

    T post(String url);

    T patch(String url, Map<String, Object> patchBody);

    T put(String url, Map<String, Object> putBody);

    void delete(String url, Map<String, Object> params);
}
