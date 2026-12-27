
package com.cloudguard.backend.repository;

import com.cloudguard.backend.entity.CloudResource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CloudResourceRepository extends JpaRepository<CloudResource, Long> {

}
