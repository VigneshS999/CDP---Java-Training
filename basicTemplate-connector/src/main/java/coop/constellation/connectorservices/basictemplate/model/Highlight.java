package coop.constellation.connectorservices.basictemplate.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Highlight {
    
    @JsonProperty("highlightsId")
    private Integer highlightsId;
    
    @JsonProperty("highlightsName")
    private String highlightsName;
    
    @JsonProperty("highlightsImageFileName")
    private String highlightsImageFileName;
    
    @JsonProperty("highlightsImageUrl")
    private String highlightsImageUrl;
}