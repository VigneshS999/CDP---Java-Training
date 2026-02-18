package coop.constellation.connectorservices.basictemplate.repository;

import coop.constellation.connectorservices.basictemplate.model.Resort;
import java.util.List;

public interface ResortRepository {
    List<Resort> getAllResorts();
}