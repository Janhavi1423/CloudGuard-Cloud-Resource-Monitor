
package com.cloudguard.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "cloud_resources")
public class CloudResource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Resource name is required")
    private String resourceName;

    @NotBlank(message = "Resource type is required")
    private String resourceType;

    @DecimalMin(value = "0.0", message = "CPU usage cannot be negative")
    @DecimalMax(value = "100.0", message = "CPU usage cannot exceed 100")
    private double cpuUsage;

    @DecimalMin(value = "0.0", message = "Memory usage cannot be negative")
    @DecimalMax(value = "100.0", message = "Memory usage cannot exceed 100")
    private double memoryUsage;

    @NotBlank(message = "Status is required")
    private String status;

    @DecimalMin(value = "0.0", message = "Estimated cost cannot be negative")
    private double estimatedCost;

    public CloudResource() {
    }

    public Long getId() {
        return id;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(double cpuUsage) {
        this.cpuUsage = cpuUsage;
    }

    public double getMemoryUsage() {
        return memoryUsage;
    }

    public void setMemoryUsage(double memoryUsage) {
        this.memoryUsage = memoryUsage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
}
