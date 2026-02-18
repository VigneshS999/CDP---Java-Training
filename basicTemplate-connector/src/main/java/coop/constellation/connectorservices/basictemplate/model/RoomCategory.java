package coop.constellation.connectorservices.basictemplate.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RoomCategory {
    
    @JsonProperty("roomTypeId")
    private Integer roomTypeId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("capacity")
    private Integer capacity;
    
    @JsonProperty("adultCapacity")
    private Integer adultCapacity;
    
    @JsonProperty("childCapacity")
    private Integer childCapacity;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("numberOfRooms")
    private Integer numberOfRooms;
}