package coop.constellation.connectorservices.basictemplate.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;
import java.time.Duration;

@Configuration
public class RestTemplateConfig {
     @Autowired
    private ClaysysApiConfig claysysApiConfig;

    @Bean(name = "claysysRestTemplate")  // Named bean to avoid conflicts
    public RestTemplate claysysRestTemplate(RestTemplateBuilder builder) {
        return builder
                .setConnectTimeout(Duration.ofSeconds(claysysApiConfig.getConnectTimeout()))
                .setReadTimeout(Duration.ofSeconds(claysysApiConfig.getReadTimeout()))
                .additionalInterceptors(authInterceptor())
                .build();
    }

    private ClientHttpRequestInterceptor authInterceptor() {
        return (request, body, execution) -> {
            request.getHeaders().set(
                "Authorization",
                "Bearer " + claysysApiConfig.getApiKey()
            );
            request.getHeaders().set("Content-Type", "application/json");
            return execution.execute(request, body);
        };
    }
}
