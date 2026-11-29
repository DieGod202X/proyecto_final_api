package com.proyecto.proyecto_final_api.repository;

import com.proyecto.proyecto_final_api.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByCategoryId(Long categoryId);
}
