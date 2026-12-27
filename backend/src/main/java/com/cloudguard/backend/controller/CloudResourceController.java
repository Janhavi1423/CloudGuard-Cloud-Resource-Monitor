
package com.cloudguard.backend.controller;

import com.cloudguard.backend.entity.CloudResource;
import com.cloudguard.backend.service.CloudResourceService;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "http://localhost:5173")
@Validated
public class CloudResourceController {
    @GetMapping("/total-cost")
public double getTotalEstimatedCost() {
    return service.getTotalEstimatedCost();
}
    private final CloudResourceService service;

    public CloudResourceController(CloudResourceService service) {
        this.service = service;
    }

    @PostMapping
    public CloudResource addResource(@Valid @RequestBody CloudResource resource) {
        return service.addResource(resource);
    }

    @GetMapping
    public List<CloudResource> getAllResources() {
        return service.getAllResources();
    }

    @GetMapping("/high-cpu")
public List<CloudResource> getHighCpuResources() {
    return service.getHighCpuResources();
}

    @GetMapping("/high-memory")
    public List<CloudResource> getHighMemoryResources() {
     return service.getHighMemoryResources();
}

    @PutMapping("/{id}")
    public CloudResource updateResource(
            @PathVariable Long id,
            @Valid @RequestBody CloudResource resource) {

        return service.updateResource(id, resource);
    }

    @DeleteMapping("/{id}")
    public String deleteResource(@PathVariable Long id) {
        service.deleteResource(id);
        return "Resource deleted successfully!";
    }
}
