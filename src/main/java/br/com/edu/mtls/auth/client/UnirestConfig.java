package br.com.edu.mtls.auth.client;

import jakarta.annotation.PreDestroy;
import kong.unirest.core.Unirest;
import kong.unirest.core.UnirestInstance;
import lombok.extern.slf4j.Slf4j;
import nl.altindag.ssl.SSLFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;

@Slf4j
@Configuration
public class UnirestConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnirestConfig.class);

    @Value("${server.ssl.key-store}")
    private String keyStorePath;

    @Value("${server.ssl.key-store-password}")
    private String keyStorePassword;

    @Value("${server.ssl.trust-store}")
    private String trustStorePath;

    @Value("${server.ssl.trust-store-password}")
    private String trustStorePassword;

    @Autowired
    private ResourceLoader resourceLoader;

    @Bean
    @Profile("prod")
    public UnirestInstance unirestDevInstance() {
        return Unirest.spawnInstance();
    }

    @Bean
    @Profile("prod")
    public UnirestInstance unirestInstance() throws IOException {

        LOGGER.warn("Initializing SSL configuration...");

        Resource keyStoreResource = resourceLoader.getResource("file:" + keyStorePath);
        Resource trustStoreResource = resourceLoader.getResource("file:" + trustStorePath);

        SSLFactory sslFactory = SSLFactory.builder()
                .withIdentityMaterial(keyStoreResource.getInputStream(), keyStorePassword.toCharArray())
                .withTrustMaterial(trustStoreResource.getInputStream(), trustStorePassword.toCharArray())
                .withUnsafeHostnameVerifier()
                .withUnsafeTrustMaterial()
                .build();

        LOGGER.warn("Creating UnirestInstance using TLS configuration...");

        UnirestInstance unirestInstance = Unirest.spawnInstance();
        unirestInstance.config()
                .sslContext(sslFactory.getSslContext())
                .protocols(sslFactory.getSslParameters().getProtocols())
                .ciphers(sslFactory.getSslParameters().getCipherSuites());

        return unirestInstance;
    }

    @PreDestroy
    private void shutdown() {
        LOGGER.error("Unirest shutting down");
        Unirest.shutDown();
    }

}
