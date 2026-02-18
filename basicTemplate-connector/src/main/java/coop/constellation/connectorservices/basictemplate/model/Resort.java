package coop.constellation.connectorservices.basictemplate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Resort {
    
    @JsonProperty("resortId")
    private Integer resortId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("location")
    private String location;
    
    @JsonProperty("amenities")
    private List<String> amenities;
    
    @JsonProperty("coordinates")
    private Coordinates coordinates;
    
    @JsonProperty("resortImageFileName")
    private String resortImageFileName;
    
    @JsonProperty("imageURLs")
    private String imageURLs;
    
    @JsonProperty("resortMedias")
    private List<Object> resortMedias;
    
    @JsonProperty("videoFileName")
    private String videoFileName;
    
    @JsonProperty("videoURLs")
    private String videoURLs;
    
    @JsonProperty("resortRulesFileName")
    private String resortRulesFileName;
    
    @JsonProperty("resortRules")
    private String resortRules;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("reviewCount")
    private Integer reviewCount;
    
    @JsonProperty("rating")
    private Double rating;
    
    @JsonProperty("createdDateTime")
    private String createdDateTime;
    
    @JsonProperty("lastModifiedDateTime")
    private String lastModifiedDateTime;
    
    @JsonProperty("categories")
    private List<RoomCategory> categories;
    
    @JsonProperty("highlights")
    private List<Highlight> highlights;
    
    // Helper method to check if resort is active
    public boolean isActive() {
        return "Active".equalsIgnoreCase(status);
    }
}