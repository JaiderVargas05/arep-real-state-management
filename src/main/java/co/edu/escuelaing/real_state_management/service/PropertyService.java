package co.edu.escuelaing.real_state_management.service;

import co.edu.escuelaing.real_state_management.exception.ResourceNotFoundException;
import co.edu.escuelaing.real_state_management.model.Property;
import co.edu.escuelaing.real_state_management.repository.PropertyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PropertyService {

    private final PropertyRepository repository;

    public PropertyService(PropertyRepository repository) {
        this.repository = repository;
    }

    public Property create(Property p) {
        return repository.save(p);
    }

    public Property getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property " + id + " not found"));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Property " + id + " not found");
        }
        repository.deleteById(id);
    }

    public Property update(Long id, Property incoming) {
        Property existing = getById(id);
        existing.setAddress(incoming.getAddress());
        existing.setPrice(incoming.getPrice());
        existing.setSize(incoming.getSize());
        existing.setDescription(incoming.getDescription());
        return repository.save(existing);
    }

    public Page<Property> search(
            String address, BigDecimal minPrice, BigDecimal maxPrice, Double minSize, Double maxSize,
            int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.search(address, minPrice, maxPrice, minSize, maxSize, pageable);
    }
}