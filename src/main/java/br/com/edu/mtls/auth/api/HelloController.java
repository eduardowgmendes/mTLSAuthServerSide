package br.com.edu.mtls.auth.api;

import br.com.edu.mtls.auth.client.UnirestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @Value("${server.side.api.url}")
    private String serverApiBaseUrl;

    @Autowired
    private UnirestClient unirestClient;

    @GetMapping
    public String hello() {
        return "Hello from Server Side :)";
    }

    @PostMapping
    public ResponseEntity<String> talk(@RequestBody String message) {
        return ok(unirestClient.post(serverApiBaseUrl, Map.of("message", message)).toString());
    }

}
