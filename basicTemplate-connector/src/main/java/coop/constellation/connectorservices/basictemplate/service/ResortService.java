package coop.constellation.connectorservices.basictemplate.service;

import coop.constellation.connectorservices.basictemplate.model.Resort;
import java.util.List;

public interface ResortService {
    List<Resort> getAllResorts();
    List<Resort> getActiveResorts();
}