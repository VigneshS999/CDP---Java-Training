package coop.constellation.connectorservices.basictemplate.service;

import coop.constellation.connectorservices.basictemplate.model.Resort;
import coop.constellation.connectorservices.basictemplate.repository.ResortRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ResortServiceImpl implements ResortService {

    private final ResortRepository resortRepository;

    @Autowired
    public ResortServiceImpl(ResortRepository resortRepository) {
        this.resortRepository = resortRepository;
    }

    @Override
    public List<Resort> getAllResorts() {
        log.info("Fetching all resorts from Claysys API");
        return resortRepository.getAllResorts();
    }

    @Override
    public List<Resort> getActiveResorts() {
        log.info("Fetching active resorts only");
        return resortRepository.getAllResorts()
                .stream()
                .filter(Resort::isActive)  // ← Changed this line
                .collect(Collectors.toList());
    }
}