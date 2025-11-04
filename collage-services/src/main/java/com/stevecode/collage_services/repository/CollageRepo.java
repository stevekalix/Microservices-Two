package com.stevecode.collage_services.repository;

import com.stevecode.collage_services.model.CollageModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollageRepo extends JpaRepository<CollageModel,Integer> {
}
