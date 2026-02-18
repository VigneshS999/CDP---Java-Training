package coop.constellation.connectorservices.basictemplate.repository;

import coop.constellation.connectorservices.basictemplate.config.ApiEndpoints;
import coop.constellation.connectorservices.basictemplate.config.ClaysysApiConfig;
import coop.constellation.connectorservices.basictemplate.model.Resort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.ArrayList;

@Slf4j
@Repository
public class ResortRepositoryImpl implements ResortRepository {

    private final RestTemplate restTemplate;
    private final ClaysysApiConfig claysysApiConfig;
    private final ObjectMapper objectMapper;

    @Autowired
    public ResortRepositoryImpl(
            @Qualifier("claysysRestTemplate") RestTemplate restTemplate,
            ClaysysApiConfig claysysApiConfig) {
        this.restTemplate = restTemplate;
        this.claysysApiConfig = claysysApiConfig;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public List<Resort> getAllResorts() {
        String url = claysysApiConfig.getBaseUrl() + ApiEndpoints.GET_ALL_RESORT;
        log.debug("Calling Claysys API: GET {}", url);

        HttpEntity<Void> requestEntity = new HttpEntity<>(new HttpHeaders());

        try {
            // Get the raw response as String
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    String.class
            );

            log.debug("API responded with status: {}", response.getStatusCode());
            
            // Parse the JSON response
            JsonNode rootNode = objectMapper.readTree(response.getBody());
            JsonNode dataNode = rootNode.path("data");
            
            // Convert the "data" array to List<Resort>
            List<Resort> resorts = objectMapper.readValue(
                dataNode.toString(),
                objectMapper.getTypeFactory().constructCollectionType(List.class, Resort.class)
            );
            
            log.info("Successfully fetched {} resorts", resorts.size());
            return resorts;
            
        } catch (Exception e) {
            log.error("Error parsing resort data: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }
}