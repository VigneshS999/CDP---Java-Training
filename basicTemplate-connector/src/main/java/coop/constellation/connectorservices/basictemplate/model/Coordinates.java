package coop.constellation.connectorservices.basictemplate.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Coordinates {
    
    @JsonProperty("lat")
    private Double lat;
    
    @JsonProperty("long")
    private Double longitude;
}