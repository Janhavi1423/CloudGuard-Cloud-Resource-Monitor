
package com.cloudguard.backend.service;

import com.cloudguard.backend.entity.CloudResource;
import com.cloudguard.backend.repository.CloudResourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CloudResourceService {
    private static final double USAGE_THRESHOLD = 80.0;
    private final CloudResourceRepository repository;

    public CloudResourceService(CloudResourceRepository repository) {
        this.repository = repository;
    }

    public CloudResource addResource(CloudResource resource) {
        return repository.save(resource);
    }

    public List<CloudResource> getAllResources() {
        return repository.findAll();
    }

public CloudResource updateResource(Long id, CloudResource updatedResource) {

    CloudResource existingResource = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Resource not found"));

    existingResource.setResourceName(updatedResource.getResourceName());
    existingResource.setResourceType(updatedResource.getResourceType());
    existingResource.setCpuUsage(updatedResource.getCpuUsage());
    existingResource.setMemoryUsage(updatedResource.getMemoryUsage());
    existingResource.setStatus(updatedResource.getStatus());
    existingResource.setEstimatedCost(updatedResource.getEstimatedCost());

    return repository.save(existingResource);
}

public void deleteResource(Long id) {

    CloudResource existingResource = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Resource not found"));

    repository.delete(existingResource);
}
public List<CloudResource> getHighCpuResources() {

    return repository.findAll()
            .stream()
            .filter(resource -> resource.getCpuUsage() > USAGE_THRESHOLD)
            .toList();
}
public List<CloudResource> getHighMemoryResources() {

    return repository.findAll()
            .stream()
            .filter(resource -> resource.getMemoryUsage() > USAGE_THRESHOLD)
            .toList();
}

public double getTotalEstimatedCost() {

    return repository.findAll()
            .stream()
            .mapToDouble(CloudResource::getEstimatedCost)
            .sum();
}

}
