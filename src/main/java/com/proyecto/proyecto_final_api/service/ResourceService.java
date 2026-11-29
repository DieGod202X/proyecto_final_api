package com.proyecto.proyecto_final_api.service;

import com.proyecto.proyecto_final_api.dto.ResourceRequest;
import com.proyecto.proyecto_final_api.dto.ResourceResponse;
import com.proyecto.proyecto_final_api.exception.ResourceNotFoundException;
import com.proyecto.proyecto_final_api.model.Category;
import com.proyecto.proyecto_final_api.model.Resource;
import com.proyecto.proyecto_final_api.repository.CategoryRepository;
import com.proyecto.proyecto_final_api.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<ResourceResponse> findAll(Long categoryId) {
        List<Resource> resources = (categoryId != null)
                ? resourceRepository.findByCategoryId(categoryId)
                : resourceRepository.findAll();

        return resources.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResourceResponse findById(Long id) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso con ID " + id + " no encontrado"));
        return toResponse(resource);
    }

    @Transactional
    public ResourceResponse create(ResourceRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría con ID " + request.getCategoryId() + " no encontrada"));

        Resource resource = Resource.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription().trim())
                .url(request.getUrl())
                .type(request.getType() != null ? request.getType().trim().toUpperCase() : "GENERAL")
                .active(request.getActive() == null || request.getActive())
                .category(category)
                .build();

        return toResponse(resourceRepository.save(resource));
    }

    @Transactional
    public ResourceResponse update(Long id, ResourceRequest request) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso con ID " + id + " no encontrado"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría con ID " + request.getCategoryId() + " no encontrada"));

        resource.setTitle(request.getTitle().trim());
        resource.setDescription(request.getDescription().trim());
        resource.setUrl(request.getUrl());
        if (request.getType() != null) {
            resource.setType(request.getType().trim().toUpperCase());
        }
        if (request.getActive() != null) {
            resource.setActive(request.getActive());
        }
        resource.setCategory(category);

        return toResponse(resourceRepository.save(resource));
    }

    @Transactional
    public void delete(Long id) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso con ID " + id + " no encontrado"));
        resourceRepository.delete(resource);
    }

    private ResourceResponse toResponse(Resource resource) {
        return ResourceResponse.builder()
                .id(resource.getId())
                .title(resource.getTitle())
                .description(resource.getDescription())
                .url(resource.getUrl())
                .type(resource.getType())
                .active(resource.getActive())
                .categoryId(resource.getCategory().getId())
                .categoryName(resource.getCategory().getName())
                .createdAt(resource.getCreatedAt())
                .updatedAt(resource.getUpdatedAt())
                .build();
    }
}
