package coop.constellation.connectorservices.basictemplate.controller;

import coop.constellation.connectorservices.basictemplate.model.ApiResponse;
import coop.constellation.connectorservices.basictemplate.model.Resort;
import coop.constellation.connectorservices.basictemplate.service.ResortService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/resort")
public class ResortController {

    private final ResortService resortService;

    @Autowired
    public ResortController(ResortService resortService) {
        this.resortService = resortService;
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Resort>>> getAllResorts(
            @RequestParam(defaultValue = "false") boolean activeOnly) {

        log.info("GET /api/resort/all | activeOnly={}", activeOnly);

        try {
            List<Resort> resorts = activeOnly
                    ? resortService.getActiveResorts()
                    : resortService.getAllResorts();

            return ResponseEntity.ok(ApiResponse.ok(resorts));

        } catch (Exception e) {
            log.error("Error fetching resorts: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch resorts: " + e.getMessage()));
        }
    }
}