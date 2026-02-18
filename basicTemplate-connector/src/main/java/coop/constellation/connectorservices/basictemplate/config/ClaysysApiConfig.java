package coop.constellation.connectorservices.basictemplate.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "claysys.resort.api")
public class ClaysysApiConfig {
    
    private String baseUrl;
    private String apiKey;
    private int connectTimeout;
    private int readTimeout;
}